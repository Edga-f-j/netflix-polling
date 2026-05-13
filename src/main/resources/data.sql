INSERT INTO series (title, genre, release_year, description, image_url)
SELECT 'Stranger Things', 'Sci-Fi', 2016, 'A group of kids face supernatural forces in Hawkins, Indiana.', 'https://image.url/st.jpg'
    WHERE NOT EXISTS (SELECT 1 FROM series WHERE title = 'Stranger Things');

INSERT INTO series (title, genre, release_year, description, image_url)
SELECT 'Breaking Bad', 'Drama', 2008, 'A chemistry teacher turns to producing meth after a cancer diagnosis.', 'https://image.url/bb.jpg'
    WHERE NOT EXISTS (SELECT 1 FROM series WHERE title = 'Breaking Bad');

INSERT INTO series (title, genre, release_year, description, image_url)
SELECT 'The Crown', 'Historical', 2016, 'Chronicles the reign of Queen Elizabeth II.', 'https://image.url/tc.jpg'
    WHERE NOT EXISTS (SELECT 1 FROM series WHERE title = 'The Crown');

INSERT INTO series (title, genre, release_year, description, image_url)
SELECT 'Dark', 'Mystery', 2017, 'A family saga with a supernatural twist.', 'https://image.url/dark.jpg'
    WHERE NOT EXISTS (SELECT 1 FROM series WHERE title = 'Dark');

INSERT INTO series (title, genre, release_year, description, image_url)
SELECT 'Squid Game', 'Thriller', 2021, 'Desperate players compete in deadly childhood games.', 'https://image.url/sg.jpg'
    WHERE NOT EXISTS (SELECT 1 FROM series WHERE title = 'Squid Game');


INSERT INTO users (name, email, password)
SELECT 'Edgar Jimenez', 'edgar@mail.com', '1234'
    WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'edgar@mail.com');

INSERT INTO users (name, email, password)
SELECT 'Ana Torres', 'ana@mail.com', '1234'
    WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'ana@mail.com');

INSERT INTO users (name, email, password)
SELECT 'Carlos Ruiz', 'carlos@mail.com', '1234'
    WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'carlos@mail.com');