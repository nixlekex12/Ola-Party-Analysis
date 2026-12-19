package dagger.internal;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    public static <T> T a(T r0) {
        r0.getClass();
        return r0;
    }

    public static <T> T b(T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }
}
