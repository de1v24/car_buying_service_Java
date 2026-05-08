CREATE TABLE parts (
                       id UUID PRIMARY KEY,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP WITH TIME ZONE,
                       removed BOOLEAN NOT NULL DEFAULT FALSE,
                       name VARCHAR(255) NOT NULL,
                       category VARCHAR(100) NOT NULL,
                       quantity INT NOT NULL DEFAULT 0
);

CREATE TABLE car_models (
                            id UUID PRIMARY KEY,
                            created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP WITH TIME ZONE,
                            removed BOOLEAN NOT NULL DEFAULT FALSE,
                            name VARCHAR(255) UNIQUE NOT NULL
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

CREATE TABLE assembly_orders (
                                 id UUID PRIMARY KEY,
                                 created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                 updated_at TIMESTAMP WITH TIME ZONE,
                                 removed BOOLEAN NOT NULL DEFAULT FALSE,
                                 source_order_id UUID NOT NULL,
                                 car_id UUID,
                                 status VARCHAR(50) NOT NULL
);

CREATE TABLE outbox_messages (
                                 id UUID PRIMARY KEY,
                                 created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                 event_type VARCHAR(100) NOT NULL,
                                 payload TEXT NOT NULL,
                                 trace_id VARCHAR(100),
                                 processed BOOLEAN NOT NULL DEFAULT FALSE
);