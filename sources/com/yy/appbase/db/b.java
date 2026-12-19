package com.yy.appbase.db;

import android.util.Log;
import com.yy.appbase.data.BaseCImMsgBean;
import com.yy.appbase.data.CMsgSectionBean;
import com.yy.appbase.data.ChannelMsgsBean;
import com.yy.appbase.data.ChannelMsgsBean_;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private com.yy.appbase.db.a a;
    private HashMap<String, ChannelMsgsBean> b;
    private j c;
    private final HashMap<String, a> d;
    private boolean e;

    private class a implements Runnable {
        ToMany<BaseCImMsgBean> a;
        j b;
        String c;
        final /* synthetic */ b d;

        /* JADX INFO: renamed from: com.yy.appbase.db.b$a$a, reason: collision with other inner class name */
        class RunnableC0744a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0744a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
            L6:
                th = move-exception;
                if (g.f == true) goto L21;
                m.e("ChannelMsgLocal", th);
            L10:
                HashMap r1 = b.b(this.a.d);
                monitor-enter(r1);
            L17:
                th = move-exception;
                throw th;
            L13:
                if (b.b(this.a.d) == null) goto L15;
                b.b(this.a.d).remove(this.a.c);     // Catch: Throwable -> L17
            L15:
                monitor-exit(r1);     // Catch: Throwable -> L17
                return;
            L21:
                throw new RuntimeException(th);
            L3:
                if (b.a(this.a.d) == true) goto L10;
                this.a.a.applyChangesToDb();     // Catch: Throwable -> L6
                goto L10
            }
        }

        public a(b r1, String r2, ToMany<BaseCImMsgBean> r3, j r4) {
            this.d = r1;
            this.a = r3;
            this.b = r4;
            this.c = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.execute(new RunnableC0744a(this), 0);
        }
    }

    public b(long r6) {
        this.b = new HashMap();
        this.c = u.k();
        this.d = new HashMap(5);
        this.e = false;
    L7:
        e = move-exception;
        if (g.f == false) goto L15;
        m.e("ChannelMsgLocal", e);
        l.K();
        String r1 = VersionUtils.f();
        m.d("ChannelMsgLocal", "sLastDebugVer " + l.i0 + " new ver " + r1, new Object[0]);
        m.e("ChannelMsgLocal", e);
        Log.e("ChannelMsgLocal", "init db error:", e);
        throw new RuntimeException("sLastDebugVer " + l.i0 + " new ver " + r1, e);
    L15:
        return;
    L4:
        if (this.a != null) goto L10;
        this.a = new com.yy.appbase.db.a(r6);     // Catch: Exception -> L7
        return;
    }

    static /* synthetic */ boolean a(b r0) {
        return r0.e;
    }

    static /* synthetic */ HashMap b(b r0) {
        return r0.d;
    }

    protected void c(String r2, ChannelMsgsBean r3) {
        com.yy.appbase.db.a r4 = this.a;
        if (r4 != null) goto L12;
        return;
    L12:
        io.objectbox.a r5 = r4.a(ChannelMsgsBean.class);     // Catch: Throwable -> L9
        if (r5 == null) goto L14;
        r5.o(r3);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
    }

    public void d(ChannelMsgsBean r1, int r2, BaseCImMsgBean r3) {
        r1.msgs.add(r2, r3);
    }

    public void e(ChannelMsgsBean r1, BaseCImMsgBean r2) {
        r1.msgs.add(r2);
    }

    public void f(BaseCImMsgBean r1, CMsgSectionBean r2) {
        r1.sections.add(r2);
    }

    public void g(String r5) {
        com.yy.appbase.db.a r0 = this.a;
        if (r0 != null) goto L14;
        return;
    L14:
        io.objectbox.a r1 = r0.a(ChannelMsgsBean.class);     // Catch: Throwable -> L11
        if (r1 == null) goto L16;
        ChannelMsgsBean r6 = (ChannelMsgsBean) r1.q().g(ChannelMsgsBean_.groupId, r5, QueryBuilder.StringOrder.CASE_INSENSITIVE).b().p();     // Catch: Throwable -> L11
        if (r6 == null) goto L17;
        r1.v(r6);     // Catch: Throwable -> L11
        return;
    L17:
        return;
    L16:
        return;
    L11:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
    }

    protected ChannelMsgsBean h(String r6) {
        ChannelMsgsBean r1 = null;
        if (this.a != null) goto L21;
        return null;
    L21:
        ChannelMsgsBean r0 = this.b.get(r6);     // Catch: Throwable -> L18
        if (r0 == null) goto L25;
    L16:
        if (r0 != null) goto L27;
        return null;
    L27:
        return r0;
    L25:
        io.objectbox.a r2 = this.a.a(ChannelMsgsBean.class);     // Catch: Throwable -> L14
        if (r2 == null) goto L16;
        ChannelMsgsBean r3 = (ChannelMsgsBean) r2.q().g(ChannelMsgsBean_.groupId, r6, QueryBuilder.StringOrder.CASE_INSENSITIVE).b().p();     // Catch: Throwable -> L14
        this.b.put(r6, r3);     // Catch: Throwable -> L12
        r0 = r3;
    L12:
        th = th;
        r1 = r3;
    L19:
        m.e("ChannelMsgLocal", th);
        return r1;
    L14:
        th = th;
        r1 = r0;
    L18:
        th = th;
        goto L19
    }

    public List<BaseCImMsgBean> i(ChannelMsgsBean r1, int r2, int r3) {
        return r1.msgs.subList(r2, r3);
    }

    public int j(ChannelMsgsBean r1) {
        ToMany<BaseCImMsgBean> r2 = r1.msgs;
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.size();
    }

    public int k(BaseCImMsgBean r1) {
        ToMany<CMsgSectionBean> r2 = r1.sections;
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.size();
    }

    public List<CMsgSectionBean> l(BaseCImMsgBean r2, int r3) {
        return r2.sections.subList(0, r3);
    }

    public int m(ChannelMsgsBean r1, long r2) {
        return r1.msgs.indexOfId(r2);
    }

    public void n() {
        HashMap<String, a> r0 = this.d;
        monitor-enter(r0);
        Set<String> r1 = this.d.keySet();     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (r1.size() <= 0) goto L14;
        Iterator<String> r2 = r1.iterator();     // Catch: Throwable -> L16
    L10:
        if (r2.hasNext() == false) goto L14;
        String r3 = r2.next();     // Catch: Throwable -> L16
        a r4 = this.d.get(r3);     // Catch: Throwable -> L16
        if (r4 == null) goto L10;
        u.Y(r4);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public void o(ChannelMsgsBean r1, BaseCImMsgBean r2) {
        r1.msgs.remove(r2);
    }

    public boolean p(ChannelMsgsBean r1, long r2) {
        if (r1.msgs.removeById(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void q(ChannelMsgsBean r1, int r2) {
        r1.msgs.remove(r2);
    }

    protected void r(String r1, ChannelMsgsBean r2) {
        s(r1, r2.msgs);
    }

    protected void s(String r3, ToMany<BaseCImMsgBean> r4) {
        HashMap<String, a> r0 = this.d;
        monitor-enter(r0);
        a r1 = this.d.get(r3);     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        if (r1 == null) goto L8;
        u.Y(r1);
    L8:
        a r2 = new a(this, r3, r4, this.c);
        HashMap<String, a> r5 = this.d;
        monitor-enter(r5);
        this.d.put(r3, r2);     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
        if (g.f == false) goto L15;
        long r6 = 2000;
    L16:
        u.X(r2, r6);
        return;
    L15:
        r6 = 1000;
    L18:
        th = move-exception;
        throw th;
    L21:
        th = move-exception;
        throw th;
    }

    public void t(String r3, long r4, String r6, String r7, String r8) {
        if (this.a != null) goto L15;
        return;
    L15:
        ChannelMsgsBean r5 = h(r3);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return;
    L8:
        io.objectbox.a r0 = this.a.a(ChannelMsgsBean.class);     // Catch: Throwable -> L12
        if (r0 == null) goto L17;
        r5.unreadNum = r4;     // Catch: Throwable -> L12
        r5.lastReadMsgId = r6;     // Catch: Throwable -> L12
        r5.lastMsgId = r7;     // Catch: Throwable -> L12
        r5.lastNotHiidenMsgId = r8;     // Catch: Throwable -> L12
        r0.o(r5);     // Catch: Throwable -> L12
        return;
    L17:
        return;
    L12:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
    }
}
