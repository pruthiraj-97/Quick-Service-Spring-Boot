-- Categories
INSERT INTO categories (name, description) VALUES ('Cleaning', 'Professional home cleaning services');
INSERT INTO categories (name, description) VALUES ('Plumbing', 'Expert plumbing and repair services');
INSERT INTO categories (name, description) VALUES ('Electrical', 'Certified electrical installation and repair');

-- Services for Cleaning
INSERT INTO services (name, description, base_price, category_id) VALUES ('Bathroom Cleaning', 'Deep cleaning for bathrooms', 500.0, 1);
INSERT INTO services (name, description, base_price, category_id) VALUES ('Kitchen Cleaning', 'Deep cleaning for kitchens', 800.0, 1);
INSERT INTO services (name, description, base_price, category_id) VALUES ('Full Home Cleaning', 'Complete home cleaning package', 2500.0, 1);

-- Services for Plumbing
INSERT INTO services (name, description, base_price, category_id) VALUES ('Tap Repair', 'Fixing leaky taps and faucets', 200.0, 2);
INSERT INTO services (name, description, base_price, category_id) VALUES ('Pipe Installation', 'New pipe installation for bathroom/kitchen', 1500.0, 2);

-- Addons for Cleaning Services
INSERT INTO addons (name, price, service_id) VALUES ('Window Cleaning', 150.0, 1);
INSERT INTO addons (name, price, service_id) VALUES ('Mirror Polish', 50.0, 1);
INSERT INTO addons (name, price, service_id) VALUES ('Chimney Cleaning', 300.0, 2);
