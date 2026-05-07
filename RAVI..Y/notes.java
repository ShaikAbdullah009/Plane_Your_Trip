Set Serveroutput On;
 
Create Table empr (eno,ename,job,doj,sal,dno) as 

select empno,ename,job,hiredate,sal,deptno from emp;

desc empr;

select * from empr;
 
Declare

vEno number(4);

vEName varchar2(10);

vJob varchar2(10);

vSal number(7,2);

vDno number(2);

Begin

Insert Into Empr Values (vEno,vEName,vJob,sysdate,vSal,vDno);

dbms_output.put_line('One Employee Added to the Database, Insert Successful');

End;

/
 
select * from empr;
 
Declare

vEno number(4);

vEName varchar2(10);

vJob varchar2(10);

vSal number(7,2);

vDno number(2);
 
Begin

vEno:=5001;

vEName:='Emp-5001';

vJob:='SALESMAN';

vDno:=20;

vSal:=1900;
 
Insert Into Empr Values (vEno,vEName,vJob,sysdate,vSal,vDno);

dbms_output.put_line('One Employee Added to the Database, Insert Successful');

End;

/

select * from empr;

rollback;
 
alter table empr add constraint pk_empr_eno primary key(eno);
 
Declare

vEno number(4):=&EmpNo;

vEName varchar2(10):='&EmpName';

vJob varchar2(10):='&Designation';

vSal number(7,2):=&Salary;

vDno number(2):=&DeptNo;
 
Begin

Insert Into Empr Values (vEno,vEName,vJob,sysdate,vSal,vDno);

dbms_output.put_line('One Employee Added to the Database, Insert Successful');

End;

/
 
select * from empr;

set verify off;
 
Declare

vEno empr.eno%type:=&EmpNo;

vEName empr.ename%type:='&EmpName';

vJob empr.job%type:='&Designation';

vSal empr.sal%type:=&Salary;

vDno empr.dno%type:=&DeptNo;
 
Begin

Insert Into Empr Values (vEno,vEName,vJob,sysdate,vSal,vDno);

dbms_output.put_line('One Employee Added to the Database, Insert Successful');

End;

/
 
select * from empr;
 
Declare

v empr%RowType;

Begin

v.Eno :=&EmpNo;

v.EName :='&EmpName';

v.Job :='&Designation';

v.Sal :=&Salary;

v.Dno :=&DeptNo;
 
Insert Into Empr Values (v.Eno,v.EName,v.Job,sysdate,v.Sal,v.Dno);

dbms_output.put_line('One Employee Added to the Database, Insert Successful');

End;

/
 
select * from empr;
 
declare

vEno empr.eno%type:=&EmpNo;

begin

delete from empr where eno=vEno;

dbms_output.put_line('One Employee Removed from the Database, Removal Successful');

end;
/

select * from empr;
 
 