package com.yy.hiyo.channel.plugins.pickme.ui.base;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import com.yy.hiyo.mvp.base.x;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements c {
    private x a;
    private List<com.yy.hiyo.channel.plugins.pickme.base.a> b;

    public a() {
        this.b = new LinkedList();
        this.a = new x();
    }

    protected n a() {
        return this.a;
    }

    public void b(int r2) {
        d(r2, null);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void clear() {
        this.a.E0(Lifecycle.Event.ON_DESTROY);
        this.b.clear();
    }

    public void d(int r3, Bundle r4) {
        Iterator<com.yy.hiyo.channel.plugins.pickme.base.a> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Gd(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.b
    public void e(com.yy.hiyo.channel.plugins.pickme.base.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.b.add(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void pause() {
        this.a.E0(Lifecycle.Event.ON_PAUSE);
        this.a.E0(Lifecycle.Event.ON_STOP);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.c
    public void resume() {
        this.a.E0(Lifecycle.Event.ON_START);
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }
}
