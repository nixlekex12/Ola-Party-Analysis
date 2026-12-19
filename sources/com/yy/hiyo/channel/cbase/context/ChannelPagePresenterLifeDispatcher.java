package com.yy.hiyo.channel.cbase.context;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.t;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPagePresenterLifeDispatcher {
    private AttachStatus a;
    private com.yy.hiyo.channel.cbase.c b;
    private t c;
    private HashMap<d, AttachStatus> d;
    private String e;

    private static final enum AttachStatus extends Enum<AttachStatus> {
        private static final /* synthetic */ AttachStatus[] $VALUES = null;
        public static final AttachStatus ATTACHED = null;
        public static final AttachStatus DETACH = null;
        public static final AttachStatus UNKNOWN = null;

        static {
            AttachStatus r0 = new AttachStatus("ATTACHED", 0);
            ATTACHED = r0;
            AttachStatus r1 = new AttachStatus("DETACH", 1);
            DETACH = r1;
            AttachStatus r3 = new AttachStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
            UNKNOWN = r3;
            $VALUES = new AttachStatus[]{r0, r1, r3};
        }

        private AttachStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static AttachStatus valueOf(String r1) {
            return (AttachStatus) Enum.valueOf(AttachStatus.class, r1);
        }

        public static AttachStatus[] values() {
            return (AttachStatus[]) $VALUES.clone();
        }
    }

    public ChannelPagePresenterLifeDispatcher() {
        this.a = AttachStatus.UNKNOWN;
        this.d = new HashMap();
        this.e = "";
        this.e = super.toString();
        m.l("FTVoiceRoom CPPLD", "new %s", new Object[]{this});
    }

    public static /* synthetic */ void a(ChannelPagePresenterLifeDispatcher r0, com.yy.hiyo.mvp.base.e r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(com.yy.hiyo.mvp.base.e r2) {
        if ((r2 instanceof d) == false) goto L6;
        g((d) r2);
        return;
    }

    private void c(d r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.d.get(r5) != null) goto L7;
        boolean r0 = true;
    L8:
        this.d.put(r5, AttachStatus.ATTACHED);
        r5.Fc(this.b, !r0);
        return;
    L7:
        r0 = false;
        goto L8
    }

    private void g(d r2) {
        if (this.b == null) goto L6;
        c(r2);
        return;
    }

    public void d() {
        m.l("FTVoiceRoom CPPLD", "onDestroy %s", new Object[]{this});
        this.d.clear();
    }

    public void e(com.yy.hiyo.channel.cbase.c r6) {
        m.l("FTVoiceRoom CPPLD", "onPageAttach %s, from %s", new Object[]{this, this.a});
        AttachStatus r0 = this.a;
        AttachStatus r4 = AttachStatus.ATTACHED;
        if (r0 == r4) goto L10;
        m.l("FTVoiceRoom CPPLD", "onPageAttach %s", new Object[]{r6});
        this.b = r6;
        this.a = r4;
        Iterator<com.yy.hiyo.mvp.base.e> r7 = this.c.g().iterator();
    L6:
        if (r7.hasNext() == false) goto L16;
        com.yy.hiyo.mvp.base.e r1 = r7.next();
        if ((r1 instanceof d) == false) goto L6;
        c((d) r1);
        goto L6
    L16:
        return;
    }

    void f(com.yy.hiyo.channel.cbase.c r6) {
        m.l("FTVoiceRoom CPPLD", "onPageDetach %s, from %s", new Object[]{this, this.a});
        AttachStatus r0 = this.a;
        AttachStatus r4 = AttachStatus.DETACH;
        if (r0 != r4) goto L5;
        return;
    L5:
        if (g.f == false) goto L7;
        m.l("FTVoiceRoom CPPLD", "onPageDetach %s", new Object[]{r6});
    L7:
        this.a = r4;
        Iterator<com.yy.hiyo.mvp.base.e> r1 = this.c.g().iterator();
    L9:
        if (r1.hasNext() == false) goto L19;
        com.yy.hiyo.mvp.base.e r2 = r1.next();
        if ((r2 instanceof d) == false) goto L9;
        boolean r3 = g.a;
        d r5 = (d) r2;
        this.d.put(r5, AttachStatus.DETACH);
        r5.la(r6);
        goto L9
    }

    void h(t r2) {
        this.c = r2;
        r2.c(new a(this));
    }

    public String toString() {
        return this.e;
    }
}
