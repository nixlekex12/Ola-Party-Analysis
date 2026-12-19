package com.yy.hiyo.channel.service.data;

import biz.CDynamic;
import biz.CInfo;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.service.data.local.ChannelData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private final ChannelData a;
    private l b;
    private com.yy.hiyo.channel.service.request.a c;
    private List<WeakReference<y.b>> d;
    private String e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.data.a$a, reason: collision with other inner class name */
    class RunnableC1683a implements Runnable {
        final /* synthetic */ y.f a;
        final /* synthetic */ a b;

        RunnableC1683a(a r1, y.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            p r3 = new p();
            r3.a = new ArrayList(a.a(this.b).subGroupDatas);
            r3.b = new HashMap(a.a(this.b).curPluginInfos);
            this.a.b(a.b(this.b), r3, a.a(this.b).totalNumList, a.a(this.b).limitNumList, null);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ y.f a;
        final /* synthetic */ a b;

        b(a r1, y.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.f r1 = null;
            if (a.a(this.b).hasLoaded == true) goto L16;
            if (a.c(this.b) == null) goto L7;
            ChannelData r0 = a.c(this.b).e(a.b(this.b));
        L8:
            a.a(this.b).hasLoaded = true;
            if (r0 == null) goto L16;
            ArrayList<ChannelDetailInfo> r2 = r0.subGroupDatas;
            if (r2 == null) goto L16;
            if (r2.size() <= 0) goto L16;
            a.a(this.b).ver = r0.ver;
            a.a(this.b).subGroupDatas = r0.subGroupDatas;
            goto L16
        L7:
            r0 = null;
        L16:
            if (a.a(this.b).hasSyncTime <= 0) goto L24;
            long r3 = System.currentTimeMillis();
            if (r3 >= 0) goto L20;
        L23:
            a r4 = this.b;
        L25:
            r4.i(r1);
            return;
        L20:
            if (r3 < a.a(this.b).hasSyncTime) goto L23;
            if ((r3 - a.a(this.b).hasSyncTime) > 3000) goto L23;
            return;
        L24:
            r4 = this.b;
            r1 = this.a;
            goto L25
        }
    }

    class c implements com.yy.hiyo.channel.base.a.c {
        final /* synthetic */ y.f a;
        final /* synthetic */ a b;

        c(a r1, y.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.a.c
        public void a(String r7, int r8, String r9, Exception r10) {
            if (a.a(this.b).subGroupDatas != null) goto L5;
        L9:
            y.f r11 = this.a;
            if (r11 == null) goto L13;
            r11.a(a.b(this.b), r8, r9, r10);
        L13:
            if (ChannelDefine.a == true) goto L16;
            com.yy.base.logger.m.e("FTRoomGroupDataService", r10);
            return;
        L16:
            return;
        L5:
            if (a.a(this.b).subGroupDatas.size() <= 0) goto L9;
            if (this.a == null) goto L13;
            p r2 = new p();
            r2.a = new ArrayList(a.a(this.b).subGroupDatas);
            r2.b = new HashMap(a.a(this.b).curPluginInfos);
            this.a.b(a.b(this.b), r2, null, null, null);
            goto L13
        }

        @Override // com.yy.hiyo.channel.base.a.c
        public void b(List<CInfo> r15, List<CDynamic> r16, List<Integer> r17, List<Integer> r18, ThemeItemBean r19) {
            if (ChannelDefine.a == true) goto L5;
            com.yy.base.logger.m.l("FTRoomGroupDataService", a.b(this.b) + ",getTopAndSubChannelInfos success", new Object[0]);
        L5:
            if (r15 != null) goto L7;
            return;
        L7:
            if (r15.size() <= 0) goto L65;
            HashMap<String, ChannelPluginData> r2 = new HashMap();
            ArrayList<ChannelDetailInfo> r5 = new ArrayList(r15.size());
            int r6 = 0;
        L11:
            if (r6 >= r15.size()) goto L31;
            CInfo r7 = r15.get(r6);
            if (r7 == null) goto L30;
            if (p1.E(r7.cid) == true) goto L30;
            CDynamic r8 = null;
            if (r16 != null) goto L20;
        L29:
            a.d(this.b);
            r5.add(com.yy.hiyo.channel.base.a.l(r7, r8));
            goto L30
        L20:
            if (r16.size() <= 0) goto L29;
            Iterator<CDynamic> r9 = r16.iterator();
        L23:
            if (r9.hasNext() == false) goto L29;
            CDynamic r10 = r9.next();
            if (r10 == null) goto L23;
            if (p1.k(r10.cid, r7.cid) == false) goto L23;
            r8 = r10;
        L30:
            r6 = r6 + 1;
            goto L11
        L31:
            Iterator<CDynamic> r1 = r16.iterator();
        L32:
            String r11 = "";
            if (r1.hasNext() == false) goto L38;
            CDynamic r12 = r1.next();
            if (r12.current_plugin_info.__isDefaultInstance() == true) goto L32;
            String r13 = r12.cid;
            a.d(this.b);
            r2.put(r13, com.yy.hiyo.channel.base.a.f(r12.current_plugin_info, "", ""));
            goto L32
        L38:
            a.a(this.b).subGroupDatas = r5;
            a.a(this.b).curPluginInfos = r2;
            a.a(this.b).limitNumList = r18;
            a.a(this.b).totalNumList = r17;
            if (this.a == null) goto L41;
            p r14 = new p();
            r14.a = new ArrayList(a.a(this.b).subGroupDatas);
            r14.b = new HashMap(a.a(this.b).curPluginInfos);
            this.a.b(a.b(this.b), r14, r17, r18, r19);
        L41:
            a.e(this.b);
            if (ChannelDefine.a == true) goto L64;
            String r3 = a.b(this.b) + ",groupData:%s";
            Object[] r4 = new Object[1];
            if (a.a(this.b) == null) goto L46;
            r11 = a.a(this.b).toString();
        L46:
            r4[0] = r11;
            com.yy.base.logger.m.l("FTRoomGroupDataService", r3, r4);
            return;
        L64:
            return;
        }
    }

    class d implements y.f {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.f
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.f
        public void b(String r1, p r2, List<Integer> r3, List<Integer> r4, ThemeItemBean r5) {
        }
    }

    class e implements Runnable {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.a).hasSyncTime = -1;
        }
    }

    public a(String r2, com.yy.hiyo.channel.service.request.a r3, l r4) {
        this.a = new ChannelData();
        this.e = r2;
        this.b = r4;
        this.c = r3;
    }

    static /* synthetic */ ChannelData a(a r0) {
        return r0.a;
    }

    static /* synthetic */ String b(a r0) {
        return r0.e;
    }

    static /* synthetic */ l c(a r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.service.request.a d(a r0) {
        return r0.c;
    }

    static /* synthetic */ void e(a r0) {
        r0.j();
    }

    private void j() {
        List<WeakReference<y.b>> r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L33;
        l r1 = this.b;
        if (r1 == null) goto L10;
        r1.a(this.e, this.a);
    L10:
        p r2 = new p();
        r2.a = new ArrayList(this.a.subGroupDatas);
        r2.b = new HashMap(this.a.curPluginInfos);
        ChannelInfo r3 = this.a.getChannelInfo(this.e);
        ThemeItemBean r4 = new ThemeItemBean();
        if (r3 == null) goto L13;
        r4 = r3.partyTheme;
    L13:
        Iterator<WeakReference<y.b>> r5 = this.d.iterator();
    L15:
        if (r5.hasNext() == false) goto L34;
        WeakReference<y.b> r6 = r5.next();
        if (r6 == null) goto L15;
        if (r6.get() == null) goto L15;
        y.b r7 = r6.get();
        if (r7 == null) goto L15;
        String r8 = this.e;
        ChannelData r9 = this.a;
        r7.g9(r8, r2, r9.totalNumList, r9.limitNumList, r4);
        goto L15
    L34:
        return;
    }

    public synchronized void f(y.b r4) {
        monitor-enter(this);
        if (r4 != null) goto L26;
        monitor-exit(this);
        return;
    L26:
        List<WeakReference<y.b>> r0 = this.d;     // Catch: Throwable -> L23
        if (r0 != null) goto L9;
        this.d = new CopyOnWriteArrayList();     // Catch: Throwable -> L23
    L20:
        this.d.add(new WeakReference(r4));     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L9:
        Iterator<WeakReference<y.b>> r1 = r0.iterator();     // Catch: Throwable -> L23
    L11:
        if (r1.hasNext() == false) goto L20;
        WeakReference<y.b> r2 = r1.next();     // Catch: Throwable -> L23
        if (r2 == null) goto L11;
        if (r2.get() == null) goto L11;
        if (r2.get() != r4) goto L11;
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public void g(y.f r6) {
        if (this.a.hasSyncTime <= 0) goto L8;
        RunnableC1683a r0 = new RunnableC1683a(this, r6);
        if (u.O() == false) goto L7;
        r0.run();
        goto L8
    L7:
        u.W(r0);
    L8:
        u.q(new b(this, r6));
    }

    public ArrayList<ChannelDetailInfo> h() {
        return this.a.subGroupDatas;
    }

    public void i(y.f r10) {
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupDataService", this.e + ",getTopAndSubChannelInfos FromServer Ver:%s", new Object[]{Long.valueOf(this.a.ver)});
    L5:
        this.c.S(this.e, this.a.ver, new c(this, r10), false);
    }

    public void k() {
        u.X(new e(this), 1000);
    }

    public void l() {
        i(new d(this));
    }

    public void m(String r2, long r3) {
        ArrayList<ChannelDetailInfo> r4 = this.a.subGroupDatas;
        if (r4 != null) goto L5;
    L14:
        ChannelDetailInfo r5 = null;
    L15:
        if (r5 == null) goto L18;
        this.a.subGroupDatas.remove(r5);
        j();
    L18:
        if (ChannelDefine.a == true) goto L27;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "onSubGroupDisbanded:%s", new Object[]{r2});
        return;
    L27:
        return;
    L5:
        if (r4.size() <= 0) goto L14;
        Iterator<ChannelDetailInfo> r6 = this.a.subGroupDatas.iterator();
    L8:
        if (r6.hasNext() == false) goto L14;
        r5 = r6.next();
        if (r5 == null) goto L8;
        if (p1.k(r2, r5.baseInfo.gid) == false) goto L8;
        goto L15
    }

    public void n(boolean r3) {
        if (r3 == true) goto L5;
        this.a.hasSyncTime = -1;
        return;
    }

    public synchronized void o(y.b r4) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.base.utils.g.e() == true) goto L6;
    L10:
        if (r4 == null) goto L30;
        List<WeakReference<y.b>> r0 = this.d;     // Catch: Throwable -> L32
        if (r0 == null) goto L30;
        if (r0.size() <= 0) goto L30;
        Iterator<WeakReference<y.b>> r1 = this.d.iterator();     // Catch: Throwable -> L32
    L18:
        if (r1.hasNext() == false) goto L28;
        WeakReference<y.b> r2 = r1.next();     // Catch: Throwable -> L32
        if (r2 == null) goto L18;
        if (r2.get() == null) goto L18;
        if (r2.get() != r4) goto L18;
        this.d.remove(r2);     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L28:
        monitor-exit(this);
        return;
    L30:
        monitor-exit(this);
        return;
    L6:
        if (u.O() == true) goto L10;
        throw new IllegalStateException("Not in main thread!");     // Catch: Throwable -> L32
    }
}
