class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(list.contains(bulbs.get(i))){
                list.remove(bulbs.get(i));
            }else{
            list.add(bulbs.get(i));
            }
            
        }
        int[] arr = new int[list.size()];
        for(int i=0;i<list.size();i++){
            arr[i] = list.get(i);
        }
        Arrays.sort(arr);
        ArrayList<Integer> brr = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            brr.add(arr[i]);
        }
        return brr;
    }
}