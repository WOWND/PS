import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        Map<String, Integer> cntMap = new HashMap<>();
        Map<String, List<int[]>> map = new HashMap<>();

        for (int i = 0; i < genres.length; i++) {
            String genre = genres[i];
            int play = plays[i];

            cntMap.merge(genre, play, Integer::sum);
            List<int[]> bucket = map.getOrDefault(genre, new ArrayList<>());
            bucket.add(new int[]{i, play});
            map.put(genre, bucket);
        }

        List<String> keys = new ArrayList<>(map.keySet());
        keys.sort((k1, k2) -> Integer.compare(cntMap.get(k2), cntMap.get(k1)));

        List<Integer> answer = new ArrayList<>();
        
        for (String key : keys) {
            List<int[]> list = map.get(key);
            list.sort((a1, a2) -> Integer.compare(a2[1], a1[1]));

            answer.add(list.getFirst()[0]);
            if (list.size() > 1) {
                answer.add(list.get(1)[0]);
            }
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}