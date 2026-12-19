package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    @NonNull
    public static final e e = null;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    @RequiresApi
    static class a {
        @DoNotInline
        static Insets a(int r0, int r1, int r2, int r3) {
            return d.a(r0, r1, r2, r3);
        }
    }

    static {
        e = new e(0, 0, 0, 0);
    }

    private e(int r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e a(@NonNull e r4, @NonNull e r5) {
        return b(Math.max(r4.a, r5.a), Math.max(r4.b, r5.b), Math.max(r4.c, r5.c), Math.max(r4.d, r5.d));
    }

    @NonNull
    public static e b(int r1, int r2, int r3, int r4) {
        if (r1 != 0) goto L9;
        if (r2 != 0) goto L9;
        if (r3 != 0) goto L9;
        if (r4 != 0) goto L9;
        return e;
    L9:
        return new e(r1, r2, r3, r4);
    }

    @NonNull
    public static e c(@NonNull Rect r3) {
        return b(r3.left, r3.top, r3.right, r3.bottom);
    }

    @NonNull
    @RequiresApi
    public static e d(@NonNull Insets r3) {
        return b(r3.left, r3.top, r3.right, r3.bottom);
    }

    @NonNull
    @RequiresApi
    public Insets e() {
        return a.a(this.a, this.b, this.c, this.d);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (e.class != r5.getClass()) goto L23;
        e r6 = (e) r5;
        if (this.d == r6.d) goto L14;
        return false;
    L14:
        if (this.a == r6.a) goto L17;
        return false;
    L17:
        if (this.c == r6.c) goto L20;
        return false;
    L20:
        if (this.b == r6.b) goto L22;
        return false;
    L22:
        return true;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    @NonNull
    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
