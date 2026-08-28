package oops.Strings;

public class BuilderBufferPerformance {

    public static void main(String[] args) {

        // StringBuffer
        long startTime = System.currentTimeMillis();

        StringBuffer sbf = new StringBuffer("SNPSU");

        for (int i = 0; i < 10000000; i++) {
            sbf.append("Institution");
        }

        System.out.println("Time taken by StringBuffer: "
                + (System.currentTimeMillis() - startTime) + " ms");


        // StringBuilder
        startTime = System.currentTimeMillis();

        StringBuilder sbl = new StringBuilder("SNPSU");

        for (int i = 0; i < 10000000; i++) {
            sbl.append("Institution");
        }

        System.out.println("Time taken by StringBuilder: "
                + (System.currentTimeMillis() - startTime) + " ms");
    }
}


