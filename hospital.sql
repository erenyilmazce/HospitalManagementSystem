CREATE TABLE patients (
id INTEGER PRIMARY KEY AUTOINCREMENT,
name TEXT,
surname TEXT,
age INTEGER,
gender TEXT,
phone TEXT
);

CREATE TABLE doctors (
id INTEGER PRIMARY KEY AUTOINCREMENT,
name TEXT,
surname TEXT,
department TEXT,
phone TEXT
);

CREATE TABLE appointments (
id INTEGER PRIMARY KEY AUTOINCREMENT,
patient_name TEXT,
doctor_name TEXT,
appointment_date TEXT,
appointment_time TEXT
);