import java.util.HashSet;


class FindSubsets{
	public static void main(String[] args){
		int[] numbers = {1,2,3,4};
		HashSet<Integer> subset = new HashSet<Integer>();
		int i = 0;
		HashSet<HashSet<Integer>> result = new HashSet<HashSet<Integer>>();
		for (int num: numbers){
			subset.add(num);
		}
		result = finderSubsets(i, numbers, result, subset);
		for(HashSet<Integer> sub: result){
			System.out.println(sub);
		}
		
	}
	
	public static HashSet<HashSet<Integer>> finderSubsets(int currIndex, int[] numArray, HashSet<HashSet<Integer>> result, HashSet<Integer> subset){
		if (currIndex == numArray.length){
			result.add(subset);
			return result;
		}
		else{
			//subset exclude
			HashSet<Integer> subset_exclude = new HashSet<Integer>(subset);
			subset_exclude.remove(numArray[currIndex]);
			finderSubsets(currIndex + 1, numArray, result, subset_exclude);
			//subset include
			HashSet<Integer> subset_include = new HashSet<Integer>(subset);
			finderSubsets(currIndex + 1, numArray, result, subset_include);
			return result;
		}
		
	}
}