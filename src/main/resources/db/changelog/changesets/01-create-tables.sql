CREATE TABLE users (
                       id UUID PRIMARY KEY,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP WITH TIME ZONE,
                       removed BOOLEAN NOT NULL DEFAULT FALSE,
                       name VARCHAR(255) NOT NULL,
                       role VARCHAR(50) NOT NULL
);

CREATE TABLE parts (
                       id UUID PRIMARY KEY,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP WITH TIME ZONE,
                       removed BOOLEAN NOT NULL DEFAULT FALSE,
                       name VARCHAR(255) NOT NULL,
                       category VARCHAR(100) NOT NULL,
                       extra_price DECIMAL(19, 2) NOT NULL
);

CREATE TABLE car_models (
                            id UUID PRIMARY KEY,
                            created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP WITH TIME ZONE,
                            removed BOOLEAN NOT NULL DEFAULT FALSE,
                            name VARCHAR(255) UNIQUE NOT NULL,
                            base_price DECIMAL(19, 2) NOT NULL,
                            body_type VARCHAR(50),
                            fuel_type VARCHAR(50),
                            transmission_type VARCHAR(50),
                            drive_type VARCHAR(50),
                            horse_power INT NOT NULL
);

CREATE TABLE part_compatible_models (
                                        part_id UUID REFERENCES parts(id),
                                        car_model_id UUID REFERENCES car_models(id),
                                        PRIMARY KEY (part_id, car_model_id)
);

CREATE TABLE car_model_base_parts (
                                      car_model_id UUID REFERENCES car_models(id),
                                      part_id UUID REFERENCES parts(id),
                                      PRIMARY KEY (car_model_id, part_id)
);

CREATE TABLE cars (
                      id UUID PRIMARY KEY,
                      created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                      updated_at TIMESTAMP WITH TIME ZONE,
                      removed BOOLEAN NOT NULL DEFAULT FALSE,
                      car_model_id UUID REFERENCES car_models(id),
                      vin VARCHAR(255) UNIQUE NOT NULL,
                      color VARCHAR(100),
                      engine_volume DOUBLE PRECISION
);

CREATE TABLE car_configurations (
                                    id UUID PRIMARY KEY,
                                    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                    updated_at TIMESTAMP WITH TIME ZONE,
                                    removed BOOLEAN NOT NULL DEFAULT FALSE,
                                    car_model_id UUID REFERENCES car_models(id)
);

CREATE TABLE car_configuration_parts (
                                         configuration_id UUID REFERENCES car_configurations(id),
                                         part_id UUID REFERENCES parts(id),
                                         PRIMARY KEY (configuration_id, part_id)
);

CREATE TABLE orders (
                        id UUID PRIMARY KEY,
                        created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE,
                        removed BOOLEAN NOT NULL DEFAULT FALSE,
                        order_type VARCHAR(50) NOT NULL,
                        client_id UUID REFERENCES users(id),
                        manager_id UUID REFERENCES users(id),
                        car_id UUID REFERENCES cars(id),
                        configuration_id UUID REFERENCES car_configurations(id),
                        status VARCHAR(50) NOT NULL
);

CREATE TABLE test_drive_requests (
                                     id UUID PRIMARY KEY,
                                     created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                     updated_at TIMESTAMP WITH TIME ZONE,
                                     removed BOOLEAN NOT NULL DEFAULT FALSE,
                                     client_id UUID REFERENCES users(id),
                                     car_id UUID REFERENCES cars(id),
                                     requested_date_time TIMESTAMP WITH TIME ZONE NOT NULL,
                                     status VARCHAR(50) NOT NULL
);