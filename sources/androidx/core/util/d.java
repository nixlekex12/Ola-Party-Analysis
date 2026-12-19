package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class d<F, S> {
    public final F a;
    public final S b;

    public d(F r1, S r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static <A, B> d<A, B> a(A r1, B r2) {
        return new d(r1, r2);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof d) == true) goto L5;
        return false;
    L5:
        d r5 = (d) r4;
        if (c.a(r5.a, this.a) == true) goto L8;
        return false;
    L8:
        if (c.a(r5.b, this.b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        F r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        S r3 = this.b;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return r2 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.a + " " + this.b + "}";
    }
}
