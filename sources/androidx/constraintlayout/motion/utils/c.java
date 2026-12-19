package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {
    static c b;
    public static String[] c;
    String a;

    static class a extends c {
        private static double h = 0.01d;
        private static double i = 1.0E-4d;
        double d;
        double e;
        double f;
        double g;

        static {
        }

        a(String r6) {
            this.a = r6;
            int r0 = r6.indexOf(40);
            int r2 = r6.indexOf(44, r0);
            this.d = Double.parseDouble(r6.substring(r0 + 1, r2).trim());
            int r3 = r2 + 1;
            int r1 = r6.indexOf(44, r3);
            this.e = Double.parseDouble(r6.substring(r3, r1).trim());
            int r4 = r1 + 1;
            int r5 = r6.indexOf(44, r4);
            this.f = Double.parseDouble(r6.substring(r4, r5).trim());
            int r7 = r5 + 1;
            this.g = Double.parseDouble(r6.substring(r7, r6.indexOf(41, r7)).trim());
        }

        private double d(double r7) {
            double r0 = 1.0d - r7;
            double r2 = 3.0d * r0;
            double r1 = (r0 * r2) * r7;
            double r3 = (r2 * r7) * r7;
            double r4 = (r7 * r7) * r7;
            return ((this.d * r1) + (this.f * r3)) + r4;
        }

        private double e(double r7) {
            double r0 = 1.0d - r7;
            double r2 = 3.0d * r0;
            double r1 = (r0 * r2) * r7;
            double r3 = (r2 * r7) * r7;
            double r4 = (r7 * r7) * r7;
            return ((this.e * r1) + (this.g * r3)) + r4;
        }

        @Override // androidx.constraintlayout.motion.utils.c
        public double a(double r10) {
            if (r10 > 0.0d) goto L6;
            return 0.0d;
        L6:
            if (r10 < 1.0d) goto L8;
            return 1.0d;
        L8:
            double r2 = 0.5d;
            double r4 = 0.5d;
        L10:
            if (r2 <= h) goto L15;
            r2 = r2 * 0.5d;
            if (d(r4) < r10) goto L13;
            r4 = r4 - r2;
            goto L10
        L13:
            r4 = r4 + r2;
            goto L10
        L15:
            double r0 = r4 - r2;
            double r6 = d(r0);
            double r5 = r4 + r2;
            double r3 = d(r5);
            double r1 = e(r0);
            return (((e(r5) - r1) * (r10 - r6)) / (r3 - r6)) + r1;
        }

        @Override // androidx.constraintlayout.motion.utils.c
        public double b(double r10) {
            double r2 = 0.5d;
            double r4 = 0.5d;
        L4:
            if (r2 <= i) goto L9;
            r2 = r2 * 0.5d;
            if (d(r4) < r10) goto L7;
            r4 = r4 - r2;
            goto L4
        L7:
            r4 = r4 + r2;
            goto L4
        L9:
            double r11 = r4 - r2;
            double r0 = d(r11);
            double r5 = r4 + r2;
            double r3 = d(r5);
            return (e(r5) - e(r11)) / (r3 - r0);
        }
    }

    static {
        b = new c();
        c = new String[]{"standard", "accelerate", "decelerate", "linear"};
    }

    public c() {
        this.a = "identity";
    }

    public static c c(String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r2.startsWith("cubic") == true) goto L8;
        byte r0 = -1;
        switch(r2.hashCode()) {
            case -1354466595: goto L25;
            case -1263948740: goto L21;
            case -1102672091: goto L17;
            case 1312628413: goto L13;
            default: goto L28;
        };
    L28:
        switch(r0) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            default: goto L29;
        };
    L29:
        Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(c));
        return b;
    L32:
        return new a("cubic(0.4, 0.0, 0.2, 1)");
    L34:
        return new a("cubic(1, 1, 0, 0)");
    L36:
        return new a("cubic(0.0, 0.0, 0.2, 0.95)");
    L38:
        return new a("cubic(0.4, 0.05, 0.8, 0.7)");
    L13:
        if (r2.equals("standard") == false) goto L28;
        r0 = 3;
        goto L28
    L17:
        if (r2.equals("linear") == false) goto L28;
        r0 = 2;
        goto L28
    L21:
        if (r2.equals("decelerate") == false) goto L28;
        r0 = 1;
        goto L28
    L25:
        if (r2.equals("accelerate") == false) goto L28;
        r0 = 0;
        goto L28
    L8:
        return new a(r2);
    }

    public double a(double r1) {
        return r1;
    }

    public double b(double r1) {
        return 1.0d;
    }

    public String toString() {
        return this.a;
    }
}
