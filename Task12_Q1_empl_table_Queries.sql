select * from empl;

Select ename, sal from empl where sal>=2000; 

select * from empl where comm is NUll or comm='0';

select ename,sal from empl where sal not between 2500 and 4000;

select ename,job,sal from empl where mgr is null;

select ename from empl where ename like "__A%";

select ename from empl where ename like "%T";
