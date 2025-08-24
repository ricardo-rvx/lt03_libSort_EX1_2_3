package view;

import java.util.Arrays;

import sortRic.Sorts;

public class Main {

	public static void main(String[] args) {
		Sorts s = new Sorts();
		int[] ex1 = {74,20,74,87,81,16,25,99,44,58};
		int[] ex2 = {44,43,42,41,40,39,38};
		int[] ex3 = {101,102,103,125,124,123,104,105,106,122};
		
		System.out.println("Ex1 -> Bubble: "+Arrays.toString(s.bubble(ex1)));
		System.out.println("Ex2 -> Bubble: "+Arrays.toString(s.bubble(ex2)));
		System.out.println("Ex3 -> Bubble: "+Arrays.toString(s.bubble(ex3)));
		
		System.out.println("Ex1 -> Merge: "+Arrays.toString(s.merge(ex1,0,9)));
		System.out.println("Ex2 -> Merge: "+Arrays.toString(s.merge(ex2,0,6)));
		System.out.println("Ex3 -> Merge: "+Arrays.toString(s.merge(ex3,0,9)));
	}

}
