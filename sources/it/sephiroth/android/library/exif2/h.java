package it.sephiroth.android.library.exif2;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    private final long a;
    private final long b;

    public h(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    public long a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public boolean equals(Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (this != r8) goto L9;
        return true;
    L9:
        if ((r8 instanceof h) == false) goto L16;
        h r9 = (h) r8;
        if (this.a == r9.a) goto L13;
        return false;
    L13:
        if (this.b != r9.b) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    }

    public String toString() {
        return this.a + "/" + this.b;
    }
}
