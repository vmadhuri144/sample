package practicedatadriventesting;

public class GenerateAlphaNumericRandomData {

	public static void main(String[] args) {
		int n=20;
		//choose a character random from this string
		String alphanumericstring="abcdefghijklmnopqrstuvwxyz1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
		//create a stringbuffer size of alpanumeric string
		StringBuilder sb=new StringBuilder(n);
		for(int i=0;i<n;i++) {
		//generate a random number between 0 to alphanumericString variable length
			int index=(int)(alphanumericstring.length()*Math.random());
			//add character one by one in end of sb
			sb.append(alphanumericstring.charAt(index));
		}
		System.out.println(sb);
		
		

	}

}
