/*
    Question -> Given a roman numeral, convert it to an integer.
    Solution -> map all roman numbers with their decimal value and use condtional statements.
*/
package Hashing;
import java.util.HashMap;
class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int num = 0;
        char prev = 'a';
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(prev=='C'){
                if(c=='D' || c=='M'){
                    num -= map.get(prev)*2;
                }
            }
            else if(prev == 'X'){
                    if(c=='L' || c=='C'){
                        num -= map.get(prev)*2;
                }
            }
            else if(prev == 'I'){
                if(c=='V' || c=='X'){
                    num -= map.get(prev)*2;
                }
            }
            num += map.get(c);

            prev = c;
        }
        return num;
    }
}