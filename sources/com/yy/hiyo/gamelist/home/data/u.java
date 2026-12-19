package com.yy.hiyo.gamelist.home.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemGame;
import net.ihago.rec.srv.home.ItemType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;

/* JADX INFO: loaded from: classes8.dex */
public class u {
    public long a;
    public int b;
    public String c;
    final Map<Long, t> d;
    final Map<String, t> e;
    final Map<Long, TabStatic> f;
    final List<Tab> g;
    final Map<Long, ItemGame> h;
    private boolean i;
    private boolean j;

    public u() {
        this.c = "";
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new CopyOnWriteArrayList();
        this.h = new ConcurrentHashMap();
        this.i = true;
        this.j = true;
    }

    public void a() {
        this.d.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
    }

    public Map<Long, ItemGame> b() {
        return this.h;
    }

    public Map<Long, TabStatic> c() {
        return this.f;
    }

    public Map<String, t> d() {
        return this.e;
    }

    public Map<Long, t> e() {
        return this.d;
    }

    public List<Tab> f() {
        return this.g;
    }

    public boolean g() {
        if (this.g.isEmpty() == false) goto L5;
    L7:
        return false;
    L5:
        if (this.f.isEmpty() == true) goto L7;
        return true;
    }

    public void h() {
        this.i = false;
        this.j = false;
    }

    public void i(List<HomeEntranceStatic> r10) {
        if (com.yy.base.utils.r.f(r10) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(r10.size());
        Iterator<HomeEntranceStatic> r11 = r10.iterator();
    L7:
        if (r11.hasNext() == false) goto L9;
        r0.add(t.b(r11.next()));
        goto L7
    L9:
        Iterator r12 = r0.iterator();
    L11:
        if (r12.hasNext() == false) goto L17;
        t r1 = (t) r12.next();
        long r2 = r1.h();
        String r3 = r1.f();
        if (r1.q() != (-1)) goto L15;
        this.d.remove(Long.valueOf(r2));
        this.e.remove(r3);
    L16:
        this.i = true;
        this.j = true;
        goto L11
    L15:
        this.d.put(Long.valueOf(r2), r1);
        this.e.put(r3, r1);
        goto L16
    }

    public void j(List<TabStatic> r5) {
        if (com.yy.base.utils.r.f(r5) == false) goto L5;
        return;
    L5:
        Iterator<TabStatic> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        TabStatic r0 = r6.next();
        long r1 = r0.TID.longValue();
        this.f.put(Long.valueOf(r1), r0);
        goto L7
    L9:
        this.j = true;
    }

    public void k(List<Tab> r8) {
        if (com.yy.base.utils.r.f(r8) == false) goto L5;
        return;
    L5:
        this.g.clear();
        this.h.clear();
        this.g.addAll(r8);
        Iterator<Tab> r9 = r8.iterator();
    L7:
        if (r9.hasNext() == false) goto L19;
        Tab r0 = r9.next();
        if (com.yy.base.utils.r.f(r0.Items) == true) goto L7;
        Iterator<Item> r1 = r0.Items.iterator();
    L12:
        if (r1.hasNext() == false) goto L7;
        Item r2 = r1.next();
        if (r2.Type.longValue() != ItemType.ItemTypeGame.getValue()) goto L12;
        ItemGame r3 = r2.Game;
        if (r3 != null) goto L17;
        com.yy.base.logger.m.d("HomeDataRes", "type is game, but itemGame is null", new Object[0]);
        goto L12
    L17:
        this.h.put(r3.ID, r3);
        goto L12
    L19:
        this.j = true;
    }
}
