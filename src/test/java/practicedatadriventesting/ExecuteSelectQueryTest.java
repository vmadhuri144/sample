package practicedatadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.mysql.jdbc.Driver;

public class ExecuteSelectQueryTest {
	public static void main(String[] args) throws SQLException {
		//step 1 : load /register the database driver
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
		//step2:connect to database
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","root");
		//step3:create sql statement
		System.out.println("ok");
		//step4:execute select query and get result
		Statement st=conn.createStatement();
		ResultSet resultset=st.executeQuery("select * from employee_details"); 
		while(resultset.next()) {
			System.out.println(resultset.getString(1)+"\t"+resultset.getString(2));
		}

		//step5: close the database
		conn.close();
	}

}
