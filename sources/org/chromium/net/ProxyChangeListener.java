package org.chromium.net;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.base.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes10.dex */
@UsedByReflection
@JNINamespace
public class ProxyChangeListener {
    private static boolean g = true;
    private final Looper a;
    private final Handler b;
    private long c;
    private ProxyReceiver d;
    private BroadcastReceiver e;
    private b f;

    @UsedByReflection
    private class ProxyReceiver extends BroadcastReceiver {
        final /* synthetic */ ProxyChangeListener a;

        private ProxyReceiver(ProxyChangeListener r1) {
            this.a = r1;
        }

        /* synthetic */ ProxyReceiver(ProxyChangeListener r1, a r2) {
            this(r1);
        }

        public static /* synthetic */ void a(ProxyReceiver r0, Intent r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(Intent r2) {
            ProxyChangeListener.d(this.a, ProxyChangeListener.c(r2));
        }

        @Override // android.content.BroadcastReceiver
        @UsedByReflection
        public void onReceive(Context r2, final Intent r3) {
            if (r3.getAction().equals("android.intent.action.PROXY_CHANGE") == false) goto L6;
            ProxyChangeListener.b(this.a, new t(this, r3));
            return;
        }
    }

    static /* synthetic */ class a {
    }

    public interface b {
        void a();
    }

    interface c {
        @NativeClassQualifiedName
        void a(long r1, ProxyChangeListener r3);

        @NativeClassQualifiedName
        void b(long r1, ProxyChangeListener r3, String r4, int r5, String r6, String[] r7);
    }

    private static class d {
        public static final d e = null;
        public final String a;
        public final int b;
        public final String c;
        public final String[] d;

        static {
            e = new d("", 0, "", new String[0]);
        }

        public d(String r1, int r2, String r3, String[] r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        static /* synthetic */ d a(ProxyInfo r0) {
            return b(r0);
        }

        @TargetApi(21)
        private static d b(ProxyInfo r6) {
            String r0 = null;
            if (r6 != null) goto L5;
            return null;
        L5:
            Uri r1 = r6.getPacFileUrl();
            String r3 = r6.getHost();
            int r4 = r6.getPort();
            if (Uri.EMPTY.equals(r1) == true) goto L10;
            r0 = r1.toString();
        L10:
            return new d(r3, r4, r0, r6.getExclusionList());
        }
    }

    static {
    }

    private ProxyChangeListener() {
        Looper r0 = Looper.myLooper();
        this.a = r0;
        this.b = new Handler(r0);
    }

    public static /* synthetic */ void a(ProxyChangeListener r0, Intent r1) {
        r0.h(r1);
    }

    static /* synthetic */ void b(ProxyChangeListener r0, Runnable r1) {
        r0.l(r1);
    }

    static /* synthetic */ d c(Intent r0) {
        return f(r0);
    }

    @CalledByNative
    public static ProxyChangeListener create() {
        return new ProxyChangeListener();
    }

    static /* synthetic */ void d(ProxyChangeListener r0, d r1) {
        r0.j(r1);
    }

    private void e() {
        if (org.chromium.build.a.a == true) goto L5;
        return;
    L5:
        if (i() == false) goto L8;
        return;
    L8:
        throw new IllegalStateException("Must be called on ProxyChangeListener thread.");
    }

    private static d f(Intent r1) {
        Bundle r2 = r1.getExtras();
        if (r2 != null) goto L7;
        return null;
    L7:
        return d.a((ProxyInfo) r2.get("android.intent.extra.PROXY_INFO"));
    }

    @TargetApi(23)
    private d g(Intent r4) {
        ProxyInfo r0 = r.a((ConnectivityManager) org.chromium.base.c.d().getSystemService("connectivity"));
        if (r0 != null) goto L7;
        return d.e;
    L7:
        if (Build.VERSION.SDK_INT < 29) goto L15;
        if (r0.getHost().equals("localhost") == false) goto L15;
        if (r0.getPort() != (-1)) goto L15;
        return f(r4);
    L15:
        return d.a(r0);
    }

    @CalledByNative
    public static String getProperty(String r0) {
        return System.getProperty(r0);
    }

    private /* synthetic */ void h(Intent r1) {
        j(g(r1));
    }

    private boolean i() {
        if (this.a != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    private void j(d r14) {
        e();
        if (g == true) goto L5;
        return;
    L5:
        b r0 = this.f;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        if (this.c != 0) goto L11;
        return;
    L11:
        if (r14 == null) goto L13;
        u.c().b(this.c, this, r14.a, r14.b, r14.c, r14.d);
        return;
    L13:
        u.c().a(this.c, this);
    }

    private void k() {
        e();
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.PROXY_CHANGE");
        this.d = new ProxyReceiver(this, null);
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        Context r1 = org.chromium.base.c.d();
        BroadcastReceiver r2 = this.d;
    L6:
        r1.registerReceiver(r2, r0);
        return;
    L5:
        org.chromium.base.c.d().registerReceiver(this.d, new IntentFilter());
        this.e = new q(this);
        r1 = org.chromium.base.c.d();
        r2 = this.e;
        goto L6
    }

    private void l(Runnable r2) {
        if (i() == false) goto L5;
        r2.run();
        return;
    L5:
        this.b.post(r2);
    }

    private void m() {
        e();
        org.chromium.base.c.d().unregisterReceiver(this.d);
        if (this.e == null) goto L5;
        org.chromium.base.c.d().unregisterReceiver(this.e);
    L5:
        this.d = null;
        this.e = null;
    }

    void n(final Intent r2) {
        l(new s(this, r2));
    }

    @CalledByNative
    public void start(long r1) {
        e();
        this.c = r1;
        k();
    }

    @CalledByNative
    public void stop() {
        e();
        this.c = 0;
        m();
    }
}
