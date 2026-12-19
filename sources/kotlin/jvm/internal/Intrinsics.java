package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.SinceKotlin;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: loaded from: classes10.dex */
public class Intrinsics {

    @SinceKotlin
    public static class a {
        private a() {
        }
    }

    private Intrinsics() {
    }

    @SinceKotlin
    public static boolean a(Float r0, float r1) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.floatValue() != r1) goto L6;
        return true;
    }

    @SinceKotlin
    public static boolean b(Float r2, Float r3) {
        if (r2 != null) goto L6;
        if (r3 == null) goto L12;
    L10:
        return false;
    L12:
        return true;
    L6:
        if (r3 == null) goto L10;
        if (r2.floatValue() != r3.floatValue()) goto L10;
        return true;
    }

    public static boolean c(Object r0, Object r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return r0.equals(r1);
    }

    public static void checkNotNullExpressionValue(Object r1, String r2) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw ((NullPointerException) m(new NullPointerException(r2 + " must not be null")));
    }

    public static void checkNotNullParameter(Object r0, String r1) {
        if (r0 != null) goto L5;
        t(r1);
        return;
    }

    public static void d(Object r1, String r2) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw ((IllegalStateException) m(new IllegalStateException(r2 + " must not be null")));
    }

    public static void e(Object r0) {
        if (r0 != null) goto L5;
        p();
        return;
    }

    public static void f(Object r0, String r1) {
        if (r0 != null) goto L5;
        q(r1);
        return;
    }

    public static void g(Object r0, String r1) {
        if (r0 != null) goto L5;
        s(r1);
        return;
    }

    public static int h(int r0, int r1) {
        if (r0 >= r1) goto L4;
        return -1;
    L4:
        if (r0 != r1) goto L6;
        return 0;
    L6:
        return 1;
    }

    public static int i(long r1, long r3) {
        if (r1 >= r3) goto L5;
        return -1;
    L5:
        if (r1 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    private static String j(String r4) {
        StackTraceElement[] r0 = Thread.currentThread().getStackTrace();
        String r1 = Intrinsics.class.getName();
        int r2 = 0;
    L4:
        if (r0[r2].getClassName().equals(r1) == true) goto L7;
        r2 = r2 + 1;
    L7:
        if (r0[r2].getClassName().equals(r1) == false) goto L9;
        r2 = r2 + 1;
        goto L7
    L9:
        StackTraceElement r3 = r0[r2];
        return "Parameter specified as non-null is null: method " + r3.getClassName() + "." + r3.getMethodName() + ", parameter " + r4;
    }

    public static void k() {
        u();
    }

    public static void l(int r0, String r1) {
        u();
    }

    private static <T extends Throwable> T m(T r1) {
        return (T) n(r1, Intrinsics.class.getName());
    }

    static <T extends Throwable> T n(T r5, String r6) {
        StackTraceElement[] r0 = r5.getStackTrace();
        int r1 = r0.length;
        int r2 = -1;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        if (r6.equals(r0[r3].getClassName()) == false) goto L7;
        r2 = r3;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        r5.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(r0, r2 + 1, r1));
        return r5;
    }

    public static String o(String r1, Object r2) {
        return r1 + r2;
    }

    @SinceKotlin
    public static void p() {
        throw ((NullPointerException) m(new NullPointerException()));
    }

    @SinceKotlin
    public static void q(String r1) {
        throw ((NullPointerException) m(new NullPointerException(r1)));
    }

    public static void r() {
        throw ((KotlinNullPointerException) m(new KotlinNullPointerException()));
    }

    private static void s(String r1) {
        throw ((IllegalArgumentException) m(new IllegalArgumentException(j(r1))));
    }

    private static void t(String r1) {
        throw ((NullPointerException) m(new NullPointerException(j(r1))));
    }

    public static void u() {
        v("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void v(String r1) {
        throw new UnsupportedOperationException(r1);
    }

    public static void w(String r1) {
        throw ((UninitializedPropertyAccessException) m(new UninitializedPropertyAccessException(r1)));
    }

    public static void x(String r2) {
        w("lateinit property " + r2 + " has not been initialized");
    }
}
