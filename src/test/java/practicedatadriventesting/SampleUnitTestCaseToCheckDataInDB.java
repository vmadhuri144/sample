package practicedatadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.mysql.jdbc.Driver;

public class SampleUnitTestCaseToCheckDataInDB {
	@Test
	public void DBTest() throws SQLException {
		//step 1 : load /register the database driver
		Connection conn=null;
		String expectedemployeeName="Thakur";
		boolean flag=false;
		try {
			Driver driverref=new Driver();
			DriverManager.registerDriver(driverref);
			//step2:connect to database
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root","root");
			//step3:create sql statement
			System.out.println("ok");
			//step4:execute select query and get result
			Statement st=conn.createStatement();
			ResultSet resultset=st.executeQuery("select * from employee_details"); 
			while(resultset.next()) {
				String Actualemployeename=resultset.getString(3);
				if(expectedemployeeName.equals(Actualemployeename)) {
					flag=true;
					System.out.println(expectedemployeeName+" is available");
				}
			}
			if(flag==false) {
				System.out.println(expectedemployeeName+" is not available");
				//Assert.fail();
			}
		}
		catch(Exception e) {
			System.out.println("handle exception");
		}
		finally {
			//step5: close the database
			conn.close();
			System.out.println("conn is closed");
		}
	}
}
