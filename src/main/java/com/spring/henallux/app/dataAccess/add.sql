-- Données test depuis le Figma

INSERT INTO Model (ref, name, brand, type, isForChildren, price, size, weight)
VALUES ('DIVERGE-E5', 'Diverge Elite E5', 'Specialized', 'road', FALSE, 1799.99, 54, 10.50),
       ('ROCKHOPPER-275', 'Rockhopper 27.5', 'Specialized', 'mountain', FALSE, 599.99, 27, 14.00),
       ('TURBO-VADO-SL5', 'Turbo Vado SL 5.0', 'Specialized', 'hybrid', FALSE, 1799.99, 54, 15.00),
       ('STRATTOS-S7D', 'Strattos S7D', 'Polygon', 'road', FALSE, 1450.00, 54, 9.80),
       ('STYGMA-LITE', 'Stygma Lite', 'United', 'road', FALSE, 1000.00, 52, 8.90),
       ('AURORA-DISC', 'Aurora-Disc', 'Twitter', 'road', FALSE, 1799.99, 54, 9.20),
       ('TAMBORA-G4', 'Tambora G4', 'Polygon', 'gravel', FALSE, 650.00, 54, 10.80),
       ('FRC38', 'FRC38', 'Element', 'gravel', FALSE, 400.00, 56, 11.20),
       ('EPSILON-T6', 'Epsilon T6', 'United', 'mountain', FALSE, 3000.00, 29, 13.20),
       ('SX-12', 'SX-12', 'Twitter', 'mountain', FALSE, 1000.00, 27, 14.50),
       ('SKELETON-30', 'Skeleton 3.0', 'Pacific', 'mountain', FALSE, 2250.00, 29, 12.80),
       ('URBANO-3-2021', 'Urbano 3 2021', 'Polygon', 'folding', FALSE, 250.00, 20, 13.50),
       ('VERGE-X11', 'Verge X11', 'Tern', 'folding', FALSE, 1500.00, 20, 11.50),
       ('VERMONT-16', 'Vermont 16', 'Element', 'folding', FALSE, 750.00, 16, 11.00);


INSERT INTO Decoration (pattern, color)
VALUES ('Plain', 'Cyan'),
       ('Plain', 'Black'),
       ('Plain', 'Red'),
       ('Plain', 'Grey'),
       ('Plain', 'Yellow'),
       ('Plain', 'Blue'),
       ('Plain', 'White'),
       ('Plain', 'Green'),
       ('Plain', 'Silver');

-- Road
INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('DIVERGE-001', 'DIVERGE-E5', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Cyan'),
       ('DIVERGE-002', 'DIVERGE-E5', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('DIVERGE-003', 'DIVERGE-E5', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red'),
       ('STRATTOS-001', 'STRATTOS-S7D', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Blue'),
       ('STYGMA-001', 'STYGMA-LITE', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'White'),
       ('AURORA-001', 'AURORA-DISC', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('AURORA-002', 'AURORA-DISC', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red');


-- Gravel
INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('TAMBORA-001', 'TAMBORA-G4', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Green'),
       ('FRC38-001', 'FRC38', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Grey');


-- Mountain
INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('ROCK-001', 'ROCKHOPPER-275', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('ROCK-002', 'ROCKHOPPER-275', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red'),
       ('ROCK-003', 'ROCKHOPPER-275', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Grey'),
       ('ROCK-004', 'ROCKHOPPER-275', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Yellow'),
       ('EPSILON-001', 'EPSILON-T6', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('SX12-001', 'SX-12', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red'),
       ('SKELETON-001', 'SKELETON-30', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Blue');


-- Hybrid
INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('VADO-001', 'TURBO-VADO-SL5', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Cyan');

-- Folding
INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('URBANO-001', 'URBANO-3-2021', FALSE, FALSE, TRUE, 'Standard', 'Plain', 'Silver'),
       ('VERGE-001', 'VERGE-X11', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('VERMONT-001', 'VERMONT-16', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red');

INSERT INTO Accessory (ref, name, price, type, brand)
VALUES ('JERSEY-001', 'Element Short Sleeve', 550.00, 'clothes', 'Shimano'),
       ('ARM-001', 'Arm Cooler Sun Block', 100.00, 'clothes', 'Shimano'),
       ('GLOVE-001', 'Gloves ECWGLBSU', 80.00, 'clothes', 'Shimano'),
       ('GRP-001', 'Ultegra R8000 2x11s', 800.00, 'components', 'Shimano'),
       ('GRP-002', 'Deore XT 8100 2x12s', 600.00, 'components', 'Shimano'),
       ('GRP-003', 'GRX RX810 2x11s', 1100.00, 'components', 'Shimano'),
       ('GPS-001', 'Bryton Rider S800T', 500.00, 'accessories', 'Bryton'),
       ('LIGHT-001', 'Core Kinetic NW100RC', 65.00, 'accessories', 'Cateye'),
       ('RACK-001', 'Thule EasyFold XT', 1300.00, 'accessories', 'Thule');

INSERT INTO Country (name)
VALUES ('Belgique'),
       ('France'),
       ('Luxembourg'),
       ('Pays-Bas'),
       ('Allemagne');