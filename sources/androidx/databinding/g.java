package androidx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static e a;
    private static f b;

    static {
        a = new DataBinderMapperImpl();
        b = null;
    }

    static <T extends ViewDataBinding> T a(f r1, View r2, int r3) {
        return (T) a.b(r1, r2, r3);
    }

    static <T extends ViewDataBinding> T b(f r1, View[] r2, int r3) {
        return (T) a.c(r1, r2, r3);
    }

    private static <T extends ViewDataBinding> T c(f r4, ViewGroup r5, int r6, int r7) {
        int r0 = r5.getChildCount();
        int r1 = r0 - r6;
        if (r1 == 1) goto L5;
        View[] r2 = new View[r1];
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L10;
        r2[r3] = r5.getChildAt(r3 + r6);
        r3 = r3 + 1;
        goto L7
    L10:
        return (T) b(r4, r2, r7);
    L5:
        return (T) a(r4, r5.getChildAt(r0 - 1), r7);
    }

    @Nullable
    public static <T extends ViewDataBinding> T d(@NonNull View r0) {
        return (T) ViewDataBinding.s(r0);
    }

    public static <T extends ViewDataBinding> T e(@NonNull LayoutInflater r1, int r2, @Nullable ViewGroup r3, boolean r4) {
        return (T) f(r1, r2, r3, r4, b);
    }

    public static <T extends ViewDataBinding> T f(@NonNull LayoutInflater r2, int r3, @Nullable ViewGroup r4, boolean r5, @Nullable f r6) {
        int r0 = 0;
        if (r4 == null) goto L6;
        if (r5 == false) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        r0 = r4.getChildCount();
    L9:
        View r7 = r2.inflate(r3, r4, r5);
        if (r1 == false) goto L14;
        return (T) c(r6, r4, r0, r3);
    L14:
        return (T) a(r6, r7, r3);
    L6:
        r1 = false;
        goto L7
    }
}
