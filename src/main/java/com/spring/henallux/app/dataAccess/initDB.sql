DROP TABLE IF EXISTS OrderAccessory CASCADE;
DROP TABLE IF EXISTS Invoice CASCADE;
DROP TABLE IF EXISTS BikePiece CASCADE;
DROP TABLE IF EXISTS ModelPiece CASCADE;
DROP TABLE IF EXISTS Bike CASCADE;
DROP TABLE IF EXISTS Orders CASCADE;
DROP TABLE IF EXISTS Accessory CASCADE;
DROP TABLE IF EXISTS Piece CASCADE;
DROP TABLE IF EXISTS Decoration CASCADE;
DROP TABLE IF EXISTS Model CASCADE;
DROP TABLE IF EXISTS Address CASCADE;
DROP TABLE IF EXISTS Locality CASCADE;
DROP TABLE IF EXISTS Client CASCADE;
DROP TABLE IF EXISTS Country CASCADE;
DROP TABLE IF EXISTS Invoice CASCADE;

CREATE TABLE Country
(
    name VARCHAR(100) PRIMARY KEY
);

CREATE TABLE Locality
(
    id         SERIAL PRIMARY KEY,
    postalCode VARCHAR(10)  NOT NULL,
    name       VARCHAR(128) NOT NULL,
    country    VARCHAR(100) NOT NULL REFERENCES Country (name) ON DELETE RESTRICT,
    UNIQUE (postalCode, name, country)
);

CREATE TABLE Address
(
    id           SERIAL PRIMARY KEY,
    streetName   VARCHAR(255) NOT NULL,
    streetNumber INTEGER      NOT NULL,
    boxNumber    VARCHAR(10),
    locality     INTEGER      NOT NULL REFERENCES Locality (id) ON DELETE RESTRICT
);

CREATE TABLE Client
(
    email     VARCHAR(255) PRIMARY KEY,
    password  VARCHAR(512),
    firstname VARCHAR(100) NOT NULL,
    lastname  VARCHAR(100) NOT NULL,
    phone     VARCHAR(25)  NOT NULL,
    addressId INTEGER      NOT NULL REFERENCES Address (id) ON DELETE RESTRICT
);

CREATE TABLE Decoration
(
    pattern VARCHAR(64) NOT NULL,
    color   VARCHAR(64) NOT NULL,
    PRIMARY KEY (pattern, color)
);

CREATE TABLE Model
(
    ref           VARCHAR(32) PRIMARY KEY,
    name          VARCHAR(128)  NOT NULL,
    brand         VARCHAR(64)   NOT NULL,
    type          VARCHAR(64)   NOT NULL,
    isForChildren BOOLEAN       NOT NULL,
    price         DECIMAL(7, 2) NOT NULL CHECK (price >= 0),
    size          INTEGER       NOT NULL CHECK (size > 0),
    weight        DECIMAL(5, 2) NOT NULL CHECK (weight > 0)
);

CREATE TABLE Piece
(
    ref      VARCHAR(32)    NOT NULL PRIMARY KEY,
    name     VARCHAR(128)   NOT NULL,
    quantity INTEGER        NOT NULL CHECK (quantity >= 0),
    price    DECIMAL(10, 2) NOT NULL CHECK (price >= 0)
);

CREATE TABLE ModelPiece
(
    modelRef VARCHAR(32) NOT NULL REFERENCES Model (ref) ON DELETE CASCADE,
    pieceRef VARCHAR(32) NOT NULL REFERENCES Piece (ref) ON DELETE RESTRICT,
    quantity INTEGER     NOT NULL CHECK (quantity > 0),
    PRIMARY KEY (modelRef, pieceRef)
);

CREATE TABLE Orders
(
    id          SERIAL PRIMARY KEY,
    createdAt   DATE           NOT NULL DEFAULT CURRENT_DATE,
    totalPrice  DECIMAL(10, 2) NOT NULL CHECK (totalPrice >= 0),
    clientEmail VARCHAR(255)   NOT NULL REFERENCES client (email) ON DELETE RESTRICT
);

CREATE TABLE Invoice
(
    refInvoice    INTEGER        NOT NULL,
    clientEmail   VARCHAR(255)   NOT NULL REFERENCES Client (email) ON DELETE RESTRICT,
    orderId       INTEGER        NOT NULL REFERENCES Orders (id) ON DELETE RESTRICT,
    invoiceDate   DATE           NOT NULL DEFAULT CURRENT_DATE,
    amount        DECIMAL(10, 2) NOT NULL CHECK (amount >= 0),
    paymentMethod VARCHAR(32)    NOT NULL,
    isPaid        BOOLEAN        NOT NULL DEFAULT FALSE,
    PRIMARY KEY (clientEmail, refInvoice)
);

CREATE TABLE Accessory
(
    ref   VARCHAR(32)    NOT NULL PRIMARY KEY,
    name  VARCHAR(128)   NOT NULL,
    price DECIMAL(10, 2) NOT NULL CHECK (price >= 0),
    type  VARCHAR(64)    NOT NULL,
    brand VARCHAR(64)    NOT NULL
);

CREATE TABLE OrderAccessory
(
    orderId      INTEGER     NOT NULL REFERENCES Orders (id) ON DELETE CASCADE,
    accessoryRef VARCHAR(32) NOT NULL REFERENCES Accessory (ref) ON DELETE RESTRICT,
    quantity     INTEGER     NOT NULL DEFAULT 1 CHECK (quantity > 0),
    PRIMARY KEY (orderId, accessoryRef)
);

CREATE TABLE Bike
(
    ref           VARCHAR(32) NOT NULL,
    modelRef      VARCHAR(32) NOT NULL REFERENCES model (ref) ON DELETE RESTRICT,
    isNew         BOOLEAN     NOT NULL,
    isForChildren BOOLEAN     NOT NULL,
    isInStock     BOOLEAN     NOT NULL,
    certification VARCHAR(64) NOT NULL,
    pattern       VARCHAR(64),
    color         VARCHAR(64),
    orderId       INTEGER     REFERENCES Orders (id) ON DELETE SET NULL,
    PRIMARY KEY (ref, modelRef),
    FOREIGN KEY (pattern, color) REFERENCES Decoration (pattern, color) ON DELETE SET NULL
);

CREATE TABLE BikePiece
(
    bikeRef  VARCHAR(32) NOT NULL,
    modelRef VARCHAR(32) NOT NULL,
    pieceRef VARCHAR(32) NOT NULL REFERENCES Piece (ref) ON DELETE RESTRICT,
    quantity INTEGER     NOT NULL DEFAULT 1 CHECK (quantity > 0),

    PRIMARY KEY (bikeRef, modelRef, pieceRef),

    FOREIGN KEY (bikeRef, modelRef)
        REFERENCES Bike (ref, modelRef) ON delete CASCADE
);
