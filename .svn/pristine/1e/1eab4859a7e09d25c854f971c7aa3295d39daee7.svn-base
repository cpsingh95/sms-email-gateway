package gov.nic.uwp.utils;


public class Util {

	/*
	 * public static void main(String[] args) { String s="परीक्षण संदेश"; String
	 * hex=toHexString(s); System.out.println(s); SMSUtil.sendMessage("9871542580",
	 * hex, 2);
	 * 
	 * }
	 */
	
	/**
	   * convert into Hexadecimal notation of Unicode.<br>
	   * example)a?\u0061
	   * @param str
	   * @return
	   */
	  public static String toHexString(String str) {
	    StringBuffer sb = new StringBuffer();
	    for (int i = 0; i < str.length(); i++) {
	      sb.append(toHexString(str.charAt(i)));
	    }
	    return sb.toString();
	  }
	  
	  public static String toHexString(char ch) {
		    String hex = Integer.toHexString((int) ch);
		    while (hex.length() < 4) {
		      hex = "0" + hex;
		    }
		    hex = "" + hex;
		    return hex;
		  }

}
