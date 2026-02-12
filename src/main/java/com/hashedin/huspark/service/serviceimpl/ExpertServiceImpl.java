package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.constants.BookingStatus;
import com.hashedin.huspark.dto.ExpertDTOs.ExpertOnboardingRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobStartRequest;
import com.hashedin.huspark.dto.ExpertDTOs.JobCompleteRequest;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Booking;
import com.hashedin.huspark.model.SupportTicket;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.BookingRepository;
import com.hashedin.huspark.repository.SupportTicketRepository;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.ExpertService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ExpertServiceImpl implements ExpertService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final SupportTicketRepository ticketRepository;

    private void checkApproval(User expert) {
        if (!Boolean.TRUE.equals(expert.getIsApproved())) {
            throw new org.springframework.security.access.AccessDeniedException("Expert is not approved yet");
        }
    }

    @Override
    @Transactional
    public void onboard(String fullName, ExpertOnboardingRequest request) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setSkills(request.getSkills());
        user.setIsApproved(false); // Reset to false for review
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void acceptJob(String fullName, Long bookingId) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Job must be in CONFIRMED state to accept");
        }

        if (booking.getExpert() != null) {
            throw new RuntimeException("Job already assigned (409 Conflict logic elsewhere)");
            // We should ideally throw a specific exception for 409
        }

        booking.setExpert(expert);
        booking.setStatus(BookingStatus.ASSIGNED);
        bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public void declineJob(String fullName, Long bookingId) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getExpert() != null) {
            // Already assigned, maybe can't decline anymore or it's a no-op/409
            // "only valid before assignment; otherwise no-op or 409"
            return;
        }
        // Decline logic could involve adding to a blacklist or just no-op.
        // Requirement doesn't specify state change for decline.
    }

    @Override
    @Transactional
    public void markArrived(String fullName, Long bookingId) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!expert.getId().equals(booking.getExpert().getId())) {
            throw new RuntimeException("Unauthorized");
        }
        // Status remains ASSIGNED as per docs
    }

    @Override
    @Transactional
    public void startJob(String fullName, Long bookingId, JobStartRequest request) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!expert.getId().equals(booking.getExpert().getId())) {
            throw new RuntimeException("Unauthorized");
        }

        if (request.getOtp() == null || request.getOtp().isBlank()) {
            throw new RuntimeException("OTP is required");
        }

        booking.setStatus(BookingStatus.IN_PROGRESS);
        bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public void completeJob(String fullName, Long bookingId, JobCompleteRequest request) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!expert.getId().equals(booking.getExpert().getId())) {
            throw new RuntimeException("Unauthorized");
        }

        booking.setActualDurationMinutes(request.getActualDurationMinutes());
        booking.setNotes(request.getNotes());
        booking.setStatus(BookingStatus.COMPLETED);
        bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public void reportIssue(String fullName, Long bookingId, String description) {
        User expert = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        checkApproval(expert);

        SupportTicket ticket = SupportTicket.builder()
                .customer(expert) // In this case, reporter is expert
                .subject("Issue with Booking #" + bookingId)
                .description(description)
                .status("OPEN")
                .build();
        ticketRepository.save(ticket);
    }
}
