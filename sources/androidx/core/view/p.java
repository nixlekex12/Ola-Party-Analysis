package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    private final DisplayCutout a;

    @RequiresApi
    static class a {
        @DoNotInline
        static DisplayCutout a(Rect r1, List<Rect> r2) {
            return new DisplayCutout(r1, r2);
        }

        @DoNotInline
        static List<Rect> b(DisplayCutout r0) {
            return k.a(r0);
        }

        @DoNotInline
        static int c(DisplayCutout r0) {
            return l.a(r0);
        }

        @DoNotInline
        static int d(DisplayCutout r0) {
            return m.a(r0);
        }

        @DoNotInline
        static int e(DisplayCutout r0) {
            return o.a(r0);
        }

        @DoNotInline
        static int f(DisplayCutout r0) {
            return n.a(r0);
        }
    }

    private p(DisplayCutout r1) {
        this.a = r1;
    }

    static p e(DisplayCutout r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        return new p(r1);
    }

    public int a() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return a.c(this.a);
    }

    public int b() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return a.d(this.a);
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return a.e(this.a);
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return a.f(this.a);
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (p.class == r3.getClass()) goto L10;
        return false;
    L10:
        return androidx.core.util.c.a(this.a, ((p) r3).a);
    }

    public int hashCode() {
        DisplayCutout r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return j.a(r0);
    }

    @NonNull
    public String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
