package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.constants.BookingStatus;
import com.hashedin.huspark.dto.BookingDTOs.BookingRequest;
import com.hashedin.huspark.dto.BookingDTOs.BookingResponse;
import com.hashedin.huspark.dto.PricingDTOs.QuoteRequest;
import com.hashedin.huspark.dto.PricingDTOs.QuoteResponse;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Address;
import com.hashedin.huspark.model.Booking;
import com.hashedin.huspark.model.Service;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.AddressRepository;
import com.hashedin.huspark.repository.BookingRepository;
import com.hashedin.huspark.repository.ServiceRepository;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.BookingService;
import com.hashedin.huspark.service.PricingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

        private final BookingRepository bookingRepository;
        private final UserRepository userRepository;
        private final ServiceRepository serviceRepository;
        private final AddressRepository addressRepository;
        private final PricingService pricingService;

        @Override
        @Transactional
        public BookingResponse createBooking(String fullName, BookingRequest request) {
                User user = userRepository.findByFullName(fullName)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

                Service service = serviceRepository.findById(request.getServiceId())
                                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));

                Address address = addressRepository.findById(request.getAddressId())
                                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));

                if (!address.getUser().getId().equals(user.getId())) {
                        throw new RuntimeException("Address does not belong to the user");
                }

                // Calculate total amount using PricingService (assuming default 60 mins if not
                // scheduled?)
                // The prompt says "ASAP or Scheduled". For ASAP, duration isn't specified, but
                // quote needs it.
                // Let's assume a default of 60 minutes for initial quote unless specified.
                // Actually, Milestone 2.3 says total = base(service).
                // I will use PricingService with 60 mins as default for base price.
                QuoteRequest quoteRequest = new QuoteRequest();
                quoteRequest.setServiceId(service.getId());
                quoteRequest.setDurationMinutes(60);
                QuoteResponse quote = pricingService.calculateQuote(quoteRequest);

                Booking booking = Booking.builder()
                                .customer(user)
                                .service(service)
                                .address(address)
                                .status(BookingStatus.PENDING_PAYMENT)
                                .scheduledStartTime(request.getScheduledStartTime())
                                .etaRange(request.getScheduledStartTime() == null ? "30-40" : null) // Fixed band for
                                                                                                    // ASAP
                                .totalAmount(quote.getTotalAmount())
                                .build();

                Booking saved = bookingRepository.save(booking);
                return mapToResponse(saved);
        }

        @Override
        public Page<BookingResponse> getMyBookings(String fullName, Pageable pageable) {
                User user = userRepository.findByFullName(fullName)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
                return bookingRepository.findByCustomer(user, pageable).map(this::mapToResponse);
        }

        @Override
        public BookingResponse getBookingDetails(String fullName, Long bookingId) {
                User user = userRepository.findByFullName(fullName)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

                Booking booking = bookingRepository.findById(bookingId)
                                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

                if (!booking.getCustomer().getId().equals(user.getId())) {
                        throw new ResourceNotFoundException("Booking not found for this user");
                }

                return mapToResponse(booking);
        }

        private BookingResponse mapToResponse(Booking booking) {
                return BookingResponse.builder()
                                .id(booking.getId())
                                .serviceName(booking.getService().getName())
                                .categoryName(booking.getService().getCategory().getName())
                                .status(booking.getStatus().name())
                                .address(booking.getAddress().getStreet() + ", " + booking.getAddress().getCity())
                                .etaRange(booking.getEtaRange())
                                .scheduledStartTime(booking.getScheduledStartTime())
                                .totalAmount(booking.getTotalAmount())
                                .createdAt(booking.getCreatedAt())
                                .build();
        }
}
