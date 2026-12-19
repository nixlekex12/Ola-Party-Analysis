package com.yy.hiyo.game.framework.module.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.framework.core.k;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.framework.bean.SingnalStrenBean;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends k implements com.yy.appbase.service.cocosproxy.a {
    private final Set<Integer> a;
    int b;
    String c;
    com.yy.hiyo.game.service.c d;
    private final com.yy.base.event.kvo.helper.a f;
    public volatile SingnalStrenBean g;
    long h;
    PhoneStateListener i;
    public BroadcastReceiver j;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.a$a, reason: collision with other inner class name */
    class RunnableC1835a implements Runnable {
        final /* synthetic */ SingnalStrenBean a;
        final /* synthetic */ a b;

        RunnableC1835a(a r1, SingnalStrenBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.b;
            r0.d.Hb(r0.c, CocosProxyType.onNetWorkStrengthChange.getEvent(), this.a);
        }
    }

    class b extends PhoneStateListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength r7) {
            int r0 = this.a.b;
            if (r0 == 1) goto L22;
            if (r0 == 0) goto L23;
            long r1 = System.currentTimeMillis();
            a r2 = this.a;
            if ((r1 - r2.h) >= 2000) goto L9;
            return;
        L9:
            r2.h = System.currentTimeMillis();
            String[] r3 = r7.toString().split(" ");
            int r4 = 0;
            if (r3.length < 10) goto L12;
            r4 = p1.V(p1.s(r3[9]));
        L12:
            int r5 = (r7.getGsmSignalStrength() * 2) - 113;
            a r6 = this.a;
            int r8 = r6.b;
            if (r8 != 4) goto L16;
            r6.g.setNetWorkType(this.a.b);
            this.a.g.setDbm(r4);
        L20:
            super.onSignalStrengthsChanged(r7);
            return;
        L16:
            if (r8 != 3) goto L18;
        L17:
            r6.g.setNetWorkType(this.a.b);
            this.a.g.setDbm(r5);
            goto L20
        L18:
            if (r8 != 2) goto L20;
        L23:
            return;
        }
    }

    class c extends BroadcastReceiver {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r6, Intent r7) {
            m.o();
            if (this.a.b == 1) goto L5;
            return;
        L5:
            long r0 = System.currentTimeMillis();
            a r8 = this.a;
            if ((r0 - r8.h) >= 2000) goto L8;
            return;
        L8:
            r8.h = System.currentTimeMillis();
            this.a.g.setNetWorkType(1);
            this.a.g.setDbm(g.K(a.tO(this.a)));
        }
    }

    public a(com.yy.framework.core.m r3, com.yy.hiyo.game.service.c r4) {
        super(r3);
        this.a = new HashSet();
        this.b = g.G(this.mContext);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = new SingnalStrenBean();
        this.h = 0;
        this.i = new b(this);
        this.j = new c(this);
        this.d = r4;
    }

    static /* synthetic */ Context tO(a r0) {
        return r0.mContext;
    }

    public static void vO(Context r1, PhoneStateListener r2) {
        q1.o(r1).listen(r2, 256);
    }

    public static void xO(Context r1, PhoneStateListener r2) {
        q1.o(r1).listen(r2, 0);
    }

    @Override // com.yy.appbase.service.cocosproxy.a
    public void Af(String r1, long r2, int r4) {
        this.c = r1;
        if (r4 != CocosProxyType.onNetWorkStrengthChange.getEvent()) goto L6;
        uO(this.g);
        return;
    }

    @Override // com.yy.appbase.service.cocosproxy.a
    public void FD(String r1, long r2, int r4) {
        if (r4 != CocosProxyType.onNetWorkStrengthChange.getEvent()) goto L6;
        wO(this.g);
        return;
    }

    public void init() {
        z.i().p(com.yy.framework.core.e.p, this);
        vO(this.mContext, this.i);     // Catch: Exception -> L5
        this.mContext.registerReceiver(this.j, new IntentFilter("android.net.wifi.RSSI_CHANGED"));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("AppNotifyGameController", e);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.p) goto L6;
        this.b = g.G(this.mContext);
        return;
    }

    @KvoMethodAnnotation(name = "dbm", sourceClass = SingnalStrenBean.class, thread = 1)
    public void onSingnalStrenChanged(com.yy.base.event.kvo.b r2) {
        u.q(new RunnableC1835a(this, (SingnalStrenBean) r2.t()));
    }

    public void uO(SingnalStrenBean r4) {
        m.l("AppNotifyGameController", "bindingRoomData", new Object[0]);
        this.f.d(r4);
    }

    public void wO(SingnalStrenBean r3) {
        m.l("AppNotifyGameController", "bindingRoomData", new Object[0]);
        this.f.b(SingnalStrenBean.class.getName());
    }

    public void yO() {
        xO(this.mContext, this.i);     // Catch: Exception -> L4
        this.mContext.unregisterReceiver(this.j);     // Catch: Exception -> L4
    L6:
        z.i().t(com.yy.framework.core.e.p, this);
        this.f.a();
        return;
    L4:
        e = move-exception;
        m.e("AppNotifyGameController", e);
        goto L6
    }
}
