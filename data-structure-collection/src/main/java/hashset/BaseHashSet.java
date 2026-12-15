package hashset;

import java.util.*;

public final class BaseHashSet {

    public static void main(String[] args) {
        // Array -> ArrayList -> Set 从数组到Set集合
        String[] wordsArray = {"item1", "item2"};
        List<String> wordsList = Arrays.asList(wordsArray);
        Set<String> words = new HashSet<>(wordsList);

        // TODO. 不能遍历的时候同时移除元素，造成并发修改异常
        for (String word: words) {
            System.out.println("remove item");
            // words.remove(word);
        }

        // TODO. Set存储对象时默认调用Object.equals()比较引用
        HashSet<DemoClass> demoClassSet = new HashSet<>();
        demoClassSet.add(new DemoClass(1, "name"));
        demoClassSet.add(new DemoClass(1, "name"));
        demoClassSet.add(new DemoClass(1, "name"));
        System.out.println(demoClassSet.size());
    }

    // 通过自定义equals()方法来判断对象是否一致
    static class DemoClass {
        private int id;
        private String name;

        public DemoClass(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass())
                return false;
            DemoClass demoClass = (DemoClass) o;
            return id == demoClass.id && Objects.equals(name, demoClass.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }
    }
}
