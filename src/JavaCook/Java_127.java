package JavaCook;

import java.util.*;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_127{
    /**
     * @TimeComplexity O(B*L*26*L) B is the length of wordList, L is the length of beginWord
     * @SpaceComplexity O(B*L)
     */
    public int ladderLength_google_l4(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)){
            return 0;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(beginWord);
        visited.add(beginWord);

        int steps = 1;

        while(!queue.isEmpty()){
            int queueSize = queue.size();
            for(int i = 0; i < queueSize; i++){
                String current = queue.poll();

                if(current.equals(endWord)){
                    return steps;
                }

                char[] chars = current.toCharArray();
                for(int j = 0; j < chars.length; j++){
                    char original = chars[j];
                    for(char ch = 'a'; ch <= 'z'; ch++){
                        if(chars[j] == ch){
                            continue;
                        }
                        chars[j] = ch;

                        String next = new String(chars);
                        if(wordSet.contains(next) && !visited.contains(next)){
                            queue.offer(next);
                            visited.add(next);
                        }

                        chars[j] = original;
                    }
                }
            }
            steps++;
        }
        return 0;
    }
}