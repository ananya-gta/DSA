class Solution {
    public int totalFruit(int[] fruits) {
         int i = 0, max = 0;
         HashMap<Integer, Integer> basket = new HashMap<>();
         for (int j = 0; j < fruits.length; j++) {
            basket.put(fruits[j], basket.getOrDefault(fruits[j], 0) + 1);
            while (basket.size() > 2) {
                // remove the fruit from strt
                basket.put(fruits[i], basket.get(fruits[i]) - 1);

                if (basket.get(fruits[i]) == 0) {
                    basket.remove(fruits[i]);
                }
                i++;
            }
            max = Math.max(max, j - i + 1);
         }
         return max;
    }
}