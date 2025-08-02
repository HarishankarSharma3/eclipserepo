package max;

public class EmpBo {

	public boolean getEmpDetail(EmpBean empBean)
	{
		EmpDto empDto = new EmpDto();
		empDto.setName(empBean.getName().toUpperCase());
		empDto.setAddres(empBean.getAddres());
		empDto.setPhone(empBean.getPhone());
		empDto.setEducation(empBean.getEducation());
		EmpDAO empDAO = new EmpDAO();
		return empDAO.getVerifyDetail(empDto);
		
	}
}
 