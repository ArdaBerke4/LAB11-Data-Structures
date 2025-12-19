import java.io.BufferedReader;
import java.io.FileReader;

public class Test {

    public static void main(String[] args) {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        AVLTree<Integer> avl = new AVLTree<>();
        long t1 = System.nanoTime();
        loadFileToTree("C:\\Users\\ARDA-PC\\IdeaProjects\\LAB11\\src\\shuffled_numbers_100K.txt", bst);
        double bstInsert = (System.nanoTime() - t1) / 1_000_000.0;

        long t2 = System.nanoTime();
        loadFileToTree("C:\\Users\\ARDA-PC\\IdeaProjects\\LAB11\\src\\shuffled_numbers_100K.txt", avl);
        double avlInsert = (System.nanoTime() - t2) / 1_000_000.0;

        long t3 = System.nanoTime();
        int bstSuccess = searchFile("C:\\Users\\ARDA-PC\\IdeaProjects\\LAB11\\src\\search_1K.txt", bst);
        double bstSearch = (System.nanoTime() - t3) / 1_000_000.0;

        long t4 = System.nanoTime();
        int avlSuccess = searchFile("C:\\Users\\ARDA-PC\\IdeaProjects\\LAB11\\src\\search_1K.txt", avl);
        double avlSearch = (System.nanoTime() - t4) / 1_000_000.0;
        System.out.println("BST insert time: " + bstInsert + " ms");
        System.out.println("AVL insert time: " + avlInsert + " ms");
        System.out.println("BST search time: " + bstSearch + " ms");
        System.out.println("AVL search time: " + avlSearch + " ms");
        System.out.println("BST height: " + bst.getRootNode().getHeight());
        System.out.println("AVL height: " + avl.getRootNode().getHeight());
        System.out.println("BST success: " + bstSuccess);
        System.out.println("BST fail: " + (1000 - bstSuccess));
        System.out.println("AVL success: " + avlSuccess);
        System.out.println("AVL fail: " + (1000 - avlSuccess));
    }


    private static void loadFileToTree(String path, BinarySearchTree<Integer> tree) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                tree.add(Integer.parseInt(line.trim()));
                count++;
                if (count % 1000 == 0) {
                    System.out.print("\rInserted: " + count);
                }
            }
            System.out.print("\rInserted total: " + count + "\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private static int searchFile(String path, BinarySearchTree<Integer> tree) {
        int success = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null)
                if (tree.contains(Integer.parseInt(line.trim())))
                    success++;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}
