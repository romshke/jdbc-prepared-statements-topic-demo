CREATE TABLE artists
(
    id              INTEGER GENERATED ALWAYS AS IDENTITY    PRIMARY KEY,
    name            TEXT                                    NOT NULL,
    origin          TEXT,
    songs_number    INTEGER
);