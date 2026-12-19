package com.yy.mobile.framework.revenuesdk;

import android.util.SparseArray;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes10.dex */
public class e {

    @VisibleForTesting
    public static SparseArray<d> a;

    static {
        a = new SparseArray();
    }

    public static void a(int r1, d r2) {
        a.put(r1, r2);
    }

    public static d b(int r1) {
        return a.get(r1);
    }
}
