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
       ('VERMONT-16', 'Vermont 16', 'Element', 'folding', FALSE, 750.00, 16, 11.00),
       ('BTWIN-FOLD-120', 'Fold 120', 'BTWIN', 'folding', FALSE, 299.99, 20, 13.50),
       ('VAN-RYSEL-RCR-G', 'RCR-G Ultegra Di2 2x12', 'Van Rysel', 'gravel', FALSE, 6599.99, 54, 8.00),
       ('DAVI-KRAFTEN', 'Kraften Shimano 14 Speed', 'DAVI', 'gravel', FALSE, 899.99, 54, 12.00),
       ('EVERCROSS-EM3-21', 'EM3-21 Shimano 26', 'EVERCROSS', 'mountain', FALSE, 399.99, 26, 15.00),
       ('RIVERSIDE-500', 'Riverside 500', 'RIVERSIDE', 'hybrid', FALSE, 399.99, 28, 13.50);

INSERT INTO Decoration (pattern, color)
VALUES ('Plain', 'Cyan'),
       ('Plain', 'Black'),
       ('Plain', 'Red'),
       ('Plain', 'Grey'),
       ('Plain', 'Yellow'),
       ('Plain', 'Blue'),
       ('Plain', 'White'),
       ('Plain', 'Lightblue'),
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

