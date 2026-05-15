INSERT INTO car_models (id, name) VALUES
    ('33333333-3333-3333-3333-333333333333', 'BMW X5');

INSERT INTO parts (id, name, category, quantity) VALUES
                                                     ('44444444-4444-4444-4444-444444444444', 'Двигатель V8', 'ENGINE', 10),
                                                     ('55555555-5555-5555-5555-555555555555', 'Кожаный салон', 'INTERIOR', 5);

INSERT INTO cars (id, car_model_id, vin, color, engine_volume) VALUES
    ('66666666-6666-6666-6666-666666666666', '33333333-3333-3333-3333-333333333333', 'U738EK', 'Black', 3.0);