class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>(
            Map.of(
                '(', ')',
                '[', ']',
                '{', '}'
            )
        );

        ArrayDeque<Character> stack = new ArrayDeque<>();

        for( char c : s.toCharArray() ) {
            if( map.containsKey(c) ) {
                stack.push( map.get(c) );
            }else{
                if(stack.isEmpty() || stack.pop() != c){
                    return false;
                }
            }     
        }
        return stack.isEmpty();
    }
}