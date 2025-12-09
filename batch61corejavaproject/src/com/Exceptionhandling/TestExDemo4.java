package com.Exceptionhandling;

//Note : No exception of type Object can be thrown; 
//an exception type must be a subclass of Throwable
public class TestExDemo4 {

	public static void main(String[] args) {

		System.out.println("main method strated");

		String s = "Srikanth";
		System.out.println(s.length());// 8

		try {
			System.out.println("in try");
			String s1 = "";
			int a = s1.length();// NPE
			System.out.println(a);
			System.out.println(100 / a);// AE
		} catch (Throwable re) {
			re.printStackTrace();
		}

		System.out.println("main method ended");

//		catch (Exception |NullPointerException | ArithmeticException ex) {
//			System.err.println(ex.getMessage());
//			ex.printStackTrace();
//			System.out.println(ex.toString());
	}

//		catch (NullPointerException ne) {
//			System.err.println("In catch NE");
//			System.out.println(ne.toString());
//		}
//
//		catch (ArithmeticException ar) {
//			System.err.println("In catch of AR");
//			System.out.println(ar.toString());
//		}
//
//		catch (Exception e1) {
//			System.err.println("In catch Ex");
//			System.out.println(e1.toString());
//			e1.printStackTrace();
//		}

//	}

}
