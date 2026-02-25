package practicedatadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ExecuteNonSelectQueryTest {
	public static void main(String[] args) throws SQLException {
		//step 1 : load /register the database driver
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
		//step2:connect to database
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","root");
		//step3:create sql statement
		Statement st=conn.createStatement();
		//step4:execute select query and get result
		int result=st.executeUpdate("INSERT INTO employee_details(first_name, last_name, gender, email, phone, department, designation,salary, date_of_joining, city, status)VALUES('Amit','Sharma','Male','amit.sharma@company.com','9876543210','IT','Software Engineer',65000,'2022-01-15','Bangalore','Active')");
		System.out.println(result);
		//step5: close the database
		conn.close();
	}

}
