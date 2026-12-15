package org.learning.designpatterns.structural;

public class AdapterDemo {

    public static void main(String[] args) {
        HRSystemResponse hrSystemResponse = new HRSystemResponse("EMP101", "Sahil", "Engineering");
        EmployeeAdapter employeeAdapter = new HrSystemAdapter(hrSystemResponse);
        EmployeeResponse employeeResponse = employeeAdapter.getEmployeeResponse();
        System.out.println(employeeResponse);
    }
}

class EmployeeResponse {
    private String employeeId;
    private String name;
    private String department;

    public EmployeeResponse(String employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" + "employeeId=" + employeeId + ", name='" + name + '\'' + ", department='" + department + '\'' + '}';
    }
}

class HRSystemResponse {
    public String empCode;
    public String fullName;
    public String deptName;

    public HRSystemResponse(String empCode, String fullName, String deptName) {
        this.empCode = empCode;
        this.fullName = fullName;
        this.deptName = deptName;
    }

    public String getEmpCode() {
        return empCode;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDeptName() {
        return deptName;
    }
}

interface EmployeeAdapter {
    EmployeeResponse getEmployeeResponse();
}

class HrSystemAdapter implements EmployeeAdapter {

    private final HRSystemResponse hrSystemResponse;

    public HrSystemAdapter(HRSystemResponse hrSystemResponse) {
        this.hrSystemResponse = hrSystemResponse;
    }

    @Override
    public EmployeeResponse getEmployeeResponse() {
       return new EmployeeResponse(hrSystemResponse.getEmpCode(), hrSystemResponse.getFullName(), hrSystemResponse.getDeptName());
    }
}