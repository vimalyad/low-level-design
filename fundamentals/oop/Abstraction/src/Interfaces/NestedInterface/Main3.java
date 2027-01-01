package Interfaces.NestedInterface;

public class Main3 {
    public static void main(String[] args) {

    }

    interface CounterMethods {

        /// Nested Interfaces can only have public or no modifiers only
        void increaseCount();

        void decreaseCount();
    }

    public static class Counter implements CounterMethods {


        private int count;

        public Counter() {
            this.count = 0;
        }

        @Override
        public void increaseCount() {
            this.count++;
        }

        @Override
        public void decreaseCount() {
            this.count--;
        }
    }
}
