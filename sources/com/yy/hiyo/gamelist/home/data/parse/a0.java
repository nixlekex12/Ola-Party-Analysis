package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.ad.AdItemData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class a0 implements i0<List<AItemData>, List<AItemData>> {
    private final List<AItemData> a;
    private Map<Integer, AdItemData> b;
    private boolean c;
    private volatile boolean d;
    private final i0.a e;

    public a0(i0.a r2) {
        this.a = new CopyOnWriteArrayList();
        this.c = false;
        this.d = false;
        this.e = r2;
    }

    public static /* synthetic */ void b(a0 r0) {
        r0.c();
    }

    private void c() {
        int r1 = ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.h.class)).Zv(1);
        if (r1 < 0) goto L11;
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.h.class)).YC(1, null);
        if (this.b != null) goto L8;
        this.b = new HashMap();
    L8:
        if (this.b.get(Integer.valueOf(r1)) != null) goto L12;
        AdItemData r0 = new AdItemData();
        r0.startRow = r1;
        r0.moduleRow = 0;
        r0.moduleColumn = 0;
        r0.moduleId = "ad_list_ent";
        r0.contentId = "ad_gid";
        this.b.put(Integer.valueOf(r1), r0);
        this.c = true;
        f();
        return;
    L12:
        return;
    }

    private List<AItemData> d(List<AItemData> r5) {
        ArrayList r0 = new ArrayList(r5);
        if (com.yy.base.utils.r.g(this.b) == true) goto L14;
        Iterator<Map.Entry<Integer, AdItemData>> r6 = this.b.entrySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L14;
        Map.Entry<Integer, AdItemData> r1 = r6.next();
        int r2 = r1.getKey().intValue();
        if (r2 < 0) goto L6;
        int r3 = r0.size();
        AdItemData r4 = r1.getValue();
        if (r2 < r3) goto L12;
        r0.add(r4);
        goto L6
    L12:
        r0.add(r2, r4);
    L14:
        return r0;
    }

    private void f() {
        com.yy.base.logger.m.l("HomeAdParse", "notifyChange mHomeUiDataList is mHomeUiDataList.size: %d, hadNotify: %b", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(this.a)), Boolean.valueOf(this.d)});
        if (this.a.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.d == true) goto L9;
        this.e.onDataChanged();
        this.d = true;
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public void a(boolean r3, boolean r4) {
        if (com.yy.base.g.o == false) goto L6;
        com.yy.base.taskexecutor.u.X(new z(this), 3000);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    public /* synthetic */ void e() {
        f0.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void h() {
        h0.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    public p0<List<AItemData>> i(com.yy.hiyo.gamelist.home.data.u r3, p0<List<AItemData>> r4) {
        boolean r5 = false;
        this.d = false;
        List<AItemData> r0 = r4.b;
        if (r4.b() == false) goto L5;
    L6:
        r5 = true;
        r0 = d(r4.b);
        this.a.clear();
        this.a.addAll(r0);
    L8:
        return new p0(r5, r0);
    L5:
        if (this.c == false) goto L8;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public void l() {
        com.yy.base.taskexecutor.u.X(new z(this), 3000);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void m(Object r1) {
        h0.c(this, r1);
    }
}
