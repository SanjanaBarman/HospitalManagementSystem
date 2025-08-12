create database hospital;
use hospital;

CREATE TABLE patient(
 pid INT auto_increment primary KEY,
 pname varchar(100) NOT NULL,
 age INT NOT NULL,
 gender char(1) NOT NULL
 );
 
 CREATE TABLE doctor(
 did INT auto_increment primary KEY,
 dname varchar(100) NOT NULL,
 specialization VARCHAR(100) NOT NULL
 );
 
 create table appoinment(
	aid int auto_increment primary key,
    patient_id int not null,
    doctor_id int not null,
    appoinment_date date not null,
    foreign key(patient_id) references patient(pid),
    foreign key(doctor_id) references doctor(did)
 );
 
 insert into doctor(dname, specialization) values ("Dr. Sushovan Banerjee", "Orthopaedic Surgeon");
insert into doctor(dname, specialization) values ("Dr. Suriraju. V", "Urologist");
insert into doctor(dname, specialization) values ("Dr. Swetha Karlapudi", "Obstetrician & Gynecologist");
insert into doctor(dname, specialization) values ("Dr. Mukesh Madhukar Shete", "Nephrologist");
insert into doctor(dname, specialization) values ("Dr. Yogi Aeron", "Plastic Surgeon");
 insert into doctor(dname, specialization) values ("Dr. Tsering Landol", "Gynecologist");
 insert into doctor(dname, specialization) values ("Dr. Sandra Desa Souza", "ENT");
 insert into doctor(dname, specialization) values ("Dr. Tsering Landol", "Gynecologist");
 insert into doctor(dname, specialization) values ("Dr. Sancheti K. H.", "Orthopedic");
 insert into doctor(dname, specialization) values ("Dr. Rajesh Atulkar", "Family Medicine & Medical Administration");
 insert into doctor(dname, specialization) values ("Dr. Nanda Sirari", "Radiologist");
 insert into doctor(dname, specialization) values ("Dr. Parimala V Thirumalesh", "Neonatology (Paediatrics)");
 insert into doctor(dname, specialization) values ("Dr. Saurabh Kothari", "Implantologist (Dentist)");
 insert into doctor(dname, specialization) values ("Dr. Partha Pal", "Family Medicine, Health Checkup & Medical Administration");
 insert into doctor(dname, specialization) values ("Dr. Prachee Sathe", "Intensivist");


 
 
 