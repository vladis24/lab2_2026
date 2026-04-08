CREATE TABLE city (
    city_id TEXT PRIMARY KEY,
    display_name TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_profile (
    user_profile_id TEXT PRIMARY KEY,
    first_name TEXT,
    last_name TEXT,
    username TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE flight (
    flight_id TEXT PRIMARY KEY,
    departure_city_id TEXT REFERENCES city(city_id),
    arrival_city_id TEXT REFERENCES city(city_id),
    departure_time TIMESTAMP WITH TIME ZONE,
    arrival_time TIMESTAMP WITH TIME ZONE,
    flight_number TEXT,
    price TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE ticket (
    ticket_id TEXT PRIMARY KEY,
    flight_id TEXT REFERENCES flight(flight_id),
    user_profile_id TEXT REFERENCES user_profile(user_profile_id),
    pnr TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Тестові дані
INSERT INTO city (city_id, display_name) VALUES ('KBP', 'Kyiv'), ('LHR', 'London');