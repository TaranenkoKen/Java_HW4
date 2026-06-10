INSERT INTO planet(id, name)
VALUES
    ('EARTH', 'Earth'),
    ('MARS', 'Mars'),
    ('VENUS', 'Venus'),
    ('JUPITER', 'Jupiter'),
    ('SATURN', 'Saturn');

INSERT INTO client(name)
VALUES
    ('John Smith'),
    ('Alice Brown'),
    ('Michael Lee'),
    ('Emma Davis'),
    ('David Wilson'),
    ('Sophia Taylor'),
    ('James Moore'),
    ('Olivia White'),
    ('Daniel Clark'),
    ('Isabella Lewis');

INSERT INTO ticket(
    client_id,
    from_planet_id,
    to_planet_id
)
VALUES
    (1,'EARTH','MARS'),
    (2,'MARS','VENUS'),
    (3,'VENUS','EARTH'),
    (4,'JUPITER','SATURN'),
    (5,'SATURN','EARTH'),
    (6,'EARTH','JUPITER'),
    (7,'MARS','SATURN'),
    (8,'VENUS','JUPITER'),
    (9,'EARTH','VENUS'),
    (10,'SATURN','MARS');