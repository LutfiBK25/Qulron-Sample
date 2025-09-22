INSERT INTO t_open_load(load_id,status,broker_name,appointment_datetime,potential_weight,record_create_id,record_create_date) VALUES
('200000','00','abc broker',NOW(),55427.47,'DUMMY',NOW()),
('200001','00','xyz broker',NOW(),52347.47,'DUMMY',NOW()),
('200002','00','zxv broker',NOW(),41227.47,'DUMMY',NOW()),
('200003','00','gxr broker',NOW(),52227.47,'DUMMY',NOW()),
('200004','00','abc broker',NOW(),52227.47,'DUMMY',NOW()),
('200005','00','xyz broker',NOW(),52227.47,'DUMMY',NOW()),
('200006','00','zxv broker',NOW(),52227.47,'DUMMY',NOW()),
('200007','00','gxr broker',NOW(),52227.47,'DUMMY',NOW()),
('200008','00','abc broker',NOW(),52227.47,'DUMMY',NOW()),
('200009','00','xyz broker',NOW(),52227.47,'DUMMY',NOW()),
('200010','00','zxv broker',NOW(),52227.47,'DUMMY',NOW()),
('200011','00','gxr broker',NOW(),52227.47,'DUMMY',NOW()),
('200012','00','abc broker',NOW(),52227.47,'DUMMY',NOW()),
('200013','00','xyz broker',NOW(),52227.47,'DUMMY',NOW()),
('200014','00','zxv broker',NOW(),52227.47,'DUMMY',NOW()),
('200015','00','gxr broker',NOW(),52227.47,'DUMMY',NOW()),
('200016','00','abc broker',NOW(),52227.47,'DUMMY',NOW()),
('200017','00','xyz broker',NOW(),52227.47,'DUMMY',NOW()),
('200018','00','zxv broker',NOW(),42227.47,'DUMMY',NOW()),
('200019','00','gxr broker',NOW(),41227.47,'DUMMY',NOW());


INSERT INTO t_open_load_detail(load_id,order_number,status,is_married_load) VALUES
('200000','8383548','00','TRUE'),
('200001','8383549','00','TRUE'),
('200001','8383550','00','TRUE'),
('200000','8383551','00','TRUE'),
('200004','8383552','00','TRUE'),
('200002','8383553','00','TRUE'),
('200003','8383554','00','TRUE'),
('200003','8383555','00','TRUE'),
('200004','8383556','00','TRUE'),
('200004','8383557','00','TRUE'),
('200004','8383558','00','TRUE'),
('200005','8383559','00','FALSE'),
('200006','8383560','00','FALSE'),
('200007','8383561','00','FALSE'),
('200008','8383562','00','FALSE'),
('200009','8383563','00','FALSE'),
('200010','8383564','00','FALSE'),
('200011','8383565','00','FALSE'),
('200012','8383566','00','FALSE'),
('200013','8383567','00','FALSE'),
('200014','8383568','00','FALSE'),
('200015','8383569','00','FALSE'),
('200016','8383570','00','FALSE'),
('200017','8383571','00','FALSE'),
('200018','8383572','00','FALSE'),
('200019','8383573','00','FALSE');

INSERT INTO t_open_order(order_number,status,warehouse,warehouse_code,warehouse_address,customer_name,customer_address,record_create_id,record_create_date) VALUES
('8383548','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383549','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383550','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383551','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383552','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383553','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383554','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383555','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383556','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383557','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383558','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383559','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383560','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383561','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383562','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383563','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383564','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383565','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383566','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383567','00','Edison Warehouse','AB01','30 Clearview Rd. EDISON NJ 08837','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383568','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383569','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383570','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383571','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383572','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW()),
('8383573','00','Keasby Warehouse','AB31','One Arizona Way KEASBEY NJ 08832','Costco Co.','Edison, NJ','DUMMY',NOW());

SELECT * FROM t_open_order 
/*
select * from t_load_master 
where load_id = '200017'
INSERT INTO t_task(lm_id,status,warehouse_code,location,record_create_id,record_create_date) VALUES
(2,'00','AB01','L0DOCK21','DUMMY',NOW());
*/

UPDATE t_task 
SET warehouse_code = 'HB31', location = 'L4DOCK27'
where lm_id = 2