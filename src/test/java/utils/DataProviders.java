package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "validloginData")
    public Object[][] getData() {
        return new Object[][]{
                {"aqib99", "Yspl2009@","Dashboard"},
                {"Aqib99", "Yspl2009@","Dashboard"},
                {"AQIB99","Yspl2009@","Dashboard"}
        };
    }


    // Read data from Excel
    @DataProvider(name = "valid_login_excel_data")
    public Object[][] getExcelLogindata() {
        String filePath = "src/test/java/testData/valid_login_test_data.xlsx";
        return ExcelUtil.getData(filePath, "Sheet1");
    }

    @DataProvider(name ="invalidlogindata")
    public Object[][] getInvalidData(){
        return  new Object[][]{
                {"WrongUser", "Yspl2009@","Your account is secure"},
                {"Yogesh", "WrongPassword","Your account is secure"},
                {"","","is required"},
                {"AQIB99","YSPL2009@","Your account is secure"},
                {"!@#$%","!@#$%","Your account is secure"},
                {"<script>alert(1)</script>","<script>alert(1)</script>","Your account is secure"},
                {"' OR '1'='1","' OR '1'='1","Your account is secure"}
        };
    }
}
