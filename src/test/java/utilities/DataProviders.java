package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        String Path = ".\\testData\\Book5.xlsx";

        ExcelUtility excell = new ExcelUtility(Path);

        int totalrows = excell.getRowCount("Sheet1") + 1;
        int totalcolum = excell.getCellCount("Sheet1", 1);

        String logindata[][] = new String[totalrows][totalcolum];

        for (int i = 1; i < totalrows; i++) {
            for (int j = 0; j < totalcolum; j++) {
                logindata[i - 1][j] = excell.getCellData("Sheet1", i, j);
            }
        }

        return logindata;
    }
}
