package androidx.core.view.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private final AccessibilityRecord a;

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(AccessibilityRecord r0) {
            return r0.getMaxScrollX();
        }

        @DoNotInline
        static int b(AccessibilityRecord r0) {
            return r0.getMaxScrollY();
        }

        @DoNotInline
        static void c(AccessibilityRecord r0, int r1) {
            r0.setMaxScrollX(r1);
        }

        @DoNotInline
        static void d(AccessibilityRecord r0, int r1) {
            r0.setMaxScrollY(r1);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static void a(AccessibilityRecord r0, View r1, int r2) {
            r0.setSource(r1, r2);
        }
    }

    @Deprecated
    public l(Object r1) {
        this.a = (AccessibilityRecord) r1;
    }

    @Deprecated
    public static l a() {
        return new l(AccessibilityRecord.obtain());
    }

    public static void d(@NonNull AccessibilityRecord r0, int r1) {
        a.c(r0, r1);
    }

    public static void e(@NonNull AccessibilityRecord r0, int r1) {
        a.d(r0, r1);
    }

    public static void g(@NonNull AccessibilityRecord r0, @Nullable View r1, int r2) {
        b.a(r0, r1, r2);
    }

    @Deprecated
    public void b(int r2) {
        this.a.setFromIndex(r2);
    }

    @Deprecated
    public void c(int r2) {
        this.a.setItemCount(r2);
    }

    @Deprecated
    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof l) == true) goto L8;
        return false;
    L8:
        AccessibilityRecord r1 = this.a;
        AccessibilityRecord r5 = ((l) r4).a;
        if (r1 != null) goto L15;
        if (r5 == null) goto L16;
        return false;
    L16:
        return true;
    L15:
        return r1.equals(r5);
    }

    @Deprecated
    public void f(boolean r2) {
        this.a.setScrollable(r2);
    }

    @Deprecated
    public void h(int r2) {
        this.a.setToIndex(r2);
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }
}
