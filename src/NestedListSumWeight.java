import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NestedListSumWeight {

    /*
    *  Algorithm used : Depth First Search (DFS)
    * */
    public int depthSum(List<NestedInteger> nestedList) {
        return depthSumHelper(nestedList, 1);
    }

    private int depthSumHelper(List<NestedInteger> nestedList, int depth) {
        int sum = 0;
        for (NestedInteger ni : nestedList) {
            if (ni.isInteger()) {
                sum += ni.getInteger() * depth;
            } else {
                sum += depthSumHelper(ni.getList(), depth + 1);
            }
        }
        return sum;
    }


    /*
    * Algorithm used : Breadth First Search (BFS)
    * */
    public int depthSumBFS(List<NestedInteger> nestedList) {
        int sum = 0;
        int depth = 1;
        List<NestedInteger> currentLevel = new ArrayList<>(nestedList);

        while (!currentLevel.isEmpty()) {
            List<NestedInteger> nextLevel = new ArrayList<>();
            for (NestedInteger ni : currentLevel) {
                if (ni.isInteger()) {
                    sum += ni.getInteger() * depth;
                } else {
                    nextLevel.addAll(ni.getList());
                }
            }
            currentLevel = nextLevel;
            depth++;
        }

        return sum;
    }

    public static void main(String[] args) {
        // example input : [[1,1],2,[1,1]]
        // [[1,1],2,[1,1]]
        List<NestedInteger> nestedList = new ArrayList<>();

        List<NestedInteger> list1 = Arrays.asList(new NestedIntegerImpl(1), new NestedIntegerImpl(1));
        List<NestedInteger> list2 = Arrays.asList(new NestedIntegerImpl(1), new NestedIntegerImpl(1));

        nestedList.add(new NestedIntegerImpl(list1));     // depth 2
        nestedList.add(new NestedIntegerImpl(2));   // depth 1
        nestedList.add(new NestedIntegerImpl(list2));     // depth 2

        NestedListSumWeight nlsw = new NestedListSumWeight();
        int result = nlsw.depthSum(nestedList);
        System.out.println("Depth Sum: " + result); // Output should be 10

        int resultBFS = nlsw.depthSumBFS(nestedList);
        System.out.println("Depth Sum using BFS: " + resultBFS); // Output should also be 10


    }

    public interface NestedInteger {
        boolean isInteger();

        Integer getInteger();

        List<NestedInteger> getList();
    }

    public static class NestedIntegerImpl implements NestedInteger {
        private final Integer value;
        private final List<NestedInteger> list;

        public NestedIntegerImpl(Integer value) {
            this.value = value;
            this.list = null;
        }

        public NestedIntegerImpl(List<NestedInteger> list) {
            this.value = null;
            this.list = list;
        }

        @Override
        public boolean isInteger() {
            return value != null;
        }

        @Override
        public Integer getInteger() {
            return value;
        }

        @Override
        public List<NestedInteger> getList() {
            return list;
        }
    }
}
