// REQ 03: answer after REQ 02
/*
 * 1. A call a.compareTo(b) returns -3. Which record comes first in
 *    the natural order? Why should your code test the result with
 *    < 0 and not with == -1?
 *    Answer: a comes first because compareTo returns a 
 *      negative number. We should use < 0 instead of == -1 because
 *      any negative number means that a comes before b.
 *
 * 2. Two students have final averages of 92.5 and 92.33333333333333.
 *    What does (int) (92.5 - 92.33333333333333) give? Why is that
 *    the wrong result for compareTo to return for these two
 *    students?
 *    Answer: it gives 0. That is the wrong result for compareTo 
 *      to return for these two students because the two averages
 *      are different and returning 0 would indicate that the two
 *      students received the same score.
 */
public class RankingTester {
    public static void main(String[] args) {
        // Copy your finished StudentRecord.java and Course.java from the
        // Student Record Lab into this folder before you run this.
        StudentRecord charlie = new StudentRecord("Charlie Brown",
                new int[] { 93, 95, 97 });
        StudentRecord eva = new StudentRecord("Eva White",
                new int[] { 92, 94, 91 });
        StudentRecord frank = new StudentRecord("Frank Black",
                new int[] { 75, 80, 85 });

        // TEST 02
        System.out.println("charlie.compareTo(eva) (expect negative): "
                + charlie.compareTo(eva));
        System.out.println("eva.compareTo(charlie) (expect positive): "
                + eva.compareTo(charlie));

        // TEST 04
        Course math = new Course("Mathematics",
                new StudentRecord[] { charlie, eva, frank });
        Course art = new Course("Art",
                new StudentRecord[] { frank, charlie, eva });
        System.out.println("math.isRanked (expect true): "
                + math.isRanked());

        // STRETCH
        System.out.println("art.rankOf(eva) (expect 2): "
                + art.rankOf(eva));
    }
}