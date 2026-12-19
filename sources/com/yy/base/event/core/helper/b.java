package com.yy.base.event.core.helper;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.yy.base.event.core.j;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static SparseArray<j> a;

    static {
        a = new SparseArray();
        final int r0 = 1;
    L4:
        if (r0 >= 5) goto L6;
        a.put(r0, new a(r0));
        r0 = r0 + 1;
        goto L4
    }

    public static /* synthetic */ boolean a(int r0, Runnable r1) {
        return b(r0, r1);
    }

    private static /* synthetic */ boolean b(int r0, Runnable r1) {
        return com.yy.base.thread.c.e(r0, r1);
    }

    @Nullable
    public static j c(int r1) {
        return a.get(r1);
    }
}
