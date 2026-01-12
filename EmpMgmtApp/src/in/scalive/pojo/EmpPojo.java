package in.scalive.pojo;

public class EmpPojo {
	private int empNO;
	private String empName;
	private double empSal;
	private double empComm;
	private int dept;
	
	public EmpPojo() {
		super();
	}
	public EmpPojo(int empNO, String empName, double empSal, double empComm, int dept) {
		super();
		this.empNO = empNO;
		this.empName = empName;
		this.empSal = empSal;
		this.empComm = empComm;
		this.dept = dept;
	}
	public int getEmpNO() {
		return empNO;
	}
	public void setEmpNO(int empNO) {
		this.empNO = empNO;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public double getEmpSal() {
		return empSal;
	}
	public void setEmpSal(double empSal) {
		this.empSal = empSal;
	}
	public double getEmpComm() {
		return empComm;
	}
	public void setEmpComm(double empComm) {
		this.empComm = empComm;
	}
	public int getDept() {
		return dept;
	}
	public void setDept(int dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "EmpPojo [empNO=" + empNO + ", empName=" + empName + ", empSal=" + empSal + ", empComm=" + empComm
				+ ", dept=" + dept + "]";
	}
	

}
