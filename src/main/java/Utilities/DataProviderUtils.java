package Utilities;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

    
    @DataProvider(name = "validationData")
    public Object[][] getBookingData() {
    	String filePath = "src/test/resources/TestData/data.xlsx";
        String sheetName = "Sheet1";
        return ExcelUtils.getExcelData(filePath, sheetName);
    }
    
    @DataProvider(name = "requiredData")
    public Object[][] getRequiredData(Method method) {
        String filePath = "src/test/resources/TestData/data.xlsx";
        String sheetName = "Sheet1";
        
        // Get parameter names from the test method
        String[] paramNames = Arrays.stream(method.getParameters())
                                    .map(Parameter::getName)  // Requires -parameters compiler flag
                                    .toArray(String[]::new);
        
        // Fetch only the requested columns
        return ExcelUtils.getColumns(filePath, sheetName, paramNames);
    }


}
