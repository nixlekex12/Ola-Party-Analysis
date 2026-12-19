package com.yy.hiyo.game.framework;

import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class g {
    public static e d;
    private final HashMap<Integer, com.yy.hiyo.game.framework.a> a;
    private final HashMap<com.yy.hiyo.game.service.bean.j, com.yy.hiyo.game.framework.a> b;
    private a c;

    public interface a {
        com.yy.hiyo.game.service.protocol.c a();

        com.yy.hiyo.game.service.protocol.g b();

        com.yy.hiyo.game.service.protocol.d c();
    }

    static {
        d = new e();
    }

    public g(a r2) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = r2;
    }

    public synchronized ArrayList<com.yy.hiyo.game.framework.a> a() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.a.size() > 0) goto L8;
        ArrayList<com.yy.hiyo.game.framework.a> r0 = new ArrayList(0);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r0;
    L8:
        ArrayList<com.yy.hiyo.game.framework.a> r1 = new ArrayList();     // Catch: Throwable -> L19
        Iterator<Integer> r2 = this.a.keySet().iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L17;
        Integer r3 = r2.next();     // Catch: Throwable -> L19
        if (r3 == null) goto L10;
        com.yy.hiyo.game.framework.a r4 = this.a.get(r3);     // Catch: Throwable -> L19
        if (r4 == null) goto L10;
        r1.add(r4);     // Catch: Throwable -> L19
        goto L10
    L17:
        monitor-exit(this);
        return r1;
    }

    public com.yy.hiyo.game.framework.a b(int r4, m r5) {
        HashMap<Integer, com.yy.hiyo.game.framework.a> r0 = this.a;
        monitor-enter(r0);
        com.yy.hiyo.game.framework.a r1 = this.a.get(Integer.valueOf(r4));     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        if (r1 == null) goto L8;
        return r1;
    L8:
        com.yy.hiyo.game.framework.a r6 = d.a(r4, r5);
        if (r6 == null) goto L18;
        r6.IO(this.c.a());
        r6.JO(this.c.c());
        r6.KO(this.c.b());
        HashMap<Integer, com.yy.hiyo.game.framework.a> r2 = this.a;
        monitor-enter(r2);
        this.a.put(Integer.valueOf(r4), r6);     // Catch: Throwable -> L15
        monitor-exit(r2);     // Catch: Throwable -> L15
        return r6;
    L15:
        th = move-exception;
        throw th;
    L18:
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized ArrayList<com.yy.hiyo.game.framework.a> c() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() > 0) goto L8;
        ArrayList<com.yy.hiyo.game.framework.a> r0 = new ArrayList(0);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r0;
    L8:
        ArrayList<com.yy.hiyo.game.framework.a> r1 = new ArrayList();     // Catch: Throwable -> L19
        Iterator<com.yy.hiyo.game.service.bean.j> r2 = this.b.keySet().iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L17;
        com.yy.hiyo.game.service.bean.j r3 = r2.next();     // Catch: Throwable -> L19
        if (r3 == null) goto L10;
        com.yy.hiyo.game.framework.a r4 = this.b.get(r3);     // Catch: Throwable -> L19
        if (r4 == null) goto L10;
        r1.add(r4);     // Catch: Throwable -> L19
        goto L10
    L17:
        monitor-exit(this);
        return r1;
    }

    public com.yy.hiyo.game.framework.a d(com.yy.hiyo.game.service.bean.j r3, m r4) {
        com.yy.hiyo.game.framework.a r5 = d.b(r3.getGameInfo().getGameMode(), r4);
        if (r5 == null) goto L7;
        r5.IO(this.c.a());
        r5.JO(this.c.c());
        r5.KO(this.c.b());
        return r5;
    L7:
        if (com.yy.base.g.f == true) goto L11;
        return null;
    L11:
        throw new RuntimeException(p1.p("no match game controller with game gameinfo:%s", new Object[]{r3.getGameInfo()}));
    }

    public void e(com.yy.hiyo.game.service.bean.j r2) {
        this.b.remove(r2);
    }
}
