-- Prescription Service Dummy Data
-- Database: prescription_db

-- Insert dummy medicines
INSERT INTO medicine (id_medicine, name_med, des_med, quantity, price, created_at, updated_at) VALUES
('446655440001', 'Paracetamol 500mg', 'Pain reliever and fever reducer', 100, 5.50, NOW(), NOW()),
('446655440002', 'Amoxicillin 250mg', 'Antibiotic for bacterial infections', 50, 12.75, NOW(), NOW()),
('446655440003', 'Ibuprofen 400mg', 'Anti-inflammatory pain reliever', 75, 8.25, NOW(), NOW()),
('446655440004', 'Omeprazole 20mg', 'Proton pump inhibitor for acid reflux', 60, 15.00, NOW(), NOW()),
('446655440005', 'Metformin 500mg', 'Diabetes medication', 80, 20.50, NOW(), NOW()),
('446655440006', 'Lisinopril 10mg', 'ACE inhibitor for blood pressure', 40, 18.75, NOW(), NOW()),
('446655440007', 'Atorvastatin 20mg', 'Cholesterol-lowering medication', 30, 25.00, NOW(), NOW()),
('446655440008', 'Cetirizine 10mg', 'Antihistamine for allergies', 90, 6.50, NOW(), NOW());

-- Insert dummy prescriptions
INSERT INTO prescription (id_prescription, patient_id, doc_id, description, checkup_day, payment, room, status, total, created_at, updated_at) VALUES
('446655440001', '446655440001', '446655440001', 'Treatment for fever and headache', '2024-01-15', 'PAID', 'Room 101', 'COMPLETED', 33.00, NOW(), NOW()),
('446655440002', '446655440002', '446655440002', 'Bacterial infection treatment', '2024-01-16', 'PENDING', 'Room 102', 'PENDING', 51.00, NOW(), NOW()),
('446655440003', '446655440003', '446655440001', 'Chronic pain management', '2024-01-17', 'PAID', 'Room 103', 'COMPLETED', 24.75, NOW(), NOW()),
('446655440004', '446655440004', '446655440003', 'Gastric acid control', '2024-01-18', 'PAID', 'Room 104', 'DISPENSED', 45.00, NOW(), NOW()),
('446655440005', '446655440005', '446655440004', 'Diabetes management routine', '2024-01-19', 'PAID', 'Room 105', 'COMPLETED', 82.00, NOW(), NOW()),
('446655440006', '446655440006', '446655440002', 'Hypertension control', '2024-01-20', 'PENDING', 'Room 106', 'PENDING', 37.50, NOW(), NOW()),
('446655440007', '446655440007', '446655440005', 'Cholesterol management', '2024-01-21', 'PAID', 'Room 107', 'DISPENSED', 75.00, NOW(), NOW()),
('446655440008', '446655440008', '446655440001', 'Allergy treatment', '2024-01-22', 'PAID', 'Room 108', 'COMPLETED', 19.50, NOW(), NOW());

-- Insert prescription medicines (ElementCollection)
INSERT INTO prescription_medicines (prescription_id, medicine_id) VALUES
-- Prescription 1: Paracetamol + Ibuprofen
('446655440001', '446655440001'),
('446655440001', '446655440003'),
-- Prescription 2: Amoxicillin + Paracetamol
('446655440002', '446655440002'),
('446655440002', '446655440001'),
-- Prescription 3: Ibuprofen
('446655440003', '446655440003'),
-- Prescription 4: Omeprazole + Paracetamol
('446655440004', '446655440004'),
('446655440004', '446655440001'),
-- Prescription 5: Metformin + Lisinopril
('446655440005', '446655440005'),
('446655440005', '446655440006'),
-- Prescription 6: Lisinopril
('446655440006', '446655440006'),
-- Prescription 7: Atorvastatin + Metformin
('446655440007', '446655440007'),
('446655440007', '446655440005'),
-- Prescription 8: Cetirizine
('446655440008', '446655440008');

-- Insert prescription quantities (ElementCollection)
INSERT INTO prescription_quantities (prescription_id, quantity) VALUES
-- Prescription 1: 3 Paracetamol + 3 Ibuprofen
('446655440001', 3),
('446655440001', 3),
-- Prescription 2: 4 Amoxicillin + 2 Paracetamol
('446655440002', 4),
('446655440002', 2),
-- Prescription 3: 3 Ibuprofen
('446655440003', 3),
-- Prescription 4: 3 Omeprazole + 2 Paracetamol
('446655440004', 3),
('446655440004', 2),
-- Prescription 5: 4 Metformin + 2 Lisinopril
('446655440005', 4),
('446655440005', 2),
-- Prescription 6: 2 Lisinopril
('446655440006', 2),
-- Prescription 7: 3 Atorvastatin + 2 Metformin
('446655440007', 3),
('446655440007', 2),
-- Prescription 8: 3 Cetirizine
('446655440008', 3);

-- Additional sample data for testing edge cases
INSERT INTO prescription (id_prescription, patient_id, doc_id, description, checkup_day, payment, room, status, total, created_at, updated_at) VALUES
('446655440009', '446655440009', '446655440006', 'Emergency prescription - no specific treatment', '2024-01-23', 'UNPAID', 'Emergency', 'CANCELLED', 0.00, NOW(), NOW()),
('446655440010', '446655440010', '446655440007', 'Complex multi-medicine treatment', '2024-01-24', 'PAID', 'Room 201', 'IN_PROGRESS', 156.25, NOW(), NOW());

-- Complex prescription with multiple medicines
INSERT INTO prescription_medicines (prescription_id, medicine_id) VALUES
('446655440010', '446655440001'),
('446655440010', '446655440003'),
('446655440010', '446655440005'),
('446655440010', '446655440007');

INSERT INTO prescription_quantities (prescription_id, quantity) VALUES
('446655440010', 5),
('446655440010', 4),
('446655440010', 3),
('446655440010', 2);