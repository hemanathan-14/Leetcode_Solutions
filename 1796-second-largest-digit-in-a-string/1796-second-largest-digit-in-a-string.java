class Solution {
    public int secondHighest(String s) {
        HashSet <Integer> set=new HashSet<>();

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                set.add(ch - '0');
            }
        }
        int largest =-1;
        int secondL=-1;

        for(int num:set){
            if(num>largest){
                secondL=largest;
                largest=num;
            }else if(num>secondL){
                secondL=num;
            }
        }
        return secondL;
    }
}