INSERT INTO Bike (ref, modelRef, isNew, isForChildren, isInStock, certification, pattern, color)
VALUES ('FOLD120-001', 'BTWIN-FOLD-120', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Grey'),
       ('RCRG-001', 'VAN-RYSEL-RCR-G', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('RCRG-002', 'VAN-RYSEL-RCR-G', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Grey'),
       ('KRAFTEN-001', 'DAVI-KRAFTEN', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('KRAFTEN-002', 'DAVI-KRAFTEN', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Grey'),
       ('EM3-001', 'EVERCROSS-EM3-21', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Black'),
       ('EM3-002', 'EVERCROSS-EM3-21', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Red'),
       ('RIVERSIDE-001', 'RIVERSIDE-500', TRUE, FALSE, TRUE, 'Standard', 'Plain', 'Lightblue');

INSERT INTO Accessory (ref, name, price, type, brand)
VALUES ('JERSEY-001', 'Element Short Sleeve', 550.00, 'clothes', 'Shimano'),
       ('ARM-001', 'Arm Cooler Sun Block', 100.00, 'clothes', 'Shimano'),
       ('GLOVE-001', 'Gloves ECWGLBSU', 80.00, 'clothes', 'Shimano'),
       ('GRP-001', 'Ultegra R8000 2x11s', 800.00, 'components', 'Shimano'),
       ('GRP-002', 'Deore XT 8100 2x12s', 600.00, 'components', 'Shimano'),
       ('GRP-003', 'GRX RX810 2x11s', 1100.00, 'components', 'Shimano'),
       ('GPS-001', 'Bryton Rider S800T', 500.00, 'accessories', 'Bryton'),
       ('LIGHT-001', 'Core Kinetic NW100RC', 65.00, 'accessories', 'Cateye'),
       ('RACK-001', 'Thule EasyFold XT', 1300.00, 'accessories', 'Thule'),
       ('LOSRAKETOS-HELMET-001', 'Road Helmet Red', 69.99, 'accessories', 'Losraketos'),
       ('POC-HELMET-001', 'Ski Helmet Black Visor', 149.99, 'accessories', 'POC'),
       ('URBAN-HELMET-001', 'Bicycle Helmet Dark Green', 49.99, 'accessories', 'Urban'),
       ('WHEELSET-001', 'Wheelset', 250.00, 'components', 'VeloCraft'),
       ('MTB-WHEELS-001', 'Mountain bike wheels', 34.99, 'components', 'TrailForge'),
       ('BUCKLOS-PEDAL-001', 'SPD Pedals PD-M680 MTB Mountain Bike Clip in Dual Sided Pedal', 39.90, 'components','BUCKLOS'),
       ('BUCKLOS-FORK-001', 'Mountain Bicycle Suspension Fork', 119.90, 'components', 'BUCKLOS'),
       ('ENVE-HANDLEBAR-001', 'Compact Road Handlebar', 280.00, 'components', 'ENVE'),
       ('PROFILE-CITY-SADDLE-027', 'Men’s city bike saddle', 29.99, 'components', 'CityRide'),
       ('BRAKE-DISC-001', 'Bicycle Disc Brake System', 49.90, 'components', 'BrakePro'),
       ('CHAIN-BIKE-001', 'Bike Chain', 14.90, 'components', 'ChainWorks'),
       ('BTWIN-SADDLE-001', 'Trekking Saddle 500', 29.90, 'components', 'B’TWIN'),
       ('CHAIN-SINGLE-001', 'Single Speed Bicycle Chain', 12.90, 'components', 'ChainWorks'),
       ('BRAKE-DISC-002', 'Disc Brake', 24.90, 'components', 'BrakePro'),
       ('EASTON-HANDLEBAR-001', 'Haven 35 Carbon High Handlebar', 160.00, 'components', 'Easton'),
       ('SADDLE-SUSPENSION-001', 'Extra Wide Bicycle Saddle with Dual Shock Suspension Springs', 34.90, 'components',
        'ComfortRide'),
       ('RIM-29ER-001', '29er Bicycle Rim Wheel Spoke', 59.90, 'components', 'TrailWorks'),
       ('BRACCIANO-WHEEL-001', 'Bracciano 65-C Bicycle Wheel', 89.90, 'components', 'Bracciano');


INSERT INTO Country (name)
VALUES ('Belgique'),
       ('France'),
       ('Luxembourg'),
       ('Pays-Bas'),
       ('Allemagne');


INSERT INTO Piece (ref, name, quantity, price)
VALUES ('FRAME-001', 'Aluminium frame', 50, 250.00),
       ('WHEEL-001', 'Road wheel', 100, 120.00),
       ('WHEEL-002', 'Mountain wheel', 100, 140.00),
       ('BRAKE-001', 'Disc brake', 100, 45.00),
       ('CHAIN-001', 'Bike chain', 100, 25.00),
       ('GEAR-001', 'Gear system', 50, 180.00),
       ('HANDLE-001', 'Handlebar', 100, 60.00),
       ('SADDLE-001', 'Bike saddle', 100, 50.00),
       ('PEDAL-001', 'Bike pedals', 100, 35.00),
       ('FORK-001', 'Suspension fork', 50, 150.00);


INSERT INTO ModelPiece (modelRef, pieceRef, quantity)
VALUES ('DIVERGE-E5', 'FRAME-001', 1),
       ('DIVERGE-E5', 'WHEEL-001', 2),
       ('DIVERGE-E5', 'BRAKE-001', 2),
       ('DIVERGE-E5', 'CHAIN-001', 1),
       ('DIVERGE-E5', 'GEAR-001', 1),
       ('DIVERGE-E5', 'HANDLE-001', 1),
       ('DIVERGE-E5', 'SADDLE-001', 1),
       ('DIVERGE-E5', 'PEDAL-001', 2),

       ('STRATTOS-S7D', 'FRAME-001', 1),
       ('STRATTOS-S7D', 'WHEEL-001', 2),
       ('STRATTOS-S7D', 'BRAKE-001', 2),
       ('STRATTOS-S7D', 'CHAIN-001', 1),
       ('STRATTOS-S7D', 'GEAR-001', 1),
       ('STRATTOS-S7D', 'HANDLE-001', 1),
       ('STRATTOS-S7D', 'SADDLE-001', 1),
       ('STRATTOS-S7D', 'PEDAL-001', 2),

       ('STYGMA-LITE', 'FRAME-001', 1),
       ('STYGMA-LITE', 'WHEEL-001', 2),
       ('STYGMA-LITE', 'BRAKE-001', 2),
       ('STYGMA-LITE', 'CHAIN-001', 1),
       ('STYGMA-LITE', 'GEAR-001', 1),
       ('STYGMA-LITE', 'HANDLE-001', 1),
       ('STYGMA-LITE', 'SADDLE-001', 1),
       ('STYGMA-LITE', 'PEDAL-001', 2),

       ('ROCKHOPPER-275', 'FRAME-001', 1),
       ('ROCKHOPPER-275', 'WHEEL-002', 2),
       ('ROCKHOPPER-275', 'BRAKE-001', 2),
       ('ROCKHOPPER-275', 'CHAIN-001', 1),
       ('ROCKHOPPER-275', 'GEAR-001', 1),
       ('ROCKHOPPER-275', 'HANDLE-001', 1),
       ('ROCKHOPPER-275', 'SADDLE-001', 1),
       ('ROCKHOPPER-275', 'PEDAL-001', 2),
       ('ROCKHOPPER-275', 'FORK-001', 1),

       ('EPSILON-T6', 'FRAME-001', 1),
       ('EPSILON-T6', 'WHEEL-002', 2),
       ('EPSILON-T6', 'BRAKE-001', 2),
       ('EPSILON-T6', 'CHAIN-001', 1),
       ('EPSILON-T6', 'GEAR-001', 1),
       ('EPSILON-T6', 'HANDLE-001', 1),
       ('EPSILON-T6', 'SADDLE-001', 1),
       ('EPSILON-T6', 'PEDAL-001', 2),
       ('EPSILON-T6', 'FORK-001', 1),

       ('SX-12', 'FRAME-001', 1),
       ('SX-12', 'WHEEL-002', 2),
       ('SX-12', 'BRAKE-001', 2),
       ('SX-12', 'CHAIN-001', 1),
       ('SX-12', 'GEAR-001', 1),
       ('SX-12', 'HANDLE-001', 1),
       ('SX-12', 'SADDLE-001', 1),
       ('SX-12', 'PEDAL-001', 2),
       ('SX-12', 'FORK-001', 1),

       ('SKELETON-30', 'FRAME-001', 1),
       ('SKELETON-30', 'WHEEL-002', 2),
       ('SKELETON-30', 'BRAKE-001', 2),
       ('SKELETON-30', 'CHAIN-001', 1),
       ('SKELETON-30', 'GEAR-001', 1),
       ('SKELETON-30', 'HANDLE-001', 1),
       ('SKELETON-30', 'SADDLE-001', 1),
       ('SKELETON-30', 'PEDAL-001', 2),
       ('SKELETON-30', 'FORK-001', 1),

       ('TURBO-VADO-SL5', 'FRAME-001', 1),
       ('TURBO-VADO-SL5', 'WHEEL-001', 2),
       ('TURBO-VADO-SL5', 'BRAKE-001', 2),
       ('TURBO-VADO-SL5', 'CHAIN-001', 1),
       ('TURBO-VADO-SL5', 'GEAR-001', 1),
       ('TURBO-VADO-SL5', 'HANDLE-001', 1),
       ('TURBO-VADO-SL5', 'SADDLE-001', 1),
       ('TURBO-VADO-SL5', 'PEDAL-001', 2),

       ('TAMBORA-G4', 'FRAME-001', 1),
       ('TAMBORA-G4', 'WHEEL-001', 2),
       ('TAMBORA-G4', 'BRAKE-001', 2),
       ('TAMBORA-G4', 'CHAIN-001', 1),
       ('TAMBORA-G4', 'GEAR-001', 1),
       ('TAMBORA-G4', 'HANDLE-001', 1),
       ('TAMBORA-G4', 'SADDLE-001', 1),
       ('TAMBORA-G4', 'PEDAL-001', 2),

       ('FRC38', 'FRAME-001', 1),
       ('FRC38', 'WHEEL-001', 2),
       ('FRC38', 'BRAKE-001', 2),
       ('FRC38', 'CHAIN-001', 1),
       ('FRC38', 'GEAR-001', 1),
       ('FRC38', 'HANDLE-001', 1),
       ('FRC38', 'SADDLE-001', 1),
       ('FRC38', 'PEDAL-001', 2),

       ('URBANO-3-2021', 'FRAME-001', 1),
       ('URBANO-3-2021', 'WHEEL-001', 2),
       ('URBANO-3-2021', 'BRAKE-001', 2),
       ('URBANO-3-2021', 'CHAIN-001', 1),
       ('URBANO-3-2021', 'GEAR-001', 1),
       ('URBANO-3-2021', 'HANDLE-001', 1),
       ('URBANO-3-2021', 'SADDLE-001', 1),
       ('URBANO-3-2021', 'PEDAL-001', 2),

       ('VERGE-X11', 'FRAME-001', 1),
       ('VERGE-X11', 'WHEEL-001', 2),
       ('VERGE-X11', 'BRAKE-001', 2),
       ('VERGE-X11', 'CHAIN-001', 1),
       ('VERGE-X11', 'GEAR-001', 1),
       ('VERGE-X11', 'HANDLE-001', 1),
       ('VERGE-X11', 'SADDLE-001', 1),
       ('VERGE-X11', 'PEDAL-001', 2),

       ('VERMONT-16', 'FRAME-001', 1),
       ('VERMONT-16', 'WHEEL-001', 2),
       ('VERMONT-16', 'BRAKE-001', 2),
       ('VERMONT-16', 'CHAIN-001', 1),
       ('VERMONT-16', 'GEAR-001', 1),
       ('VERMONT-16', 'HANDLE-001', 1),
       ('VERMONT-16', 'SADDLE-001', 1),
       ('VERMONT-16', 'PEDAL-001', 2),

       ('BTWIN-FOLD-120', 'FRAME-001', 1),
       ('BTWIN-FOLD-120', 'WHEEL-001', 2),
       ('BTWIN-FOLD-120', 'BRAKE-001', 2),
       ('BTWIN-FOLD-120', 'CHAIN-001', 1),
       ('BTWIN-FOLD-120', 'GEAR-001', 1),
       ('BTWIN-FOLD-120', 'HANDLE-001', 1),
       ('BTWIN-FOLD-120', 'SADDLE-001', 1),
       ('BTWIN-FOLD-120', 'PEDAL-001', 2),

       ('VAN-RYSEL-RCR-G', 'FRAME-001', 1),
       ('VAN-RYSEL-RCR-G', 'WHEEL-001', 2),
       ('VAN-RYSEL-RCR-G', 'BRAKE-001', 2),
       ('VAN-RYSEL-RCR-G', 'CHAIN-001', 1),
       ('VAN-RYSEL-RCR-G', 'GEAR-001', 1),
       ('VAN-RYSEL-RCR-G', 'HANDLE-001', 1),
       ('VAN-RYSEL-RCR-G', 'SADDLE-001', 1),
       ('VAN-RYSEL-RCR-G', 'PEDAL-001', 2),

       ('DAVI-KRAFTEN', 'FRAME-001', 1),
       ('DAVI-KRAFTEN', 'WHEEL-001', 2),
       ('DAVI-KRAFTEN', 'BRAKE-001', 2),
       ('DAVI-KRAFTEN', 'CHAIN-001', 1),
       ('DAVI-KRAFTEN', 'GEAR-001', 1),
       ('DAVI-KRAFTEN', 'HANDLE-001', 1),
       ('DAVI-KRAFTEN', 'SADDLE-001', 1),
       ('DAVI-KRAFTEN', 'PEDAL-001', 2),

       ('EVERCROSS-EM3-21', 'FRAME-001', 1),
       ('EVERCROSS-EM3-21', 'WHEEL-002', 2),
       ('EVERCROSS-EM3-21', 'BRAKE-001', 2),
       ('EVERCROSS-EM3-21', 'CHAIN-001', 1),
       ('EVERCROSS-EM3-21', 'GEAR-001', 1),
       ('EVERCROSS-EM3-21', 'HANDLE-001', 1),
       ('EVERCROSS-EM3-21', 'SADDLE-001', 1),
       ('EVERCROSS-EM3-21', 'PEDAL-001', 2),
       ('EVERCROSS-EM3-21', 'FORK-001', 1),

       ('RIVERSIDE-500', 'FRAME-001', 1),
       ('RIVERSIDE-500', 'WHEEL-001', 2),
       ('RIVERSIDE-500', 'BRAKE-001', 2),
       ('RIVERSIDE-500', 'CHAIN-001', 1),
       ('RIVERSIDE-500', 'GEAR-001', 1),
       ('RIVERSIDE-500', 'HANDLE-001', 1),
       ('RIVERSIDE-500', 'SADDLE-001', 1),
       ('RIVERSIDE-500', 'PEDAL-001', 2);


INSERT INTO Locality (postalCode, name, country)
VALUES ('5000', 'Namur', 'Belgique');

INSERT INTO Client (email, password, firstname, lastname, phone, addressId)
VALUES ('test.client@example.com','$argon2id$v=19$m=16384,t=2,p=1$vg+Ncqq9UEb3X4rXeRbdGQ$+dTEG1h6BI6/et69zFQoaAs8sP+PBR7lhACtSVHgk0Q','Test','Client','+32000000000', 1);

INSERT INTO Orders (totalPrice, clientEmail)
VALUES (112, 'test.client@example.com')
RETURNING id;