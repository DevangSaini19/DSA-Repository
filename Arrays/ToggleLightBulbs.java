class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] ans = new boolean[101];
        for(int i : bulbs){
            ans[i] = !ans[i];
        }
        for(int i=1;i<=100;i++){
            if(ans[i])
                list.add(i);
        }
        return list;

    }
}

// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         HashSet<Integer> set = new HashSet<>();
//         List<Integer> list = new ArrayList<>();
//         for(int i=0;i<bulbs.size();i++) {
//             int a = bulbs.get(i);
//             if(set.contains(a)) {
//                 set.remove(a);
//             }
//             else {
//                 set.add(a);
//             }
//         }
//         if(set.isEmpty()) {
//             return list;
//         }
//         for(int a : set) {
//             list.add(a);
//         }
//         Collections.sort(list);
//         return list;
//     }
// }