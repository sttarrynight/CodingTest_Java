import java.util.*;

class Solution {
    
    public int timeToMin(String time) {
        String[] hm = time.split(":");
        int hour = Integer.parseInt(hm[0]);
        int min = Integer.parseInt(hm[1]);
        return hour*60 + min;
    }
    
    public String[] solution(String[][] plans) {
        Arrays.sort(plans, (s1,s2) -> {
            return s1[1].compareTo(s2[1]);
        });
        
        Deque<String[]> readyQueue = new ArrayDeque<>();
        Deque<String[]> waitingQueue = new ArrayDeque<>();
        String[] answer = new String[plans.length];
        
        for(String[] p : plans) {
            readyQueue.add(p);
        }
        
        String[] curProcess = readyQueue.pop();
        int curTime = timeToMin(curProcess[1]);
        int answerIndex = 0;
        
        while(!readyQueue.isEmpty()) {
            String[] nextProcess = readyQueue.peek();
            int timeDiff = timeToMin(nextProcess[1]) - curTime;
            int curPTLeft = Integer.parseInt(curProcess[2]) - timeDiff;
            if(curPTLeft <= 0) { 
                answer[answerIndex++] = curProcess[0];
                curPTLeft = Math.abs(curPTLeft);
                while(!waitingQueue.isEmpty() && curPTLeft > 0) {
                    nextProcess = waitingQueue.peekLast();
                    curPTLeft -= Integer.parseInt(nextProcess[2]);
                    if(curPTLeft >= 0) {
                        answer[answerIndex++] = nextProcess[0];
                        waitingQueue.pollLast();
                    } else{
                        nextProcess[2] = Integer.toString(Math.abs(curPTLeft));
                    }
                }
            } else {
                curProcess[2] = Integer.toString(curPTLeft);
                waitingQueue.addLast(curProcess);
            }
            curProcess = readyQueue.pop();
            curTime = timeToMin(curProcess[1]);
        }
        
        answer[answerIndex++] = curProcess[0];
        
        while(!waitingQueue.isEmpty()) {
            answer[answerIndex++] = waitingQueue.pollLast()[0];
        }
        
        return answer;
    }
}