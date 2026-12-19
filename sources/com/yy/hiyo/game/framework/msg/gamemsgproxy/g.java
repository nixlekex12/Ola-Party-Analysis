package com.yy.hiyo.game.framework.msg.gamemsgproxy;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.hiyo.game.base.GameCallAPPMsgType;
import com.yy.hiyo.game.service.m;
import com.yy.hiyo.game.service.o;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class g extends k implements com.yy.hiyo.game.service.c {
    private final ConcurrentHashMap<Integer, com.yy.appbase.service.cocosproxy.b> a;
    private final Set<Integer> b;
    private final Set<com.yy.appbase.service.cocosproxy.a> c;
    private final ConcurrentHashMap<String, m> d;
    private final ConcurrentHashMap<String, o> f;
    private j g;
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.b h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ CocosProxyType c;
        final /* synthetic */ Object d;
        final /* synthetic */ Long f;
        final /* synthetic */ g g;

        a(g r1, String r2, long r3, CocosProxyType r5, Object r6, Long r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.f = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.g.St(this.a, this.b, this.c, com.yy.base.utils.json.a.o(this.d), this.f);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("CocosProxyController", e);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.appbase.service.cocosproxy.b a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ Vector f;
        final /* synthetic */ g g;

        b(g r1, com.yy.appbase.service.cocosproxy.b r2, String r3, long r4, int r6, Vector r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.f = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Tu(this.b, this.c, this.d, this.f);
        }
    }

    public g(com.yy.framework.core.m r1, com.yy.hiyo.game.framework.msg.gamemsgproxy.b r2) {
        super(r1);
        this.g = u.k();
        this.a = new ConcurrentHashMap();
        this.b = new HashSet();
        this.c = new HashSet();
        this.d = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.h = r2;
    }

    private /* synthetic */ void AO(String r5, String r6, Long r7, int r8) {
        if ("hg.playVirtualActionList.notify".equals(r5) == true) goto L5;
        com.yy.base.logger.m.l("CocosProxyController", "callGameFunction type: %s, reqJson: %s， objectId： %s", new Object[]{r5, r6, r7});
    L5:
        HashMap r0 = new HashMap();
        r0.put("jsonData", r6);
        r0.put("objectId", r7);
        r0.put("version", 1);
        this.h.c(r5, r0, r8);
    }

    private /* synthetic */ void BO(String r4, Map r5, int r6) {
        if ("hg.playVirtualActionList.notify".equals(r4) == true) goto L9;
        Object[] r0 = new Object[2];
        r0[0] = r4;
        if (r5 == null) goto L7;
        Object r2 = r5;
    L8:
        r0[1] = r2;
        com.yy.base.logger.m.l("CocosProxyController", "callGameFunction type: %s, reqJson: %s", r0);
        goto L9
    L7:
        r2 = "null";
    L9:
        this.h.c(r4, r5, r6);
    }

    public static /* synthetic */ void tO(g r0, String r1, String r2, Long r3, int r4) {
        r0.AO(r1, r2, r3, r4);
    }

    public static /* synthetic */ void uO(g r0, String r1, Map r2, int r3) {
        r0.BO(r1, r2, r3);
    }

    public static /* synthetic */ void vO(g r0, String r1, Object r2, int r3, Long r4) {
        r0.zO(r1, r2, r3, r4);
    }

    public static /* synthetic */ void wO(g r0, Object r1, String r2, int r3, Long r4) {
        r0.yO(r1, r2, r3, r4);
    }

    private /* synthetic */ void yO(Object r8, String r9, int r10, Long r11) {
        String r5 = com.yy.base.utils.json.a.o(r8);
        com.yy.base.logger.m.o();
        xO(r9, com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc(), r10, r5, r11);
    }

    private /* synthetic */ void zO(String r1, Object r2, int r3, Long r4) {
        Il(r1, com.yy.base.utils.json.a.o(r2), r3, r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("CocosProxyController", e);
    }

    @Override // com.yy.hiyo.game.service.c
    public void F5(String r4, Map<String, Object> r5, int r6) {
        if (this.h != null) goto L5;
        return;
    L5:
        if ("hg.playVirtualActionList.notify".equals(r4) == true) goto L7;
        com.yy.base.logger.m.l("CocosProxyController", "appCallGame type=%s,msg=%s", new Object[]{r4, r5});
    L7:
        this.h.c(r4, r5, r6);
    }

    @Override // com.yy.hiyo.game.service.c
    public void Hb(String r3, int r4, Object r5) {
        dv(r3, r4, r5, 0L);
    }

    @Override // com.yy.hiyo.game.service.c
    public void Il(final String r9, final String r10, final int r11, final Long r12) {
        this.g.execute(new e(this, r9, r10, r12, r11), 0);
    }

    @Override // com.yy.hiyo.game.service.c
    public void JE(CocosProxyType r7, String r8) {
        y8(com.yy.hiyo.game.framework.msg.gamemsgproxy.a.d, com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc(), r7, r8);
    }

    @Override // com.yy.hiyo.game.service.c
    public void Lm(CocosProxyType r2) {
        if (r2 == null) goto L5;
        this.a.remove(Integer.valueOf(r2.getEvent()));
        return;
    }

    @Override // com.yy.hiyo.game.service.c
    public boolean Ox(int r2) {
        return this.a.containsKey(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.game.service.c
    public void Pf(String r10, long r11, CocosProxyType r13, Object r14) {
        ym(r10, r11, r13, r14, 0L);
    }

    @Override // com.yy.hiyo.game.service.c
    public void Py(CocosProxyType r2, com.yy.appbase.service.cocosproxy.b r3) {
        if (r2 == null) goto L6;
        if (r3 == null) goto L7;
        this.a.put(Integer.valueOf(r2.getEvent()), r3);
        return;
    L7:
        return;
    }

    @Override // com.yy.hiyo.game.service.c
    public void QC(String r3, long r4, int r6) {
        this.b.add(Integer.valueOf(r6));
        Iterator<com.yy.appbase.service.cocosproxy.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Af(r3, r4, r6);
        goto L4
    }

    @Override // com.yy.hiyo.game.service.c
    public Object RF(String r4, Map<String, Object> r5, int r6) {
        o r0 = this.f.get(r4);
        if (r0 != null) goto L5;
        Iterator<o> r1 = this.f.values().iterator();
    L8:
        if (r1.hasNext() == false) goto L15;
        o r2 = r1.next();
        if (r2 == null) goto L8;
        if (r2.c() == false) goto L8;
        return r2.b(r4, r5, r6);
    L15:
        return null;
    L5:
        return r0.b(r4, r5, r6);
    }

    @Override // com.yy.hiyo.game.service.c
    public void St(String r4, long r5, CocosProxyType r7, String r8, Long r9) {
        if (r7 != null) goto L5;
        return;
    L5:
        if ("hg.playVirtualActionList.notify".equals(r7.getType()) == true) goto L7;
        com.yy.base.logger.m.l("CocosProxyController", "callGameFunction type: %s, reqJson: %s", new Object[]{r7.getType(), r8});
    L7:
        if (r8 != null) goto L9;
        r8 = "";
    L9:
        HashMap r0 = new HashMap();
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(r5));
        r0.put("event", Integer.valueOf(r7.getEvent()));
        r0.put("objectId", r9);
        r0.put("jsonData", r8);
        this.h.c("appSentEventToGame", r0, i.a);
    }

    @Override // com.yy.hiyo.game.service.c
    public void Vv(m r5) {
        if (r5 == null) goto L10;
        String[] r6 = r5.a();
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.length <= 0) goto L13;
        int r0 = r6.length;
        int r1 = 0;
    L8:
        if (r1 >= r0) goto L14;
        String r2 = r6[r1];
        this.d.remove(r2);
        r1 = r1 + 1;
        goto L8
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.game.service.c
    public synchronized boolean Xk(String r9, Map<String, Object> r10, int r11) {
        monitor-enter(this);
        Object[] r2 = new Object[3];     // Catch: Throwable -> L29
        r2[0] = r9;     // Catch: Throwable -> L29
        if (r10 == null) goto L6;
        String r4 = r10.toString();     // Catch: Throwable -> L29
    L7:
        r2[1] = r4;     // Catch: Throwable -> L29
        r2[2] = Integer.valueOf(r11);     // Catch: Throwable -> L29
        com.yy.base.logger.m.b("CocosProxyController", "gameCallApp type:%s, msgobj:%s, tag: %s", r2);     // Catch: Throwable -> L29
        m r0 = this.d.get(r9);     // Catch: Throwable -> L29
        if (r0 == null) goto L27;
        GameCallAPPMsgType.Companion r1 = GameCallAPPMsgType.Companion;     // Catch: Throwable -> L29
        if (r10.containsKey(r1.getVERSION()) == true) goto L12;
        r0.b(r9, r10, r11);     // Catch: Throwable -> L29
        monitor-exit(this);
        return true;
    L12:
        if (((Long) r10.get(r1.getVERSION())).longValue() != r1.getVERSION_NUM()) goto L27;
        Object r3 = r10.get("objectId");     // Catch: Throwable -> L29
        long r5 = 0L;     // Catch: Throwable -> L29
        if ((r3 instanceof Long) == false) goto L16;
        r5 = (Long) r3;     // Catch: Throwable -> L29
    L16:
        Object r12 = r10.get("jsondata");     // Catch: Throwable -> L29
        if ((r12 instanceof String) == false) goto L21;
        r0.d(r9, (String) r12, r11, r5);     // Catch: Throwable -> L29
        monitor-exit(this);
        return true;
    L21:
        r0.d(r9, "{}", r11, r5);     // Catch: Throwable -> L29
        monitor-exit(this);
        return true;
    L27:
        monitor-exit(this);
        return false;
    L6:
        r4 = "null";
    L29:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.service.c
    public void dK(final String r3, final Map<String, Object> r4, final int r5) {
        this.g.execute(new d(this, r3, r4, r5), 0);
    }

    @Override // com.yy.hiyo.game.service.c
    public void dv(final String r9, final int r10, final Object r11, final Long r12) {
        this.g.execute(new f(this, r11, r9, r10, r12), 0);
    }

    @Override // com.yy.hiyo.game.service.c
    public synchronized void ft(m r7) {
        monitor-enter(this);
        if (r7 != null) goto L22;
    L20:
        monitor-exit(this);
        return;
    L22:
        String[] r0 = r7.a();     // Catch: Throwable -> L17
        if (r0 == null) goto L20;
        if (r0.length <= 0) goto L20;
        int r1 = r0.length;     // Catch: Throwable -> L17
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L20;
        String r3 = r0[r2];     // Catch: Throwable -> L17
        m r4 = this.d.get(r3);     // Catch: Throwable -> L17
        if (r4 != null) goto L13;
    L15:
        this.d.put(r3, r7);     // Catch: Throwable -> L17
    L16:
        r2 = r2 + 1;
        goto L9
    L13:
        if (r4.c(r3) <= r7.c(r3)) goto L15;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.service.c
    public void kb(final String r9, final Object r10, final int r11, final Long r12) {
        this.g.execute(new c(this, r9, r10, r11, r12), 0);
    }

    @Override // com.yy.hiyo.game.service.c
    public void mF(o r6) {
        if (r6 == null) goto L10;
        String[] r0 = r6.a();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.length <= 0) goto L13;
        int r1 = r0.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        String r3 = r0[r2];
        this.f.put(r3, r6);
        r2 = r2 + 1;
        goto L8
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }

    @Override // com.yy.hiyo.game.service.c
    public void rp(o r5) {
        if (r5 == null) goto L10;
        String[] r6 = r5.a();
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.length <= 0) goto L13;
        int r0 = r6.length;
        int r1 = 0;
    L8:
        if (r1 >= r0) goto L14;
        String r2 = r6[r1];
        this.f.remove(r2);
        r1 = r1 + 1;
        goto L8
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.game.service.c
    @Deprecated
    public void uk(com.yy.appbase.service.cocosproxy.a r2) {
        if (r2 == null) goto L5;
        this.c.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.c
    public String vb(String r11, long r12, int r14, Vector<String> r15) {
        com.yy.appbase.service.cocosproxy.b r3 = this.a.get(Integer.valueOf(r14));
        com.yy.hiyo.game.framework.k.h("CocosProxyController", "conext =%s,seqid=%s,event=%s", new Object[]{r11, Long.valueOf(r12), Integer.valueOf(r14)});
        if (r3 != null) goto L8;
        com.yy.hiyo.game.framework.k.f("CocosProxyController", "conext =%s,seqid=%s,event=%s", new Object[]{r11, Long.valueOf(r12), Integer.valueOf(r14)});
        com.yy.base.logger.m.d("CocosProxyController", "conext =%s,seqid=%s,event=%s", new Object[]{r11, Long.valueOf(r12), Integer.valueOf(r14)});
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(this.mContext, "测试提示,请稍安勿躁，请交给开发处理，游戏事件未注册 evnet = " + r14, 0);
    L7:
        return "";
    L8:
        u.W(new b(this, r3, r11, r12, r14, r15));
        return "";
    }

    @Override // com.yy.hiyo.game.service.c
    public void vo(String r3, long r4, int r6) {
        Iterator<com.yy.appbase.service.cocosproxy.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().FD(r3, r4, r6);
        goto L4
    L6:
        this.b.remove(Integer.valueOf(r6));
    }

    public void xO(String r4, long r5, int r7, String r8, Long r9) {
        com.yy.base.logger.m.l("CocosProxyController", "appRegisteredEventCallback event = %s dataJson = %s, objectId： %s", new Object[]{Integer.valueOf(r7), r8, r9});
        HashMap r0 = new HashMap();
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(r5));
        r0.put("event", Integer.valueOf(r7));
        r0.put("objectId", r9);
        r0.put("jsonData", r8);
        this.h.c("appRegisteredEventCallback", r0, i.a);
    }

    @Override // com.yy.hiyo.game.service.c
    public void y8(String r10, long r11, CocosProxyType r13, String r14) {
        St(r10, r11, r13, r14, 0L);
    }

    @Override // com.yy.hiyo.game.service.c
    public void ym(String r12, long r13, CocosProxyType r15, Object r16, Long r17) {
        if (r15 != null) goto L4;
        return;
    L4:
        this.g.execute(new a(this, r12, r13, r15, r16, r17), 0);
    }
}
