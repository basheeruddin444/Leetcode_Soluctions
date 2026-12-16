
class Solution {
    public List<String> buildArray(int[] target, int n) {

        List<String> list = new ArrayList<>();
        int num = 1;

        for (int i = 0; i < target.length; i++) {

            while (num <= target[i]) {
                list.add("Push");

                if (num != target[i]) {
                    list.add("Pop");
                }

                num++;
            }
        }

        return list;
    }
}
