CREATE TABLE "items" (
  "id" integer PRIMARY KEY,
  "name" varchar2,
  "description" varchar2,
  "price" double
);

CREATE TABLE "cargo" (
  "id" integer PRIMARY KEY,
  "date" timestamp,
  "product_id" integer NOT NULL,
  "description" varchar2,
  "status" varchar2
);

ALTER TABLE "items" ADD FOREIGN KEY ("id") REFERENCES "cargo" ("product_id") DEFERRABLE INITIALLY IMMEDIATE;
