package JavaCook;

import java.util.*;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_433{
    /**
     * @TimeComplexity O(BL^2) B is the length of bank, L is the length of startGene(which is 8), O(B*L*4*L)
     * @SpaceComplexity O(BL)
     */
    public int minMutation_google_l4(String startGene, String endGene, String[] bank) {
        if(bank == null || bank.length == 0){
            return -1;
        }

        Set<String> bankSet = new HashSet<>(Arrays.asList(bank));

        if(!bankSet.contains(endGene)){
            return -1;
        }

        char[] genes = {'A', 'C', 'G', 'T'};

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(startGene);
        visited.add(startGene);

        int steps = 0;

        while (!queue.isEmpty()) {
            int queueSize = queue.size();

            for(int i = 0 ; i < queueSize; i++){
                String current = queue.poll();

                if(current.equals(endGene)){
                    return steps;
                }

                char[] chars = current.toCharArray();

                for(int j = 0; j < chars.length; j++){
                    char original = chars[j];

                    for(char gene : genes){
                        if(gene == original){
                            continue;
                        }
                        chars[j] = gene;

                        String next = new String(chars);

                        if(bankSet.contains(next) && !visited.contains(next)){
                            queue.offer(next);
                            visited.add(next);
                        }

                        chars[j] = original;
                    }
                }
            }
            steps++;
        }

        return -1;
    }
}