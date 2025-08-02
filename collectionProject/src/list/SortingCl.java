package list;

import java.util.List;

import set.Emp;

public class SortingCl {

	public static void main(String[] args) {
		ListSortingTest lst = new ListSortingTest();
		List<Emp> q = lst.getData();
	for	(Emp h:q)
	{
		System.out.println(h.getId()+ " " +h.getName());
	}
	}
}
