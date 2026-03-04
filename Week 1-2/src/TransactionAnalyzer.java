import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;
    String account;
    int time;

    Transaction(int id, int amount, String merchant, String account, int time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.time = time;
    }
}

public class TransactionAnalyzer {

    static void findTwoSum(List<Transaction> list, int target) {
        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : list) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                System.out.println("(" + map.get(complement).id + ", " + t.id + ")");
            }

            map.put(t.amount, t);
        }
    }

    static void detectDuplicates(List<Transaction> list) {
        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : list) {
            String key = t.amount + "-" + t.merchant;
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {
            List<Transaction> group = map.get(key);
            if (group.size() > 1) {
                System.out.print("Duplicate: ");
                for (Transaction t : group) {
                    System.out.print(t.id + " ");
                }
                System.out.println();
            }
        }
    }

    static void findTwoSumWithTime(List<Transaction> list, int target, int window) {
        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : list) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction prev = map.get(complement);
                if (Math.abs(t.time - prev.time) <= window) {
                    System.out.println("(" + prev.id + ", " + t.id + ")");
                }
            }

            map.put(t.amount, t);
        }
    }

    static void findKSum(List<Transaction> list, int start, int k, int target, List<Integer> path) {

        if (k == 0 && target == 0) {
            System.out.println(path);
            return;
        }

        if (k == 0 || start >= list.size()) return;

        for (int i = start; i < list.size(); i++) {
            path.add(list.get(i).id);
            findKSum(list, i + 1, k - 1, target - list.get(i).amount, path);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "StoreA", "acc1", 600));
        transactions.add(new Transaction(2, 300, "StoreB", "acc2", 615));
        transactions.add(new Transaction(3, 200, "StoreC", "acc3", 630));
        transactions.add(new Transaction(4, 500, "StoreA", "acc4", 640));

        System.out.println("Two Sum:");
        findTwoSum(transactions, 500);

        System.out.println("Two Sum With Time Window:");
        findTwoSumWithTime(transactions, 500, 60);

        System.out.println("Duplicates:");
        detectDuplicates(transactions);

        System.out.println("K Sum:");
        findKSum(transactions, 0, 3, 1000, new ArrayList<>());
    }
}