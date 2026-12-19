package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.xiaomi.channel.commonutils.android.MIPushProvider;
import com.xiaomi.channel.commonutils.android.Region;
import com.xiaomi.push.cl;
import com.xiaomi.push.cx;
import com.xiaomi.push.cz;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ee;
import com.xiaomi.push.ej;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class XMPushService extends Service implements com.xiaomi.push.bv {
    private static boolean b;
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f629a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentObserver f630a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Messenger f631a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bp f632a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bt f633a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bu f634a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bx f635a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f636a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private f f637a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k f638a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private r f639a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private t f640a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ax f641a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bi f642a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.j f643a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.o f644a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Class f645a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<n> f646a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Collection<ak> f647a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f648a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f649b;

    private class a extends BroadcastReceiver {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final Object f650a;

        private a(XMPushService r1) {
            this.a = r1;
            this.f650a = new Object();
        }

        /* synthetic */ a(XMPushService r1, bx r2) {
            this(r1);
        }

        private void a() {
            if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
            return;
        L6:
            Object r0 = this.f650a;
            monitor-enter(r0);
            this.f650a.notifyAll();     // Catch: Throwable -> L10 Exception -> L12
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L12:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] notify lock. " + e);     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }

        private void a(long r3) {
            if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
            return;
        L6:
            Object r0 = this.f650a;
            monitor-enter(r0);
            this.f650a.wait(r3);     // Catch: Throwable -> L10 InterruptedException -> L12
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        L12:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] interrupt from waiting state. " + e);     // Catch: Throwable -> L10
            goto L14
        }

        static /* synthetic */ void a(a r0) {
            r0.a();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r6, Intent r7) {
            long r0 = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (bd.q.equals(r7.getAction()) == true) goto L5;
            com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] cancel the old ping timer");
            com.xiaomi.push.bc.a();
            return;
        L5:
            if (TextUtils.equals(r6.getPackageName(), r7.getPackage()) == false) goto L14;
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
            Intent r8 = new Intent(r6, XMPushService.class);     // Catch: Throwable -> L11
            r8.putExtra("time_stamp", System.currentTimeMillis());     // Catch: Throwable -> L11
            r8.setAction("com.xiaomi.push.timer");     // Catch: Throwable -> L11
            ServiceClient.getInstance(r6).startServiceSafely(r8);     // Catch: Throwable -> L11
            a(3000);     // Catch: Throwable -> L11
            com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - r0));     // Catch: Throwable -> L11
            return;
        L16:
            return;
        }
    }

    class b extends j {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f651a;

        public b(XMPushService r1, az.b r2) {
            this.a = r1;
            super(9);
            this.f651a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind the client. " + this.f651a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
        L14:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.d("Meet error when trying to bind. " + e);
            this.a.a(10, e);
            return;
        L3:
            if (this.a.m615d() == true) goto L5;
            com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");     // Catch: Exception -> L14 Throwable -> L17
            return;
        L5:
            az r0 = az.a();     // Catch: Exception -> L14 Throwable -> L17
            az.b r1 = this.f651a;     // Catch: Exception -> L14 Throwable -> L17
            az.b r2 = r0.a(r1.g, r1.f712b);     // Catch: Exception -> L14 Throwable -> L17
            if (r2 != null) goto L10;
            String r3 = "ignore bind because the channel " + this.f651a.g + " is removed ";     // Catch: Exception -> L14 Throwable -> L17
        L8:
            com.xiaomi.channel.commonutils.logger.b.m189a(r3);     // Catch: Exception -> L14 Throwable -> L17
            return;
        L10:
            if (r2.f707a != az.c.a) goto L12;
            r2.a(az.c.b, 0, 0, null, null);     // Catch: Exception -> L14 Throwable -> L17
            XMPushService.a(this.a).a(r2);     // Catch: Exception -> L14 Throwable -> L17
            return;
        L12:
            r3 = "trying duplicate bind, ingore! " + r2.f707a;     // Catch: Exception -> L14 Throwable -> L17
            goto L8
        }
    }

    static class c extends j {
        private final az.b a;

        public c(az.b r2) {
            super(12);
            this.a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind time out. chid=" + this.a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            this.a.a(az.c.a, 1, 21, null, null);
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof c) == true) goto L7;
            return false;
        L7:
            return TextUtils.equals(((c) r2).a.g, this.a.g);
        }

        public int hashCode() {
            return this.a.g.hashCode();
        }
    }

    class d extends j {
        private com.xiaomi.push.bi a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final /* synthetic */ XMPushService f652a;

        public d(XMPushService r1, com.xiaomi.push.bi r2) {
            this.f652a = r1;
            super(8);
            this.a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            XMPushService.m595a(this.f652a).a(this.a);
        }
    }

    public class e extends j {
        final /* synthetic */ XMPushService a;

        e(XMPushService r1) {
            this.a = r1;
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            if (this.a.m613b() == false) goto L7;
            XMPushService r0 = this.a;
            if (XMPushService.a(r0, r0.getApplicationContext()) == false) goto L7;
            XMPushService.c(this.a);
            return;
        L7:
            com.xiaomi.channel.commonutils.logger.b.m189a("should not connect. quit the job.");
        }
    }

    class f extends BroadcastReceiver {
        final /* synthetic */ XMPushService a;

        f(XMPushService r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            com.xiaomi.channel.commonutils.logger.b.m189a("network changed, " + com.xiaomi.channel.commonutils.android.f.a(r3));
            this.a.onStart(r3, 1);
        }
    }

    public class g extends j {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Exception f653a;
        public int b;

        g(XMPushService r1, int r2, Exception r3) {
            this.a = r1;
            super(2);
            this.b = r2;
            this.f653a = r3;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            this.a.a(this.b, this.f653a);
        }
    }

    class h extends j {
        final /* synthetic */ XMPushService a;

        h(XMPushService r1) {
            this.a = r1;
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            XMPushService.b(this.a);
        }
    }

    class i extends j {
        private Intent a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final /* synthetic */ XMPushService f654a;

        public i(XMPushService r1, Intent r2) {
            this.f654a = r1;
            super(15);
            this.a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Handle intent action = " + this.a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            XMPushService.a(this.f654a, this.a);
        }
    }

    public static abstract class j extends com.xiaomi.push.service.o.b {
        public j(int r1) {
            super(r1);
        }

        public abstract String a();

        /* JADX INFO: renamed from: a */
        public abstract void mo422a();

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a;
            if (r0 != 4) goto L5;
        L7:
            mo422a();
            return;
        L5:
            if (r0 == 8) goto L7;
            com.xiaomi.channel.commonutils.logger.b.m190a(com.xiaomi.channel.commonutils.logger.a.a, a());
            goto L7
        }
    }

    class k extends BroadcastReceiver {
        final /* synthetic */ XMPushService a;

        k(XMPushService r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            com.xiaomi.channel.commonutils.logger.b.m189a("[HB] hold short heartbeat, " + com.xiaomi.channel.commonutils.android.f.a(r3));
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.getExtras() == null) goto L9;
            this.a.onStart(r3, 1);
            return;
        }
    }

    class l extends j {
        final /* synthetic */ XMPushService a;

        public l(XMPushService r1) {
            this.a = r1;
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            XMPushService.m596a(this.a).m684a();
        }
    }

    class m extends j {
        private com.xiaomi.push.cj a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final /* synthetic */ XMPushService f655a;

        public m(XMPushService r1, com.xiaomi.push.cj r2) {
            this.f655a = r1;
            super(8);
            this.a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            XMPushService.m595a(this.f655a).a(this.a);
        }
    }

    public interface n {
        /* JADX INFO: renamed from: a */
        void mo672a();
    }

    class o extends j {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f656a;

        public o(XMPushService r1, boolean r2) {
            this.a = r1;
            super(4);
            this.f656a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            if (this.a.m615d() == false) goto L11;
            XMPushService.a(this.a).b(this.f656a);     // Catch: com.xiaomi.push.cd -> L6
            return;
        L6:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
            return;
        }
    }

    class p extends j {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f657a;

        public p(XMPushService r1, az.b r2) {
            this.a = r1;
            super(4);
            this.f657a = r2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "rebind the client. " + this.f657a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            this.f657a.a(az.c.a, 1, 16, null, null);     // Catch: com.xiaomi.push.cd -> L4
            com.xiaomi.push.bt r0 = XMPushService.a(this.a);     // Catch: com.xiaomi.push.cd -> L4
            az.b r1 = this.f657a;     // Catch: com.xiaomi.push.cd -> L4
            r0.a(r1.g, r1.f712b);     // Catch: com.xiaomi.push.cd -> L4
            XMPushService r2 = this.a;     // Catch: com.xiaomi.push.cd -> L4
            r2.a(new b(r2, this.f657a), 300);     // Catch: com.xiaomi.push.cd -> L4
            return;
        L4:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
        }
    }

    class q extends j {
        final /* synthetic */ XMPushService a;

        q(XMPushService r1) {
            this.a = r1;
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            this.a.a(11, null);
            if (this.a.m613b() == false) goto L8;
            XMPushService r0 = this.a;
            if (XMPushService.a(r0, r0.getApplicationContext()) == false) goto L9;
            XMPushService.c(this.a);
            return;
        L9:
            return;
        }
    }

    class r extends BroadcastReceiver {
        final /* synthetic */ XMPushService a;

        r(XMPushService r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            this.a.onStart(r3, 1);
        }
    }

    class s extends j {
        final /* synthetic */ XMPushService a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f658a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f659a;
        int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f660b;

        public s(XMPushService r1, az.b r2, int r3, String r4, String r5) {
            this.a = r1;
            super(9);
            this.f658a = r2;
            this.b = r3;
            this.f659a = r4;
            this.f660b = r5;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "unbind the channel. " + this.f658a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo422a() {
            if (this.f658a.f707a != az.c.a) goto L5;
        L10:
            this.f658a.a(az.c.a, this.b, 0, this.f660b, this.f659a);
            return;
        L5:
            if (XMPushService.a(this.a) == null) goto L10;
            com.xiaomi.push.bt r0 = XMPushService.a(this.a);     // Catch: com.xiaomi.push.cd -> L8
            az.b r1 = this.f658a;     // Catch: com.xiaomi.push.cd -> L8
            r0.a(r1.g, r1.f712b);     // Catch: com.xiaomi.push.cd -> L8
        L8:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
            goto L10
        }
    }

    class t extends BroadcastReceiver {
        final /* synthetic */ XMPushService a;

        t(XMPushService r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (XMPushService.m601b(this.a) == true) goto L5;
            XMPushService.a(this.a, true);
        L5:
            com.xiaomi.channel.commonutils.logger.b.m189a("[HB] wifi changed, " + com.xiaomi.channel.commonutils.android.f.a(r4));
            this.a.onStart(r4, 1);
        }
    }

    static {
    }

    public XMPushService() {
        this.f645a = XMJobService.class;
        this.f647a = Collections.synchronizedCollection(new ArrayList());
        this.f646a = new ArrayList();
        this.f635a = new bx(this);
    }

    static /* synthetic */ com.xiaomi.push.bt a(XMPushService r0) {
        return r0.f633a;
    }

    static /* synthetic */ com.xiaomi.push.bt a(XMPushService r0, com.xiaomi.push.bt r1) {
        r0.f633a = r1;
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ com.xiaomi.push.bu m594a(XMPushService r0) {
        return r0.f634a;
    }

    private com.xiaomi.push.cj a(com.xiaomi.push.cj r4, String r5, String r6) {
        az r0 = az.a();
        List<String> r1 = r0.m653a(r5);
        if (r1.isEmpty() == false) goto L7;
        StringBuilder r7 = new StringBuilder();
        String r8 = "open channel should be called first before sending a packet, pkg=";
    L5:
        r7.append(r8);
        r7.append(r5);
    L6:
        com.xiaomi.channel.commonutils.logger.b.m189a(r7.toString());
        return null;
    L7:
        r4.o(r5);
        r5 = r4.k();
        if (TextUtils.isEmpty(r5) == false) goto L10;
        r5 = r1.get(0);
        r4.l(r5);
    L10:
        az.b r2 = r0.a(r5, r4.m());
        if (m615d() == true) goto L13;
        r7 = new StringBuilder();
        r8 = "drop a packet as the channel is not connected, chid=";
        goto L5
    L13:
        if (r2 != null) goto L15;
    L21:
        r7 = new StringBuilder();
        r8 = "drop a packet as the channel is not opened, chid=";
        goto L5
    L15:
        if (r2.f707a != az.c.c) goto L21;
        if (TextUtils.equals(r6, r2.i) == true) goto L20;
        r7 = new StringBuilder();
        r7.append("invalid session. ");
        r7.append(r6);
        goto L6
    L20:
        return r4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ ax m595a(XMPushService r0) {
        return r0.f641a;
    }

    private az.b a(String r3, Intent r4) {
        String r0 = r4.getStringExtra(bd.r);
        az.b r5 = az.a().a(r3, r0);
        if (r5 != null) goto L5;
        r5 = new az.b(this);
    L5:
        r5.g = r4.getStringExtra(bd.u);
        r5.f712b = r4.getStringExtra(bd.r);
        r5.c = r4.getStringExtra(bd.w);
        r5.f709a = r4.getStringExtra(bd.C);
        r5.e = r4.getStringExtra(bd.A);
        r5.f = r4.getStringExtra(bd.B);
        r5.f711a = r4.getBooleanExtra(bd.z, false);
        r5.h = r4.getStringExtra(bd.y);
        r5.i = r4.getStringExtra(bd.G);
        r5.d = r4.getStringExtra(bd.x);
        r5.f708a = this.f643a;
        r5.a((Messenger) r4.getParcelableExtra(bd.K));
        r5.f701a = getApplicationContext();
        az.a().a(r5);
        return r5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ com.xiaomi.push.service.o m596a(XMPushService r0) {
        return r0.f644a;
    }

    private String a() {
        String r0 = com.xiaomi.channel.commonutils.android.f.m177a("ro.miui.region");
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        return com.xiaomi.channel.commonutils.android.f.m177a("ro.product.locale.region");
    }

    private void a(BroadcastReceiver r1) {
        if (r1 == null) goto L10;
        unregisterReceiver(r1);     // Catch: IllegalArgumentException -> L5
        return;
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    }

    private void a(Intent r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        Bundle r3 = r2.getExtras();
        if (r3 == null) goto L8;
        String r4 = r3.getString("digest");
        com.xiaomi.push.service.n.a(getApplicationContext()).m680a(r4);
        return;
    }

    private void a(Intent r5, int r6) {
        byte[] r0 = r5.getByteArrayExtra("mipush_payload");
        boolean r7 = r5.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        dt r1 = new dt();
        ee.a(r1, r0);     // Catch: ej -> L5
        com.xiaomi.push.o.a(getApplicationContext()).a(new com.xiaomi.push.service.b(r1, new WeakReference(this), r7), r6);     // Catch: ej -> L5
        return;
    L5:
        com.xiaomi.channel.commonutils.logger.b.d("aw_ping : send help app ping  error");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ void m597a(XMPushService r0) {
        r0.e();
    }

    static /* synthetic */ void a(XMPushService r0, Intent r1) {
        r0.d(r1);
    }

    private void a(com.xiaomi.push.service.a r4) {
        if (r4 != null) goto L4;
    L19:
        String r5 = "no need to check country code";
    L20:
        com.xiaomi.channel.commonutils.logger.b.b(r5);
        return;
    L4:
        if (TextUtils.isEmpty(r4.b()) == false) goto L19;
        if (TextUtils.isEmpty(r4.a()) == true) goto L19;
        if ("com.xiaomi.xmsf".equals(getPackageName()) == false) goto L10;
        String r0 = a();
    L12:
        if (TextUtils.isEmpty(r0) == true) goto L18;
        String r1 = com.xiaomi.channel.commonutils.android.f.b(r0);
        if (TextUtils.equals(r1, r4.a()) == false) goto L16;
        r4.b(r0);
        StringBuilder r6 = new StringBuilder();
        r6.append("update country code： ");
        r6.append(r0);
    L17:
        com.xiaomi.channel.commonutils.logger.b.m189a(r6.toString());
        return;
    L16:
        r6 = new StringBuilder();
        r6.append("not update country code, because not equals ");
        r6.append(r1);
        goto L17
    L18:
        r5 = "check no country code";
        goto L20
    L10:
        r0 = com.xiaomi.channel.commonutils.android.f.b();
        goto L12
    }

    private static void a(String r1) {
        if (Region.Global.name().equals(r1) == false) goto L7;
        com.xiaomi.push.ak.a("app.chat.global.xiaomi.net", "app.chat.global.xiaomi.net");
        String r2 = "resolver.msg.global.xiaomi.net";
        com.xiaomi.push.ak.a("resolver.msg.global.xiaomi.net", "47.241.174.254:443");
        String r0 = "47.241.56.51:443";
    L5:
        com.xiaomi.push.ak.a(r2, r0);
        return;
    L7:
        if (Region.Europe.name().equals(r1) == false) goto L10;
        com.xiaomi.push.ak.a("fr.app.chat.global.xiaomi.net", "fr.app.chat.global.xiaomi.net");
        r2 = "fr.resolver.msg.global.xiaomi.net";
        r0 = "fr-resolver-msg-global-xiaomi-n-916220403.eu-central-1.elb.amazonaws.com";
        goto L5
    L10:
        if (Region.Russia.name().equals(r1) == false) goto L13;
        com.xiaomi.push.ak.a("ru.app.chat.global.xiaomi.net", "ru.app.chat.global.xiaomi.net");
        r2 = "ru.resolver.msg.global.xiaomi.net";
        r0 = "107.155.52.31:443";
        goto L5
    L13:
        if (Region.India.name().equals(r1) == false) goto L16;
        com.xiaomi.push.ak.a("idmb.app.chat.global.xiaomi.net", "idmb.app.chat.global.xiaomi.net");
        r2 = "mb.resolver.msg.global.xiaomi.net";
        r0 = "resolver-msg-xiaomi-net-665721575.ap-south-1.elb.amazonaws.com";
        goto L5
    }

    private void a(String r9, int r10) {
        Collection<az.b> r0 = az.a().m652a(r9);
        if (r0 == null) goto L10;
        Iterator<az.b> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        az.b r4 = r1.next();
        if (r4 == null) goto L6;
        a(new s(this, r4, r10, null, null));
    L10:
        az.a().m655a(r9);
    }

    private boolean a(Context r6) {
        com.xiaomi.push.u.a();     // Catch: Exception -> L15
        int r2 = 100;
    L5:
        if (r2 <= 0) goto L12;
        if (com.xiaomi.push.y.b(r6) == true) goto L8;
        Thread.sleep(100);     // Catch: Exception -> L14
    L11:
        r2 = r2 - 1;
        goto L5
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("network connectivity ok.");
        return true;
    L12:
        return false;
    L24:
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ boolean m598a(XMPushService r0) {
        return r0.m604h();
    }

    static /* synthetic */ boolean a(XMPushService r0, Context r1) {
        return r0.a(r1);
    }

    static /* synthetic */ boolean a(XMPushService r0, boolean r1) {
        r0.f648a = r1;
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m599a(String r6, Intent r7) {
        az.b r0 = az.a().a(r6, r7.getStringExtra(bd.r));
        boolean r2 = false;
        if (r0 == null) goto L14;
        if (r6 == null) goto L14;
        String r3 = r7.getStringExtra(bd.G);
        String r8 = r7.getStringExtra(bd.y);
        if (TextUtils.isEmpty(r0.i) == true) goto L11;
        if (TextUtils.equals(r3, r0.i) == true) goto L11;
        com.xiaomi.channel.commonutils.logger.b.m189a("session changed. old session=" + r0.i + ", new session=" + r3 + " chid = " + r6);
        r2 = true;
    L11:
        if (r8.equals(r0.h) == true) goto L17;
        com.xiaomi.channel.commonutils.logger.b.m189a("security changed. chid = " + r6 + " sechash = " + com.xiaomi.push.ac.a(r8));
        return true;
    L17:
        return r2;
    L14:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int[] m600a() {
        if (TextUtils.isEmpty("") == true) goto L19;
        String[] r0 = "".split(",");
        if (r0 == null) goto L19;
        if (r0.length < 2) goto L19;
        int[] r1 = new int[2];
        r1[0] = Integer.valueOf(r0[0]).intValue();     // Catch: NumberFormatException -> L17
        int r2 = Integer.valueOf(r0[1]).intValue();     // Catch: NumberFormatException -> L17
        r1[1] = r2;     // Catch: NumberFormatException -> L17
        int r3 = r1[0];     // Catch: NumberFormatException -> L17
        if (r3 < 0) goto L19;
        if (r3 > 23) goto L19;
        if (r2 < 0) goto L19;
        if (r2 > 23) goto L19;
        if (r3 == r2) goto L19;
        return r1;
    L17:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: " + e);
    L19:
        return null;
    }

    private String b() {
        com.xiaomi.push.u.a();
        long r0 = SystemClock.elapsedRealtime();
        Object r2 = new Object();
        String r4 = null;
        if ("com.xiaomi.xmsf".equals(getPackageName()) == false) goto L21;
        bf r3 = bf.a(this);
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (r3.a() != 0) goto L21;
    L10:
        if (TextUtils.isEmpty(r4) == false) goto L23;
        r4 = a();
    L23:
        monitor-enter(r2);     // Catch: InterruptedException -> L20
        r2.wait(100);     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;     // Catch: InterruptedException -> L20
    L21:
        com.xiaomi.channel.commonutils.logger.b.m189a("wait countryCode :" + r4 + " cost = " + (SystemClock.elapsedRealtime() - r0));
        return r4;
    }

    private void b(Intent r11) {
        String r0 = r11.getStringExtra(bd.C);
        String r1 = r11.getStringExtra(bd.G);
        Bundle r2 = r11.getBundleExtra("ext_packet");
        az r3 = az.a();
        com.xiaomi.push.bi r4 = null;
        if (r2 == null) goto L8;
        com.xiaomi.push.ci r12 = (com.xiaomi.push.ci) a(new com.xiaomi.push.ci(r2), r0, r1);
        if (r12 != null) goto L7;
        return;
    L7:
        r4 = com.xiaomi.push.bi.a(r12, r3.a(r12.k(), r12.m()).h);
    L23:
        if (r4 == null) goto L30;
        c(new bl(this, r4));
        return;
    L30:
        return;
    L8:
        byte[] r5 = r11.getByteArrayExtra("ext_raw_packet");
        if (r5 == null) goto L23;
        long r6 = Long.parseLong(r11.getStringExtra(bd.r));     // Catch: NumberFormatException -> L12
    L13:
        String r7 = r11.getStringExtra(bd.s);
        String r8 = r11.getStringExtra(bd.t);
        String r9 = r11.getStringExtra("ext_chid");
        az.b r10 = r3.a(r9, String.valueOf(r6));
        if (r10 == null) goto L23;
        com.xiaomi.push.bi r13 = new com.xiaomi.push.bi();
        r13.a(Integer.parseInt(r9));     // Catch: NumberFormatException -> L18
    L19:
        r13.a("SECMSG", null);
        if (TextUtils.isEmpty(r7) == false) goto L22;
        r7 = "xiaomi.com";
    L22:
        r13.a(r6, r7, r8);
        r13.a(r11.getStringExtra("ext_pkt_id"));
        r13.a(r5, r10.h);
        com.xiaomi.channel.commonutils.logger.b.m189a("send a message: chid=" + r9 + ", packetId=" + r11.getStringExtra("ext_pkt_id"));
        r4 = r13;
    L12:
        r6 = 0;
        goto L13
    }

    static /* synthetic */ void b(XMPushService r0) {
        r0.c();
    }

    private void b(boolean r2) {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L7;
        if (r2 == false) goto L8;
        com.xiaomi.push.ak.b();
        return;
    L8:
        return;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static /* synthetic */ boolean m601b(XMPushService r0) {
        return r0.f648a;
    }

    private void c() {
        com.xiaomi.push.ak.a().m271e();
        boolean r0 = m609a();
        if (m605i() == false) goto L13;
        if (r0 == false) goto L13;
        ch r1 = new ch(this, 11);
        a(r1);
        com.xiaomi.push.service.r.a(new ci(this, r1));
    L13:
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    L7:
        if (com.xiaomi.channel.commonutils.android.j.m185a() == false) goto L15;
        this.f643a.a(this);     // Catch: Exception -> L10
        return;
    }

    private void c(Intent r9) {
        String r0 = r9.getStringExtra(bd.C);
        String r1 = r9.getStringExtra(bd.G);
        Parcelable[] r2 = r9.getParcelableArrayExtra("ext_packets");
        int r3 = r2.length;
        com.xiaomi.push.ci[] r4 = new com.xiaomi.push.ci[r3];
        r9.getBooleanExtra("ext_encrypt", true);
        int r10 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r2.length) goto L9;
        com.xiaomi.push.ci r6 = new com.xiaomi.push.ci((Bundle) r2[r5]);
        r4[r5] = r6;
        com.xiaomi.push.ci r7 = (com.xiaomi.push.ci) a(r6, r0, r1);
        r4[r5] = r7;
        if (r7 == null) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return;
    L9:
        az r8 = az.a();
        com.xiaomi.push.bi[] r11 = new com.xiaomi.push.bi[r3];
    L10:
        if (r10 >= r3) goto L12;
        com.xiaomi.push.ci r12 = r4[r10];
        r11[r10] = com.xiaomi.push.bi.a(r12, r8.a(r12.k(), r12.m()).h);
        r10 = r10 + 1;
        goto L10
    L12:
        c(new com.xiaomi.push.service.c(this, r11));
    }

    private void c(j r2) {
        this.f644a.a(r2);
    }

    static /* synthetic */ void c(XMPushService r0) {
        r0.f();
    }

    private void c(boolean r4) {
        this.f629a = SystemClock.elapsedRealtime();
        if (m615d() == true) goto L6;
    L4:
        a(true);
        return;
    L6:
        if (com.xiaomi.push.y.m704a(this) == false) goto L8;
        c(new o(this, r4));
        return;
    L8:
        c(new g(this, 17, null));
        goto L4
    }

    private void d() {
        NetworkInfo r1 = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L5
    L7:
        com.xiaomi.push.service.n.a(getApplicationContext()).a(r1);
        if (r1 == null) goto L14;
        StringBuilder r3 = new StringBuilder();
        r3.append("network changed,");
        r3.append("[type: " + r1.getTypeName() + "[" + r1.getSubtypeName() + "], state: " + r1.getState() + "/" + r1.getDetailedState());
        com.xiaomi.channel.commonutils.logger.b.m189a(r3.toString());
        NetworkInfo.State r2 = r1.getState();
        if (r2 != NetworkInfo.State.SUSPENDED) goto L12;
        return;
    L12:
        if (r2 == NetworkInfo.State.UNKNOWN) goto L32;
    L15:
        cx.m443a(this);
        this.f632a.d();
        if (com.xiaomi.push.y.m704a(this) == true) goto L18;
        a(new g(this, 2, null));
    L28:
        e();
        return;
    L18:
        if (m615d() == false) goto L23;
        if (m603g() == false) goto L23;
        c(false);
    L23:
        if (m615d() == true) goto L28;
        if (m616e() == true) goto L28;
        this.f644a.a(1);
        a(new e(this));
        goto L28
    L32:
        return;
    L14:
        com.xiaomi.channel.commonutils.logger.b.m189a("network changed, no active network");
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        r1 = null;
        goto L7
    }

    private void d(Intent r15) {
        az r0 = az.a();
        boolean r3 = true;
        boolean r4 = false;
        int r5 = 0;
        if (bd.d.equalsIgnoreCase(r15.getAction()) == false) goto L5;
    L298:
        String r1 = r15.getStringExtra(bd.u);
        if (TextUtils.isEmpty(r15.getStringExtra(bd.y)) == false) goto L302;
        String r16 = "security is empty. ignore.";
    L317:
        com.xiaomi.channel.commonutils.logger.b.m189a(r16);
        return;
    L302:
        if (TextUtils.isEmpty(r1) == true) goto L321;
        boolean r2 = m599a(r1, r15);
        az.b r7 = a(r1, r15);
        if (com.xiaomi.push.y.b(this) == true) goto L308;
        com.xiaomi.push.service.j r6 = this.f643a;
        boolean r8 = false;
        int r9 = 2;
    L306:
        r6.a(this, r7, r8, r9, null);
        return;
    L308:
        if (m615d() == true) goto L309;
    L290:
        a(true);
        return;
    L309:
        az.c r17 = r7.f707a;
        if (r17 != az.c.a) goto L312;
        j r18 = new b(this, r7);
    L51:
        c(r18);
        return;
    L312:
        if (r2 == false) goto L315;
        r18 = new p(this, r7);
        goto L51
    L315:
        if (r17 != az.c.b) goto L319;
        r16 = String.format("the client is binding. %1$s %2$s.", new Object[]{r7.g, az.b.a(r7.f712b)});
        goto L317
    L319:
        if (r17 != az.c.c) goto L398;
        r6 = this.f643a;
        r8 = true;
        r9 = 0;
        goto L306
    L398:
        return;
    L321:
        String r19 = "channel id is empty, do nothing!";
    L189:
        com.xiaomi.channel.commonutils.logger.b.d(r19);
        return;
    L5:
        if (bd.j.equalsIgnoreCase(r15.getAction()) == true) goto L298;
        if (bd.i.equalsIgnoreCase(r15.getAction()) == false) goto L20;
        String r10 = r15.getStringExtra(bd.C);
        String r11 = r15.getStringExtra(bd.u);
        String r12 = r15.getStringExtra(bd.r);
        com.xiaomi.channel.commonutils.logger.b.m189a("Service called close channel chid = " + r11 + " res = " + az.b.a(r12));
        if (TextUtils.isEmpty(r11) == false) goto L16;
        Iterator<String> r110 = r0.m653a(r10).iterator();
    L13:
        if (r110.hasNext() == false) goto L402;
        a(r110.next(), 2);
        goto L13
    L402:
        return;
    L16:
        if (TextUtils.isEmpty(r12) == false) goto L18;
        a(r11, 2);
        return;
    L18:
        a(r11, r12, 2, null, null);
        return;
    L20:
        if (bd.e.equalsIgnoreCase(r15.getAction()) == false) goto L23;
        b(r15);
        return;
    L23:
        if (bd.g.equalsIgnoreCase(r15.getAction()) == false) goto L26;
        c(r15);
        return;
    L26:
        if (bd.f.equalsIgnoreCase(r15.getAction()) == false) goto L32;
        com.xiaomi.push.cj r111 = a(new com.xiaomi.push.ch(r15.getBundleExtra("ext_packet")), r15.getStringExtra(bd.C), r15.getStringExtra(bd.G));
        if (r111 == null) goto L338;
        bl r13 = new bl(this, com.xiaomi.push.bi.a(r111, r0.a(r111.k(), r111.m()).h));
    L30:
        c(r13);
        return;
    L338:
        return;
    L32:
        if (bd.h.equalsIgnoreCase(r15.getAction()) == false) goto L37;
        com.xiaomi.push.cj r112 = a(new cl(r15.getBundleExtra("ext_packet")), r15.getStringExtra(bd.C), r15.getStringExtra(bd.G));
        if (r112 == null) goto L340;
        r13 = new bl(this, com.xiaomi.push.bi.a(r112, r0.a(r112.k(), r112.m()).h));
        goto L30
    L340:
        return;
    L37:
        if (bd.k.equals(r15.getAction()) == false) goto L52;
        String r14 = r15.getStringExtra(bd.u);
        String r20 = r15.getStringExtra(bd.r);
        if (r14 == null) goto L341;
        com.xiaomi.channel.commonutils.logger.b.m189a("request reset connection from chid = " + r14);
        az.b r21 = az.a().a(r14, r20);
        if (r21 != null) goto L43;
        return;
    L43:
        if (r21.h.equals(r15.getStringExtra(bd.y)) == true) goto L45;
        return;
    L45:
        if (r21.f707a != az.c.c) goto L344;
        com.xiaomi.push.bt r113 = m606a();
        if (r113 != null) goto L49;
    L50:
        r18 = new q(this);
        goto L51
    L49:
        if (r113.a(SystemClock.elapsedRealtime() - 15000) == false) goto L50;
        return;
    L344:
        return;
    L341:
        return;
    L52:
        String r22 = null;
        az.b r23 = null;
        r23 = null;
        r22 = null;
        if (bd.l.equals(r15.getAction()) == false) goto L78;
        String r24 = r15.getStringExtra(bd.C);
        List<String> r25 = r0.m653a(r24);
        if (r25.isEmpty() == false) goto L59;
        String r114 = "open channel should be called first before update info, pkg=" + r24;
    L57:
        com.xiaomi.channel.commonutils.logger.b.m189a(r114);
        return;
    L59:
        String r26 = r15.getStringExtra(bd.u);
        String r27 = r15.getStringExtra(bd.r);
        if (TextUtils.isEmpty(r26) == false) goto L63;
        r26 = r25.get(0);
    L63:
        if (TextUtils.isEmpty(r27) == false) goto L69;
        Collection<az.b> r28 = r0.m652a(r26);
        if (r28 != null) goto L67;
    L70:
        if (r23 != null) goto L72;
        return;
    L72:
        if (r15.hasExtra(bd.A) == false) goto L75;
        r23.e = r15.getStringExtra(bd.A);
    L75:
        if (r15.hasExtra(bd.B) == false) goto L348;
        r23.f = r15.getStringExtra(bd.B);
        return;
    L348:
        return;
    L67:
        if (r28.isEmpty() == true) goto L70;
        r23 = r28.iterator().next();
        goto L70
    L69:
        r23 = r0.a(r26, r27);
        goto L70
    L78:
        if ("android.intent.action.SCREEN_ON".equals(r15.getAction()) == true) goto L283;
        if ("android.intent.action.SCREEN_OFF".equals(r15.getAction()) == true) goto L283;
        if ("com.xiaomi.mipush.REGISTER_APP".equals(r15.getAction()) == false) goto L97;
        if (bf.a(getApplicationContext()).m660a() == true) goto L87;
    L89:
        byte[] r29 = r15.getByteArrayExtra("mipush_payload");
        String r30 = r15.getStringExtra("mipush_app_package");
        boolean r31 = r15.getBooleanExtra("mipush_region_change", false);
        boolean r32 = r15.getBooleanExtra("mipush_env_chanage", false);
        int r33 = r15.getIntExtra("mipush_env_type", 1);
        com.xiaomi.push.service.s.a(this).d(r30);
        if (r31 == true) goto L93;
        if (r32 == true) goto L93;
    L95:
        a(r29, r30);
        return;
    L93:
        if ("com.xiaomi.xmsf".equals(getPackageName()) == true) goto L95;
        r18 = new cj(this, 14, r33, r31, r30, r29);
        goto L51
    L87:
        if (bf.a(getApplicationContext()).a() != 0) goto L89;
        r114 = "register without being provisioned. " + r15.getStringExtra("mipush_app_package");
        goto L57
    L97:
        if ("com.xiaomi.mipush.SEND_MESSAGE".equals(r15.getAction()) == false) goto L99;
    L276:
        String r34 = r15.getStringExtra("mipush_app_package");
        byte[] r35 = r15.getByteArrayExtra("mipush_payload");
        boolean r36 = r15.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        if ("com.xiaomi.mipush.UNREGISTER_APP".equals(r15.getAction()) == false) goto L281;
        com.xiaomi.push.service.s.a(this).a(r34);
        if (com.xiaomi.channel.commonutils.android.f.m180a(getApplicationContext()) == false) goto L281;
        ac.a(r34);
    L281:
        a(r34, r35, r36);
        return;
    L99:
        if ("com.xiaomi.mipush.UNREGISTER_APP".equals(r15.getAction()) == true) goto L276;
        if (bg.a.equals(r15.getAction()) == false) goto L139;
        String r115 = r15.getStringExtra("uninstall_pkg_name");
        if (r115 != null) goto L106;
        return;
    L106:
        if (TextUtils.isEmpty(r115.trim()) == true) goto L334;
        PackageInfo r37 = getPackageManager().getPackageInfo(r115, 0);     // Catch: PackageManager.NameNotFoundException -> L117
        if (r37 != null) goto L111;
    L116:
        r3 = false;
        goto L119
    L111:
        if (r37.applicationInfo == null) goto L116;
        if (com.xiaomi.channel.commonutils.android.c.a(this, r37.packageName) == false) goto L116;
        com.xiaomi.channel.commonutils.logger.b.m189a("dual space's app uninstalled " + r115);     // Catch: PackageManager.NameNotFoundException -> L117
    L119:
        if ("com.xiaomi.channel".equals(r115) == true) goto L121;
    L124:
        SharedPreferences r38 = getSharedPreferences("pref_registered_pkg_names", 0);
        String r39 = r38.getString(r115, null);
        if (TextUtils.isEmpty(r39) == true) goto L351;
        if (r3 == false) goto L352;
        SharedPreferences.Editor r40 = r38.edit();
        r40.remove(r115);
        r40.commit();
        if (ag.m629b(this, r115) == false) goto L130;
        ag.m628b(this, r115);
    L130:
        ag.m623a(this, r115);
        am.a(getApplicationContext(), r115);
        if (m615d() == false) goto L353;
        if (r39 == null) goto L354;
        ad.a(this, ad.a(r115, r39));     // Catch: com.xiaomi.push.cd -> L135
        com.xiaomi.channel.commonutils.logger.b.m189a("uninstall " + r115 + " msg sent");     // Catch: com.xiaomi.push.cd -> L135
        return;
    L135:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e.getMessage());
        a(10, e);
        return;
    L354:
        return;
    L353:
        return;
    L352:
        return;
    L351:
        return;
    L121:
        if (az.a().m652a("1").isEmpty() == true) goto L124;
        if (r3 == false) goto L124;
        a("1", 0);
        r114 = "close the miliao channel as the app is uninstalled.";
        goto L57
    L334:
        return;
    L139:
        if (bg.b.equals(r15.getAction()) == false) goto L167;
        String r116 = r15.getStringExtra("data_cleared_pkg_name");
        if (TextUtils.isEmpty(r116) == false) goto L329;
        return;
    L329:
        SharedPreferences r41 = getSharedPreferences("pref_registered_pkg_names", 0);     // Catch: Throwable -> L149
        if (r41 == null) goto L153;
        r22 = r41.getString(r116, null);     // Catch: Throwable -> L147
    L147:
        th = th;
    L151:
        com.xiaomi.channel.commonutils.logger.b.m189a("Fail to get sp or appId : " + th);
    L153:
        if (TextUtils.isEmpty(r22) == true) goto L163;
        SharedPreferences.Editor r42 = r41.edit();
        r42.remove(r116);
        r42.commit();
        if (ag.m629b(this, r116) == false) goto L157;
        ag.m628b(this, r116);
    L157:
        ag.m623a(this, r116);
        if (m615d() == false) goto L163;
        ad.a(this, ad.b(r116, r22));     // Catch: com.xiaomi.push.cd -> L161
        com.xiaomi.channel.commonutils.logger.b.m189a("send app data cleared Message pkgName is : " + r116);     // Catch: com.xiaomi.push.cd -> L161
    L161:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e);
        a(10, e);
    L163:
        am.a(this, r116);
        if (com.xiaomi.channel.commonutils.android.f.m180a(getApplicationContext()) == false) goto L356;
        ac.a(r116);
        return;
    L356:
        return;
    L149:
        th = th;
        r41 = null;
        goto L151
    L167:
        if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(r15.getAction()) == false) goto L175;
        String r43 = r15.getStringExtra(bd.C);
        int r44 = r15.getIntExtra(bd.D, -2);
        if (TextUtils.isEmpty(r43) == false) goto L171;
        return;
    L171:
        if (r44 < (-1)) goto L173;
        ag.a(this, r43, r44, r15.getIntExtra(bd.E, -1));
        return;
    L173:
        ag.a(this, r43, r15.getStringExtra(bd.I), r15.getStringExtra(bd.f862J));
        return;
    L175:
        if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(r15.getAction()) == false) goto L191;
        String r45 = r15.getStringExtra(bd.C);
        String r46 = r15.getStringExtra(bd.H);
        if (r15.hasExtra(bd.F) == false) goto L179;
        int r117 = r15.getIntExtra(bd.F, 0);
        String r47 = com.xiaomi.push.ac.b(r45 + r117);
        r5 = r117;
        r3 = false;
    L181:
        if (TextUtils.isEmpty(r45) == false) goto L183;
    L188:
        r19 = "invalid notification for " + r45;
        goto L189
    L183:
        if (TextUtils.equals(r46, r47) == false) goto L188;
        if (r3 == false) goto L187;
        ag.m628b(this, r45);
        return;
    L187:
        ag.b(this, r45, r5);
        return;
    L179:
        r47 = com.xiaomi.push.ac.b(r45);
        goto L181
    L191:
        if ("com.xiaomi.mipush.DISABLE_PUSH".equals(r15.getAction()) == false) goto L199;
        String r118 = r15.getStringExtra("mipush_app_package");
        if (TextUtils.isEmpty(r118) == true) goto L196;
        com.xiaomi.push.service.s.a(this).b(r118);
    L196:
        if ("com.xiaomi.xmsf".equals(getPackageName()) == true) goto L364;
        a(19, null);
        e();
        stopSelf();
        return;
    L364:
        return;
    L199:
        if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(r15.getAction()) == false) goto L201;
    L263:
        String r119 = r15.getStringExtra("mipush_app_package");
        byte[] r120 = r15.getByteArrayExtra("mipush_payload");
        String r121 = r15.getStringExtra("mipush_app_id");
        String r122 = r15.getStringExtra("mipush_app_token");
        if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(r15.getAction()) == false) goto L267;
        com.xiaomi.push.service.s.a(this).c(r119);
    L267:
        if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(r15.getAction()) == false) goto L269;
        com.xiaomi.push.service.s.a(this).e(r119);
        com.xiaomi.push.service.s.a(this).f(r119);
    L269:
        if (r120 != null) goto L271;
        u.a(this, r119, r120, 70000003, "null payload");
        return;
    L271:
        u.b(r119, r120);
        a(new com.xiaomi.push.service.t(this, r119, r121, r122, r120));
        if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(r15.getAction()) == true) goto L274;
        return;
    L274:
        if (this.f637a != null) goto L385;
        this.f637a = new f(this);
        registerReceiver(this.f637a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        return;
    L385:
        return;
    L201:
        if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(r15.getAction()) == true) goto L263;
        if ("com.xiaomi.mipush.SEND_TINYDATA".equals(r15.getAction()) == false) goto L207;
        return;
    L207:
        if ("com.xiaomi.push.timer".equalsIgnoreCase(r15.getAction()) == false) goto L220;
        com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] Service called on timer");
        if (j() == true) goto L211;
        com.xiaomi.push.bc.a(false);
        if (m603g() == false) goto L216;
        c(false);
    L216:
        a r123 = this.f636a;
        if (r123 == null) goto L366;
        a.a(r123);
        return;
    L366:
        return;
    L211:
        if (com.xiaomi.push.bc.m369a() == false) goto L216;
        com.xiaomi.channel.commonutils.logger.b.m189a("enter falldown mode, stop alarm");
        com.xiaomi.push.bc.a();
        goto L216
    L220:
        if ("com.xiaomi.push.check_alive".equalsIgnoreCase(r15.getAction()) == false) goto L225;
        com.xiaomi.channel.commonutils.logger.b.m189a("Service called on check alive.");
        if (m603g() == false) goto L368;
        c(false);
        return;
    L368:
        return;
    L225:
        if ("com.xiaomi.mipush.thirdparty".equals(r15.getAction()) == false) goto L228;
        com.xiaomi.channel.commonutils.logger.b.m189a("on thirdpart push :" + r15.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
        com.xiaomi.push.bc.a(this, r15.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
        return;
    L228:
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r15.getAction()) == false) goto L231;
        d();
        return;
    L231:
        if ("miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(r15.getAction()) == false) goto L234;
        a(r15);
        return;
    L234:
        if ("com.xiaomi.xmsf.USE_INTELLIGENT_HB".equals(r15.getAction()) == false) goto L243;
        if (r15.getExtras() == null) goto L373;
        int r124 = r15.getExtras().getInt("effectivePeriod", 0);
        if (r124 > 0) goto L240;
        return;
    L240:
        if (r124 > 604800) goto L375;
        com.xiaomi.push.service.n.a(getApplicationContext()).a(r124);
        return;
    L375:
        return;
    L373:
        return;
    L243:
        if ("action_cr_config".equals(r15.getAction()) == false) goto L246;
        return;
    L246:
        if ("action_help_ping".equals(r15.getAction()) == false) goto L261;
        boolean r48 = r15.getBooleanExtra("extra_help_ping_switch", false);
        int r49 = r15.getIntExtra("extra_help_ping_frequency", 0);
        if (r49 < 0) goto L251;
        if (r49 >= 30) goto L251;
        com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
        r49 = 30;
    L251:
        if (r49 < 0) goto L254;
        r4 = r48;
    L254:
        com.xiaomi.channel.commonutils.logger.b.m189a("aw_ping: receive a aw_ping message. switch: " + r4 + " frequency: " + r49);
        if (r4 == false) goto L377;
        if (r49 > 0) goto L258;
        return;
    L258:
        if ("com.xiaomi.xmsf".equals(getPackageName()) == true) goto L379;
        a(r15, r49);
        return;
    L379:
        return;
    L377:
        return;
    L261:
        if (bd.n.equals(r15.getAction()) == false) goto L381;
        com.xiaomi.push.service.m.a(getApplicationContext(), r15);
        return;
    L381:
        return;
    L283:
        if ("android.intent.action.SCREEN_ON".equals(r15.getAction()) == false) goto L292;
        if (j() == true) goto L388;
        com.xiaomi.channel.commonutils.logger.b.m189a("exit falldown mode, activate alarm.");
        e();
        if (m615d() == false) goto L289;
        return;
    L289:
        if (m616e() == false) goto L290;
        return;
    L388:
        return;
    L292:
        if ("android.intent.action.SCREEN_OFF".equals(r15.getAction()) == true) goto L294;
        return;
    L294:
        if (j() == true) goto L296;
        return;
    L296:
        if (com.xiaomi.push.bc.m369a() == false) goto L394;
        com.xiaomi.channel.commonutils.logger.b.m189a("enter falldown mode, stop alarm.");
        com.xiaomi.push.bc.a();
        return;
    }

    private void d(boolean r4) {
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    L3:
        if (com.xiaomi.channel.commonutils.android.j.m185a() == false) goto L15;
        if (r4 == false) goto L8;
        sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));     // Catch: Exception -> L10
        int r0 = 0;
        ak[] r5 = (ak[]) this.f647a.toArray(new ak[0]);     // Catch: Exception -> L10
        int r1 = r5.length;     // Catch: Exception -> L10
    L6:
        if (r0 >= r1) goto L17;
        r5[r0].mo669a();     // Catch: Exception -> L10
        r0 = r0 + 1;     // Catch: Exception -> L10
        goto L6
    L17:
        return;
    L8:
        sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));     // Catch: Exception -> L10
        return;
    }

    private void e() {
        if (m613b() == true) goto L5;
        com.xiaomi.push.bc.a();
        return;
    L5:
        if (com.xiaomi.push.bc.m369a() == true) goto L9;
        com.xiaomi.push.bc.a(true);
        return;
    }

    private void f() {
        com.xiaomi.push.bt r0 = this.f633a;
        if (r0 != null) goto L5;
    L9:
        com.xiaomi.push.bt r1 = this.f633a;
        if (r1 != null) goto L12;
    L14:
        this.f634a.b(com.xiaomi.push.y.m701a(this));
        g();
        if (this.f633a != null) goto L18;
        az.a().a(this);
        d(false);
        return;
    L18:
        return;
    L12:
        if (r1.m396c() == false) goto L14;
        String r2 = "try to connect while is connected.";
    L7:
        com.xiaomi.channel.commonutils.logger.b.d(r2);
        return;
    L5:
        if (r0.m395b() == false) goto L9;
        r2 = "try to connect while connecting.";
        goto L7
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public static boolean m602f() {
        return b;
    }

    private void g() {
        this.f632a.a(this.f635a, new ca(this));     // Catch: com.xiaomi.push.cd -> L4
        this.f632a.e();     // Catch: com.xiaomi.push.cd -> L4
        this.f633a = this.f632a;     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e);
        this.f632a.b(3, e);
    }

    /* JADX INFO: renamed from: g, reason: collision with other method in class */
    private boolean m603g() {
        if ((SystemClock.elapsedRealtime() - this.f629a) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L7;
        return false;
    L7:
        return com.xiaomi.push.y.c(this);
    }

    private void h() {
    }

    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    private boolean m604h() {
        if ("com.xiaomi.xmsf".equals(getPackageName()) == true) goto L5;
        return false;
    L5:
        if (Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) != 1) goto L9;
        return true;
    L9:
        return false;
    }

    private void i() {
        ArrayList<n> r0 = this.f646a;
        monitor-enter(r0);
        this.f646a.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: i, reason: collision with other method in class */
    private boolean m605i() {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L9;
        if ("com.xiaomi.xmsf".equals(getPackageName()) == false) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("current sdk expect region is global");
        return !"China".equals(com.xiaomi.push.service.a.a(getApplicationContext()).a());
    L9:
        return !com.xiaomi.push.service.s.a(this).m699b(getPackageName());
    }

    private boolean j() {
        if (getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") == true) goto L5;
    L11:
        return false;
    L5:
        if (k() == false) goto L11;
        if (com.xiaomi.channel.commonutils.android.c.m174c(this) == true) goto L11;
        if (com.xiaomi.channel.commonutils.android.c.m173b(getApplicationContext()) == true) goto L11;
        return true;
    }

    private boolean k() {
        int r0 = Integer.valueOf(String.format("%tH", new Object[]{new Date()})).intValue();
        int r2 = this.a;
        int r4 = this.f649b;
        if (r2 <= r4) goto L7;
        if (r0 >= r2) goto L13;
        if (r0 < r4) goto L14;
    L11:
        return false;
    L14:
        return true;
    L13:
        return true;
    L7:
        if (r2 >= r4) goto L11;
        if (r0 < r2) goto L11;
        if (r0 >= r4) goto L11;
        return true;
    }

    private boolean l() {
        TextUtils.equals(getPackageName(), "com.xiaomi.xmsf");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.bt m606a() {
        return this.f633a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.j m607a() {
        return new com.xiaomi.push.service.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m608a() {
        if ((SystemClock.elapsedRealtime() - this.f629a) >= com.xiaomi.push.by.a()) goto L6;
        return;
    L6:
        if (com.xiaomi.push.y.c(this) == false) goto L9;
        c(true);
        return;
    }

    public void a(int r2) {
        this.f644a.a(r2);
    }

    public void a(int r4, Exception r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("disconnect ");
        r0.append(hashCode());
        r0.append(", ");
        com.xiaomi.push.bt r1 = this.f633a;
        if (r1 != null) goto L5;
        Integer r2 = null;
    L6:
        r0.append(r2);
        com.xiaomi.channel.commonutils.logger.b.m189a(r0.toString());
        com.xiaomi.push.bt r3 = this.f633a;
        if (r3 == null) goto L9;
        r3.b(r4, r5);
        this.f633a = null;
    L9:
        a(7);
        a(4);
        az.a().a(this, r4);
        return;
    L5:
        r2 = Integer.valueOf(r1.hashCode());
        goto L6
    }

    public void a(com.xiaomi.push.bi r2) {
        com.xiaomi.push.bt r0 = this.f633a;
        if (r0 == null) goto L7;
        r0.b(r2);
        return;
    L7:
        throw new com.xiaomi.push.cd("try send msg while connection is null.");
    }

    @Override // com.xiaomi.push.bv
    public void a(com.xiaomi.push.bt r1) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
    }

    @Override // com.xiaomi.push.bv
    public void a(com.xiaomi.push.bt r1, int r2, Exception r3) {
        if (j() == true) goto L6;
        a(false);
        return;
    }

    @Override // com.xiaomi.push.bv
    public void a(com.xiaomi.push.bt r1, Exception r2) {
        d(false);
        if (j() == true) goto L6;
        a(false);
        return;
    }

    public void a(j r3) {
        a(r3, 0);
    }

    public void a(j r2, long r3) {
        this.f644a.a(r2, r3);     // Catch: IllegalStateException -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("can't execute job err = " + e.getMessage());
    }

    public void a(n r3) {
        ArrayList<n> r0 = this.f646a;
        monitor-enter(r0);
        this.f646a.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(az.b r6) {
        if (r6 == null) goto L5;
        long r0 = r6.a();
        com.xiaomi.channel.commonutils.logger.b.m189a("schedule rebind job in " + (r0 / 1000));
        a(new b(this, r6), r0);
        return;
    }

    public void a(String r8, String r9, int r10, String r11, String r12) {
        az.b r3 = az.a().a(r8, r9);
        if (r3 == null) goto L5;
        a(new s(this, r3, r10, r12, r11));
    L5:
        az.a().m656a(r8, r9);
    }

    void a(String r3, byte[] r4, boolean r5) {
        Collection<az.b> r0 = az.a().m652a("5");
        if (r0.isEmpty() == false) goto L7;
        if (r5 == false) goto L12;
    L5:
        u.b(r3, r4);
        return;
    L12:
        return;
    L7:
        if (r0.iterator().next().f707a == az.c.c) goto L10;
        if (r5 == true) goto L5;
        return;
    L10:
        a(new by(this, 4, r3, r4));
    }

    public void a(boolean r2) {
        this.f642a.a(r2);
    }

    public void a(byte[] r11, String r12) {
        if (r11 != null) goto L5;
        u.a(this, r12, r11, 70000003, "null payload");
        com.xiaomi.channel.commonutils.logger.b.m189a("register request without payload");
        return;
    L5:
        dq r1 = new dq();
        ee.a(r1, r11);     // Catch: ej -> L15
        if (r1.f416a != cz.a) goto L13;
        du r2 = new du();     // Catch: ej -> L15
        ee.a(r2, r1.m501a());     // Catch: ej -> L11
        a(new com.xiaomi.push.service.t(this, r1.b(), r2.b(), r2.c(), r11));     // Catch: ej -> L11
    L20:
        return;
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("app register error. " + e);     // Catch: ej -> L15
        u.a(this, r12, r11, 70000003, " data action error.");     // Catch: ej -> L15
        goto L20
    L13:
        u.a(this, r12, r11, 70000003, " registration action required.");     // Catch: ej -> L15
        com.xiaomi.channel.commonutils.logger.b.m189a("register request with invalid payload");     // Catch: ej -> L15
    L15:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("app register fail. " + e);
        u.a(this, r12, r11, 70000003, " data container error.");
    }

    public void a(com.xiaomi.push.bi[] r2) {
        com.xiaomi.push.bt r0 = this.f633a;
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    L7:
        throw new com.xiaomi.push.cd("try send msg while connection is null.");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m609a() {
        com.xiaomi.push.service.a r0 = com.xiaomi.push.service.a.a(getApplicationContext());
        String r1 = "";
        boolean r2 = com.xiaomi.channel.commonutils.android.f.m179a();
        boolean r4 = false;
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L42;
        r1 = r0.a();
        com.xiaomi.channel.commonutils.logger.b.m189a("region of cache is " + r1);
        if (TextUtils.isEmpty(r1) == false) goto L18;
        String r3 = b();
        String r5 = com.xiaomi.channel.commonutils.android.f.b(r3);
        r0.a(r5);
        r0.b(r3);
        r1 = r5;
    L20:
        if (TextUtils.isEmpty(r1) == true) goto L35;
        if (Region.Global.name().equals(r1) == false) goto L25;
        com.xiaomi.push.bu.a("app.chat.global.xiaomi.net");
    L38:
        if (Region.Global.name().equals(r1) == false) goto L40;
        com.xiaomi.push.bu.a("app.chat.global.xiaomi.net");
    L40:
        b(r4);
        a(r1);
        return r2;
    L25:
        if (Region.Europe.name().equals(r1) == false) goto L29;
        String r6 = "fr.app.chat.global.xiaomi.net";
    L27:
        com.xiaomi.push.bu.a(r6);
        goto L38
    L29:
        if (Region.Russia.name().equals(r1) == false) goto L32;
        r6 = "ru.app.chat.global.xiaomi.net";
        goto L27
    L32:
        if (Region.India.name().equals(r1) == false) goto L38;
        r6 = "idmb.app.chat.global.xiaomi.net";
        goto L27
    L35:
        if ("com.xiaomi.xmsf".equals(getPackageName()) == false) goto L38;
        r1 = Region.Global.name();
        goto L38
    L18:
        a(r0);
        goto L20
    L42:
        Bundle r7 = getContentResolver().call(MIPushProvider.a(this), "getUserRegion", null, null);     // Catch: Exception -> L13
        if (r7 == null) goto L20;
        r1 = r7.getString("user_region");     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r1) == true) goto L11;
        r2 = true;
        r4 = r7.getBoolean("req_hosts");     // Catch: Exception -> L13
        String r8 = com.xiaomi.channel.commonutils.android.f.c(r1);     // Catch: Exception -> L13
        r0.a(r1);     // Catch: Exception -> L13
        r0.b(r8);     // Catch: Exception -> L13
        if (r4 == false) goto L11;
        getContentResolver().call(MIPushProvider.a(this), "reset_req_hosts", null, null);     // Catch: Exception -> L13
    L11:
        com.xiaomi.channel.commonutils.logger.b.m189a("current region is: " + r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("set region error: " + e);
        goto L20
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m610a(int r2) {
        return this.f644a.m686a(r2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public com.xiaomi.push.service.j m611b() {
        return this.f643a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    void m612b() {
        com.xiaomi.push.service.n.a(getApplicationContext()).m683d();
        Iterator r0 = new ArrayList(this.f646a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((n) r0.next()).mo672a();
        goto L4
    }

    @Override // com.xiaomi.push.bv
    public void b(com.xiaomi.push.bt r3) {
        d(true);
        this.f642a.m662a();
        if (com.xiaomi.push.bc.m369a() == false) goto L5;
    L7:
        Iterator<az.b> r4 = az.a().m651a().iterator();
    L9:
        if (r4.hasNext() == false) goto L12;
        a(new b(this, r4.next()));
        goto L9
    L12:
        if (this.f648a == false) goto L14;
        return;
    L14:
        if (com.xiaomi.channel.commonutils.android.f.m180a(getApplicationContext()) == false) goto L19;
        com.xiaomi.push.o.a(getApplicationContext()).a(new cb(this));
        return;
    L19:
        return;
    L5:
        if (j() == true) goto L7;
        com.xiaomi.channel.commonutils.logger.b.m189a("reconnection successful, reactivate alarm.");
        com.xiaomi.push.bc.a(true);
        goto L7
    }

    public void b(j r3) {
        this.f644a.a(r3.a, r3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m613b() {
        boolean r0 = com.xiaomi.push.y.m704a(this);
        if (az.a().m650a() <= 0) goto L5;
        boolean r1 = true;
    L6:
        boolean r4 = !m614c();
        boolean r5 = m605i();
        boolean r6 = !m604h();
        if (r0 == false) goto L13;
        if (r1 == false) goto L13;
        if (r4 == false) goto L13;
        if (r5 == false) goto L13;
        if (r6 == false) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == true) goto L16;
        com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r1), Boolean.valueOf(r4), Boolean.valueOf(r5), Boolean.valueOf(r6)}));
    L16:
        return r7;
    L13:
        r7 = false;
        goto L14
    L5:
        r1 = false;
        goto L6
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m614c() {
        Class<?> r1 = com.xiaomi.channel.commonutils.android.j.a(this, "miui.os.Build");     // Catch: Throwable -> L11
        Field r2 = r1.getField("IS_CM_CUSTOMIZATION_TEST");     // Catch: Throwable -> L11
        Field r3 = r1.getField("IS_CU_CUSTOMIZATION_TEST");     // Catch: Throwable -> L11
        Field r4 = r1.getField("IS_CT_CUSTOMIZATION_TEST");     // Catch: Throwable -> L11
        if (r2.getBoolean(null) == false) goto L6;
    L9:
        return true;
    L6:
        if (r3.getBoolean(null) == true) goto L9;
        if (r4.getBoolean(null) == true) goto L9;
        return false;
    L15:
        return false;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m615d() {
        com.xiaomi.push.bt r0 = this.f633a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.m396c() == false) goto L7;
        return true;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m616e() {
        com.xiaomi.push.bt r0 = this.f633a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.m395b() == false) goto L7;
        return true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return this.f631a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.channel.commonutils.android.j.a(this);
        com.xiaomi.push.service.q r0 = com.xiaomi.push.service.r.m695a(this);
        if (r0 == null) goto L6;
        com.xiaomi.push.j.a(r0.a);
    L6:
        if (com.xiaomi.channel.commonutils.android.f.m180a(getApplicationContext()) == false) goto L8;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("hb-alarm", "\u200bcom.xiaomi.push.service.XMPushService", "com.xiaomi.push.service.XMPushService#onCreate");
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.xiaomi.push.service.XMPushService").start();
        Handler r3 = new Handler(r1.getLooper());
        this.f636a = new a(this, null);
        com.xiaomi.channel.commonutils.android.g.a(this, this.f636a, new IntentFilter(bd.q), "com.xiaomi.xmsf.permission.MIPUSH_RECEIVE", r3, 4);
        b = true;
        r3.post(new cc(this));
    L8:
        this.f631a = new Messenger(new cd(this));
        be.a(this);
        ce r2 = new ce(this, null, 5222, "xiaomi.com", null);
        this.f634a = r2;
        r2.a(true);
        this.f632a = new com.xiaomi.push.bp(this, this.f634a);
        this.f643a = m607a();
        com.xiaomi.push.bc.a(this);
        this.f632a.a(this);
        this.f641a = new ax(this);
        this.f642a = new bi(this);
        new com.xiaomi.push.service.k().a();
        this.f644a = new com.xiaomi.push.service.o("Connection Controller Thread");
        az r4 = az.a();
        r4.b();
        r4.a(new cf(this));
        if (l() == false) goto L11;
        h();
    L11:
        a(new bv(this));
        if (com.xiaomi.channel.commonutils.android.f.m180a(this) == false) goto L14;
        a(new ay());
    L14:
        a(new h(this));
        this.f647a.add(bp.a(this));
        if (m605i() == false) goto L18;
        this.f637a = new f(this);
        registerReceiver(this.f637a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    L18:
        if (com.xiaomi.channel.commonutils.android.f.m180a(getApplicationContext()) == false) goto L20;
        this.f640a = new t(this);
        com.xiaomi.channel.commonutils.android.g.a(this, this.f640a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null, 2);
        k r10 = new k(this);
        this.f638a = r10;
        com.xiaomi.channel.commonutils.android.g.a(this, r10, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null, 2);
    L20:
        com.xiaomi.push.service.n.a(getApplicationContext()).m679a();
        if ("com.xiaomi.xmsf".equals(getPackageName()) == false) goto L32;
        Uri r5 = Settings.System.getUriFor("power_supersave_mode_open");
        if (r5 == null) goto L29;
        this.f630a = new cg(this, new Handler(Looper.getMainLooper()));
        getContentResolver().registerContentObserver(r5, false, this.f630a);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th.getMessage());
    L29:
        int[] r6 = m600a();
        if (r6 == null) goto L32;
        this.f639a = new r(this);
        IntentFilter r7 = new IntentFilter();
        r7.addAction("android.intent.action.SCREEN_ON");
        r7.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.f639a, r7);
        this.a = r6[0];
        this.f649b = r6[1];
        com.xiaomi.channel.commonutils.logger.b.m189a("falldown initialized: " + this.a + "," + this.f649b);
    L32:
        String r8 = "";
        if (r0 != null) goto L45;
    L42:
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.channel.commonutils.android.a.a(getApplicationContext(), getPackageName()) + ", uuid=" + r8);
        return;
    L45:
        if (TextUtils.isEmpty(r0.f776a) == true) goto L42;
        String[] r9 = r0.f776a.split("@");     // Catch: Exception -> L44
        if (r9 == null) goto L42;
        if (r9.length <= 0) goto L42;
        r8 = r9[0];     // Catch: Exception -> L44
        goto L42
    }

    @Override // android.app.Service
    public void onDestroy() {
        f r0 = this.f637a;
        if (r0 == null) goto L5;
        a(r0);
        this.f637a = null;
    L5:
        t r1 = this.f640a;
        if (r1 == null) goto L8;
        a(r1);
        this.f640a = null;
    L8:
        k r2 = this.f638a;
        if (r2 == null) goto L11;
        a(r2);
        this.f638a = null;
    L11:
        r r3 = this.f639a;
        if (r3 == null) goto L14;
        a(r3);
        this.f639a = null;
    L14:
        a r4 = this.f636a;
        if (r4 == null) goto L18;
        a(r4);
        this.f636a = null;
    L18:
        if ("com.xiaomi.xmsf".equals(getPackageName()) == true) goto L20;
    L25:
        this.f647a.clear();
        this.f644a.m687b();
        a(new bz(this, 2));
        a(new l(this));
        az.a().b();
        az.a().a(this, 15);
        az.a().m654a();
        this.f632a.b(this);
        bn.a().m667a();
        com.xiaomi.push.bc.a();
        i();
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m189a("Service destroyed");
        return;
    L20:
        if (this.f630a == null) goto L25;
        getContentResolver().unregisterContentObserver(this.f630a);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th.getMessage());
        goto L25
    }

    @Override // android.app.Service
    public void onStart(Intent r9, int r10) {
        long r0 = System.currentTimeMillis();
        if (r9 != null) goto L30;
        com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
    L6:
        if (r9 != null) goto L8;
    L23:
        long r11 = System.currentTimeMillis() - r0;
        if (r11 <= 50) goto L32;
        com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + r11 + " ms, too more times.");
        return;
    L32:
        return;
    L8:
        if (r9.getAction() == null) goto L23;
        if ("com.xiaomi.push.timer".equalsIgnoreCase(r9.getAction()) == true) goto L19;
        if ("com.xiaomi.push.check_alive".equalsIgnoreCase(r9.getAction()) == true) goto L19;
        if ("com.xiaomi.push.network_status_changed".equalsIgnoreCase(r9.getAction()) == true) goto L23;
        i r12 = new i(this, r9);
    L22:
        a(r12);
    L19:
        if (this.f644a.m685a() == false) goto L21;
        com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
        az.a().a(this, 14);
        stopSelf();
        goto L23
    L21:
        r12 = new i(this, r9);
        goto L22
    L30:
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", new Object[]{r9.getAction(), r9.getStringExtra(bd.u), r9.getStringExtra(bd.C), r9.getStringExtra("mipush_app_package")}));     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("onStart() cause error: " + th.getMessage());
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r1, int r2, int r3) {
        onStart(r1, r3);
        return 1;
    }
}
