package tv.athena.util;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    public static boolean a(CharSequence r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static <T> boolean b(T[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }
}
