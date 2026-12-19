package androidx.work.impl.constraints;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;

    public b(boolean r1, boolean r2, boolean r3, boolean r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public boolean a() {
        return this.a;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (this.a == r6.a) goto L11;
    L17:
        return false;
    L11:
        if (this.b != r6.b) goto L17;
        if (this.c != r6.c) goto L17;
        if (this.d != r6.d) goto L17;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r0 = this.a;
        int r1 = r0;
        if (this.b == false) goto L5;
        r1 = r0 + 16;
    L5:
        int r2 = r1;
        if (this.c == false) goto L9;
        r2 = r1 + 256;
    L9:
        if (this.d == true) goto L11;
        return r2;
    L11:
        return r2 + 4096;
    }

    @NonNull
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }
}
