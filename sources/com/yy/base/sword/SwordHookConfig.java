package com.yy.base.sword;

import android.os.Process;
import com.duowan.sword.Sword;
import com.duowan.sword.plugin.s;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.m;
import com.yy.base.utils.w1;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SwordHookConfig {

    @NotNull
    public static final a c = null;
    private static final SimpleDateFormat d = null;

    @NotNull
    private static final j<Vector<String>> e = null;

    @NotNull
    private static final j<ConcurrentHashMap<Integer, i>> f = null;

    @NotNull
    private static final j<ConcurrentHashMap<String, Boolean>> g = null;
    private static int h;
    private static int i;
    private static long j;
    private static long k;

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(List r0) {
            i(r0);
        }

        private final Vector<String> d() {
            return (Vector) SwordHookConfig.b().getValue();
        }

        private final ConcurrentHashMap<Integer, i> e() {
            return (ConcurrentHashMap) SwordHookConfig.d().getValue();
        }

        private final String f() {
            String r2 = null;
            StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L9
            File r4 = com.yy.base.utils.filestorage.b.l().i("logs");     // Catch: Exception -> L9
            if (r4 == null) goto L6;
            String r5 = r4.getAbsolutePath();     // Catch: Exception -> L9
        L7:
            r3.append(r5);     // Catch: Exception -> L9
            r3.append(File.separator);     // Catch: Exception -> L9
            r3.append("thread");     // Catch: Exception -> L9
            return r3.toString();
        L6:
            r5 = null;
        L9:
            StringBuilder r6 = new StringBuilder();
            File r1 = com.yy.base.utils.filestorage.b.l().a("logs");
            if (r1 == null) goto L12;
            r2 = r1.getAbsolutePath();
        L12:
            r6.append(r2);
            r6.append(File.separator);
            r6.append("thread");
            return r6.toString();
        }

        private final void g(List<String> r5) {
            SimpleDateFormat r0 = com.yy.base.utils.xml.a.a("yyyy-MM-dd");
            String r1 = m.l(Long.valueOf(System.currentTimeMillis()), r0);
            StringBuilder r2 = new StringBuilder();
            r2.append(f());
            String r3 = File.separator;
            r2.append(r3);
            r2.append(r1);
            r2.append(r3);
            r2.append(SwordHookConfig.f());
            r2.append(".txt");
            File r4 = w1.z(r2.toString(), true);
            StringBuilder r6 = new StringBuilder();
            Iterator<T> r7 = r5.iterator();
        L4:
            if (r7.hasNext() == false) goto L6;
            r6.append((String) r7.next());
            r6.append("\n");
            goto L4
        L6:
            Intrinsics.checkNotNullExpressionValue(r4, "file");
            String r8 = r6.toString();
            Intrinsics.checkNotNullExpressionValue(r8, "builder.toString()");
            kotlin.io.g.e(r4, r8, null, 2, null);
            SwordHookConfig.h(System.currentTimeMillis());
        }

        private final void h(final List<String> r2) {
            if (u.O() == false) goto L5;
            u.q(new h(r2));
            return;
        L5:
            g(r2);
        }

        private static final void i(List r1) {
            Intrinsics.checkNotNullParameter(r1, "$copyList");
            SwordHookConfig.c.g(r1);
        }

        public final void b(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            if (com.yy.base.utils.g.e() == true) goto L6;
            return;
        L6:
            if (d().size() > 30) goto L8;
        L14:
            String r0 = m.l(Long.valueOf(System.currentTimeMillis()), SwordHookConfig.g());
            d().add(r0 + " pid:" + Process.myPid() + ' ' + r6);
            return;
        L8:
            if ((System.currentTimeMillis() - SwordHookConfig.e()) < 5000) goto L14;
            if (d().isEmpty() == false) goto L13;
            return;
        L13:
            CopyOnWriteArrayList r7 = new CopyOnWriteArrayList(d());
            d().clear();
            h(r7);
        }

        public final void c() {
            if (com.yy.base.utils.g.e() == true) goto L5;
            return;
        L5:
            List<String> r0 = null;
            if ((!d().isEmpty()) == false) goto L9;
            r0 = new CopyOnWriteArrayList(d());
            d().clear();
        L9:
            if ((!e().isEmpty()) == false) goto L25;
            if (r0 != null) goto L12;
            r0 = new ArrayList();
        L12:
            r0.add("\n\n输出App运行一段时间内，线程总体情况：");
            Iterator<Map.Entry<Integer, i>> r1 = e().entrySet().iterator();
            int r4 = 0;
            int r5 = 0;
        L14:
            if (r1.hasNext() == false) goto L23;
            Map.Entry<Integer, i> r6 = r1.next();
            i r7 = r6.getValue();
            if (r7.b() == false) goto L19;
            r4 = r4 + 1;
        L19:
            if (r7.a().get() == null) goto L21;
            r5 = r5 + 1;
        L21:
            r0.add(String.valueOf(r6));
            goto L14
        L23:
            if (SwordHookConfig.c() <= 0) goto L25;
            int r2 = e().size();
            d0 r8 = d0.a;
            float r9 = r2;
            float r10 = 100;
            String r11 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((r4 / r9) * r10)}, 1));
            Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
            String r3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((SwordHookConfig.a() / r9) * r10)}, 1));
            Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
            r0.add("thread instance size: " + r2 + ", " + r4 + " use proxy, hookProportion: " + r3 + "%（百分比）, proxyProportion: " + r11 + "%（百分比）, execute start method: " + SwordHookConfig.c() + ", keep alive thread: " + r5 + "\n\n");
        L25:
            if (r0 == null) goto L31;
            SwordHookConfig.c.h(r0);
            return;
        }
    }

    public static final class b implements com.duowan.sword.plugin.i<ThreadPoolExecutor> {
        final /* synthetic */ SwordHookConfig a;
        final /* synthetic */ String b;

        b(SwordHookConfig r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static final class c implements com.duowan.sword.plugin.i<Thread> {
        final /* synthetic */ SwordHookConfig a;
        final /* synthetic */ String b;

        c(SwordHookConfig r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        c = new a(null);
        d = com.yy.base.utils.xml.a.a("yyyy-MM-dd HH:mm:ss.SSS");
        e = k.b(SwordHookConfig$Companion$cacheLog$2.INSTANCE);
        f = k.b(SwordHookConfig$Companion$cacheThreadExecutedLog$2.INSTANCE);
        g = k.b(SwordHookConfig$Companion$cacheThreadPoolProxyInfo$2.INSTANCE);
    }

    public SwordHookConfig() {
        this.a = "SwordHelper";
        this.b = k.b(SwordHookConfig$mHookClassList$2.INSTANCE);
        j = System.currentTimeMillis();
        com.duowan.sword.plugin.e<?> r1 = new com.duowan.sword.plugin.e(Thread.class, "start", null, new c(this, "start"), false, false, true, 16, null);
        b r2 = new b(this, "execute");
        Class[] r4 = new Class[1];
        int r5 = 0;
    L3:
        if (r5 >= 1) goto L5;
        r4[r5] = Runnable.class;
        r5 = r5 + 1;
        goto L3
    L5:
        new com.duowan.sword.plugin.e(ThreadPoolExecutor.class, "execute", r4, r2, false, false, false, 112, null);
        j("App Launcher, register thread hook");
        i().add(r1);
        Sword.INSTANCE.registerHookClass(i());
    }

    public static final /* synthetic */ int a() {
        return i;
    }

    public static final /* synthetic */ j b() {
        return e;
    }

    public static final /* synthetic */ int c() {
        return h;
    }

    public static final /* synthetic */ j d() {
        return f;
    }

    public static final /* synthetic */ long e() {
        return k;
    }

    public static final /* synthetic */ long f() {
        return j;
    }

    public static final /* synthetic */ SimpleDateFormat g() {
        return d;
    }

    public static final /* synthetic */ void h(long r0) {
        k = r0;
    }

    private final List<com.duowan.sword.plugin.e<?>> i() {
        return (List) this.b.getValue();
    }

    private final void j(String r3) {
        s.a(this.a, r3, new Object[0]);
        c.b(r3);
    }
}
