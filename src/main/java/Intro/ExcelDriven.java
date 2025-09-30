package main.java.Intro;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.formula.functions.Rows;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDriven {

    public static void main(String[] args) throws IOException {

//		we use Apache poi api to read data from excel

//		for this we need to add two dependencies poi ooxml, and poi
//		to read data we have to use XSSFWorkbook class  and FileInputStream classs to access the location of excel file

        FileInputStream fis = new FileInputStream(
                "C:\\Users\\baagu\\OneDrive - Infor\\Desktop\\Copy of WS Numbers.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        int sheets = workbook.getNumberOfSheets();

        for (int i = 0; i < sheets; i++) {
            if (workbook.getSheetName(i).equalsIgnoreCase("")) {

                XSSFSheet sheet = workbook.getSheetAt(i);

//		till here we accessed sheet, now we need to access rows then cells

                Iterator<Row> rows = sheet.iterator();
                Row Firstrow = rows.next(); // here we accessed first row

                Iterator<Cell> ce = Firstrow.iterator();

                while (ce.hasNext()) {
                    Cell Value = ce.next();
                    if (Value.getStringCellValue().equalsIgnoreCase("Cellvalue")) {
                        // desired column
                    }
                }

            }

        }

    }

}

