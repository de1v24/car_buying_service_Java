INSERT INTO users (id, name, role) VALUES
                                       ('11111111-1111-1111-1111-111111111111', 'Макс', 'MANAGER'),
                                       ('22222222-2222-2222-2222-222222222222', 'Крипер', 'CLIENT');

INSERT INTO car_models (id, name, base_price, body_type, fuel_type, transmission_type, drive_type, horse_power) VALUES
    ('33333333-3333-3333-3333-333333333333', 'BMW X5', 5000000.00, 'SUV', 'GASOLINE', 'AUTOMATIC', 'AWD', 340);

INSERT INTO parts (id, name, category, extra_price) VALUES
                                                        ('44444444-4444-4444-4444-444444444444', 'Двигатель V8', 'ENGINE', 500000.00),
                                                        ('55555555-5555-5555-5555-555555555555', 'Кожаный салон', 'INTERIOR', 150000.00);

INSERT INTO part_compatible_models (part_id, car_model_id) VALUES
                                                               ('44444444-4444-4444-4444-444444444444', '33333333-3333-3333-3333-333333333333'),
                                                               ('55555555-5555-5555-5555-555555555555', '33333333-3333-3333-3333-333333333333');

INSERT INTO car_model_base_parts (car_model_id, part_id) VALUES
    ('33333333-3333-3333-3333-333333333333', '44444444-4444-4444-4444-444444444444');

INSERT INTO cars (id, car_model_id, vin, color, engine_volume) VALUES
    ('66666666-6666-6666-6666-666666666666', '33333333-3333-3333-3333-333333333333', 'U738EK', 'Black', 3.0);