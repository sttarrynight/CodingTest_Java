import java.util.*;

class Person {
    String name;
    Person parent;
    int money;
    
    public Person(String name, Person parent, int money) {
        this.name = name;
        this.parent = parent;
        this.money = money;
    }
    
    public void getReward(int m) {
        int toParentMoney = (int) (m * 0.10);
        this.money += m - toParentMoney;
        if(this.parent != null) {
            this.parent.getReward(toParentMoney);
        }
    }
}

class Solution {
    public int[] solution(String[] enroll, String[] referral, String[] seller, int[] amount) {
        Map<String,Person> sellerMap = new HashMap<>();
        
        for(String name : enroll) {
            sellerMap.put(name, new Person(name, null, 0));
        }
        
        for(int i=0; i<enroll.length; i++) {
            if(enroll[i].equals("-")) {
                continue;
            }
            sellerMap.get(enroll[i]).parent = sellerMap.get(referral[i]);
        }
        
        for(int i=0; i<seller.length; i++) {
            sellerMap.get(seller[i]).getReward(amount[i] * 100);
        }
        
        int[] answer = new int[enroll.length];
        
        for(int i=0; i<answer.length; i++) {
            answer[i] = sellerMap.get(enroll[i]).money;
        }
        
        return answer;
    }
}