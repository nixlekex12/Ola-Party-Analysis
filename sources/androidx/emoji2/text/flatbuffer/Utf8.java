package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class Utf8 {
    private static Utf8 a;

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    public Utf8() {
    }

    public static Utf8 a() {
        if (a != null) goto L6;
        a = new Utf8Safe();
    L6:
        return a;
    }
}
