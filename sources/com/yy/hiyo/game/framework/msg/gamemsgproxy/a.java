package com.yy.hiyo.game.framework.msg.gamemsgproxy;

import com.yy.framework.core.k;
import com.yy.framework.core.m;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends k implements com.yy.hiyo.game.service.a {
    private static volatile a c = null;
    public static volatile String d = "";
    public static volatile String f;
    private ConcurrentHashMap<String, h> a;
    private long b;

    static {
    }

    public a(m r3) {
        super(r3);
        this.a = new ConcurrentHashMap();
        this.b = System.currentTimeMillis();
    }

    public static a wO() {
        return c;
    }

    public static a xO(m r2) {
        if (c != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.game.service.a
    public synchronized long Fc() {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L10
        long r2 = this.b;     // Catch: Throwable -> L10
        if (r0 <= r2) goto L6;
        this.b = r0;     // Catch: Throwable -> L10
    L7:
        long r1 = this.b;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L6:
        this.b = r2 + 1;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void tO(String r2, h r3) {
        if (r3 == null) goto L6;
        if (r2 == null) goto L7;
        this.a.put(r2, r3);
        return;
    L7:
        return;
    }

    public void uO(String r3, long r4, int r6) {
        Iterator<String> r5 = this.a.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r0 = r5.next();
        if (r0 == null) goto L4;
        this.a.get(r0).uO().uO(r0, r4, r6);
        goto L4
    }

    public void vO(String r2, byte[] r3, byte[] r4) {
        if (r2 != null) goto L4;
    L6:
        com.yy.base.logger.m.l("AppCallGameProxy", "appReceiveData 透传roomid异常%s 当前无此roomId", new Object[]{r2});
        return;
    L4:
        if (this.a.containsKey(r2) == false) goto L6;
        this.a.get(r2).uO().vO(r2, r3, r4);
    }

    public void yO(String r2) {
        if (r2 == null) goto L5;
        this.a.remove(r2);
        return;
    }
}
