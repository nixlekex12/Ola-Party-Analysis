package com.yy.hiyo.channel.plugins.pickme.business.manager;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.yy.hiyo.channel.plugins.pickme.base.c, com.yy.hiyo.channel.plugins.pickme.base.b {
    protected com.yy.hiyo.channel.plugins.pickme.base.d a;
    protected com.yy.hiyo.channel.plugins.pickme.model.base.b b;
    private List<com.yy.hiyo.channel.plugins.pickme.base.a> c;
    private boolean d;

    public a(@NotNull com.yy.hiyo.channel.plugins.pickme.base.d r2, @NonNull com.yy.hiyo.channel.plugins.pickme.model.base.b r3) {
        this.c = new LinkedList();
        this.d = false;
        this.a = r2;
        this.b = r3;
    }

    public void G(int r2) {
        H(r2, null);
    }

    public void H(int r3, Bundle r4) {
        Iterator<com.yy.hiyo.channel.plugins.pickme.base.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Gd(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.c
    public void a() {
        this.d = true;
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.b
    public void e(com.yy.hiyo.channel.plugins.pickme.base.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.c.add(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.c
    public void v() {
        this.d = false;
    }
}
