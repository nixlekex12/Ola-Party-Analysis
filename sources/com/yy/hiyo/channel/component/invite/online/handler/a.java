package com.yy.hiyo.channel.component.invite.online.handler;

import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements d {
    private List<d.a> a;

    public a() {
        this.a = new ArrayList();
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void a() {
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public String b() {
        return "";
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void c(com.yy.hiyo.channel.component.invite.base.b r1) {
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void d(d.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.a.contains(r2) == true) goto L8;
        this.a.add(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void e() {
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public /* synthetic */ int f() {
        return c.a(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void g(com.yy.hiyo.channel.component.invite.base.b r1, TextView r2) {
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public List<com.yy.hiyo.channel.component.invite.base.b> h(List<com.yy.hiyo.channel.component.invite.base.b> r2) {
        if (r2 == null) goto L4;
        return r2;
    L4:
        return new ArrayList(0);
    }

    protected void i(com.yy.hiyo.channel.component.invite.base.b r3) {
        Iterator<d.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        d.a r1 = r0.next();
        if (r1 == null) goto L4;
        r1.a(r3);
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.d
    public void onDestroy() {
    }
}
