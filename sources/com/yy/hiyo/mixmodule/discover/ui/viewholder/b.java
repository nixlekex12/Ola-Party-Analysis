package com.yy.hiyo.mixmodule.discover.ui.viewholder;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.mixmodule.discover.bean.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b<T extends com.yy.hiyo.mixmodule.discover.bean.a> extends RecyclerView.a0 {
    protected T b;
    private com.yy.hiyo.mixmodule.discover.f c;

    public b(View r1) {
        super(r1);
    }

    @CallSuper
    public void s(T r1) {
        this.b = r1;
    }

    public T t() {
        return this.b;
    }

    public void u() {
        com.yy.hiyo.mixmodule.discover.f r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(this.b);
        return;
    }

    @CallSuper
    public void v(com.yy.hiyo.mixmodule.discover.f r1) {
        this.c = r1;
    }
}
