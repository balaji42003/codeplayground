import java.util.regex.*;
public class heroo {
	public static void main(String[] args){
		String text = "public class palindrome";
		Pattern p = Pattern.compile("public\\s+class\\s+(\\w+)");
		Matcher m = p.matcher(text);
		if(m.find()){
			System.out.println("found class name");
			System.out.println(m.group(1));
			String userid ="123";
			String classname=m.group(1)+userid;
			text =text.replace(m.group(1),classname);
			System.out.println("After replace: " );
			System.out.println(text);
		}
	}
}
