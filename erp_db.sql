create database ERP_DB;
USE ERP_DB;
CREATE table students(
user_id varchar(50)  primary key,
first_name varchar(50) not null,
last_name varchar(50) not null,
roll_no varchar(25) not null unique,
email varchar (100),
program varchar(50) ,
year int not null

);
create table instructors(
user_id varchar(50)  primary key,
first_name varchar(50) not null,
last_name varchar(50) not null,
department varchar(50) not null,
email varchar (100) not null
);

create table courses(
	course_id varchar(50) primary key ,
	course_code varchar(20) unique not null,
    title varchar(50) not null,
    credits int not null 
    );
    
    
create table sections(  
    section_id varchar(50) primary key,
    course_id varchar(50) not null,
    instructor_id varchar(50)  not null,
    day_time time ,
    room varchar(10) not null,
    capacity int not null,
    semester int not null,
    year int not null
    );
create table enrollments(  
	enrollment_id varchar(50) primary key,
	student_id varchar(50) not null ,
	section_id varchar(50) not null,
	status ENUM('ENROLLED', 'DROPPED', 'COMPLETED') DEFAULT 'ENROLLED'
      );
      
      
CREATE TABLE grades (
	enrollment_id varchar(50) not null,
    component varchar(50) not null,
    score decimal(5,2),
    final_grade varchar(10)
    );
    
    
    
CREATE TABLE settings (
setting_key varchar(50) PRIMARY KEY ,
setting_value VARCHAR(255) NOT NULl
);

-- drop database erp_db;-- 


    


      
      
     
    
    
    
    
    
    
    
    
    
    
    






