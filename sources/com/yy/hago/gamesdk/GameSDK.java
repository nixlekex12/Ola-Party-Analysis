package com.yy.hago.gamesdk;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hago.gamesdk.cache.GameZipProcessor;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class GameSDK {

    @NotNull
    public WeakReference<com.yy.hago.gamesdk.interfaces.d> a;
    private final String b;
    private final GameZipProcessor c;
    private com.yy.hago.gamesdk.bean.c d;
    private final Object e;
    private boolean f;
    private boolean g;
    private final com.yy.hago.gamesdk.statics.b h;
    private final HashMap<String, com.yy.hago.gamesdk.bean.a> i;
    private final e j;
    private final f k;
    private final b l;
    private final g m;
    private final d n;
    private final CopyOnWriteArrayList<Runnable> o;

    @Metadata
    static final class a implements Runnable {
        final /* synthetic */ GameSDK a;
        final /* synthetic */ Ref$ObjectRef b;

        a(GameSDK r1, Ref$ObjectRef r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (com.yy.hago.gamesdk.utils.a.a(new File((String) this.b.element)) != 0) goto L8;
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L9;
            r0.d(GameSDK.h(this.a), "delete file success:" + ((String) this.b.element));
            return;
        L9:
            return;
        }
    }

    @Metadata
    public static final class b implements com.yy.hago.gamesdk.download.a {
        final /* synthetic */ GameSDK a;

        b(GameSDK r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void a(@NotNull String r12, long r13, long r15, @Nullable byte[] r17, int r18) {
            Intrinsics.g(r12, RemoteMessageConst.Notification.URL);
            com.yy.hago.gamesdk.interfaces.d r1 = this.a.t().get();
            if (r1 == null) goto L7;
            com.yy.hago.gamesdk.interfaces.c r2 = r1.c();
            if (r2 == null) goto L7;
            r2.a(r12, r13, r15, r17, r18);
        L7:
            String r3 = com.yy.hago.gamesdk.cache.a.f(r12);
            GameSDK.d(this.a).h(r3, r15);
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void b(@NotNull String r6, @NotNull String r7, int r8) {
            Intrinsics.g(r6, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r7, "dest");
            String r0 = com.yy.hago.gamesdk.cache.a.f(r6);
            com.yy.hago.gamesdk.interfaces.e r1 = com.yy.hago.gamesdk.a.d();
            if (r1 == null) goto L5;
            r1.d(GameSDK.h(this.a), "get file success, url:" + r6 + ", dest:" + r7 + ", relativeDest:" + r0 + " tag:" + r8);
        L5:
            String r9 = com.yy.hago.gamesdk.cache.a.d(r0);
            com.yy.hago.gamesdk.interfaces.d r2 = this.a.t().get();
            if (r2 == null) goto L10;
            com.yy.hago.gamesdk.interfaces.c r3 = r2.c();
            if (r3 == null) goto L10;
            r3.onGetFileSuccess(r6, r9, r8, false);
        L10:
            GameSDK.d(this.a).i(r0, GameSDK.d(this.a).d());
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void c(@NotNull String r5, int r6, @Nullable String r7, int r8) {
            Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L5;
            r0.e(GameSDK.h(this.a), "get file fail, url:" + r5 + ", code:" + r6 + ", msg:" + r7 + ", tag:" + r8);
        L5:
            com.yy.hago.gamesdk.interfaces.d r1 = this.a.t().get();
            if (r1 == null) goto L10;
            com.yy.hago.gamesdk.interfaces.c r2 = r1.c();
            if (r2 == null) goto L10;
            r2.onGetFileFail(r5, r8, r6, r7);
        L10:
            GameSDK.d(this.a).i(com.yy.hago.gamesdk.cache.a.f(r5), GameSDK.d(this.a).c());
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ GameSDK a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ com.yy.hago.gamesdk.callback.a d;

        c(GameSDK r1, String r2, int r3, com.yy.hago.gamesdk.callback.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameSDK.a(this.a, this.b, this.c, this.d);
        }
    }

    @Metadata
    public static final class d implements com.yy.hago.gamesdk.callback.a {
        final /* synthetic */ GameSDK a;

        d(GameSDK r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void a(@NotNull String r2, @NotNull String r3, int r4, boolean r5) {
            Intrinsics.g(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r3, "relativePath");
            com.yy.hago.gamesdk.interfaces.d r0 = this.a.t().get();
            if (r0 == null) goto L7;
            com.yy.hago.gamesdk.interfaces.c r1 = r0.c();
            if (r1 == null) goto L7;
            r1.onGetFileSuccess(r2, r3, r4, r5);
        L7:
            GameSDK.d(this.a).i(r3, GameSDK.d(this.a).e());
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void b(@NotNull String r4, @NotNull String r5, @NotNull String r6, int r7, int r8) {
            Intrinsics.g(r4, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r5, "relativePath");
            Intrinsics.g(r6, "filePath");
            String r9 = com.yy.hago.gamesdk.cache.a.d(r5);
            com.yy.hago.gamesdk.interfaces.e r10 = com.yy.hago.gamesdk.a.d();
            if (r10 == null) goto L5;
            r10.d(GameSDK.h(this.a), "file not valid or not exist " + r7 + " ,url:" + r4 + ", savePath:" + r9);
        L5:
            com.yy.hago.gamesdk.interfaces.d r11 = this.a.t().get();
            if (r11 == null) goto L11;
            com.yy.hago.gamesdk.interfaces.c r12 = r11.c();
            if (r12 == null) goto L12;
            r12.b(r4, r9, GameSDK.b(this.a), r8);
            return;
        L12:
            return;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void c(int r4) {
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L5;
            r0.d(GameSDK.h(this.a), "file not in manifest");
        L5:
            com.yy.hago.gamesdk.interfaces.d r1 = this.a.t().get();
            if (r1 == null) goto L11;
            com.yy.hago.gamesdk.interfaces.c r2 = r1.c();
            if (r2 == null) goto L12;
            r2.fileNotInManifest(r4);
            return;
        L12:
            return;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void d(@NotNull String r5, @NotNull String r6, @NotNull String r7, int r8) {
            Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r6, "relativePath");
            Intrinsics.g(r7, "filePath");
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L5;
            r0.d(GameSDK.h(this.a), "file in cache:" + r6);
        L5:
            com.yy.hago.gamesdk.interfaces.d r1 = this.a.t().get();
            if (r1 == null) goto L10;
            com.yy.hago.gamesdk.interfaces.c r2 = r1.c();
            if (r2 == null) goto L10;
            r2.onGetFileSuccess(r5, r7, r8, true);
        L10:
            GameSDK.d(this.a).i(r6, GameSDK.d(this.a).b());
        }
    }

    @Metadata
    public static final class e implements com.yy.hago.gamesdk.callback.b {
        final /* synthetic */ GameSDK a;

        e(GameSDK r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.callback.b
        public void a(int r3) {
            Object r4 = GameSDK.f(this.a);
            monitor-enter(r4);
            Iterator r0 = GameSDK.i(this.a).iterator();     // Catch: Throwable -> L11
        L6:
            if (r0.hasNext() == false) goto L8;
            ((Runnable) r0.next()).run();     // Catch: Throwable -> L11
            goto L6
        L8:
            GameSDK.i(this.a).clear();     // Catch: Throwable -> L11
            Unit r1 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r4);
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    @Metadata
    public static final class f implements com.yy.hago.gamesdk.download.a {
        final /* synthetic */ GameSDK a;

        f(GameSDK r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void a(@NotNull String r2, long r3, long r5, @Nullable byte[] r7, int r8) {
            Intrinsics.g(r2, RemoteMessageConst.Notification.URL);
            com.yy.hago.gamesdk.interfaces.d r4 = this.a.t().get();
            if (r4 == null) goto L6;
            r4.f("hg.downloadProgress", r8, j0.k(new Pair[]{o.a("current", Long.valueOf(r3)), o.a("total", Long.valueOf(r5))}));
            return;
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void b(@NotNull String r6, @NotNull String r7, int r8) {
            Intrinsics.g(r6, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r7, "dest");
            String r0 = com.yy.hago.gamesdk.cache.a.f(r6);
            com.yy.hago.gamesdk.interfaces.e r1 = com.yy.hago.gamesdk.a.d();
            if (r1 == null) goto L5;
            r1.d(GameSDK.h(this.a), "get file success, url:" + r6 + ", dest:" + r7 + ", relativeDest:" + r0 + " tag:" + r8);
        L5:
            com.yy.hago.gamesdk.interfaces.d r9 = this.a.t().get();
            if (r9 == null) goto L9;
            r9.f("hg.download", r8, j0.k(new Pair[]{o.a("code", 0), o.a(CrashHianalyticsData.MESSAGE, "success")}));
            return;
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void c(@NotNull String r5, int r6, @Nullable String r7, int r8) {
            Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L5;
            r0.e(GameSDK.h(this.a), "manualDownloadCallback get file fail, url:" + r5 + ", code:" + r6 + ", msg:" + r7 + ", tag:" + r8);
        L5:
            com.yy.hago.gamesdk.interfaces.d r9 = this.a.t().get();
            if (r9 == null) goto L9;
            r9.f("hg.download", r8, j0.k(new Pair[]{o.a("code", Integer.valueOf(r6)), o.a(CrashHianalyticsData.MESSAGE, Intrinsics.o(r7, ""))}));
            return;
        }
    }

    @Metadata
    public static final class g implements com.yy.hago.gamesdk.callback.a {
        final /* synthetic */ GameSDK a;

        g(GameSDK r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void a(@NotNull String r3, @NotNull String r4, int r5, boolean r6) {
            Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r4, "relativePath");
            com.yy.hago.gamesdk.interfaces.e r7 = com.yy.hago.gamesdk.a.d();
            if (r7 == null) goto L5;
            r7.e(GameSDK.h(this.a), "manualDownloadCallback fileInPkg " + r3);
        L5:
            com.yy.hago.gamesdk.interfaces.d r8 = this.a.t().get();
            if (r8 == null) goto L9;
            r8.f("hg.download", r5, j0.k(new Pair[]{o.a("code", -2), o.a(CrashHianalyticsData.MESSAGE, "file in main game package, can't download")}));
            return;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void b(@NotNull String r4, @NotNull String r5, @NotNull String r6, int r7, int r8) {
            Intrinsics.g(r4, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r5, "relativePath");
            Intrinsics.g(r6, "filePath");
            String r9 = com.yy.hago.gamesdk.cache.a.d(r5);
            com.yy.hago.gamesdk.interfaces.e r10 = com.yy.hago.gamesdk.a.d();
            if (r10 == null) goto L5;
            r10.d(GameSDK.h(this.a), "file not valid or not exist " + r7 + " ,url:" + r4 + ", savePath:" + r9);
        L5:
            com.yy.hago.gamesdk.interfaces.d r11 = this.a.t().get();
            if (r11 == null) goto L11;
            com.yy.hago.gamesdk.interfaces.c r12 = r11.c();
            if (r12 == null) goto L12;
            r12.b(r4, r9, GameSDK.g(this.a), r8);
            return;
        L12:
            return;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void c(int r6) {
            com.yy.hago.gamesdk.interfaces.e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L5;
            r0.e(GameSDK.h(this.a), "manualDownloadCallback file not in manifest");
        L5:
            com.yy.hago.gamesdk.interfaces.d r1 = this.a.t().get();
            if (r1 == null) goto L9;
            r1.f("hg.download", r6, j0.k(new Pair[]{o.a("code", -1), o.a(CrashHianalyticsData.MESSAGE, "file not in game package, can't download")}));
            return;
        }

        @Override // com.yy.hago.gamesdk.callback.a
        public void d(@NotNull String r4, @NotNull String r5, @NotNull String r6, int r7) {
            Intrinsics.g(r4, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r5, "relativePath");
            Intrinsics.g(r6, "filePath");
            com.yy.hago.gamesdk.interfaces.e r8 = com.yy.hago.gamesdk.a.d();
            if (r8 == null) goto L5;
            r8.d(GameSDK.h(this.a), "file in cache:" + r5);
        L5:
            com.yy.hago.gamesdk.interfaces.d r9 = this.a.t().get();
            if (r9 == null) goto L8;
            r9.f("hg.download", r7, j0.k(new Pair[]{o.a("code", 0), o.a(CrashHianalyticsData.MESSAGE, "success")}));
        L8:
            GameSDK.d(this.a).i(r5, GameSDK.d(this.a).b());
        }
    }

    @Metadata
    static final class h implements Runnable {
        final /* synthetic */ GameSDK a;
        final /* synthetic */ com.yy.hago.gamesdk.interfaces.a b;

        h(GameSDK r1, com.yy.hago.gamesdk.interfaces.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hago.gamesdk.a.a().k(GameSDK.c(this.a).e(), this.b);
        }
    }

    public GameSDK() {
        this.b = "GameSDK";
        this.c = new GameZipProcessor();
        this.e = new Object();
        this.h = new com.yy.hago.gamesdk.statics.b();
        this.i = new HashMap();
        this.j = new e(this);
        this.k = new f(this);
        this.l = new b(this);
        this.m = new g(this);
        this.n = new d(this);
        this.o = new CopyOnWriteArrayList();
    }

    private final String B(List<String> r3) {
        JSONArray r0 = new JSONArray();
        Iterator<String> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.put(r4.next());
        goto L4
    L6:
        String r5 = r0.toString();
        Intrinsics.d(r5, "jArray.toString()");
        return r5;
    }

    public static final /* synthetic */ void a(GameSDK r0, @NotNull String r1, int r2, @NotNull com.yy.hago.gamesdk.callback.a r3) {
        r0.n(r1, r2, r3);
    }

    @NotNull
    public static final /* synthetic */ b b(GameSDK r0) {
        return r0.l;
    }

    @NotNull
    public static final /* synthetic */ com.yy.hago.gamesdk.bean.c c(GameSDK r1) {
        com.yy.hago.gamesdk.bean.c r2 = r1.d;
        if (r2 != null) goto L5;
        Intrinsics.x("gameConfig");
    L5:
        return r2;
    }

    @NotNull
    public static final /* synthetic */ com.yy.hago.gamesdk.statics.b d(GameSDK r0) {
        return r0.h;
    }

    @NotNull
    public static final /* synthetic */ GameZipProcessor e(GameSDK r0) {
        return r0.c;
    }

    @NotNull
    public static final /* synthetic */ Object f(GameSDK r0) {
        return r0.e;
    }

    @NotNull
    public static final /* synthetic */ f g(GameSDK r0) {
        return r0.k;
    }

    @NotNull
    public static final /* synthetic */ String h(GameSDK r0) {
        return r0.b;
    }

    @NotNull
    public static final /* synthetic */ CopyOnWriteArrayList i(GameSDK r0) {
        return r0.o;
    }

    private final void k(String r4) {
        com.yy.hago.gamesdk.bean.a r0 = new com.yy.hago.gamesdk.bean.a(r4, "null", com.yy.hago.gamesdk.bean.b.b());
        r0.d(true);
        this.i.put(r4, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    private final void l(String r4, int r5) {
        Ref$ObjectRef r6 = new Ref$ObjectRef();
        r6.element = com.yy.hago.gamesdk.cache.a.d(r4);
        com.yy.hago.gamesdk.interfaces.e r7 = com.yy.hago.gamesdk.a.d();
        if (r7 == null) goto L5;
        r7.d(this.b, "deleteFile actuallSavePath:" + ((String) r6.element));
    L5:
        com.yy.hago.gamesdk.interfaces.b r8 = com.yy.hago.gamesdk.a.b();
        if (r8 == null) goto L9;
        r8.a(new a(this, r6));
        return;
    }

    private final void n(final String r6, final int r7, final com.yy.hago.gamesdk.callback.a r8) {
        o("downloadFile");
        com.yy.hago.gamesdk.bean.c r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("gameConfig");
    L5:
        com.yy.hago.gamesdk.remotedebug.a r1 = r0.c();
        if (r1 == null) goto L8;
        r1.e(r6);
    L8:
        Object r2 = this.e;
        monitor-enter(r2);
    L24:
        th = move-exception;
        throw th;
    L11:
        if (this.c.p() == true) goto L20;
        com.yy.hago.gamesdk.interfaces.e r3 = com.yy.hago.gamesdk.a.d();     // Catch: Throwable -> L24
        if (r3 == null) goto L15;
        r3.d(this.b, "cache task! " + r6);     // Catch: Throwable -> L24
    L15:
        this.o.add(new c(this, r6, r7, r8));     // Catch: Throwable -> L24
        if (this.g == true) goto L18;
        this.g = true;     // Catch: Throwable -> L24
        this.c.u(this.j);     // Catch: Throwable -> L24
    L18:
        monitor-exit(r2);
        return;
    L20:
        Unit r4 = Unit.a;     // Catch: Throwable -> L24
        monitor-exit(r2);
        p(r6, r8, r7, new GameSDK$downloadFile$2(this, r6, r7, r8));
    }

    private final void o(String r4) {
        if (this.f == false) goto L6;
        return;
    L6:
        throw new RuntimeException("can not invoke " + r4 + "() before init");
    }

    private final void p(String r2, com.yy.hago.gamesdk.callback.a r3, int r4, Function1<? super Boolean, Unit> r5) {
        if (this.i.get(r2) == null) goto L5;
        r3.d(r2, r2, r2, r4);
        Boolean r6 = Boolean.TRUE;
    L6:
        r5.invoke(r6);
        return;
    L5:
        r6 = Boolean.FALSE;
        goto L6
    }

    public void A(@NotNull com.yy.hago.gamesdk.interfaces.a<com.yy.hago.gamesdk.api.c> r3) {
        Intrinsics.g(r3, "callback");
        o("requestGameToken");
        WeakReference<com.yy.hago.gamesdk.interfaces.d> r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("hagoBridge");
    L5:
        com.yy.hago.gamesdk.interfaces.d r1 = r0.get();
        if (r1 == null) goto L11;
        com.yy.hago.gamesdk.interfaces.b r2 = r1.h();
        if (r2 == null) goto L12;
        r2.a(new h(this, r3));
        return;
    L12:
        return;
    }

    public void j(@NotNull String r1, boolean r2) {
        Intrinsics.g(r1, "relativePath");
        this.c.k(r1);
    }

    public void m(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "fileUrl");
        n(com.yy.hago.gamesdk.cache.a.e(r2), r3, this.n);
    }

    @NotNull
    public List<Integer> q() {
        com.yy.hago.gamesdk.api.c r0 = com.yy.hago.gamesdk.a.a().i();
        if (r0 != null) goto L6;
        Intrinsics.r();
    L6:
        return r0.a();
    }

    @NotNull
    public List<String> r() {
        return this.h.a();
    }

    @NotNull
    public com.yy.hago.gamesdk.statics.a s() {
        return this.h.f();
    }

    @NotNull
    public final WeakReference<com.yy.hago.gamesdk.interfaces.d> t() {
        WeakReference<com.yy.hago.gamesdk.interfaces.d> r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("hagoBridge");
    L5:
        return r0;
    }

    @NotNull
    public List<String> u() {
        return this.h.g();
    }

    @NotNull
    public Object v(@NotNull String r5, @NotNull Map<String, ? extends Object> r6, int r7) {
        Intrinsics.g(r5, "type");
        Intrinsics.g(r6, "msgObj");
        String r1 = null;
        switch(r5.hashCode()) {
            case -2077502930: goto L236;
            case -2035260896: goto L211;
            case -1383982867: goto L203;
            case -1357559368: goto L195;
            case -1220926751: goto L189;
            case -1076110185: goto L182;
            case -911540865: goto L137;
            case 450004645: goto L96;
            case 805446012: goto L65;
            case 959140218: goto L58;
            case 1041362044: goto L52;
            case 1284019380: goto L44;
            case 1300073423: goto L37;
            case 1357523386: goto L31;
            case 1369279269: goto L23;
            case 1382788498: goto L17;
            case 1612313843: goto L6;
            default: goto L244;
        };
    L6:
        if (r5.equals("hg.apiHost") == false) goto L244;
        WeakReference<com.yy.hago.gamesdk.interfaces.d> r8 = this.a;
        if (r8 != null) goto L10;
        Intrinsics.x("hagoBridge");
    L10:
        com.yy.hago.gamesdk.interfaces.d r9 = r8.get();
        if (r9 == null) goto L15;
        String r10 = r9.g();
        if (r10 == null) goto L15;
        return r10;
    L15:
        return "";
    L17:
        if (r5.equals("hg.createObjectByPass") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r11 = this.d;
        if (r11 != null) goto L21;
        Intrinsics.x("gameConfig");
    L21:
        List<String> r12 = r11.b();
    L252:
        return B(r12);
    L23:
        if (r5.equals("hg.roomId") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r13 = this.d;
        if (r13 != null) goto L27;
        Intrinsics.x("gameConfig");
    L27:
        String r14 = r13.j();
        if (r14 == null) goto L15;
        return r14;
    L31:
        if (r5.equals("hg.cacheDir") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r15 = this.d;
        if (r15 != null) goto L251;
        Intrinsics.x("gameConfig");
    L251:
        return r15.a();
    L37:
        if (r5.equals("hg.functionByPass") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r16 = this.d;
        if (r16 != null) goto L41;
        Intrinsics.x("gameConfig");
    L41:
        r12 = r16.d();
        goto L252
    L44:
        if (r5.equals("hg.openid") == false) goto L244;
        com.yy.hago.gamesdk.api.c r17 = com.yy.hago.gamesdk.a.a().i();
        if (r17 != null) goto L48;
        return "no_openid";
    L48:
        return r17.d();
    L52:
        if (r5.equals("hg.gameId") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r18 = this.d;
        if (r18 != null) goto L253;
        Intrinsics.x("gameConfig");
    L253:
        return r18.e();
    L58:
        if (r5.equals("hg.delete") == false) goto L244;
        Object r19 = r6.get("uri");
        if (r19 == null) goto L261;
        l(r19.toString(), r7);
        Unit r20 = Unit.a;
        return "";
    L261:
        return "";
    L65:
        if (r5.equals("hg.code") == false) goto L244;
        Object r21 = com.yy.hago.gamesdk.a.a().g();
        monitor-enter(r21);
    L92:
        th = move-exception;
        throw th;
    L69:
        if (com.yy.hago.gamesdk.a.a().i() == null) goto L75;
        com.yy.hago.gamesdk.api.c r22 = com.yy.hago.gamesdk.a.a().i();     // Catch: Throwable -> L92
        if (r22 != null) goto L74;
        Intrinsics.r();     // Catch: Throwable -> L92
    L74:
        if (Intrinsics.c(r22.b(), "no_code") == true) goto L75;
    L84:
        Unit r23 = Unit.a;     // Catch: Throwable -> L92
        monitor-exit(r21);
        com.yy.hago.gamesdk.api.c r24 = com.yy.hago.gamesdk.a.a().i();
        if (r24 != null) goto L89;
        return "no_code";
    L89:
        return r24.b();
    L75:
        com.yy.hago.gamesdk.interfaces.e r25 = com.yy.hago.gamesdk.a.d();     // Catch: Throwable -> L92
        if (r25 == null) goto L78;
        r25.i(this.b, "hg.code tokenData is null wait on lock");     // Catch: Throwable -> L92
        Unit r26 = Unit.a;     // Catch: Throwable -> L92
    L78:
        com.yy.hago.gamesdk.a.a().g().wait(8000);     // Catch: Throwable -> L92
        com.yy.hago.gamesdk.interfaces.e r27 = com.yy.hago.gamesdk.a.d();     // Catch: Throwable -> L92
        if (r27 == null) goto L84;
        String r28 = this.b;     // Catch: Throwable -> L92
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L92
        r0.append("hg.code tokenData is null wait on lock end ");     // Catch: Throwable -> L92
        com.yy.hago.gamesdk.api.c r2 = com.yy.hago.gamesdk.a.a().i();     // Catch: Throwable -> L92
        if (r2 == null) goto L83;
        r1 = r2.b();     // Catch: Throwable -> L92
    L83:
        r0.append(r1);     // Catch: Throwable -> L92
        r27.i(r28, r0.toString());     // Catch: Throwable -> L92
        Unit r29 = Unit.a;     // Catch: Throwable -> L92
        goto L84
    L96:
        if (r5.equals("hg.getSubModule") == false) goto L244;
        Object r30 = com.yy.hago.gamesdk.a.a().g();
        monitor-enter(r30);
    L133:
        th = move-exception;
        throw th;
    L100:
        if (com.yy.hago.gamesdk.a.a().i() == null) goto L106;
        com.yy.hago.gamesdk.api.c r31 = com.yy.hago.gamesdk.a.a().i();     // Catch: Throwable -> L133
        if (r31 != null) goto L105;
        Intrinsics.r();     // Catch: Throwable -> L133
    L105:
        if (Intrinsics.c(r31.b(), "no_code") == true) goto L106;
    L115:
        Unit r32 = Unit.a;     // Catch: Throwable -> L133
        monitor-exit(r30);
        Object r33 = r6.get("id");
        if (r33 == null) goto L131;
        com.yy.hago.gamesdk.api.c r34 = com.yy.hago.gamesdk.a.a().i();
        if (r34 != null) goto L122;
        return "";
    L122:
        if (Intrinsics.c(r34.b(), "no_code") == false) goto L125;
        return "";
    L125:
        com.yy.hago.gamesdk.api.c r35 = com.yy.hago.gamesdk.a.a().i();
        if (r35 != null) goto L128;
        Intrinsics.r();
    L128:
        String r36 = r35.c().get(Integer.valueOf(Integer.parseInt(r33.toString())));
        if (r36 == null) goto L263;
        return r36;
    L263:
        return "";
    L131:
        return "";
    L106:
        com.yy.hago.gamesdk.interfaces.e r37 = com.yy.hago.gamesdk.a.d();     // Catch: Throwable -> L133
        if (r37 == null) goto L109;
        r37.i(this.b, "hg.getSubModule tokenData is null wait on lock");     // Catch: Throwable -> L133
        Unit r38 = Unit.a;     // Catch: Throwable -> L133
    L109:
        com.yy.hago.gamesdk.a.a().g().wait(5000);     // Catch: Throwable -> L133
        com.yy.hago.gamesdk.interfaces.e r39 = com.yy.hago.gamesdk.a.d();     // Catch: Throwable -> L133
        if (r39 == null) goto L115;
        String r3 = this.b;     // Catch: Throwable -> L133
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L133
        r4.append("hg.getSubModule tokenData is null wait on lock end ");     // Catch: Throwable -> L133
        com.yy.hago.gamesdk.api.c r40 = com.yy.hago.gamesdk.a.a().i();     // Catch: Throwable -> L133
        if (r40 == null) goto L114;
        r1 = r40.b();     // Catch: Throwable -> L133
    L114:
        r4.append(r1);     // Catch: Throwable -> L133
        r39.i(r3, r4.toString());     // Catch: Throwable -> L133
        Unit r41 = Unit.a;     // Catch: Throwable -> L133
        goto L115
    L137:
        if (r5.equals("hg.getSystemInfoSync") == false) goto L244;
        JSONObject r42 = new JSONObject();
        com.yy.hago.gamesdk.bean.c r43 = this.d;
        if (r43 != null) goto L141;
        Intrinsics.x("gameConfig");
    L141:
        r42.put("brand", r43.k().a());
        com.yy.hago.gamesdk.bean.c r44 = this.d;
        if (r44 != null) goto L144;
        Intrinsics.x("gameConfig");
    L144:
        r42.put("model", r44.k().e());
        com.yy.hago.gamesdk.bean.c r45 = this.d;
        if (r45 != null) goto L147;
        Intrinsics.x("gameConfig");
    L147:
        r42.put("pixelRatio", r45.k().h());
        com.yy.hago.gamesdk.bean.c r46 = this.d;
        if (r46 != null) goto L150;
        Intrinsics.x("gameConfig");
    L150:
        r42.put("screenWidth", r46.k().j());
        com.yy.hago.gamesdk.bean.c r47 = this.d;
        if (r47 != null) goto L153;
        Intrinsics.x("gameConfig");
    L153:
        r42.put("screenHeight", r47.k().i());
        com.yy.hago.gamesdk.bean.c r48 = this.d;
        if (r48 != null) goto L156;
        Intrinsics.x("gameConfig");
    L156:
        r42.put("windowWidth", r48.k().m());
        com.yy.hago.gamesdk.bean.c r49 = this.d;
        if (r49 != null) goto L159;
        Intrinsics.x("gameConfig");
    L159:
        r42.put("windowHeight", r49.k().l());
        com.yy.hago.gamesdk.bean.c r50 = this.d;
        if (r50 != null) goto L162;
        Intrinsics.x("gameConfig");
    L162:
        r42.put("statusBarHeight", r50.k().k());
        com.yy.hago.gamesdk.bean.c r51 = this.d;
        if (r51 != null) goto L165;
        Intrinsics.x("gameConfig");
    L165:
        r42.put("language", r51.k().d());
        com.yy.hago.gamesdk.bean.c r52 = this.d;
        if (r52 != null) goto L168;
        Intrinsics.x("gameConfig");
    L168:
        r42.put("countryCode", r52.k().b());
        com.yy.hago.gamesdk.bean.c r53 = this.d;
        if (r53 != null) goto L171;
        Intrinsics.x("gameConfig");
    L171:
        r42.put("env", r53.k().c());
        com.yy.hago.gamesdk.bean.c r54 = this.d;
        if (r54 != null) goto L174;
        Intrinsics.x("gameConfig");
    L174:
        r42.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, r54.k().f());
        com.yy.hago.gamesdk.bean.c r55 = this.d;
        if (r55 != null) goto L177;
        Intrinsics.x("gameConfig");
    L177:
        Iterator<Map.Entry<String, Object>> r56 = r55.l().entrySet().iterator();
    L179:
        if (r56.hasNext() == false) goto L234;
        Map.Entry<String, Object> r57 = r56.next();
        r42.put(r57.getKey(), r57.getValue());
    L234:
        String r58 = r42.toString();
        Intrinsics.d(r58, "jsonObj.toString()");
        return r58;
    L182:
        if (r5.equals("hg.download") == false) goto L244;
        Object r59 = r6.get("uri");
        if (r59 == null) goto L264;
        n(r59.toString(), r7, this.m);
        Unit r60 = Unit.a;
        return "";
    L264:
        return "";
    L189:
        if (r5.equals("hg.uid") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r61 = this.d;
        if (r61 != null) goto L254;
        Intrinsics.x("gameConfig");
    L254:
        return Long.valueOf(r61.m().h());
    L195:
        if (r5.equals("hg.gameInviteInfo") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r62 = this.d;
        if (r62 != null) goto L199;
        Intrinsics.x("gameConfig");
    L199:
        String r63 = r62.f();
        if (r63 == null) goto L15;
        return r63;
    L203:
        if (r5.equals("hg.imageResizeParam") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r64 = this.d;
        if (r64 != null) goto L207;
        Intrinsics.x("gameConfig");
    L207:
        String r65 = r64.i();
        if (r65 == null) goto L15;
        return r65;
    L211:
        if (r5.equals("hg.getUserInfo") == false) goto L244;
        r42 = new JSONObject();
        com.yy.hago.gamesdk.bean.c r66 = this.d;
        if (r66 != null) goto L215;
        Intrinsics.x("gameConfig");
    L215:
        r42.put("nickName", r66.m().f());
        com.yy.hago.gamesdk.bean.c r67 = this.d;
        if (r67 != null) goto L218;
        Intrinsics.x("gameConfig");
    L218:
        r42.put("avatarUrl", r67.m().a());
        com.yy.hago.gamesdk.bean.c r68 = this.d;
        if (r68 != null) goto L221;
        Intrinsics.x("gameConfig");
    L221:
        r42.put("gender", r68.m().d());
        com.yy.hago.gamesdk.bean.c r69 = this.d;
        if (r69 != null) goto L224;
        Intrinsics.x("gameConfig");
    L224:
        r42.put("country", r69.m().c());
        com.yy.hago.gamesdk.bean.c r70 = this.d;
        if (r70 != null) goto L227;
        Intrinsics.x("gameConfig");
    L227:
        r42.put("province", r70.m().g());
        com.yy.hago.gamesdk.bean.c r71 = this.d;
        if (r71 != null) goto L230;
        Intrinsics.x("gameConfig");
    L230:
        r42.put("city", r71.m().b());
        com.yy.hago.gamesdk.bean.c r72 = this.d;
        if (r72 != null) goto L233;
        Intrinsics.x("gameConfig");
    L233:
        r42.put("language", r72.m().e());
        goto L234
    L236:
        if (r5.equals("hg.gameUrl") == false) goto L244;
        com.yy.hago.gamesdk.bean.c r73 = this.d;
        if (r73 != null) goto L240;
        Intrinsics.x("gameConfig");
    L240:
        String r74 = r73.h();
        if (r74 == null) goto L15;
        return r74;
    L244:
        return new Object();
    }

    public void w(boolean r4, @NotNull com.yy.hago.gamesdk.interfaces.d r5) {
        Intrinsics.g(r5, "bridge");
        com.yy.hago.gamesdk.a.h(r4);
        this.a = new WeakReference(r5);
        if (com.yy.hago.gamesdk.a.c() == true) goto L13;
        com.yy.hago.gamesdk.a.i(r5.h());
        com.yy.hago.gamesdk.a.k(r5.e());
        com.yy.hago.gamesdk.a.l(r5.b());
        WeakReference<com.yy.hago.gamesdk.interfaces.d> r6 = this.a;
        if (r6 != null) goto L7;
        Intrinsics.x("hagoBridge");
    L7:
        com.yy.hago.gamesdk.interfaces.d r7 = r6.get();
        if (r7 == null) goto L12;
        com.yy.hago.gamesdk.interfaces.e r8 = r7.e();
        if (r8 == null) goto L12;
        r8.i("GameSDK", "init isDebug:" + com.yy.hago.gamesdk.a.f());
    L12:
        com.yy.hago.gamesdk.a.g(new com.yy.hago.gamesdk.api.a(r5));
        com.yy.hago.gamesdk.cache.a.e.m(r5);
        com.yy.hago.gamesdk.a.j(true);
    L13:
        Object r9 = com.yy.hago.gamesdk.a.a().g();
        monitor-enter(r9);
        com.yy.hago.gamesdk.a.a().l(null);     // Catch: Throwable -> L18
        com.yy.hago.gamesdk.a.a().g().notifyAll();     // Catch: Throwable -> L18
        Unit r10 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r9);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public void x(@NotNull com.yy.hago.gamesdk.bean.c r4) {
        Intrinsics.g(r4, "config");
        this.d = r4;
        com.yy.hago.gamesdk.a.a().f().i(r4.m().h());
        com.yy.hago.gamesdk.bean.c r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("gameConfig");
    L6:
        if (r0.c() == null) goto L14;
        com.yy.hago.gamesdk.bean.c r1 = this.d;
        if (r1 != null) goto L10;
        Intrinsics.x("gameConfig");
    L10:
        com.yy.hago.gamesdk.remotedebug.a r2 = r1.c();
        if (r2 == null) goto L14;
        r2.c(r4.g());
    L14:
        if (this.f == false) goto L19;
        com.yy.hago.gamesdk.interfaces.e r5 = com.yy.hago.gamesdk.a.d();
        if (r5 == null) goto L27;
        r5.d(this.b, "has init ,return now");
        return;
    L27:
        return;
    L19:
        this.f = true;
        com.yy.hago.gamesdk.cache.a r6 = com.yy.hago.gamesdk.cache.a.e;
        com.yy.hago.gamesdk.bean.c r3 = this.d;
        if (r3 != null) goto L22;
        Intrinsics.x("gameConfig");
    L22:
        r6.n(r3.a());
        com.yy.hago.gamesdk.bean.c r7 = this.d;
        if (r7 != null) goto L25;
        Intrinsics.x("gameConfig");
    L25:
        r6.o(r7.g());
    }

    public final void y(@Nullable String r6, @Nullable String r7, int r8, @Nullable Long r9) {
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.hashCode() == (-1913216665)) goto L9;
        return;
    L9:
        if (r6.equals("hg.setDownloadedFileInCache") == false) goto L27;
        String r10 = new JSONObject(r7).getString("fullPath");     // Catch: Exception -> L20
        Intrinsics.d(r10, "path");     // Catch: Exception -> L20
        k(r10);     // Catch: Exception -> L20
        HashMap r11 = new HashMap();     // Catch: Exception -> L20
        String r12 = new JSONObject().put("code", 0).put("fullPath", r10).toString();     // Catch: Exception -> L20
        Intrinsics.d(r12, "JSONObject()\n           …llPath\", path).toString()");     // Catch: Exception -> L20
        r11.put("jsonData", r12);     // Catch: Exception -> L20
        if (r9 != null) goto L13;
        Intrinsics.r();     // Catch: Exception -> L20
    L13:
        r11.put("objectId", r9);     // Catch: Exception -> L20
        r11.put("version", 1);     // Catch: Exception -> L20
        WeakReference<com.yy.hago.gamesdk.interfaces.d> r13 = this.a;     // Catch: Exception -> L20
        if (r13 != null) goto L16;
        Intrinsics.x("hagoBridge");     // Catch: Exception -> L20
    L16:
        com.yy.hago.gamesdk.interfaces.d r14 = r13.get();     // Catch: Exception -> L20
        if (r14 == null) goto L28;
        r14.f("hg.setDownloadedFileInCache.callback", r8, r11);     // Catch: Exception -> L20
        return;
    L28:
        return;
    L20:
        e = move-exception;
        com.yy.hago.gamesdk.interfaces.e r15 = com.yy.hago.gamesdk.a.d();
        if (r15 == null) goto L29;
        r15.e(this.b, "setCacheFileWithAbsPath error " + e);
        return;
    L29:
        return;
    }

    public void z(@NotNull Context r9, @NotNull String r10, int r11, @NotNull com.yy.hago.gamesdk.interfaces.a<String> r12, boolean r13) {
        Intrinsics.g(r9, "ctx");
        Intrinsics.g(r10, "path");
        Intrinsics.g(r12, "callback");
        o("preLoadGameZip");
        GameZipProcessor r1 = this.c;
        com.yy.hago.gamesdk.bean.c r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("gameConfig");
    L5:
        r1.s(r9, r10, r0.e(), r11, r12, r13);
    }
}
