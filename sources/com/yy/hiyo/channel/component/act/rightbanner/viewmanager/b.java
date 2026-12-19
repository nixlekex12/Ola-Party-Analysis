package com.yy.hiyo.channel.component.act.rightbanner.viewmanager;

import android.content.Context;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.webservice.client.IWebBusinessHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class b extends a<com.yy.hiyo.channel.component.act.rightbanner.ui.a> {
    private boolean b;
    private final Set<com.yy.hiyo.channel.component.act.rightbanner.ui.a> c;
    private com.yy.appbase.web.b d;

    public b(a.InterfaceC1242a r1) {
        super(r1);
        this.c = new HashSet();
        this.d = null;
    }

    private com.yy.hiyo.channel.component.act.rightbanner.ui.a c(RoomActivityAction r4) {
        Iterator<com.yy.hiyo.channel.component.act.rightbanner.ui.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r1 = r0.next();
        if (r1.pc(r4) == false) goto L4;
        return r1;
    L8:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.act.rightbanner.ui.d a(Context r1, RoomActivityAction r2) {
        return d(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a
    public void b() {
        Iterator<com.yy.hiyo.channel.component.act.rightbanner.ui.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r1 = r0.next();
        r1.onDestroy();
        r1.setListener(null);
        goto L4
    L6:
        this.c.clear();
        this.d = null;
    }

    public com.yy.hiyo.channel.component.act.rightbanner.ui.a d(Context r4, RoomActivityAction r5) {
        com.yy.hiyo.channel.component.act.rightbanner.ui.a r0 = c(r5);
        if (r0 != null) goto L9;
        r0 = new com.yy.hiyo.channel.component.act.rightbanner.ui.a(r4);
        r0.setListener(this.a);
        r0.setIsOwner(this.b);
        IWebBusinessHandler r6 = r0.getBussinessHandler();
        if (this.d == null) goto L8;
        if (r6 == null) goto L8;
        r6.setWebId(String.valueOf(r5.originType));
        r6.removeJsEvent(new com.yy.hiyo.channel.base.js.b(this.d));
        r6.addJsEvent(new com.yy.hiyo.channel.component.act.webact.data.a(this.d));
    L8:
        this.c.add(r0);
    L9:
        r0.setData(r5);
        return r0;
    }

    public void e(com.yy.hiyo.channel.component.act.rightbanner.ui.a r2) {
        this.c.remove(r2);
    }

    public void f(boolean r3) {
        this.b = r3;
        Iterator<com.yy.hiyo.channel.component.act.rightbanner.ui.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setIsOwner(r3);
        goto L4
    }

    public void g(@NotNull com.yy.appbase.web.b r1) {
        this.d = r1;
    }
}
