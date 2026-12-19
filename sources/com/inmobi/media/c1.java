package com.inmobi.media;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 implements u2.e {

    @NotNull
    public static final c1 a = null;

    @NotNull
    public static final Object b = null;

    @Nullable
    public static AdConfig.AssetCacheConfig c;

    @Nullable
    public static AdConfig.VastVideoConfig d;

    @NotNull
    public static final ExecutorService e = null;

    @NotNull
    public static final ExecutorService f = null;

    @Nullable
    public static a g;

    @Nullable
    public static HandlerThread h;

    @NotNull
    public static final AtomicBoolean i = null;

    @NotNull
    public static final AtomicBoolean j = null;

    @NotNull
    public static final ConcurrentHashMap<String, f> k = null;

    @NotNull
    public static final List<g> l = null;

    @NotNull
    public static final AtomicBoolean m = null;

    @NotNull
    public static Function1<? super e2, Unit> n;

    @NotNull
    public static final d o = null;

    public static final class a extends Handler {

        @NotNull
        public final WeakReference<c1> a;

        @NotNull
        public final b1 b;

        /* JADX INFO: renamed from: com.inmobi.media.c1$a$a, reason: collision with other inner class name */
        public static final class C0563a implements b1 {
            public final /* synthetic */ a a;

            public C0563a(a r1) {
                this.a = r1;
            }

            @Override // com.inmobi.media.b1
            public void a(@NotNull f r5) {
                Intrinsics.checkNotNullParameter(r5, "asset");
                c1 r0 = this.a.a.get();
                if (r0 == null) goto L8;
                c1 r3 = c1.a;
                Intrinsics.checkNotNullExpressionValue("c1", "TAG");
                c1.k.remove(r5.b);
                int r1 = r5.d;
                if (r1 <= 0) goto L7;
                r5.d = r1 - 1;
                r5.e = System.currentTimeMillis();
                nc.a.a().b2(r5);
                this.a.a();
                return;
            L7:
                r0.a(r5, r5.l);
                this.a.a(r5);
                return;
            L8:
                c1 r6 = c1.a;
                Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            }

            @Override // com.inmobi.media.b1
            public void a(@NotNull fa r13, @NotNull String r14, @NotNull f r15) {
                Intrinsics.checkNotNullParameter(r13, "response");
                Intrinsics.checkNotNullParameter(r14, "locationOnDisk");
                Intrinsics.checkNotNullParameter(r15, "asset");
                c1 r0 = this.a.a.get();
                if (r0 != null) goto L5;
                AdConfig.AssetCacheConfig r1 = null;
            L7:
                if (r1 == null) goto L9;
                c1 r4 = c1.a;
                Intrinsics.checkNotNullExpressionValue("c1", "TAG");
                f r16 = new f.a().a(r15.b, r14, r13, r1.getMaxRetries(), r1.getTimeToLive()).a();
                nc.a.a().b2(r16);
                r16.j = r15.j;
                r16.k = r15.k;
                r0.a(r16, (byte) -1);
                this.a.b();
                return;
            L9:
                c1 r17 = c1.a;
                Intrinsics.checkNotNullExpressionValue("c1", "TAG");
                return;
            L5:
                r1 = c1.c;
                goto L7
            }
        }

        public a(@NotNull Looper r2, @NotNull c1 r3) {
            Intrinsics.checkNotNullParameter(r2, "looper");
            Intrinsics.checkNotNullParameter(r3, "assetStore");
            super(r2);
            this.a = new WeakReference(r3);
            this.b = new C0563a(this);
        }

        public final void a() {
            sendEmptyMessage(1);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            c1 r1 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            Intrinsics.o("Encountered unexpected error in Asset fetch handler ", e.getMessage());
        }

        public final void a(f r3) {
            Message r0 = Message.obtain();     // Catch: Exception -> L4
            r0.what = 4;     // Catch: Exception -> L4
            r0.obj = r3;     // Catch: Exception -> L4
            sendMessage(r0);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            c1 r1 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            Intrinsics.o("Encountered unexpected error in Asset fetch handler ", e.getMessage());
        }

        public final void b() {
            sendEmptyMessage(3);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            c1 r1 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            Intrinsics.o("Encountered unexpected error in Asset fetch handler ", e.getMessage());
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r11) {
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
        L77:
            e = move-exception;
            c1 r2 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            w5.a.a(new g2(e));
            return;
        L4:
            if (c1.m.get() == true) goto L6;
            return;
        L6:
            c1 r3 = this.a.get();     // Catch: Exception -> L77
            int r4 = r11.what;     // Catch: Exception -> L77
            String r6 = null;
            f r7 = null;
            if (r4 == 1) goto L51;
            if (r4 != 2) goto L10;
            if (r3 == null) goto L90;
            Object r12 = r11.obj;     // Catch: Exception -> L77
            if ((r12 instanceof String) == false) goto L26;
            r6 = (String) r12;     // Catch: Exception -> L77
        L26:
            if (r6 != null) goto L28;
            return;
        L28:
            f r13 = nc.a.a().b(r6);     // Catch: Exception -> L77
            if (r13 != null) goto L33;
            a();     // Catch: Exception -> L77
            return;
        L33:
            if (r13.b() == true) goto L50;
            AdConfig.AssetCacheConfig r5 = c1.c;     // Catch: Exception -> L77
            if (r5 == null) goto L39;
            r5.getMaxRetries();     // Catch: Exception -> L77
        L39:
            if (r13.d > 0) goto L43;
            r13.l = 6;     // Catch: Exception -> L77
            r3.a(r13, (byte) 6);     // Catch: Exception -> L77
            a(r13);     // Catch: Exception -> L77
            return;
        L43:
            if (ha.a.a() == null) goto L45;
            r3.a(r13, r13.l);     // Catch: Exception -> L77
            r3.e();     // Catch: Exception -> L77
            return;
        L45:
            if (r3.a(r13, this.b) == false) goto L47;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            Intrinsics.o("Cache miss in handler; attempting to cache asset: ", r13.b);     // Catch: Exception -> L77
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            return;
        L47:
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            Intrinsics.o("Cache miss in handler; but already attempting: ", r13.b);     // Catch: Exception -> L77
        L21:
            a();     // Catch: Exception -> L77
            return;
        L50:
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            b();     // Catch: Exception -> L77
            r3.a(r13, (byte) -1);     // Catch: Exception -> L77
            return;
        L90:
            return;
        L10:
            if (r4 == 3) goto L21;
            if (r4 != 4) goto L88;
            if (r3 == null) goto L21;
            Object r14 = r11.obj;     // Catch: Exception -> L77
            if ((r14 instanceof f) == false) goto L18;
            r7 = (f) r14;     // Catch: Exception -> L77
        L18:
            if (r7 == null) goto L21;
            nc.a.a().a(r7);     // Catch: Exception -> L77
            goto L21
        L88:
            return;
        L51:
            if (r3 == null) goto L93;
            AdConfig.AssetCacheConfig r15 = c1.c;     // Catch: Exception -> L77
            if (r15 != null) goto L55;
            r15 = ((AdConfig) u2.a.a("ads", vc.b(), null)).getAssetCacheConfig();     // Catch: Exception -> L77
        L55:
            ArrayList r8 = (ArrayList) nc.a.a().c();     // Catch: Exception -> L77
            if (r8.isEmpty() == false) goto L58;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            r3.e();     // Catch: Exception -> L77
            return;
        L58:
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            f r9 = (f) r8.get(0);     // Catch: Exception -> L77
            Iterator r10 = r8.iterator();     // Catch: Exception -> L77
        L60:
            if (r10.hasNext() == false) goto L64;
            f r16 = (f) r10.next();     // Catch: Exception -> L77
            if (c1.k.containsKey(r9.b) == true) goto L60;
            r9 = r16;
        L64:
            Message r17 = Message.obtain();     // Catch: Exception -> L77
            r17.what = 1;     // Catch: Exception -> L77
            long r18 = System.currentTimeMillis() - r9.e;
        L74:
            e = move-exception;
            c1 r19 = c1.a;     // Catch: Exception -> L77
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L77
            Intrinsics.o("Encountered unexpected error in Asset fetch handler ", e.getMessage());     // Catch: Exception -> L77
            return;
        L67:
            if (r18 >= (r15.getRetryInterval() * 1000)) goto L70;
            sendMessageDelayed(r17, ((long) (r15.getRetryInterval() * 1000)) - r18);     // Catch: Exception -> L74
        L80:
            return;
        L70:
            if (c1.k.containsKey(r9.b) == false) goto L72;
            sendMessageDelayed(r17, r15.getRetryInterval() * 1000);     // Catch: Exception -> L74
            goto L80
        L72:
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L74
            Message r110 = Message.obtain();     // Catch: Exception -> L74
            r110.what = 2;     // Catch: Exception -> L74
            r110.obj = r9.b;     // Catch: Exception -> L74
            sendMessage(r110);     // Catch: Exception -> L74
            goto L80
        }
    }

    public static final class b implements InvocationHandler {

        @NotNull
        public final CountDownLatch a;

        @NotNull
        public final String b;
        public final long c;

        @NotNull
        public final String d;

        public b(@NotNull CountDownLatch r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r2, "countDownLatch");
            Intrinsics.checkNotNullParameter(r3, "remoteUrl");
            Intrinsics.checkNotNullParameter(r6, "assetAdType");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r7, @Nullable Method r8, @NotNull Object[] r9) {
            Intrinsics.checkNotNullParameter(r7, "proxy");
            Intrinsics.checkNotNullParameter(r9, "args");
            c1 r10 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            Intrinsics.o("Method invoked in PicassoInvocationHandler -", r8);
            if (r8 != null) goto L5;
        L11:
            return null;
        L5:
            if (kotlin.text.h.z("onSuccess", r8.getName(), true) == false) goto L9;
            fd.a("AssetDownloaded", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.c)), kotlin.o.a("size", 0), kotlin.o.a("assetType", "image"), kotlin.o.a("networkType", u3.q()), kotlin.o.a("adType", this.d)}), null, 4);
            c1.a.e(this.b);
        L7:
            this.a.countDown();
            goto L11
        L9:
            if (kotlin.text.h.z("onError", r8.getName(), true) == false) goto L11;
            c1.a.d(this.b);
            goto L7
        }
    }

    public static final class c extends Lambda implements Function1<e2, Unit> {
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r5) {
            e2 r6 = r5;
            Intrinsics.checkNotNullParameter(r6, "event");
            int r0 = r6.a;
            if (r0 != 1) goto L5;
        L15:
            c1 r7 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            c1.m.set(false);
        L17:
            return Unit.a;
        L5:
            if (r0 == 2) goto L15;
            if (r0 == 10) goto L10;
            c1 r8 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            goto L17
        L10:
            if (Intrinsics.c("available", r6.b) == false) goto L14;
            c1 r9 = c1.a;
            if (c1.j.get() == true) goto L17;
            r9.d();
            goto L17
        L14:
            c1.a.e();
            goto L17
        }
    }

    public static final class d implements b1 {
        public d() {
        }

        @Override // com.inmobi.media.b1
        public void a(@NotNull f r7) {
            Intrinsics.checkNotNullParameter(r7, "asset");
            c1 r0 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            String r2 = r7.b;
            c1 r3 = c1.a;
            c1.k.remove(r2);
            int r4 = r7.d;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            if (r4 > 0) goto L5;
            r3.a(r7, r7.l);
            nc.a.a().a(r7);
        L16:
        L13:
            e = move-exception;
            c1 r5 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            w5.a.a(new g2(e));
            return;
        L10:
            if (c1.j.get() == true) goto L18;
            r3.d();     // Catch: Exception -> L13
            return;
        L18:
            return;
        L5:
            r7.e = System.currentTimeMillis();
            nc.a.a().b2(r7);
            if (ha.a.a() == null) goto L16;
            r3.a(r7, r7.l);
            goto L16
        }

        @Override // com.inmobi.media.b1
        public void a(@NotNull fa r11, @NotNull String r12, @NotNull f r13) {
            Intrinsics.checkNotNullParameter(r11, "response");
            Intrinsics.checkNotNullParameter(r12, "locationOnDisk");
            Intrinsics.checkNotNullParameter(r13, "asset");
            c1 r0 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            AdConfig.AssetCacheConfig r2 = c1.c;
            if (r2 == null) goto L12;
            f r14 = new f.a().a(r13.b, r12, r11, r2.getMaxRetries(), r2.getTimeToLive()).a();
            nc.a.a().b2(r14);
            r14.j = r13.j;
            r14.k = r13.k;
            c1.a.a(r14, (byte) -1);
        L12:
            c1 r15 = c1.a;     // Catch: Exception -> L9
            if (c1.j.get() == true) goto L14;
            r15.d();     // Catch: Exception -> L9
            return;
        L14:
            return;
        L9:
            e = move-exception;
            c1 r16 = c1.a;
            Intrinsics.checkNotNullExpressionValue("c1", "TAG");
            w5.a.a(new g2(e));
        }
    }

    static {
        c1 r0 = new c1();
        a = r0;
        String r1 = c1.class.getSimpleName();
        b = new Object();
        i = new AtomicBoolean(false);
        j = new AtomicBoolean(false);
        l = new ArrayList();
        m = new AtomicBoolean(true);
        n = c.a;
        AdConfig r2 = (AdConfig) u2.a.a("ads", vc.b(), r0);
        c = r2.getAssetCacheConfig();
        d = r2.getVastVideo();
        ExecutorService r3 = com.yy.base.taskexecutor.hook.a.c(new q5(Intrinsics.o(r1, "-AP")), "\u200bcom.inmobi.media.c1", "com.inmobi.media.c1#<clinit>");
        Intrinsics.checkNotNullExpressionValue(r3, "newCachedThreadPool(InMo…ThreadFactory(\"$TAG-AP\"))");
        e = r3;
        n4 r6 = n4.a;
        com.yy.base.taskexecutor.hook.g r4 = new com.yy.base.taskexecutor.hook.g(1, 1, 5, TimeUnit.SECONDS, new LinkedBlockingDeque(), new q5(Intrinsics.o(r1, "-AD")), "\u200bcom.inmobi.media.c1", "com.inmobi.media.c1#<clinit>");
        r4.allowCoreThreadTimeOut(true);
        f = r4;
        com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("assetFetcher", "\u200bcom.inmobi.media.c1", "com.inmobi.media.c1#<clinit>");
        h = r5;
        p4.a(r5, "assetFetcher");
        HandlerThread r7 = h;
        Intrinsics.e(r7);
        Looper r8 = r7.getLooper();
        Intrinsics.checkNotNullExpressionValue(r8, "mAssetFetcherThread!!.looper");
        g = new a(r8, r0);
        k = new ConcurrentHashMap(2, 0.9f, 2);
        o = new d();
    }

    public c1() {
    }

    public static final void b(g r3) {
        Intrinsics.checkNotNullParameter(r3, "$assetBatch");
        c1 r0 = a;
        monitor-enter(r0);
        List<g> r1 = l;     // Catch: Throwable -> L13
        if (((ArrayList) r1).contains(r3) == true) goto L7;
        ((ArrayList) r1).add(r3);     // Catch: Throwable -> L13
    L7:
        monitor-exit(r0);
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        r3.h.size();
        Iterator<pb> r4 = r3.h.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        String r2 = r4.next().b;
        a.a(r2);
        goto L10
    L12:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public static final void b(g r12, String r13) {
        Intrinsics.checkNotNullParameter(r12, "$assetBatch");
        Intrinsics.checkNotNullParameter(r13, "$adType");
        c1 r0 = a;
        monitor-enter(r0);
        List<g> r1 = l;     // Catch: Throwable -> L52
        if (((ArrayList) r1).contains(r12) == true) goto L7;
        ((ArrayList) r1).add(r12);     // Catch: Throwable -> L52
    L7:
        monitor-exit(r0);
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        r12.h.size();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        Iterator<pb> r14 = r12.h.iterator();
    L10:
        if (r14.hasNext() == false) goto L33;
        pb r4 = r14.next();
        String r5 = r4.b;
        int r6 = r5.length() - 1;
        int r7 = 0;
        boolean r8 = false;
    L12:
        if (r7 > r6) goto L28;
        if (r8 == true) goto L15;
        int r9 = r7;
    L17:
        if (Intrinsics.h(r5.charAt(r9), 32) > 0) goto L19;
        boolean r10 = true;
    L20:
        if (r8 == false) goto L21;
        if (r10 == false) goto L28;
        r6 = r6 - 1;
        goto L12
    L21:
        if (r10 == false) goto L22;
        r7 = r7 + 1;
        goto L12
    L22:
        r8 = true;
        goto L12
    L19:
        r10 = false;
        goto L20
    L15:
        r9 = r6;
    L28:
        if (r5.subSequence(r7, r6 + 1).toString().length() <= 0) goto L32;
        if (r4.a != 2) goto L32;
        r2.add(r4.b);
    L32:
        r3.add(r4.b);
        goto L10
    L33:
        CountDownLatch r15 = new CountDownLatch(r2.size());
        Iterator r11 = r2.iterator();
    L35:
        if (r11.hasNext() == false) goto L60;
        String r16 = (String) r11.next();
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Exception -> L45
        Intrinsics.o("Attempting to cache remote URL: ", r16);     // Catch: Exception -> L45
        long r17 = SystemClock.elapsedRealtime();     // Catch: Exception -> L45
        Context r18 = vc.d();     // Catch: Exception -> L45
        if (r18 == null) goto L35;
        db r19 = db.a;     // Catch: Exception -> L45
        RequestCreator r20 = r19.a(r18).load(r16);     // Catch: Exception -> L45
        Object r21 = r19.a(new b(r15, r16, r17, r13));     // Catch: Exception -> L45
        if ((r21 instanceof Callback) == false) goto L42;
        Callback r22 = (Callback) r21;     // Catch: Exception -> L45
    L43:
        r20.fetch(r22);     // Catch: Exception -> L45
        goto L35
    L42:
        r22 = null;
    L45:
        r15.countDown();
        goto L35
    L60:
        r15.await();     // Catch: InterruptedException -> L55
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: InterruptedException -> L55
    L47:
        c1 r110 = a;
        r110.f();
        r110.a((byte) 0);
        Iterator r111 = r3.iterator();
    L49:
        if (r111.hasNext() == false) goto L51;
        a.a((String) r111.next());
        goto L49
    L51:
        return;
    L52:
        th = move-exception;
        throw th;
    }

    public static final void c(String r3) {
        Intrinsics.checkNotNullParameter(r3, "$remoteUrl");
        f r0 = nc.a.a().a(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() == false) goto L7;
        a.b(r0);
        return;
    L7:
        boolean r1 = a.a(r0, o);
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        if (r1 == false) goto L10;
        String r2 = "Cache miss; attempting to cache asset: ";
    L11:
        Intrinsics.o(r2, r3);
        return;
    L10:
        r2 = "Cache miss; but already attempting: ";
        goto L11
    }

    public final void a() {
        if (m.get() == true) goto L5;
        return;
    L5:
        Object r0 = b;
        monitor-enter(r0);
        List<f> r1 = nc.a.a().b();     // Catch: Throwable -> L23
        ArrayList r2 = (ArrayList) r1;     // Catch: Throwable -> L23
        if (r2.isEmpty() == false) goto L11;
        monitor-exit(r0);
        return;
    L11:
        Iterator r3 = r2.iterator();     // Catch: Throwable -> L23
    L13:
        if (r3.hasNext() == false) goto L20;
        f r4 = (f) r3.next();     // Catch: Throwable -> L23
        r4.getClass();     // Catch: Throwable -> L23
        if (System.currentTimeMillis() <= r4.g) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == false) goto L13;
        a.a(r4);     // Catch: Throwable -> L23
        goto L13
    L17:
        r5 = false;
        goto L18
    L20:
        c1 r6 = a;     // Catch: Throwable -> L23
        r6.b();     // Catch: Throwable -> L23
        r6.a(r1);     // Catch: Throwable -> L23
        Unit r7 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r0);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public final synchronized void a(byte r7) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L21
        int r1 = 0;
        int r2 = ((ArrayList) l).size() - 1;     // Catch: Throwable -> L21
        if (r2 < 0) goto L18;
    L5:
        int r3 = r1 + 1;     // Catch: Throwable -> L21
        g r4 = (g) ((ArrayList) l).get(r1);     // Catch: Throwable -> L21
        if (r4.b > 0) goto L26;
    L15:
        if (r3 > r2) goto L18;
        r1 = r3;
        goto L5
    L26:
        d1 r5 = r4.d.get();     // Catch: Exception -> L13 Throwable -> L21
        if (r5 == null) goto L11;
        r5.a(r4, r7);     // Catch: Exception -> L13 Throwable -> L21
    L11:
        r0.add(r4);     // Catch: Exception -> L13 Throwable -> L21
        goto L15
    L13:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Throwable -> L21
        Intrinsics.o("Encountered unexpected error in onAssetFetchFailed handler: ", e.getMessage());     // Catch: Throwable -> L21
        w5.a.a(new g2(e));     // Catch: Throwable -> L21
    L18:
        b(r0);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        if ((r2 instanceof AdConfig) == false) goto L5;
        AdConfig r3 = (AdConfig) r2;
        c = r3.getAssetCacheConfig();
        AdConfig.VastVideoConfig r4 = r3.getVastVideo();
    L6:
        d = r4;
        return;
    L5:
        r4 = null;
        c = null;
        goto L6
    }

    public final void a(f r2) {
        if (m.get() == true) goto L5;
        return;
    L5:
        nc.a.a().a(r2);
        String r3 = r2.c;
        if (r3 == null) goto L13;
        File r0 = new File(r3);
        if (r0.exists() == false) goto L12;
        r0.delete();
        return;
    L12:
        return;
    }

    public final synchronized void a(f r9, byte r10) {
        monitor-enter(this);
        monitor-enter(this);     // Catch: Throwable -> L33
        int r0 = ((ArrayList) l).size() - 1;     // Catch: Throwable -> L30
        if (r0 < 0) goto L21;
        int r3 = 0;
    L7:
        int r4 = r3 + 1;     // Catch: Throwable -> L30
        g r5 = (g) ((ArrayList) l).get(r3);     // Catch: Throwable -> L30
        Iterator<pb> r6 = r5.h.iterator();     // Catch: Throwable -> L30
    L9:
        if (r6.hasNext() == false) goto L13;
        if (Intrinsics.c(r6.next().b, r9.b) == false) goto L9;
        boolean r7 = true;
    L14:
        if (r7 == true) goto L16;
    L18:
        if (r4 > r0) goto L21;
        r3 = r4;
        goto L7
    L16:
        if (r5.g.contains(r9) == true) goto L18;
        r5.g.add(r9);     // Catch: Throwable -> L30
        goto L18
    L13:
        r7 = false;
    L21:
        monitor-exit(this);     // Catch: Throwable -> L33
        k.remove(r9.b);     // Catch: Throwable -> L33
        if (r10 != (-1)) goto L27;
        e(r9.b);     // Catch: Throwable -> L33
        f();     // Catch: Throwable -> L33
        monitor-exit(this);
        return;
    L27:
        d(r9.b);     // Catch: Throwable -> L33
        a(r10);     // Catch: Throwable -> L33
        monitor-exit(this);
        return;
    L30:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    }

    public final void a(@NotNull final g r3) {
        Intrinsics.checkNotNullParameter(r3, "assetBatch");
        if (m.get() == true) goto L5;
        return;
    L5:
        e.execute(new ag(r3));
    }

    public final void a(@NotNull final g r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r3, "assetBatch");
        Intrinsics.checkNotNullParameter(r4, "adType");
        if (m.get() == true) goto L5;
        return;
    L5:
        e.execute(new yf(r3, r4));
    }

    public final void a(String r6) {
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        Intrinsics.o("Attempting to cache remote URL: ", r6);
        f r2 = nc.a.a().a(r6);
        boolean r3 = true;
        if (r2 != null) goto L6;
    L8:
        r3 = false;
    L9:
        if (r3 == false) goto L12;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        String r7 = r2.c;
        b(r2);
        return;
    L12:
        b(r6);
        return;
    L6:
        if (r2.b() != true) goto L8;
        goto L8
    }

    public final void a(List<f> r9) {
        File r0 = vc.a.e(vc.d());
        if (r0.exists() == false) goto L19;
        File[] r1 = r0.listFiles();
        if (r1 == null) goto L26;
        int r2 = r1.length;
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L27;
        File r4 = r1[r3];
        Iterator<f> r5 = r9.iterator();
    L11:
        if (r5.hasNext() == false) goto L15;
        f r6 = r5.next();
        if (Intrinsics.c(r4.getAbsolutePath(), r6.c) == false) goto L11;
        boolean r7 = true;
    L16:
        if (r7 == true) goto L18;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        Intrinsics.o("found Orphan file ", r4.getAbsolutePath());
        r4.delete();
    L18:
        r3 = r3 + 1;
        goto L8
    L15:
        r7 = false;
        goto L16
    L27:
        return;
    L26:
        return;
    }

    public final boolean a(f r5, b1 r6) {
        f r0 = k.putIfAbsent(r5.b, r5);
        AdConfig.VastVideoConfig r1 = d;
        if (r0 != null) goto L7;
        if (r1 == null) goto L9;
        new h(r6).a(r5, r1.getVastMaxAssetSize(), r1.getAllowedContentType());
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b() {
        List<f> r0 = nc.a.a().b();
        long r3 = 0;
        if ((!r0.isEmpty()) == false) goto L11;
        Iterator r1 = ((ArrayList) r0).iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        String r2 = ((f) r1.next()).c;
        if (r2 == null) goto L6;
        r3 = r3 + new File(r2).length();
    L11:
        AdConfig.AssetCacheConfig r4 = c;
        Unit r5 = null;
        f r6 = null;
        if (r4 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        Intrinsics.o("MAX CACHESIZE ", Long.valueOf(r4.getMaxCacheSize()));
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        Intrinsics.o("Current Size", Long.valueOf(r3));
        if (r3 <= r4.getMaxCacheSize()) goto L22;
        a1 r7 = nc.a.a();
        r7.getClass();
        List r8 = u1.a(r7, null, null, null, null, "ts ASC ", 1, 15, null);
        if (r8.isEmpty() == true) goto L20;
        r6 = (f) r8.get(0);
    L20:
        if (r6 == null) goto L22;
        c1 r9 = a;
        r9.a(r6);
        r9.b();
    L22:
        r5 = Unit.a;
    L23:
        if (r5 != null) goto L31;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");
        return;
    }

    public final void b(f r18) {
        String r5 = r18.c;
        AdConfig.AssetCacheConfig r0 = c;
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L18;
        if (r0 == null) goto L18;
        File r13 = new File(r5);
        long r11 = Math.min(System.currentTimeMillis() + (r18.g - r18.e), System.currentTimeMillis() + (((long) 1000) * r0.getTimeToLive()));
        int r3 = Integer.MAX_VALUE & new Random().nextInt();
        long r7 = System.currentTimeMillis();
        long r9 = System.currentTimeMillis();
        String r4 = r18.b;
        int r6 = r0.getMaxRetries();
        long r14 = r18.h;
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "locationOnDisk");
        if (r4 != null) goto L15;
        r4 = "";
    L15:
        f r8 = new f(r3, r4, r5, r6, r7, r9, r11, r14);
        r8.e = System.currentTimeMillis();
        nc.a.a().b2(r8);
        h.a r1 = h.b;
        long r10 = r18.e;
        r8.j = r1.a(r18, r13, r10, r10);
        r8.i = true;
        a(r8, (byte) -1);
        return;
    L18:
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void b(final String r15) {
        AdConfig.AssetCacheConfig r0 = c;
        if (r0 == null) goto L9;
        int r2 = Integer.MAX_VALUE & new Random().nextInt();
        long r6 = System.currentTimeMillis();
        long r8 = System.currentTimeMillis();
        int r5 = r0.getMaxRetries();
        long r1 = r0.getTimeToLive();
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
        long r10 = System.currentTimeMillis() + r1;
        if (r15 != null) goto L7;
        String r3 = "";
    L8:
        f r4 = new f(r2, r3, null, r5, r6, r8, r10, 0);
    L10:
        nc r7 = nc.a;
        if (r7.a().a(r15) != null) goto L21;
        if (r4 == null) goto L21;
        a1 r9 = r7.a();
        monitor-enter(r9);
        Intrinsics.checkNotNullParameter(r4, "asset");     // Catch: Throwable -> L18
        r9.a(r4, "url = ?", new String[]{r4.b});     // Catch: Throwable -> L18
        monitor-exit(r9);
    L18:
        th = move-exception;
        throw th;
    L21:
        ((ThreadPoolExecutor) f).execute(new zf(r15));
        return;
    L7:
        r3 = r15;
        goto L8
    L9:
        r4 = null;
        goto L10
    }

    public final synchronized void b(List<g> r5) {
        monitor-enter(this);
        int r0 = r5.size();     // Catch: Throwable -> L11
        int r1 = 0;
        if (r0 <= 0) goto L9;
    L5:
        int r2 = r1 + 1;     // Catch: Throwable -> L11
        List<g> r3 = l;     // Catch: Throwable -> L11
        ArrayList r4 = (ArrayList) r3;     // Catch: Throwable -> L11
        r4.remove(r5.get(r1));     // Catch: Throwable -> L11
        if (r2 >= r0) goto L9;
        r1 = r2;
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @TargetApi(23)
    public final void c() {
        vc.f().a(new int[]{10, 2, 1}, n);
    }

    @WorkerThread
    public final void d() {
        if (m.get() == true) goto L5;
        return;
    L5:
        j.set(false);
        if (ha.a.a() != null) goto L27;
        Object r0 = b;
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L10:
        if (i.compareAndSet(false, true) == true) goto L12;
    L21:
        Unit r1 = Unit.a;     // Catch: Throwable -> L24
        monitor-exit(r0);
        return;
    L12:
        if (h != null) goto L15;
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("assetFetcher", "\u200bcom.inmobi.media.c1", "com.inmobi.media.c1#d");     // Catch: Throwable -> L24
        h = r2;     // Catch: Throwable -> L24
        p4.a(r2, "assetFetcher");     // Catch: Throwable -> L24
    L15:
        if (g != null) goto L18;
        HandlerThread r3 = h;     // Catch: Throwable -> L24
        Intrinsics.e(r3);     // Catch: Throwable -> L24
        Looper r4 = r3.getLooper();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r4, "mAssetFetcherThread!!.looper");     // Catch: Throwable -> L24
        g = new a(r4, this);     // Catch: Throwable -> L24
    L18:
        if (((ArrayList) nc.a.a().c()).isEmpty() == false) goto L20;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Throwable -> L24
        a.e();     // Catch: Throwable -> L24
        goto L21
    L20:
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Throwable -> L24
        c1 r5 = a;     // Catch: Throwable -> L24
        vc.f().a(n);     // Catch: Throwable -> L24
        r5.c();     // Catch: Throwable -> L24
        a r6 = g;     // Catch: Throwable -> L24
        Intrinsics.e(r6);     // Catch: Throwable -> L24
        r6.sendEmptyMessage(1);     // Catch: Throwable -> L24
        goto L21
    L27:
        c1 r7 = a;
        vc.f().a(n);
        r7.c();
    }

    public final synchronized void d(String r8) {
        monitor-enter(this);
        int r0 = ((ArrayList) l).size() - 1;     // Catch: Throwable -> L20
        if (r0 < 0) goto L18;
        int r2 = 0;
    L6:
        int r3 = r2 + 1;     // Catch: Throwable -> L20
        g r4 = (g) ((ArrayList) l).get(r2);     // Catch: Throwable -> L20
        Iterator<pb> r5 = r4.h.iterator();     // Catch: Throwable -> L20
    L8:
        if (r5.hasNext() == false) goto L12;
        if (Intrinsics.c(r5.next().b, r8) == false) goto L8;
        boolean r6 = true;
    L13:
        if (r6 == false) goto L15;
        r4.b++;     // Catch: Throwable -> L20
    L15:
        if (r3 > r0) goto L18;
        r2 = r3;
        goto L6
    L12:
        r6 = false;
    L18:
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public final void e() {
        if (m.get() == true) goto L5;
        return;
    L5:
        Object r0 = b;
        monitor-enter(r0);
        i.set(false);     // Catch: Throwable -> L13
        k.clear();     // Catch: Throwable -> L13
        HandlerThread r1 = h;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        r1.getLooper().quit();     // Catch: Throwable -> L13
        r1.interrupt();     // Catch: Throwable -> L13
        h = null;     // Catch: Throwable -> L13
        g = null;     // Catch: Throwable -> L13
    L10:
        Unit r2 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(r0);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized void e(String r9) {
        monitor-enter(this);
        int r0 = ((ArrayList) l).size() - 1;     // Catch: Throwable -> L22
        if (r0 < 0) goto L20;
        int r2 = 0;
    L6:
        int r3 = r2 + 1;     // Catch: Throwable -> L22
        g r4 = (g) ((ArrayList) l).get(r2);     // Catch: Throwable -> L22
        Set<pb> r5 = r4.h;     // Catch: Throwable -> L22
        Set<String> r6 = r4.e;     // Catch: Throwable -> L22
        Iterator<pb> r7 = r5.iterator();     // Catch: Throwable -> L22
    L8:
        if (r7.hasNext() == false) goto L12;
        if (Intrinsics.c(r7.next().b, r9) == false) goto L8;
        boolean r8 = true;
    L13:
        if (r8 == true) goto L15;
    L17:
        if (r3 > r0) goto L20;
        r2 = r3;
        goto L6
    L15:
        if (r6.contains(r9) == true) goto L17;
        r4.e.add(r9);     // Catch: Throwable -> L22
        r4.a++;     // Catch: Throwable -> L22
        goto L17
    L12:
        r8 = false;
    L20:
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    public final synchronized void f() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L21
        int r1 = 0;
        int r2 = ((ArrayList) l).size() - 1;     // Catch: Throwable -> L21
        if (r2 < 0) goto L18;
    L5:
        int r3 = r1 + 1;     // Catch: Throwable -> L21
        g r4 = (g) ((ArrayList) l).get(r1);     // Catch: Throwable -> L21
        if (r4.a == r4.h.size()) goto L26;
    L15:
        if (r3 > r2) goto L18;
        r1 = r3;
        goto L5
    L26:
        d1 r5 = r4.d.get();     // Catch: Exception -> L13 Throwable -> L21
        if (r5 == null) goto L11;
        r5.a(r4);     // Catch: Exception -> L13 Throwable -> L21
    L11:
        r0.add(r4);     // Catch: Exception -> L13 Throwable -> L21
        goto L15
    L13:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("c1", "TAG");     // Catch: Throwable -> L21
        Intrinsics.o("Encountered unexpected error in onAssetFetchSucceeded handler: ", e.getMessage());     // Catch: Throwable -> L21
        w5.a.a(new g2(e));     // Catch: Throwable -> L21
    L18:
        b(r0);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }
}
