package webdriver;

public class ContentEqual {

	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) {
		String a = "abhiii";
		String b = "abhiii";
		
		StringBuffer buffer = new StringBuffer("abhiii");
		StringBuffer builder = new StringBuffer("abhiii");
		
		System.out.println(a.equals(b));
		System.out.println(a.equals(buffer));//false
		System.out.println(a.contentEquals(builder));//true
		System.out.println(a.contentEquals(buffer));//true
	}

}
