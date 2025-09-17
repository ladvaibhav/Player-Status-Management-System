CREATE TABLE players_data (
    id SERIAL PRIMARY KEY,
    player_name VARCHAR(100),
    nation VARCHAR(50),
    position VARCHAR(10),
    age INTEGER,
    matches_played INTEGER,
    starts INTEGER,
    minutes_played FLOAT,
    goals FLOAT,
    assists FLOAT,
    penalties_scored FLOAT,
    yellow_cards FLOAT,
    red_cards FLOAT,
    expected_goals FLOAT,
    expected_assists FLOAT,
    team_name VARCHAR(100)
);

SELECT * FROM players_data;

// Enter in psql SQL Shell
\l
\dt

GRANT ALL PRIVILEGES ON DATABASE "postgres" TO postgres;
SET client_encoding TO 'UTF8';


// To check
SELECT * FROM players_data;


// Extra Info
COPY players_data(player_name, nation, position, age, matches_played, starts, minutes_played, goals, assists, penalties_scored, yellow_cards, red_cards, expected_goals, expected_assists, team_name)
FROM 'absolute/path/to/yourfile.csv'
DELIMITER ','
CSV HEADER
ENCODING 'UTF8';

