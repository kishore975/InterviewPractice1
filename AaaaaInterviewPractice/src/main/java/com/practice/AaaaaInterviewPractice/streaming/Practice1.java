package com.practice.AaaaaInterviewPractice.streaming;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice1 {
	
	public static void main(String[] args) {
		
		Integer ids[]= {21,37,1,3,45,2,4,21};
		String names[]= {"one","two","four","six","eight","nine", "six"};
		
		Integer nums[]= {2,5,1,4,3,6,1};
		String nams[]= {"virat","rohit","dhoni","rahul","pant", "virat", "tom"};
		
		//########################################################Sorted Ids-[1, 2, 3, 4, 21, 21, 37, 45]
		List<Integer>sortedids= Arrays.stream(ids).sorted().collect(Collectors.toList());
		System.out.println(sortedids);
		List<Integer> numss=Arrays.stream(nums).sorted().collect(Collectors.toList());
		System.out.println("---------------------------------------->"+numss);
		//########################################################Ascending Ids-[1, 2, 3, 4, 21, 21, 37, 45]
		List<Integer>ascids= Arrays.stream(ids).sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		System.out.println(ascids);
		List<Integer> lnumsss= Arrays.asList(nums);
		List<Integer>numsss=lnumsss.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+numsss);
		//########################################################Descending Ids-[45, 37, 21, 21, 4, 3, 2, 1]
		List<Integer> descids=Arrays.stream(ids).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(descids);
		List<Integer> numssss=Arrays.stream(nums).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+numssss);
		//########################################################Find Duplicates- [21]
		Set<Integer> set= new HashSet<Integer>();
		Set<Integer> sett=Arrays.stream(ids).sorted().filter( x-> !set.add(x)).collect(Collectors.toSet());
		System.out.println(sett);
		Set<Integer> settt= new HashSet<Integer>();
		Set<Integer> setttt=Arrays.stream(nums).sorted().filter(f -> !settt.add(f)).collect(Collectors.toSet());
		System.out.println("---------------------------------------->"+setttt);
		//########################################################Remove Duplicates-[1, 2, 3, 4, 21, 37, 45]
		List<Integer> listids= Arrays.asList(ids);
		List<Integer> listaftrremdupl=listids.stream().sorted().distinct().collect(Collectors.toList());
		System.out.println(listaftrremdupl);
		List<Integer> listId=Arrays.stream(nums).sorted().distinct().collect(Collectors.toList());
		System.out.println("---------------------------------------->"+listId);
		//########################################################Second Highest Element -21
		Optional<Integer> x=Arrays.stream(ids).sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst();
		System.out.println(x);
		Optional<Integer> cd= Arrays.stream(nums).sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst();
		System.out.println("---------------------------------------->"+cd);

		
		
		//########################################################Sorted Names- [eight, four, nine, one, six, six, two]
		List<String> listnames= Arrays.asList(names);
		List<String> sortednames=listnames.stream().sorted().collect(Collectors.toList());
		System.out.println(sortednames);
		List<String> namss=Arrays.stream(nams).sorted().collect(Collectors.toList());
		System.out.println("---------------------------------------->"+namss);
		//########################################################Ascending Names-[eight, four, nine, one, six, six, two]
		List<String> ascnames=Arrays.stream(names).sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		System.out.println(ascnames);
		List<String> namsss=Arrays.stream(nams).sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+namsss);
		//########################################################Descending Names-[two, six, six, one, nine, four, eight]
		List<String> descnames=listnames.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(descnames);
		List<String> namssss=Arrays.stream(nams).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+namssss);
		//########################################################Find Duplicates- [six]
		Set<String> set1= new HashSet<String>();
		List<String> sett1=listnames.stream().sorted().filter(p -> !set1.add(p)).collect(Collectors.toList());
		System.out.println(sett1);
		Set<String> st= new HashSet<String>();
		Set<String> stt= Arrays.stream(nams).sorted().filter(std -> !st.add(std)).collect(Collectors.toSet());
		System.out.println("---------------------------------------->"+stt);
		//########################################################Remove Duplicates-[eight, four, nine, one, six, two]
		List<String> listaftremdups=Arrays.stream(names).sorted().map(n -> n.toLowerCase()).distinct().collect(Collectors.toList());
		System.out.println(listaftremdups);
		List<String> sttt=Arrays.stream(nams).sorted(Comparator.naturalOrder()).distinct().collect(Collectors.toList());
		System.out.println("---------------------------------------->"+sttt);
		
		
	
		//########################################################Ascending Names based on Length- [one, two, six, six, four, nine, eight]
		List<String> basdeonLen=Arrays.stream(names).sorted(Comparator.comparing((String s) -> s.length())).collect(Collectors.toList());
		System.out.println("--> "+basdeonLen);
		List<String> basdeonLe=Arrays.stream(names).sorted(Comparator.comparing((String s) -> s.length()).thenComparing((s1, s2)-> s1.compareTo(s2))).collect(Collectors.toList());
		System.out.println("--> "+basdeonLe);
		List<String> lis=Arrays.stream(nams).sorted(Comparator.comparing( (String r) -> r.length()).thenComparing((e1,e2)-> e1.compareTo(e2))).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+lis);
		//########################################################Descending Names based on Length- [eight, nine, four, two, six, six, one]
		List<String> nms=Arrays.stream(names).sorted(Comparator.comparing((String k) -> k.length()).reversed().thenComparing((k1, k2) -> k2.compareTo(k1))).collect(Collectors.toList());
		System.out.println(nms);
		List<String> liss=Arrays.stream(nams).sorted(Comparator.comparing((String f) -> f.length()).reversed().thenComparing((d1,d2)-> d2.compareTo(d1))).collect(Collectors.toList());
		System.out.println("---------------------------------------->"+liss);

		
		
		//Count Of All Characters in a string
		String name="Programmming";
		Map<Character, Long> s=name.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(s);
		Map<Character, Long> t=name.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(t);
		Map<Character, Long> ft=name.chars().mapToObj(j -> (char)j).sorted().collect(Collectors.groupingBy(h -> h, Collectors.counting()));
		System.out.println("---------------------------------------->"+ft);
		//Count Of Duplicate Characters in a string
		Map<Character, Long>u=name.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(e -> e.getValue()>1).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
		System.out.println(u);
		s.entrySet().stream().filter(e -> e.getValue()>1).forEach(e -> System.out.println(e.getKey()+"= "+e.getValue()));
		Map<Character, Long> esil=name.chars().mapToObj(o -> (char)o).sorted().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println("---------------------------------------->"+esil);
		name.chars().mapToObj(o -> (char)o).sorted().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter( b -> b.getValue()>1).forEach(g -> System.out.println(g.getKey()+" > "+g.getValue()));

		
		
		String word="abc";
		
		for(int  i=0; i<word.length(); i++) {
			for(int  j=0; j<word.length(); j++) {
				for(int  k=0; k<word.length(); k++) {
					if(i!=j && j!=k && k!=i) {
						System.out.println(word.charAt(i)+""+word.charAt(j)+""+word.charAt(k));
					}
				}
				
			}
			
		}
		
		
	}
}


//Integer ids[]= {12,1,4,5,6,4,1};
//String names[]= {"java","python","sql","genai","science"};
//
//List<Integer> id= Arrays.asList(ids);
//List<String> name=Arrays.asList(names);
//
//System.out.println(id);
//System.out.println(name);
//
//List<Integer> nums=Arrays.stream(ids).sorted(Comparator.naturalOrder()).distinct().collect(Collectors.toList());
//System.out.println(nums);
//
//Set<Integer> set= new HashSet<Integer>();
//Set<Integer> s=Arrays.stream(ids).sorted(Comparator.naturalOrder()).filter(e -> !set.add(e)).collect(Collectors.toSet());
//System.out.println("SSSSSSSSSSSSSSSSS "+s);
//Optional<Integer> num=Arrays.stream(ids).sorted(Comparator.naturalOrder()).skip(1).findFirst();
//System.out.println(num);