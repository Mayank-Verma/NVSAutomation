package newvision;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	private String filePath;
	private int lastRow;

	public ExcelUtility(String path) {
		this.filePath = path;
	}

	// Return individual row Data
	public String[] getRowData(int rowNumber) {
		List<String> rowData = new ArrayList<>();
		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();

			Row row = sheet.getRow(rowNumber);
			// Read first 5 columns
			for (int col = 0; col <= 5; col++) {
				Cell cell = row.getCell(col);
				rowData.add(formatter.formatCellValue(cell));
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		return rowData.toArray(new String[0]);
	}

// Return Last Row
	public int getLastRow() {

		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {
			Sheet sheet = workbook.getSheetAt(0);
			this.lastRow = sheet.getLastRowNum();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return this.lastRow;
	}
}
