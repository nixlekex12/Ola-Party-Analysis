package com.yy.hiyo.mixmodule.discover.ui.viewholder;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.yy.hiyo.mixmodule.discover.bean.RecommendUserDataType;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    private final SparseArray<com.yy.hiyo.mixmodule.discover.bean.c> a;

    static /* synthetic */ class a {
    }

    private static class b {
        static f a;

        static {
            a = new f(null);
        }
    }

    private f() {
        this.a = new SparseArray(3);
        c();
    }

    /* synthetic */ f(a r1) {
        this();
    }

    public static f a() {
        return b.a;
    }

    private void c() {
        this.a.put(1000, new h());
        this.a.put(1003, new com.yy.hiyo.mixmodule.discover.ui.viewholder.a());
        this.a.put(1001, new h());
        this.a.put(1004, new d());
    }

    @NonNull
    public com.yy.hiyo.mixmodule.discover.bean.c b(@RecommendUserDataType int r3) {
        com.yy.hiyo.mixmodule.discover.bean.c r4 = this.a.get(r3, null);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return this.a.get(1000);
    }
}
