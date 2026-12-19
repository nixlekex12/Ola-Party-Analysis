package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.z0;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.EmptyFileError;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.EtagError;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.ShaCheckError;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.UnzipError;
import com.yy.mobile.http.RequestError;
import com.yy.mobile.http.r;
import com.yy.mobile.http.s;
import com.yy.mobile.http.x;
import com.yy.mobile.http.y;
import com.yy.mobile.http.z;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public class c implements com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.d {
    private static final Comparator<l> k = null;
    private boolean a;
    private int b;
    private j c;
    private final HashMap<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a> d;
    private final ArrayList<l> e;
    private final ArrayList<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> f;
    private k g;
    private Runnable h;
    private boolean i;
    private BroadcastReceiver j;

    class a implements Comparator<l> {
        a() {
        }

        public int a(l r6, l r7) {
            if (r6 != null) goto L6;
            return -1;
        L6:
            if (r7 != null) goto L9;
            return 1;
        L9:
            if (r6.b() != r7.b()) goto L17;
            long r2 = r6.a() - r7.a();
            if (r2 != 0) goto L13;
            return 0;
        L13:
            if (r2 <= 0) goto L19;
            return 1;
        L19:
            return -1;
        L17:
            return r7.b() - r6.b();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(l r1, l r2) {
            return a(r1, r2);
        }
    }

    class b implements z {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ Object a;
            final /* synthetic */ b b;

            a(b r1, Object r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.b;
                c.b(r0.b, r0.a, this.a);
            }
        }

        b(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.http.z
        public void onResponse(Object r4) {
            if (com.yy.base.g.f == false) goto L6;
            m.l("DownloadRequestManager", "startDownload success! %s", new Object[]{this.a.getUrl()});
        L6:
            if (c.E() == false) goto L8;
            c.b(this.b, this.a, r4);
            return;
        L8:
            u.W(new a(this, r4));
        }
    }

    /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c$c, reason: collision with other inner class name */
    class C2656c implements y {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
        final /* synthetic */ c b;

        /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c$c$a */
        class a implements Runnable {
            final /* synthetic */ RequestError a;
            final /* synthetic */ C2656c b;

            a(C2656c r1, RequestError r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2656c r0 = this.b;
                c.l(r0.b, r0.a, this.a);
            }
        }

        C2656c(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.http.y
        public void a(RequestError r4) {
            Object[] r0 = new Object[2];
            r0[0] = this.a.getUrl();
            if (r4 == null) goto L5;
            String r1 = r4.toString();
        L6:
            r0[1] = r1;
            m.l("DownloadRequestManager", "startDownload url %s, error:%s ", r0);
            if (c.E() == false) goto L9;
            c.l(this.b, this.a, r4);
            return;
        L9:
            u.W(new a(this, r4));
            return;
        L5:
            r1 = "";
            goto L6
        }
    }

    class d implements s {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ r a;
            final /* synthetic */ d b;

            a(d r1, r r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.b;
                c.p(r0.b, r0.a, this.a);
            }
        }

        d(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.http.s
        public void a(r r3) {
            if (c.E() == false) goto L5;
            c.p(this.b, this.a, r3);
            return;
        L5:
            u.W(new a(this, r3));
        }
    }

    class e implements com.yy.mobile.http.f {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
        final /* synthetic */ c b;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a;
                c.q(r0.b, r0.a);
            }
        }

        e(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.http.f
        public void onCancel() {
            if (c.E() == false) goto L5;
            c.q(this.b, this.a);
            return;
        L5:
            u.W(new a(this));
        }
    }

    class f implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a i;
        final /* synthetic */ c j;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ Exception b;
            final /* synthetic */ f c;

            a(f r1, boolean r2, Exception r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == true) goto L21;
                k r0 = c.u(this.c.j);
                f r1 = this.c;
                k.i(r0, r1.i, r1.g, this.b);
                return;
            L21:
                long r2 = this.c.g.t(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.b);     // Catch: Throwable -> L11
                if (this.c.g.t(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.t) <= 0) goto L7;
            L9:
                f r3 = this.c;     // Catch: Throwable -> L11
                r3.i.n("contentlength", String.valueOf(r3.g.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.i)));     // Catch: Throwable -> L11
            L14:
                if (c.r(this.c.j).containsKey(this.c.i) == false) goto L18;
                c.r(this.c.j).remove(this.c.i);
                if (c.s(this.c.j) == null) goto L18;
                c.s(this.c.j).c(this.c.i);
            L18:
                c.t(this.c.j);
                return;
            L7:
                if (r2 <= 0) goto L9;
                this.c.i.n("netusetime", String.valueOf(r2));     // Catch: Throwable -> L11
            L11:
                th = move-exception;
                m.e("DownloadRequestManager", th);
                goto L14
            }
        }

        f(c r1, File r2, String r3, String r4, String r5, String r6, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r7, boolean r8, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a.getPath();
            boolean r5 = false;
            if (this.a.exists() == true) goto L7;
            EmptyFileError r1 = new EmptyFileError("downloaded file:" + r0 + "not existed", -6, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        L5:
            RequestError e = r1.networkLibType(this.b).realRequestHost(this.c);
            boolean r2 = false;
        L10:
            String r6 = "null";
            if (p1.k(this.d, "sha1") == false) goto L28;
            if (r2 == true) goto L14;
        L45:
            if (r2 == true) goto L47;
        L52:
            r5 = r2;
        L53:
            u.W(new a(this, r5, e));
            return;
        L47:
            if (this.h == false) goto L52;
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.m(r0, r0);     // Catch: UnzipError -> L50
        L50:
            e = e;
            goto L53
        L14:
            if (p1.E(this.f) == true) goto L45;
            String r3 = z0.f(r0);     // Catch: Exception -> L23
            if (this.f.equalsIgnoreCase(r3) == true) goto L45;
            StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L23
            r4.append("check SHA1 Hash failed, size:");     // Catch: Exception -> L23
            r4.append(this.a.length());     // Catch: Exception -> L23
            r4.append(" real hash:");     // Catch: Exception -> L23
            r4.append(this.f);     // Catch: Exception -> L23
            r4.append(" wrong hash:");     // Catch: Exception -> L23
            if (r3 == null) goto L21;
            r6 = r3;
        L21:
            r4.append(r6);     // Catch: Exception -> L23
            RequestError r7 = new ShaCheckError(r4.toString(), LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, CrashConfig.DEFAULT_MAX_NO_OF_LINES).networkLibType(this.b).realRequestHost(this.c);     // Catch: Exception -> L23
        L22:
            e = r7;
        L26:
            r2 = false;
        L23:
            e = move-exception;
            ShaCheckError r8 = new ShaCheckError("check SHA1 Hash failed: size:" + this.a.length() + " " + e.toString(), LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        L25:
            e = r8.networkLibType(this.b).realRequestHost(this.c);
            goto L26
        L28:
            if (p1.k(this.d, "md5") == false) goto L45;
            if (r2 == false) goto L45;
            if (p1.E(this.f) == true) goto L45;
            String r9 = n0.f(r0);     // Catch: Exception -> L43
            if (com.yy.base.g.f == false) goto L36;
            com.yy.base.featurelog.d.b("FTPatch", "etag = " + this.f + "   md5Key = " + r9 + " url = " + this.g.getUrl(), new Object[0]);     // Catch: Exception -> L43
        L36:
            if (this.f.equalsIgnoreCase(r9) == true) goto L45;
            StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L43
            r10.append("check Md5 Hash failed, size:");     // Catch: Exception -> L43
            r10.append(this.a.length());     // Catch: Exception -> L43
            r10.append(" real hash:");     // Catch: Exception -> L43
            r10.append(this.f);     // Catch: Exception -> L43
            r10.append(" wrong hash:");     // Catch: Exception -> L43
            if (r9 == null) goto L41;
            r6 = r9;
        L41:
            r10.append(r6);     // Catch: Exception -> L43
            r7 = new ShaCheckError(r10.toString(), LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, CrashConfig.DEFAULT_MAX_NO_OF_LINES).networkLibType(this.b).realRequestHost(this.c);     // Catch: Exception -> L43
        L43:
            e = move-exception;
            r8 = new ShaCheckError("check Md5 Hash failed: size:" + this.a.length() + " " + e.toString(), LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            goto L25
        L7:
            if (this.a.length() > 0) goto L9;
            r1 = new EmptyFileError("downloaded file:" + r0 + "size is 0", -6, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            goto L5
        L9:
            r2 = true;
            e = null;
            goto L10
        }
    }

    class g implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
        final /* synthetic */ c b;

        g(c r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.c(this.b, this.a);
        }
    }

    class h extends BroadcastReceiver {
        final /* synthetic */ c a;

        h(c r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            this.a.I();
        }
    }

    class i implements Runnable {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.f(this.a.a);
                c.t(this.a.a);
            }
        }

        i(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.e(this.a, false);
            c.f(this.a);
            c.t(this.a);
            if (c.g(this.a) == true) goto L6;
            u.X(new a(this), 3000);
            return;
        }
    }

    public interface j {
        void a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, Exception r2);

        void b(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, r r2);

        void c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1);

        void d(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1);

        void e(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, boolean r2);

        void f(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1);
    }

    private class k {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ Object[] b;
            final /* synthetic */ HashMap c;
            final /* synthetic */ boolean d;
            final /* synthetic */ Object[] f;
            final /* synthetic */ boolean g;
            final /* synthetic */ Object[] h;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a i;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a j;
            final /* synthetic */ Exception k;
            final /* synthetic */ k l;

            a(k r1, boolean r2, Object[] r3, HashMap r4, boolean r5, Object[] r6, boolean r7, Object[] r8, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r10, Exception r11) {
                this.l = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
                this.j = r10;
                this.k = r11;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == false) goto L10;
                Object r0 = this.b[0];
                if ((r0 instanceof String) == false) goto L7;
                this.c.put("fhead", (String) r0);
            L7:
                Object r1 = this.b[1];
                if ((r1 instanceof String) == false) goto L10;
                this.c.put("ftail", (String) r1);
            L10:
                String r2 = "1";
                if (this.d == false) goto L20;
                Object r3 = this.f[0];
                if ((r3 instanceof Boolean) == false) goto L20;
                HashMap r4 = this.c;
                if (((Boolean) r3).booleanValue() == false) goto L17;
                Object r5 = "1";
            L18:
                r4.put("wnet", r5);
                goto L20
            L17:
                r5 = "0";
            L20:
                if (this.g == false) goto L28;
                Object r6 = this.h[0];
                if ((r6 instanceof Boolean) == false) goto L28;
                HashMap r7 = this.c;
                if (((Boolean) r6).booleanValue() == true) goto L27;
                r2 = "0";
            L27:
                r7.put("pnet", r2);
            L28:
                k.h(this.l, this.i, this.j, this.k);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a b;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a c;
            final /* synthetic */ k d;

            class a implements Runnable {
                final /* synthetic */ boolean a;
                final /* synthetic */ b b;

                a(b r1, boolean r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.a == true) goto L5;
                    b r0 = this.b;
                    k.a(r0.d, r0.c, r0.b);
                    b r1 = this.b;
                    k.e(r1.d, r1.b, r1.c, true, 0);
                    return;
                L5:
                    if (c.r(this.b.d.a).containsKey(this.b.b) == false) goto L9;
                    c.r(this.b.d.a).remove(this.b.b);
                    if (c.s(this.b.d.a) == null) goto L9;
                    c.s(this.b.d.a).c(this.b.b);
                L9:
                    c.t(this.b.d.a);
                }
            }

            b(k r1, String r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = this.a;     // Catch: UnzipError -> L4
                com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.m(r0, r0);     // Catch: UnzipError -> L4
                boolean r1 = true;
            L5:
                u.W(new a(this, r1));
                return;
            L4:
                r1 = false;
                goto L5
            }
        }

        /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c$k$c, reason: collision with other inner class name */
        class RunnableC2657c implements Runnable {
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a a;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a b;
            final /* synthetic */ k c;

            RunnableC2657c(k r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.a(this.c, this.a, this.b);
            }
        }

        class d implements Runnable {
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a b;
            final /* synthetic */ boolean c;
            final /* synthetic */ k d;

            d(k r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r3, boolean r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.b(this.d, this.a, this.b, this.c);
            }
        }

        class e implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ String b;
            final /* synthetic */ k c;

            e(k r1, Object[] r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a[0] = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.d(this.b);
            }
        }

        class f implements Runnable {
            final /* synthetic */ HashMap a;
            final /* synthetic */ Object[] b;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a c;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a d;
            final /* synthetic */ Exception f;
            final /* synthetic */ k g;

            f(k r1, HashMap r2, Object[] r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r5, Exception r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                HashMap r0 = this.a;
                if (r0 == null) goto L7;
                Object r1 = this.b[0];
                if ((r1 instanceof String) == false) goto L7;
                r0.put("fhead", (String) r1);
            L7:
                k.c(this.g, this.c, this.d, this.f);
            }
        }

        class g implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ k b;

            g(k r1, Object[] r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a[0] = Boolean.valueOf(com.yy.base.utils.network.g.Z("www.google.com"));
            }
        }

        class h implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a b;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a c;
            final /* synthetic */ Exception d;
            final /* synthetic */ int f;
            final /* synthetic */ k g;

            h(k r1, Object[] r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4, Exception r5, int r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object r0 = this.a[0];
                if ((r0 instanceof Boolean) == true) goto L5;
                return;
            L5:
                if (((Boolean) r0).booleanValue() == false) goto L7;
                k r1 = this.g;
                com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2 = this.b;
                k.e(this.g, this.b, this.c, false, k.d(r1, r2, r2.e("crtimes")));
                return;
            L7:
                k.f(this.g, this.b, this.c, this.d, this.f + 1);
            }
        }

        class i implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ k b;

            i(k r1, Object[] r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a[0] = Boolean.valueOf(com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.h());
            }
        }

        class j implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a b;
            final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a c;
            final /* synthetic */ int d;
            final /* synthetic */ k f;

            j(k r1, Object[] r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4, int r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object r0 = this.a[0];
                if ((r0 instanceof Boolean) == true) goto L5;
                return;
            L5:
                if (((Boolean) r0).booleanValue() == false) goto L7;
                k r1 = this.f;
                com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2 = this.b;
                k.e(this.f, this.b, this.c, false, k.d(r1, r2, r2.e("crtimes")));
                return;
            L7:
                k.g(this.f, this.b, this.c, this.d + 1);
            }
        }

        /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.c$k$k, reason: collision with other inner class name */
        class RunnableC2658k implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ Object[] b;
            final /* synthetic */ File c;
            final /* synthetic */ boolean d;
            final /* synthetic */ Object[] f;
            final /* synthetic */ boolean g;
            final /* synthetic */ boolean h;
            final /* synthetic */ Object[] i;
            final /* synthetic */ k j;

            RunnableC2658k(k r1, boolean r2, Object[] r3, File r4, boolean r5, Object[] r6, boolean r7, boolean r8, Object[] r9) {
                this.j = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == false) goto L6;
                this.b[0] = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.k(this.c);
                this.b[1] = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.l(this.c);
            L6:
                if (this.d == false) goto L9;
                this.f[0] = Boolean.valueOf(true ^ com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.h());
            L9:
                if (this.g == false) goto L18;
                File r0 = this.c.getParentFile();
                if (r0 == null) goto L18;
                if (r0.mkdirs() == true) goto L18;
                if (r0.getPath() == null) goto L18;
                m.d("DownloadRequestManager", "ensureDownloadDir error:" + r0.getPath(), new Object[0]);
            L18:
                if (this.h == false) goto L21;
                this.i[0] = Boolean.valueOf(com.yy.base.utils.network.g.Z("www.google.com"));
                return;
            }
        }

        private k(c r1) {
            this.a = r1;
        }

        /* synthetic */ k(c r1, a r2) {
            this(r1);
        }

        private boolean A(Exception r2) {
            if (y(r2) == false) goto L5;
            return false;
        L5:
            if ((r2 instanceof UnzipError) == true) goto L11;
            return true;
        L11:
            return false;
        }

        private void B(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, Exception r4) {
            if (r3 != null) goto L5;
            return;
        L5:
            if (u.O() == false) goto L7;
            u.q(new RunnableC2657c(this, r2, r3));
        L8:
            c.i(this.a, r3);
            c.t(this.a);
            if (c.s(this.a) == null) goto L12;
            c.s(this.a).a(r3, r4);
            return;
        L12:
            return;
        L7:
            k(r2, r3);
            goto L8
        }

        private void C(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r11, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r12, Exception r13) {
            if (r12 != null) goto L4;
            return;
        L4:
            boolean r0 = false;
            Object r1 = r12.h().get("errorinfo");
            HashMap<String, String> r3 = null;
            if ((r1 instanceof ArrayList) == false) goto L7;
            ArrayList r2 = (ArrayList) r1;
        L9:
            if (r2 != null) goto L11;
        L19:
            HashMap<String, String> r5 = r3;
        L20:
            if (r0 == false) goto L22;
            Object[] r6 = new Object[1];
            u.t(new e(this, r6, r12.i(RemoteMessageConst.Notification.URL)), new f(this, r5, r6, r11, r12, r13));
            return;
        L22:
            B(r11, r12, r13);
            return;
        L11:
            if (r2.size() < 3) goto L19;
            r3 = (HashMap) r2.get(r2.size() - 1);
            if (J(r3) == false) goto L19;
            if (J((HashMap) r2.get(r2.size() - 2)) == false) goto L19;
            if (J((HashMap) r2.get(r2.size() - 3)) == false) goto L19;
            r5 = r3;
            r0 = true;
            goto L20
        L7:
            r2 = null;
            goto L9
        }

        private void D(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r22, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r23, Exception r24) {
            if (r22 == null) goto L34;
            if (r23 == null) goto L34;
            if (c.r(this.a).containsKey(r22) == true) goto L8;
            k r0 = this;
        L35:
            c.t(r0.a);
            return;
        L8:
            c.r(this.a).remove(r22);
            c.o(this.a, r22);
            c.f(this.a);
            E(r22, r23, r24);
            HashMap<String, String> r13 = j(r22, r23, r24);
            File r4 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.e(r22);
            if (r13 != null) goto L11;
        L13:
            boolean r14 = false;
        L14:
            if (r13 == null) goto L19;
            if (r4 == null) goto L19;
            if (p1.k("1", r13.get("nodir")) == false) goto L19;
            boolean r15 = true;
        L20:
            boolean r16 = v(r24);
            if (r13 != null) goto L23;
        L27:
            boolean r17 = false;
        L28:
            Object[] r9 = new Object[2];
            Object[] r8 = new Object[1];
            Object[] r7 = new Object[1];
            boolean r2 = r14;
            boolean r5 = r17;
            RunnableC2658k r6 = new RunnableC2658k(this, r2, r9, r4, r5, r8, r15, r16, r7);
            a r10 = new a(this, r2, r9, r13, r5, r8, r16, r7, r22, r23, r24);
            if (r15 == false) goto L31;
            long r1 = 90000;
        L32:
            u.u(r6, r10, r1);
            return;
        L31:
            r1 = 0;
            goto L32
        L23:
            if (c.g(this.a) == false) goto L27;
            if (A(r24) == false) goto L27;
            r17 = true;
        L19:
            r15 = false;
            goto L20
        L11:
            if ((r24 instanceof ShaCheckError) == false) goto L13;
            r14 = true;
        L34:
            r0 = this;
            goto L35
        }

        private void E(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r5, Exception r6) {
            File r7 = c.h(this.a, r4);
            if (r6 == null) goto L27;
            if (r7 == null) goto L28;
            StringBuilder r0 = new StringBuilder();
            r0.append("[download] url:");
            r0.append(r4.i(RemoteMessageConst.Notification.URL));
            r0.append(" error:");
            r0.append(r6.toString());
            r0.append(" context info:[");
            if (r7.exists() == false) goto L14;
            r0.append(" filesize:");
            r0.append(String.valueOf(r7.length()));
            if (r7.canWrite() == true) goto L11;
            r0.append(" file can not write");
        L11:
            if (r7.isDirectory() == false) goto L25;
            String r8 = " file is dir";
        L13:
            r0.append(r8);
        L25:
            r0.append("]");
            m.d("DownloadRequestManager", r0.toString(), new Object[0]);
            return;
        L14:
            File r9 = r7.getParentFile();
            if (r9 != null) goto L17;
        L20:
            StringBuilder r10 = new StringBuilder();
            r10.append(" parent dir:");
            if (r9 == null) goto L23;
            String r11 = r9.getPath();
        L24:
            r10.append(r11);
            r0.append(r10.toString());
            r8 = " not Existed";
            goto L13
        L23:
            r11 = "";
            goto L24
        L17:
            if (r9.exists() == false) goto L20;
            if (r9.isDirectory() == true) goto L25;
        L28:
            return;
        }

        private void F(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r10, int r11) {
            if (r11 < 10) goto L6;
            H(r9, r10, false);
            return;
        L6:
            Object[] r3 = new Object[1];
            u.u(new i(this, r3), new j(this, r3, r9, r10, r11), 60000);
        }

        private void G(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r10, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r11, Exception r12, int r13) {
            if (r13 < 10) goto L6;
            H(r10, r11, false);
            return;
        L6:
            Object[] r3 = new Object[1];
            u.u(new g(this, r3), new h(this, r3, r10, r11, r12, r13), 60000);
        }

        private void H(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r3, boolean r4) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (c.j(this.a).contains(r2) == true) goto L7;
            return;
        L7:
            c.j(this.a).remove(r2);
            if (c.s(this.a) == null) goto L10;
            c.s(this.a).e(r2, r4);
        L10:
            c.k(this.a, r2, r3, 0);
            c.t(this.a);
        }

        private void I(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r5, boolean r6, long r7) {
            if (r7 > 0) goto L6;
            H(r4, r5, r6);
        L6:
            if (c.j(this.a).contains(r4) == true) goto L8;
            return;
        L8:
            u.X(new d(this, r4, r5, r6), r7);
            c.t(this.a);
        }

        private boolean J(HashMap<String, String> r7) {
            if (r7 != null) goto L5;
            return false;
        L5:
            String r1 = r7.get("contentlength");
            if (r1 != null) goto L8;
        L40:
            return false;
        L8:
            if (r1.length() <= 0) goto L40;
            String r2 = r7.get("exc");
            if (r2 == null) goto L40;
            if (p1.k("1", r7.get("netc")) == false) goto L40;
            if (p1.k("1", r7.get("wnet")) == true) goto L40;
            String r3 = r7.get("httpcode");
            String r8 = r7.get("contenttype");
            if (r2.contains("EtagError") == false) goto L20;
        L18:
            boolean r4 = true;
        L32:
            if (r4 == false) goto L40;
            if (p1.k("text/html", r8) == false) goto L36;
            return true;
        L36:
            if (r8 == null) goto L40;
            if (r8.startsWith("text/html;") == false) goto L40;
            return true;
        L20:
            if (r2.contains("com.yy.mobile.http.ServerError") == false) goto L31;
            int r5 = -1;
            r5 = Integer.parseInt(r3);     // Catch: Exception -> L24
        L27:
            if (r5 < 400) goto L31;
            if (r5 > 599) goto L31;
        L24:
            e = move-exception;
            Log.e("DownloadRequest", " error ignore: " + e.getMessage());
        L31:
            r4 = false;
            goto L32
        }

        private void K(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9) {
            int r0 = l(r9, r9.e("crtimes"));
            com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4 = c.n(this.a, r9);
            if (r4 == null) goto L6;
            I(r9, r4, false, r0);
            return;
        }

        static /* synthetic */ void a(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
            r0.k(r1, r2);
        }

        static /* synthetic */ void b(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, boolean r3) {
            r0.H(r1, r2, r3);
        }

        static /* synthetic */ void c(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, Exception r3) {
            r0.B(r1, r2, r3);
        }

        static /* synthetic */ int d(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, int r2) {
            return r0.l(r1, r2);
        }

        static /* synthetic */ void e(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, boolean r3, long r4) {
            r0.I(r1, r2, r3, r4);
        }

        static /* synthetic */ void f(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, Exception r3, int r4) {
            r0.G(r1, r2, r3, r4);
        }

        static /* synthetic */ void g(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, int r3) {
            r0.F(r1, r2, r3);
        }

        static /* synthetic */ void h(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, Exception r3) {
            r0.p(r1, r2, r3);
        }

        static /* synthetic */ void i(k r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, Exception r3) {
            r0.D(r1, r2, r3);
        }

        private HashMap<String, String> j(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r7, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r8, Exception r9) {
            if (r7 == null) goto L57;
            if (r8 == null) goto L59;
            HashMap<String, String> r0 = new HashMap();
            Object r1 = r7.h().get("errorinfo");
            if ((r1 instanceof ArrayList) == false) goto L10;
            ArrayList r2 = (ArrayList) r1;
            if (r2.size() != 5) goto L11;
            r2.remove(0);
        L11:
            if (r9 == null) goto L18;
            if (r9.toString().length() <= 250) goto L15;
            String r3 = r9.toString().substring(0, 250);
        L16:
            r0.put("exc", r3);
            goto L18
        L15:
            r3 = r9.toString();
        L18:
            if (y(r9) == false) goto L22;
            r2.add(r0);
            return r0;
        L22:
            if ((r9 instanceof UnzipError) == false) goto L24;
        L27:
            File r10 = c.h(this.a, r7);
            if (r10 != null) goto L30;
        L32:
            File r11 = c.h(this.a, r7);
            String r12 = "1";
            if (r11 == null) goto L42;
            File r4 = r11.getParentFile();
            if (r4 != null) goto L37;
        L40:
            r0.put("nodir", "1");
        L41:
            r0.put("name", r11.getName());
            goto L42
        L37:
            if (r4.exists() == false) goto L40;
            if (r4.isDirectory() == true) goto L41;
        L42:
            r0.put("useuptime", String.valueOf(r8.t(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.b)));
            r0.put("cthreaduptime", String.valueOf(r8.t(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.c)));
            int r13 = r8.s(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.f);
            if (r13 == (-1)) goto L45;
            r0.put("httpcode", String.valueOf(r13));
            r0.put("etag", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.g)));
            r0.put("contentlength", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.i)));
            r0.put("contentlocation", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.k)));
            r0.put("contenttype", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.j)));
            r0.put("location", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.h)));
            r0.put("dsize", String.valueOf(r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.l)));
        L45:
            int r14 = com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.s;
            if (r8.r(r14) == null) goto L48;
            r0.put("spaceinfo", String.valueOf(r8.r(r14)));
        L48:
            int r15 = r8.s(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.m);
            if (r15 != 1) goto L51;
            r0.put("renameerror", String.valueOf(r15));
            r0.put("notempfile", String.valueOf(r8.s(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.o)));
            r0.put("tempfilesize", String.valueOf(r8.s(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.n)));
        L51:
            r0.put(RemoteMessageConst.Notification.URL, r8.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.r));
            r0.put("net", String.valueOf(c.m(this.a)));
            if (c.g(this.a) == true) goto L55;
            r12 = "0";
        L55:
            r0.put("netc", r12);
            r2.add(r0);
            return r0;
        L30:
            if (r10.exists() == false) goto L32;
            r0.put("filesize", String.valueOf(r10.length()));
            goto L32
        L24:
            if ((r9 instanceof ShaCheckError) == true) goto L27;
            if (x(r9) == false) goto L32;
        L10:
            r2 = new ArrayList(5);
            r7.h().put("errorinfo", r2);
            goto L11
        L59:
            return null;
        L57:
            return null;
        }

        private void k(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3) {
            File r4 = c.h(this.a, r3);
            if (r4 != null) goto L5;
        L7:
            if (r2 == null) goto L10;
            r2.q();
            return;
        L10:
            return;
        L5:
            if (r4.exists() == false) goto L7;
            r4.delete();
            goto L7
        }

        private int l(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, int r2) {
            if (r2 > 0) goto L6;
            return AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        L6:
            if (r2 != 1) goto L10;
            return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        L10:
            if (r2 != 2) goto L12;
            return 20000;
        L12:
            if (r2 != 3) goto L15;
            return 20000;
        L15:
            if (r2 != 4) goto L17;
            return 40000;
        L17:
            if (r2 != 5) goto L20;
            return 40000;
        L20:
            if (com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.j(com.yy.base.g.b) == false) goto L23;
            return 180000;
        L23:
            return 600000;
        }

        private HashMap<String, String> m(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
            Object r5 = r4.h().get("errorinfo");
            if ((r5 instanceof ArrayList) == false) goto L5;
            ArrayList r6 = (ArrayList) r5;
        L6:
            if (r6 != null) goto L8;
        L12:
            return null;
        L8:
            if (r6.size() < 1) goto L12;
            return (HashMap) r6.get(r6.size() - 1);
        L5:
            r6 = null;
            goto L6
        }

        private String n(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
            Object r5 = r4.h().get("errorinfo");
            if ((r5 instanceof ArrayList) == false) goto L5;
            ArrayList r6 = (ArrayList) r5;
        L6:
            if (r6 != null) goto L8;
        L12:
            return null;
        L8:
            if (r6.size() < 2) goto L12;
            return (String) ((HashMap) r6.get(r6.size() - 2)).get("exc");
        L5:
            r6 = null;
            goto L6
        }

        private void o(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r7, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r8) {
            String r9 = n(r7);
            if (p1.E(r9) == false) goto L5;
        L7:
            I(r7, null, false, l(r7, r7.e("crtimes")));
            return;
        L5:
            if (r9.contains("org.apache.com.yy.mobile.http.conn.ConnectTimeoutException: Connect to") == false) goto L7;
            K(r7);
        }

        private void p(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r13, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r14, Exception r15) {
            int r0 = r13.e("mrtimes");
            int r2 = r13.e("crtimes");
            if (r0 <= 0) goto L63;
            if (r0 <= r2) goto L63;
            if (y(r15) == false) goto L10;
            s(r14, r13, r15);
        L61:
            c.t(this.a);
            return;
        L10:
            if ((r15 instanceof UnzipError) == false) goto L13;
            t(r14, r13, r15);
            goto L61
        L13:
            if (v(r15) == false) goto L21;
            k(r14, r13);
            HashMap<String, String> r1 = m(r13);
            if (r1 != null) goto L17;
        L19:
            K(r13);
            goto L61
        L17:
            if (p1.k("1", r1.get("pnet")) == true) goto L19;
            G(r13, r14, r15, 0);
            goto L61
        L21:
            if ((r15 instanceof ShaCheckError) == false) goto L29;
            k(r14, r13);
            String r16 = n(r13);
            if (p1.E(r16) == false) goto L25;
        L27:
            boolean r3 = true;
            long r4 = 0;
        L59:
            com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r5 = r14;
        L60:
            I(r13, r5, r3, r4);
            goto L61
        L25:
            if (r16.contains("ShaCheckError") == false) goto L27;
        L29:
            if ((r15 instanceof EmptyFileError) == false) goto L37;
            k(r14, r13);
            String r17 = n(r13);
            if (p1.E(r17) == false) goto L33;
        L35:
            I(r13, r14, true, 0);
            goto L61
        L33:
            if (r17.contains("EmptyFileError") == false) goto L35;
            r5 = null;
            r3 = true;
            r4 = 0;
            goto L60
        L37:
            if (c.g(this.a) == true) goto L39;
        L58:
            r3 = false;
            r4 = l(r13, r13.e("crtimes"));
            goto L59
        L39:
            if (c.d(this.a) == true) goto L58;
            if (w(r15) == false) goto L44;
        L57:
            q(r14, r13, r15);
            goto L61
        L44:
            if (w(r15.getCause()) == true) goto L57;
            if (z(r15) == false) goto L49;
        L56:
            r(r13, r14);
            goto L61
        L49:
            if (z(r15.getCause()) == true) goto L56;
            if (u(r15) == false) goto L54;
            o(r13, r14);
            goto L61
        L54:
            r5 = null;
            r3 = false;
            r4 = l(r13, r13.e("crtimes"));
        L63:
            C(r14, r13, r15);
        }

        private void q(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r7, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r8, Exception r9) {
            I(r8, r7, false, l(r8, r8.e("crtimes")));
        }

        private void r(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4) {
            HashMap<String, String> r0 = m(r3);
            if (r0 != null) goto L5;
        L7:
            K(r3);
            return;
        L5:
            if (p1.k("1", r0.get("wnet")) == false) goto L7;
            F(r3, r4, 0);
        }

        private void s(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, Exception r3) {
            B(r1, r2, r3);
        }

        private void t(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r9, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r10, Exception r11) {
            int r12 = r10.e("crtimes");
            if (r9 == null) goto L5;
            String r0 = r9.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.g);
        L6:
            File r1 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.e(r10);
            if (r1 != null) goto L9;
        L11:
            k(r9, r10);
            I(r10, r9, true, 0);
            return;
        L9:
            if (p1.E(r0) == true) goto L11;
            u.r(new b(this, r1.getPath(), r10, r9), l(r10, r12));
            return;
        L5:
            r0 = null;
            goto L6
        }

        private boolean u(Exception r3) {
            if ((r3 instanceof ConnectTimeoutException) == false) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if ((r3.getCause() instanceof ConnectTimeoutException) == false) goto L11;
            return true;
        L11:
            return false;
        }

        private boolean v(Exception r3) {
            if ((r3 instanceof EtagError) == false) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if ((r3.getCause() instanceof EtagError) == false) goto L11;
            return true;
        L11:
            return false;
        }

        private boolean w(Throwable r1) {
            return r1 instanceof FileNotFoundException;
        }

        private boolean x(Exception r3) {
            if ((r3 instanceof IOException) == false) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if ((r3.getCause() instanceof IOException) == false) goto L11;
            return true;
        L11:
            return false;
        }

        private boolean y(Exception r4) {
            if ((r4 instanceof IOException) == true) goto L5;
            Throwable r5 = r4.getCause();
            if ((r5 instanceof IOException) == true) goto L10;
        L12:
            return false;
        L10:
            if (r5.toString().contains("No space left on device") == false) goto L12;
            return true;
        L5:
            if (r4.toString().contains("No space left on device") == false) goto L12;
            return true;
        }

        private boolean z(Throwable r3) {
            if ((r3 instanceof UnknownHostException) == false) goto L6;
            return true;
        L6:
            if ((r3 instanceof NoRouteToHostException) == false) goto L8;
            return true;
        L8:
            return false;
        }
    }

    private static class l {
        public com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        public com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a b;

        l(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public static int c(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
            if (r1 != null) goto L4;
            return 0;
        L4:
            return r1.e(RemoteMessageConst.Notification.PRIORITY);
        }

        public long a() {
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r0 = this.a;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.g("ctime");
        }

        public int b() {
            com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r0 = this.a;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.e(RemoteMessageConst.Notification.PRIORITY);
        }
    }

    static {
        k = new a();
    }

    public c(j r2) {
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.c = r2;
        this.g = new k(this, null);
        S();
    }

    private boolean A(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
        if (this.d.containsKey(r4) == false) goto L5;
        return true;
    L5:
        Iterator<l> r0 = this.e.iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        if (r4 != r0.next().a) goto L7;
        return true;
    L12:
        return this.f.contains(r4);
    }

    private ArrayList<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> B(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r6) {
        if (this.d.size() > 0) goto L6;
        return null;
    L6:
        ArrayList<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r0 = new ArrayList(5);
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r1 = this.d.keySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L14;
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2 = r1.next();
        if (r2.e("dgroup") != r6.e("dgroup")) goto L8;
        if (l.c(r6) <= l.c(r2)) goto L8;
        r0.add(r2);
        goto L8
    L14:
        return r0;
    }

    private File C(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        return com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.e(r1);
    }

    private com.yy.mobile.backgroundprocess.services.downloadcenter.base.a D(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Set<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r1 = this.d.keySet();
        if (r1.size() <= 0) goto L17;
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L18;
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3 = r2.next();
        if (r5 != this.d.get(r3)) goto L9;
        return r3;
    L18:
        return null;
    L17:
        return null;
    }

    public static boolean E() {
        return u.O();
    }

    private boolean F(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r7) {
        boolean r0 = false;
        if (r7 != null) goto L5;
    L20:
        return r0;
    L5:
        if (this.d.size() <= 0) goto L20;
        String r1 = String.valueOf(r7.e("dgroup"));
        int r8 = p1.N(r7.d("maxconcurrency"));
        if (r8 > 0) goto L10;
        return true;
    L10:
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r3 = this.d.keySet().iterator();
    L12:
        if (r3.hasNext() == false) goto L17;
        if (p1.k(this.d.get(r3.next()).b(), r1) == false) goto L12;
        r8 = r8 - 1;
        if (r8 > 0) goto L12;
    L17:
        if (r8 > 0) goto L19;
        r0 = true;
    L19:
        boolean r9 = com.yy.base.g.a;
        goto L20
    }

    private void G(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r3 = D(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        j r0 = this.c;
        if (r0 == null) goto L9;
        r0.d(r3);
        return;
    }

    private void H(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r5, RequestError r6) {
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r0 = D(r5);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.n("download_type", r5.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.u));
        String r1 = r6.mRealRequestHost;
        String r2 = r6.mNetworkLibType;
        r0.n("real_host", r1);
        r0.n("network_type", r2);
        k.i(this.g, r0, r5, r6);
    }

    private void J(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, r r3) {
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4 = D(r2);
        if (r4 != null) goto L5;
        return;
    L5:
        j r0 = this.c;
        if (r0 == null) goto L9;
        r0.b(r4, r3);
        return;
    }

    private void K(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4) {
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r0 = D(r4);
        if (r0 != null) goto L5;
        return;
    L5:
        Object[] r1 = new Object[1];
        if (r4 == null) goto L8;
        String r5 = r4.getUrl();
    L9:
        r1[0] = r5;
        m.l("DownloadRequestManager", "onRequestStarted : %s", r1);
        j r6 = this.c;
        if (r6 == null) goto L13;
        r6.f(r0);
        return;
    L13:
        return;
    L8:
        r5 = "";
        goto L9
    }

    private void L(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r11, Object r12) {
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r9 = D(r11);
        if (r9 != null) goto L5;
        return;
    L5:
        File r2 = C(r9);
        if (r2 != null) goto L9;
        this.d.remove(r9);
        return;
    L9:
        String r6 = r11.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.g);
        if (r9.e("unzip") == 1) goto L12;
    L14:
        boolean r8 = false;
    L15:
        String r5 = r9.i("etagkey");
        r9.n("download_type", r11.r(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a.C2655a.u));
        String r13 = r11.Q();
        x r0 = r11.y;
        if (r0 == null) goto L18;
        r13 = r0.f;
        String r1 = r0.e;
    L19:
        String r4 = r13;
        String r3 = r1;
        r9.n("real_host", r4);
        r9.n("network_type", r3);
        u.q(new f(this, r2, r3, r4, r5, r6, r11, r8, r9));
        return;
    L18:
        r1 = "okhttp";
        goto L19
    L12:
        if (r9.b("incremental_download") == true) goto L14;
        r8 = true;
        goto L15
    }

    private void M() {
        if (this.j != null) goto L6;
        S();
        this.j = new h(this);
        IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        com.yy.base.g.b.registerReceiver(this.j, r0);
        return;
    }

    private void N(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.d.remove(r2);
        O(r2);
        this.f.remove(r2);
    }

    private l O(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4) {
        if (r4 == null) goto L10;
        Iterator<l> r0 = this.e.iterator();
    L5:
        if (r0.hasNext() == false) goto L15;
        l r1 = r0.next();
        if (r4 != r1.a) goto L5;
        this.e.remove(r1);
        return r1;
    L15:
        return null;
    L10:
        return null;
    }

    private void P(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.d.put(r2, r3);
        if (r3 != null) goto L10;
        r3 = com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.b.a(r2);
        if (r3 == null) goto L9;
        this.d.put(r2, r3);
        goto L10
    L9:
        this.d.remove(r2);
        return;
    L10:
        Q(r3);
    }

    private void Q(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        m.l("DownloadRequestManager", "startDownload:%s", new Object[]{r4.getUrl()});
    L7:
        r4.i(new b(this, r4));
        r4.e(new C2656c(this, r4));
        r4.f(new d(this, r4));
        r4.d(new e(this, r4));
        r4.Y(this);
        com.yy.mobile.http.u.c().d(r4);
    }

    private void S() {
        this.a = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        this.b = com.yy.base.utils.network.g.G(com.yy.base.g.b);
    }

    private void T(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r4, long r5, long r7, boolean r9) {
        if (com.yy.base.utils.r.g(this.d) == false) goto L5;
        return;
    L5:
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r6 = this.d.get(r4);
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.u() == r5) goto L10;
        r6.Z(r5);
    L10:
        r6.H(r7);
        r6.W(r9);
    }

    static /* synthetic */ void b(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, Object r2) {
        r0.L(r1, r2);
    }

    static /* synthetic */ void c(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1) {
        r0.K(r1);
    }

    static /* synthetic */ boolean d(c r0) {
        return r0.i;
    }

    static /* synthetic */ boolean e(c r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void f(c r0) {
        r0.S();
    }

    static /* synthetic */ boolean g(c r0) {
        return r0.a;
    }

    static /* synthetic */ File h(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        return r0.C(r1);
    }

    static /* synthetic */ void i(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        r0.N(r1);
    }

    static /* synthetic */ ArrayList j(c r0) {
        return r0.f;
    }

    static /* synthetic */ void k(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2, int r3) {
        r0.w(r1, r2, r3);
    }

    static /* synthetic */ void l(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, RequestError r2) {
        r0.H(r1, r2);
    }

    static /* synthetic */ int m(c r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a n(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        return r0.x(r1);
    }

    static /* synthetic */ void o(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        r0.v(r1);
    }

    static /* synthetic */ void p(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1, r r2) {
        r0.J(r1, r2);
    }

    static /* synthetic */ void q(c r0, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1) {
        r0.G(r1);
    }

    static /* synthetic */ HashMap r(c r0) {
        return r0.d;
    }

    static /* synthetic */ j s(c r0) {
        return r0.c;
    }

    static /* synthetic */ void t(c r0) {
        r0.z();
    }

    static /* synthetic */ k u(c r0) {
        return r0.g;
    }

    private void v(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f.contains(r2) == true) goto L8;
        this.f.add(r2);
        return;
    }

    private void w(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r6, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r7, int r8) {
        if (r6 == null) goto L35;
        l r0 = new l(r6, r7);
        if (r8 >= 0) goto L6;
    L9:
        this.e.add(r0);
    L10:
        ArrayList<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r9 = B(r6);
        if (r9 != null) goto L13;
    L27:
        Collections.sort(this.e, k);
        return;
    L13:
        if (r9.size() <= 0) goto L27;
        if (com.yy.base.g.f == false) goto L17;
        m.l("DownloadRequestManager", "start delete lowPriorityTasks %d", new Object[]{Integer.valueOf(r9.size())});
    L17:
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r10 = r9.iterator();
    L19:
        if (r10.hasNext() == false) goto L23;
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2 = r10.next();
        y(r2);
        if (com.yy.base.g.f == false) goto L19;
        m.l("DownloadRequestManager", "start delete lowPriorityTask %s", new Object[]{r2.i(RemoteMessageConst.Notification.URL)});
        goto L19
    L23:
        Iterator<com.yy.mobile.backgroundprocess.services.downloadcenter.base.a> r11 = r9.iterator();
    L25:
        if (r11.hasNext() == false) goto L27;
        this.e.add(new l(r11.next(), null));
        goto L25
    L6:
        if (r8 > this.e.size()) goto L9;
        this.e.add(r8, r0);
        goto L10
    }

    @Nullable
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a x(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r1) {
        return com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.b.a(r1);
    }

    private void z() {
        if (this.a == true) goto L5;
    L50:
        m.l("DownloadRequestManager", "excuteNextDownloadTasks no network return!", new Object[0]);
        return;
    L5:
        if (this.i == true) goto L50;
        int r0 = 6 - this.d.size();
        if (r0 > 0) goto L10;
    L48:
        m.l("DownloadRequestManager", "excuteNextDownloadTasks  mWaitingTasks 0 return!", new Object[0]);
        return;
    L10:
        if (this.e.size() <= 0) goto L48;
        int r3 = this.b;
        if (r3 != 1) goto L15;
    L21:
        int r4 = 1;
    L23:
        if (com.yy.base.g.f == false) goto L25;
        m.l("DownloadRequestManager", "excuteNextDownloadTasks  above3g %d", new Object[]{Integer.valueOf(r4)});
    L25:
        com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r5 = null;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r6 = null;
        int r7 = 0;
    L27:
        if (r7 >= this.e.size()) goto L47;
        l r8 = this.e.get(r7);
        if (r8 == null) goto L31;
        r5 = r8.a;
        r6 = r8.b;
    L31:
        if (r5 == null) goto L32;
        if (r5.e("tgabove") != 1) goto L38;
        if (r4 != 0) goto L38;
        boolean r9 = false;
    L39:
        if (r9 == false) goto L41;
        r9 = !F(r5);
    L41:
        if (r9 == false) goto L32;
        this.e.remove(r8);
        if (com.yy.base.g.f == false) goto L45;
        m.l("DownloadRequestManager", "excuteNextDownloadTasks  start %s", new Object[]{r5.i(RemoteMessageConst.Notification.URL)});
    L45:
        P(r5, r6);
        r0 = r0 - 1;
        if (r0 > 0) goto L27;
        return;
    L38:
        r9 = true;
    L32:
        r7 = r7 + 1;
        goto L27
    L47:
        return;
    L15:
        if (r3 == 4) goto L21;
        if (r3 == 5) goto L21;
        r4 = 0;
        goto L23
    }

    public void I() {
        this.i = true;
        Runnable r0 = this.h;
        if (r0 == null) goto L5;
        u.Z(r0);
    L6:
        u.X(this.h, 5000);
        return;
    L5:
        this.h = new i(this);
        goto L6
    }

    public boolean R(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        boolean r1 = A(r7);
        String r2 = r7.i(RemoteMessageConst.Notification.URL);
        if (r1 == false) goto L9;
        m.l("DownloadRequestManager", "submitTask has existed %s ", new Object[]{r2});
        return false;
    L9:
        w(r7, null, this.e.size());
        if (com.yy.base.g.f == false) goto L12;
        m.l("DownloadRequestManager", "submitTask add wo waiting list size %d %s ", new Object[]{Integer.valueOf(this.e.size()), r2});
    L12:
        z();
        M();
        return true;
    }

    public void U(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r12, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r13) {
        if (r12 == null) goto L13;
        if (r13 == null) goto L14;
        l r0 = O(r12);
        String r1 = r13.d("speedlimit");
        String r2 = r13.d("progressinterval");
        boolean r10 = r13.b("progresssupportbytes");
        long r6 = p1.Q(r1, -1);
        long r8 = p1.Q(r2, -1);
        if (r0 == null) goto L11;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r3 = r0.b;
        if (r3 == null) goto L10;
        r3.Z(r6);
        r0.b.H(r8);
        r0.b.W(r10);
    L10:
        w(r13, r0.b, this.e.size());
    L11:
        T(r12, r6, r8, r10);
        return;
    L14:
        return;
    }

    @Override // com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.d
    public void a(com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (E() == false) goto L7;
        K(r2);
        return;
    L7:
        u.W(new g(this, r2));
    }

    public void y(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r5) {
        if (this.d.containsKey(r5) == false) goto L5;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r0 = this.d.get(r5);
    L7:
        if (com.yy.base.g.f == false) goto L13;
        Object[] r1 = new Object[1];
        if (r0 == null) goto L11;
        String r3 = r0.getUrl();
    L12:
        r1[0] = r3;
        m.l("DownloadRequestManager", "deleteTask : %s", r1);
        goto L13
    L11:
        r3 = "";
    L13:
        G(r0);
        N(r5);
        if (r0 == null) goto L16;
        r0.cancel();
    L16:
        z();
        return;
    L5:
        r0 = null;
        goto L7
    }
}
