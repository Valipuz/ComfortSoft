package com.example.ComfortableSoft.service.impl;

import com.example.ComfortableSoft.service.NumberService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;

@Service
public class NumberServiceImpl implements NumberService {

    @Override
    public int getNMinNumber(String filePath, int n) throws IOException {
        if(!filePath.matches(".*\\.xlsx$")) {
            throw new IllegalArgumentException("Неверный формат файла");
        }
        if(n <= 0) {
            throw new IllegalArgumentException("N должно быть больше 0");
        }
        try(FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis))
        {
            Sheet sheet = workbook.getSheetAt(0);
            int numCount = countNumbers(sheet);
            if(numCount < n) {
                throw new RuntimeException("В файле меньше чисел, чем " + n);
            }
            int[] numbers = createUniqueNumbersArray(sheet, numCount);
            if(numbers.length < n) {
                throw new RuntimeException("В файле меньше уникальных чисел, чем " + n);
            }
            return findNMinNumber(numbers, n);
        }
    }

    private int countNumbers(Sheet sheet) {
        int numCount = 0;
        for(Row row : sheet) {
            Cell cell = row.getCell(0);
            if(cell != null && cell.getCellType() == CellType.NUMERIC) {
                numCount++;
            }
        }
        return numCount;
    }

    private int[] createUniqueNumbersArray(Sheet sheet, int numCount) {
        int[] allNumbersArr = new int[numCount];
        int index = 0;
        for(Row row : sheet) {
            Cell cell = row.getCell(0);
            if(cell != null && cell.getCellType() == CellType.NUMERIC) {
                allNumbersArr[index++] = (int) cell.getNumericCellValue();
            }
        }

        if(allNumbersArr.length == 0) {
            return new int[0];
        }

        int uniqueCount = 0;
        int[] temporaryUniqueArr = new int[allNumbersArr.length];
        for(int i = 0; i < allNumbersArr.length; i++) {
            boolean isUnique = true;
            for(int j = 0; j < uniqueCount; j++) {
                if(allNumbersArr[i] == temporaryUniqueArr[j]) {
                    isUnique = false;
                    break;
                }
            }
            if(isUnique) {
                temporaryUniqueArr[uniqueCount++] = allNumbersArr[i];
            }
        }
        int[] finalUniqueArr = new int[uniqueCount];
        for(int i = 0; i < uniqueCount; i++) {
            finalUniqueArr[i] = temporaryUniqueArr[i];
        }
        return finalUniqueArr;
    }

    private int findNMinNumber(int[] uniqueNumbers, int n) {
        int[] copiedArr = new int[uniqueNumbers.length];
        System.arraycopy(uniqueNumbers, 0, copiedArr, 0, uniqueNumbers.length);

        int[] sortedArr = sortArray(copiedArr);
        return sortedArr[n - 1];
    }

    private int[] sortArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        int min = arr[left];
        if(left == right) {
            return arr;
        }
        while(left < right) {
            if(arr[left] < arr[right]) {
                min = arr[left];
                right--;
            } else {
                min = arr[right];
                left++;
            }
        }
        int step = 0;
        int[] newArr = new int[arr.length - 1];
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == min) {
                continue;
            }
            newArr[step] = arr[i];
            step++;
        }
        int[] finalArr = new int[arr.length];
        finalArr[0] = min;
        System.arraycopy(sortArray(newArr), 0, finalArr, 1, finalArr.length - 1);
        return finalArr;
    }
}
