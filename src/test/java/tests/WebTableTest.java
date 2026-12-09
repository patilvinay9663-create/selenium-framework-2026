
package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import java.util.ArrayList;
import java.util.Collections;

public class WebTableTest extends BaseTest {

    By table = By.id("table1");

    //@Test
    public void verifyWebTable() {

        driver.get("https://the-internet.herokuapp.com/tables");

        WebElement tableElement = driver.findElement(table);

        List<WebElement> rows =
                tableElement.findElements(By.tagName("tr"));

        // Count total rows
        System.out.println("Total rows: " + rows.size());

        // Get table headers
        List<WebElement> headers =
                rows.get(0).findElements(By.tagName("th"));

        System.out.println("Total columns: " + headers.size());

        for (WebElement header : headers) {
            System.out.println(header.getText());
        }

        // Fetch first employee details
        WebElement firstRow = rows.get(1);

        List<WebElement> cells =
                firstRow.findElements(By.tagName("td"));

        String firstEmpName = cells.get(1).getText();

        System.out.println("First Employee name is " + firstEmpName);

        // Print all cells of first employee
        for (WebElement cell : cells) {
            System.out.println(cell.getText());
        }

        
        // Search employee by name and validate email
        String expectedName = "John";

        boolean employeeFound = false;
        for (int i = 1; i < rows.size(); i++) {

            List<WebElement> rowCells =
                    rows.get(i).findElements(By.tagName("td"));

            String name = rowCells.get(1).getText();

            if (name.equals(expectedName))
            {
            	employeeFound = true;
            	   // Retrieve multiple employee details
                String lastName = rowCells.get(0).getText();
                String email = rowCells.get(2).getText();
                String due = rowCells.get(3).getText();
                String website = rowCells.get(4).getText();

                System.out.println("Employee Details:");
                System.out.println("First Name: " + name);
                System.out.println("Last Name: " + lastName);
                System.out.println("Email: " + email);
                System.out.println("Due: " + due);
                System.out.println("Website: " + website);

                // Validate employee details
                Assert.assertEquals(name, "John");
                Assert.assertEquals(lastName, "Smith");
                Assert.assertEquals(email, "jsmith@gmail.com");
                Assert.assertEquals(due, "$50.00");
                Assert.assertEquals(website, "http://www.jsmith.com");
             
            }
        }
        Assert.assertTrue(employeeFound, "Employee not found: " + expectedName);
    }
    
  

    //@Test
    public void getAllEmployeeNames() {

        driver.get("https://the-internet.herokuapp.com/tables");

        WebElement tableElement = driver.findElement(table);

        List<WebElement> rows =
                tableElement.findElements(By.tagName("tr"));

        System.out.println("All Employee Names:");

        for (int i = 1; i < rows.size(); i++) {

            List<WebElement> rowCells =
                    rows.get(i).findElements(By.tagName("td"));

            String employeeName = rowCells.get(1).getText();
            System.out.println(employeeName);
            
            int totlempoyes=rows.size()-1;
            Assert.assertEquals(totlempoyes, 4);
            
        }
    }
    //@Test
    public void verifyEmployeeExists() {

        driver.get("https://the-internet.herokuapp.com/tables");

        WebElement tableElement = driver.findElement(table);

        List<WebElement> rows =
                tableElement.findElements(By.tagName("tr"));

        String expectedName = "Jason";
        boolean employeeFound = false;

        for (int i = 1; i < rows.size(); i++) {

            List<WebElement> cells =
                    rows.get(i).findElements(By.tagName("td"));

            String name = cells.get(1).getText();

            if (name.equals(expectedName)) {
                employeeFound = true;
                break;
            }
        }

        Assert.assertTrue(employeeFound,
                "Employee not found: " + expectedName);

        System.out.println(expectedName + " exists in the table.");
    }
    
    //@Test
    public void searchEmployeeByEmail()
    {
    	 driver.get("https://the-internet.herokuapp.com/tables");
    	 // table webelement
    	 WebElement tableElement=driver.findElement(table);
    	 //rows element
    	 List<WebElement> rows=tableElement.findElements(By.tagName("tr"));
    	 //size of the rows
    	 System.out.println(rows.size());
    	 
    	 String email="jsmith@gmail.com";
    	 boolean found=false;


    	 for(int i=1;i<rows.size();i++)
    	 {
    		 List<WebElement> cells =
                     rows.get(i).findElements(By.tagName("td"));
    			
    		 if(cells.get(2).getText().equals(email))
    		 {
    			 found=true;
    			 System.out.println("Last Name: " + cells.get(0).getText());
    			 System.out.println("First Name: " + cells.get(1).getText());
    			 System.out.println("Email: " + cells.get(2).getText());
    			 System.out.println("Due: " + cells.get(3).getText());
    			 System.out.println("Website: " + cells.get(4).getText());
    			 break;
    		 }
    		 
    	 }
    	 
    	 Assert.assertTrue(found, "Employee not found: " + email);
    	
    }
    
    
    @Test
    public void sortEmployeeNames()
    {
    	//Url
    	driver.get("https://the-internet.herokuapp.com/tables");
    	
    	//Table webelement
    	WebElement tableElement=driver.findElement(table);
    	ArrayList<String> employeeNames = new ArrayList<>();
    	List<WebElement> rows=tableElement.findElements(By.tagName("tr"));
    	
    	for (int i=1; i<rows.size(); i++)
    	{
    		
    		List<WebElement> cells=rows.get(i).findElements(By.tagName("td"));
    		
    		String name=cells.get(1).getText();
    		employeeNames.add(name);
    	}
    	
    	System.out.println("Before sorting "+ employeeNames);
    	Collections.sort(employeeNames);
    	System.out.println("After sorting "+ employeeNames);
    	Assert.assertEquals(employeeNames.get(0), "Frank");
    	Assert.assertEquals(employeeNames.get(1), "Jason");
    	Assert.assertEquals(employeeNames.get(2), "John");
    	Assert.assertEquals(employeeNames.get(3), "Tim");
    	
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
