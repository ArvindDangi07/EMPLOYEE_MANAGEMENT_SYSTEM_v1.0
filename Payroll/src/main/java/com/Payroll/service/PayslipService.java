package com.Payroll.service;

import com.Payroll.dao.EmployeePayrollRepository;
import com.Payroll.dto.EmployeeDTO;
import com.Payroll.exception.ResourceNotFoundException;
import com.Payroll.feign.EmployeeFeignClient;
import com.Payroll.model.EmployeePayroll;
import com.Payroll.model.PayrollStatus;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class PayslipService {

    private final EmployeePayrollRepository employeePayrollRepository;
    @Autowired
    private  EmployeeFeignClient employeeFeignClient;

    public byte[] generatePayslip(Long id) {

        // 1️. Fetch Payroll
        EmployeePayroll payroll = employeePayrollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payroll not found with id: " + id));

        // 2️. Validate Status
        if (payroll.getStatus() != PayrollStatus.APPROVED &&
                payroll.getStatus() != PayrollStatus.PAID) {
            throw new IllegalStateException("Payroll must be APPROVED before generating payslip");
        }

        // 3️. Fetch Employee From Employee Service
        EmployeeDTO employee = employeeFeignClient
                .validateEmployee(payroll.getEmployeeId());


        // 4️. Generate PDF
        return buildPdf(payroll, employee);
    }

    private byte[] buildPdf(EmployeePayroll payroll, EmployeeDTO employee) {

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            // Fonts
            Font companyFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12);
            Font smallFont = new Font(Font.HELVETICA, 9);


            //  COMPANY HEADER (CENTERED)

            Paragraph company = new Paragraph("NovaEdge Technologies Pvt. Ltd.", companyFont);
            company.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(company);

            Paragraph copyright = new Paragraph(
                    "© 2026 NovaEdge Technologies Pvt. Ltd. All Rights Reserved.",
                    smallFont);
            copyright.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(copyright);

            document.add(new Paragraph(" "));

            Paragraph ceo = new Paragraph("Arvind Dangi\nChief Executive Officer (CEO)", normalFont);
            ceo.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(ceo);

            document.add(new Paragraph("\n--------------------------------------------------------------------------------------------------------------------" +
                    "--------------\n"));


            //  PAYSLIP TITLE

            Paragraph payslipTitle = new Paragraph("PAYSLIP", titleFont);
            payslipTitle.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(payslipTitle);

            document.add(new Paragraph(" "));


            //  EMPLOYEE DETAILS

            document.add(new Paragraph("Employee Name: " + employee.getName(), normalFont));
            document.add(new Paragraph("Employee Code: " + employee.getEmployeeCode(), normalFont));
            document.add(new Paragraph("Department: " + employee.getDepartment(), normalFont));
            document.add(new Paragraph("Month: " + payroll.getMonth() + "/" + payroll.getYear(), normalFont));

            document.add(new Paragraph(" "));


            //  SALARY DETAILS

            Paragraph salaryTitle = new Paragraph("----- Salary Details -----", normalFont);
            salaryTitle.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(salaryTitle);

            document.add(new Paragraph("Gross Salary: ₹ " + payroll.getGrossSalary(), normalFont));
            document.add(new Paragraph("Net Salary: ₹ " + payroll.getNetSalary(), normalFont));
            document.add(new Paragraph("Status: " + payroll.getStatus().name(), normalFont));

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating payslip", e);
        }
    }
}