ALTER TABLE weatherapp.locations
ADD CONSTRAINT unique_three_columns UNIQUE(longitude, latitude, userid);