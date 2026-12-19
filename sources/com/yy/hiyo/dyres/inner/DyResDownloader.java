package com.yy.hiyo.dyres.inner;

import android.text.TextUtils;
import com.hiyo.grace.r1;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.download.pause.DownloadPauseBusiness;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DyResDownloader implements com.yy.base.download.pause.d {

    @NotNull
    public static final a l = null;

    @Nullable
    private volatile String a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final Map<com.yy.hiyo.dyres.inner.d, List<com.yy.hiyo.dyres.inner.b>> c;

    @NotNull
    private final Map<com.yy.hiyo.dyres.inner.d, DrDownloadInfo> d;

    @NotNull
    private final List<com.yy.hiyo.dyres.inner.d> f;
    private int g;

    @NotNull
    private final kotlin.j h;
    private boolean i;
    private volatile boolean j;

    @Nullable
    private com.yy.base.download.pause.c k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.hiyo.grace.components.converter.file.a {
        final /* synthetic */ DyResDownloader a;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d b;

        b(DyResDownloader r1, com.yy.hiyo.dyres.inner.d r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(File r0, DyResDownloader r1, com.yy.hiyo.dyres.inner.d r2) {
            f(r0, r1, r2);
        }

        public static /* synthetic */ void d(DyResDownloader r0, com.yy.hiyo.dyres.inner.d r1, Throwable r2) {
            e(r0, r1, r2);
        }

        private static final void e(DyResDownloader r2, com.yy.hiyo.dyres.inner.d r3, Throwable r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$dr");
            DyResDownloader.j(r2).remove(r3);
            StringBuilder r0 = new StringBuilder();
            r0.append("download fail ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            DyResDownloader.g(r2, r3, r0.toString());
            return;
        L5:
            r5 = null;
            goto L6
        }

        private static final void f(File r3, DyResDownloader r4, com.yy.hiyo.dyres.inner.d r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$dr");
            if (r3 == null) goto L5;
            String r6 = r3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");
            DyResDownloader.i(r4, r5, r6);
            return;
        L5:
            com.yy.base.logger.m.d("DyResDownloader", "download succeed, but file is null ResUrl: " + r5.f(), new Object[0]);
            DyResDownloader.g(r4, r5, "download succeed, but file is null ResUrl: " + r5.f());
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public boolean a() {
            return false;
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public void b(long r1, long r3) {
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<File> r4, @Nullable final Throwable r5) {
            com.yy.base.logger.m.c("DyResDownloader", "downloadRes error", r5, new Object[0]);
            com.yy.base.taskexecutor.j r6 = DyResDownloader.l(this.a);
            final DyResDownloader r0 = this.a;
            final com.yy.hiyo.dyres.inner.d r1 = this.b;
            r6.execute(new k(r0, r1, r5), 0);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<File> r4, @Nullable r1<File> r5) {
            String r6 = null;
            if (r5 == null) goto L5;
            final File r7 = r5.c();
        L6:
            Object[] r0 = new Object[1];
            if (r7 == null) goto L9;
            r6 = r7.getAbsolutePath();
        L9:
            r0[0] = r6;
            com.yy.base.logger.m.l("DyResDownloader", "downloadRes onResponse file: %s", r0);
            com.yy.base.taskexecutor.j r8 = DyResDownloader.l(this.a);
            final DyResDownloader r1 = this.a;
            final com.yy.hiyo.dyres.inner.d r2 = this.b;
            r8.execute(new l(r7, r1, r2), 0);
            return;
        L5:
            r7 = null;
            goto L6
        }
    }

    public static final class c implements o {
        final /* synthetic */ DrDownloadInfo a;
        final /* synthetic */ Ref$ObjectRef<List<com.yy.hiyo.dyres.inner.b>> b;
        final /* synthetic */ DyResDownloader c;
        final /* synthetic */ long d;

        c(DrDownloadInfo r1, Ref$ObjectRef<List<com.yy.hiyo.dyres.inner.b>> r2, DyResDownloader r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.dyres.inner.o
        public void a(@NotNull com.yy.hiyo.dyres.inner.b r5) {
            Intrinsics.checkNotNullParameter(r5, "callbackInfo");
            this.a.f(DrDownloadInfo.State.TIMEOUT);
            this.b.element.remove(r5);
            if (this.b.element.isEmpty() == false) goto L5;
            DyResDownloader.k(this.c).values().remove(this.b.element);
        L5:
            DyResDownloader.m(this.c, "time out with " + this.d, r5.b());
        }
    }

    public static final class d implements com.yy.hiyo.dyres.inner.a {
        final /* synthetic */ DyResDownloader a;

        d(DyResDownloader r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(DyResDownloader r0, n r1) {
            c(r0, r1);
        }

        private static final void c(DyResDownloader r1, n r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$dr");
            DyResDownloader.h(r1, r2);
        }

        @Override // com.yy.hiyo.dyres.inner.a
        public void a(@NotNull final n r6) {
            Intrinsics.checkNotNullParameter(r6, "dr");
            com.yy.base.taskexecutor.j r0 = DyResDownloader.l(this.a);
            final DyResDownloader r1 = this.a;
            r0.execute(new m(r1, r6), 0);
        }
    }

    static {
        l = new a(null);
    }

    public DyResDownloader() {
        this.b = kotlin.k.b(DyResDownloader$mQueueTaskExecutor$2.INSTANCE);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.f = new ArrayList();
        this.h = kotlin.k.b(DyResDownloader$fileMd5CheckedMap$2.INSTANCE);
        this.i = true;
    }

    private static final void C(DyResDownloader r1, com.yy.hiyo.dyres.inner.d r2, long r3, com.yy.hiyo.dyres.api.b r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dr");
        r1.D(r2, r3, r5);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void D(com.yy.hiyo.dyres.inner.d r18, long r19, com.yy.hiyo.dyres.api.b r21) {
        DrDownloadInfo r8 = w(r18);
        if (r8.c() == true) goto L6;
        r8.e(Boolean.valueOf(p(r8)));
    L6:
        if (r8.c() == true) goto L8;
        r8.e(Boolean.valueOf(t(r8)));
    L8:
        String r9 = r8.b();
        if (r8.c() == false) goto L12;
        r8.f(DrDownloadInfo.State.COMPLETE);
        M(r18, r9, r21);
        u(r18, r9);
        return;
    L12:
        Ref$ObjectRef r15 = new Ref$ObjectRef();
        ?? r0 = this.c.get(r18);
        r15.element = r0;
        if (r0 != 0) goto L15;
        ?? r1 = new ArrayList();
        r15.element = r1;
        this.c.put(r18, (List<com.yy.hiyo.dyres.inner.b>) r1);
    L15:
        com.yy.base.taskexecutor.j r11 = y();
        Intrinsics.checkNotNullExpressionValue(r11, "mQueueTaskExecutor");
        com.yy.hiyo.dyres.inner.b r12 = new com.yy.hiyo.dyres.inner.b(r11, r19, r21, new c(r8, r15, this, r19));
        ((List) r15.element).add(r12);
        if (r8.d() == false) goto L19;
        r8.f(DrDownloadInfo.State.DOWNLOADING);
        v(r9, r18);
        return;
    }

    private final String E(com.yy.hiyo.dyres.inner.d r3) {
        return H(r3.a()) + r3.d();
    }

    private static final void G(Set r1, DyResDownloader r2) {
        Intrinsics.checkNotNullParameter(r1, "$set");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Iterator r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.q((n) r3.next());
        goto L4
    }

    private final String H(String r3) {
        return Q() + '/' + r3 + '/';
    }

    private final void I() {
        com.yy.base.logger.m.l("DyResDownloader", "moveDir", new Object[0]);
        File r1 = new File(P());
        if (r1.exists() == true) goto L5;
    L20:
        com.yy.base.logger.m.l("DyResDownloader", "moveDir empty", new Object[0]);
        return;
    L5:
        if (r1.isDirectory() == false) goto L20;
        String[] r3 = r1.list();
        if (r3 != null) goto L9;
    L15:
        boolean r4 = true;
    L16:
        if (r4 == true) goto L20;
        w1.q(r1, new File(Q()), true);
        w1.C(r1);
        return;
    L9:
        if (r3.length != 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == true) goto L15;
        r4 = false;
        goto L16
    L11:
        r5 = false;
        goto L12
    }

    private static final void J(DyResDownloader r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n();
    }

    private final void K(final String r2, final com.yy.hiyo.dyres.api.b r3) {
        if (u.O() == false) goto L6;
        if (r3 == null) goto L8;
        r3.onFailed(r2);
        return;
    L8:
        return;
    L6:
        u.W(new h(r3, r2));
    }

    private static final void L(com.yy.hiyo.dyres.api.b r1, String r2) {
        Intrinsics.checkNotNullParameter(r2, "$msg");
        if (r1 == null) goto L6;
        r1.onFailed(r2);
        return;
    }

    private final void M(com.yy.hiyo.dyres.inner.d r2, final String r3, final com.yy.hiyo.dyres.api.b r4) {
        this.f.remove(r2);
        if (u.O() == false) goto L6;
        if (r4 == null) goto L8;
        r4.a(r3);
        return;
    L8:
        return;
    L6:
        u.W(new g(r4, r3));
    }

    private static final void N(com.yy.hiyo.dyres.api.b r1, String r2) {
        Intrinsics.checkNotNullParameter(r2, "$path");
        if (r1 == null) goto L6;
        r1.a(r2);
        return;
    }

    private final void O() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        this.k = DownloadPauseManager.a.e(this);
    }

    private final String P() {
        return com.yy.base.utils.filestorage.b.l().h() + "/dr/";
    }

    private final String Q() {
        if (p1.G(this.a) == false) goto L6;
    L4:
        String r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    L6:
        File r1 = com.yy.base.utils.filestorage.b.l().a("dr");
        Intrinsics.e(r1);
        this.a = r1.getAbsolutePath();
        goto L4
    }

    public static /* synthetic */ void a(DyResDownloader r0) {
        s(r0);
    }

    public static /* synthetic */ void b(DyResDownloader r0, com.yy.hiyo.dyres.inner.d r1, long r2, com.yy.hiyo.dyres.api.b r4) {
        C(r0, r1, r2, r4);
    }

    public static /* synthetic */ void c(com.yy.hiyo.dyres.api.b r0, String r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void d(com.yy.hiyo.dyres.api.b r0, String r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void e(Set r0, DyResDownloader r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void f(DyResDownloader r0) {
        J(r0);
    }

    public static final /* synthetic */ void g(DyResDownloader r0, com.yy.hiyo.dyres.inner.d r1, String r2) {
        r0.o(r1, r2);
    }

    public static final /* synthetic */ void h(DyResDownloader r0, n r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ void i(DyResDownloader r0, com.yy.hiyo.dyres.inner.d r1, String r2) {
        r0.u(r1, r2);
    }

    public static final /* synthetic */ List j(DyResDownloader r0) {
        return r0.f;
    }

    public static final /* synthetic */ Map k(DyResDownloader r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.j l(DyResDownloader r0) {
        return r0.y();
    }

    public static final /* synthetic */ void m(DyResDownloader r0, String r1, com.yy.hiyo.dyres.api.b r2) {
        r0.K(r1, r2);
    }

    private final void n() {
        boolean r1 = true;
        if ((!this.c.isEmpty()) == false) goto L5;
        return;
    L5:
        if (this.f.isEmpty() == false) goto L8;
        return;
    L8:
        if (this.i == true) goto L11;
        com.yy.base.logger.m.l("DyResDownloader", "isSupportAutoDownload:" + this.i, new Object[0]);
        return;
    L11:
        O();
        com.yy.base.download.pause.c r0 = this.k;
        if (r0 != null) goto L14;
    L16:
        r1 = false;
    L17:
        if (r1 == false) goto L21;
        B(this.f.get(0), null);
        return;
    L21:
        return;
    L14:
        if (r0.d0() == true) goto L16;
        goto L16
    }

    private final void o(com.yy.hiyo.dyres.inner.d r3, String r4) {
        w(r3).f(DrDownloadInfo.State.FAIL);
        List<com.yy.hiyo.dyres.inner.b> r5 = this.c.remove(r3);
        if (r5 == null) goto L8;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        com.yy.hiyo.dyres.inner.b r0 = (com.yy.hiyo.dyres.inner.b) r6.next();
        r0.a();
        K(r4, r0.b());
    L8:
        n();
    }

    private final boolean p(DrDownloadInfo r7) {
        File r0 = new File(r7.b());
        if (r0.exists() == false) goto L14;
        Boolean r1 = x().get(r7.b());
        Boolean r2 = Boolean.TRUE;
        if (Intrinsics.c(r1, r2) == false) goto L8;
        return true;
    L8:
        if (w1.j(r0, r7.a().b(), 5000) == false) goto L11;
        x().put(r7.b(), r2);
        return true;
    L11:
        w1.C(r0);
        return false;
    L14:
        return false;
    }

    private final void q(n r10) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r10.getAllRes());
        com.yy.base.logger.m.l("DyResDownloader", "checkLocalFile moduleId: %s, size: %d", new Object[]{r10.moduleId(), Integer.valueOf(r0.size())});
        File r1 = new File(H(r10.moduleId()));
        if (r1.exists() == true) goto L5;
    L39:
        com.yy.base.logger.m.l("DyResDownloader", "checkLocalFile dir is empty", new Object[0]);
    L40:
        ArrayList r11 = new ArrayList();
        Iterator r2 = r0.iterator();
    L42:
        if (r2.hasNext() == false) goto L49;
        Object r3 = r2.next();
        if (((com.yy.hiyo.dyres.inner.d) r3).c() != 1) goto L46;
        boolean r4 = true;
    L47:
        if (r4 == false) goto L42;
        r11.add(r3);
        goto L42
    L46:
        r4 = false;
        goto L47
    L49:
        this.f.addAll(r11);
        this.g += r11.size();
        n();
        return;
    L5:
        if (r1.isDirectory() == false) goto L39;
        File[] r12 = r1.listFiles();
        if (r12 != null) goto L9;
    L15:
        boolean r13 = false;
    L16:
        if (r13 == false) goto L39;
        File[] r14 = r1.listFiles();
        if (r14 == null) goto L40;
        ArrayList r5 = new ArrayList();
        int r6 = r14.length;
        int r7 = 0;
    L20:
        if (r7 >= r6) goto L25;
        File r8 = r14[r7];
        if ((!r8.isDirectory()) == false) goto L24;
        r5.add(r8);
    L24:
        r7 = r7 + 1;
        goto L20
    L25:
        Iterator r15 = r5.iterator();
    L27:
        if (r15.hasNext() == false) goto L40;
        File r9 = (File) r15.next();
        String r16 = r9.getName();
        Iterator r17 = r0.iterator();
    L30:
        if (r17.hasNext() == false) goto L36;
        com.yy.hiyo.dyres.inner.d r18 = (com.yy.hiyo.dyres.inner.d) r17.next();
        if (p1.k(r16, r18.d()) == false) goto L30;
        if (w1.j(r9, r18.b(), 5000) == false) goto L36;
        r0.remove(r18);
        ConcurrentHashMap<String, Boolean> r19 = x();
        String r20 = r9.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r20, "file.absolutePath");
        r19.put(r20, Boolean.TRUE);
        boolean r21 = false;
    L37:
        if (r21 == false) goto L27;
        w1.C(r9);
    L36:
        r21 = true;
        goto L37
    L9:
        if (r12.length != 0) goto L11;
        boolean r110 = true;
    L13:
        if ((!r110) != true) goto L15;
        r13 = true;
        goto L16
    L11:
        r110 = false;
        goto L13
    }

    private final void r() {
        if (com.yy.base.env.l.J() == false) goto L8;
        if (d1.e("dyres_had_move_dir") == true) goto L11;
        d1.u("dyres_had_move_dir", true);
        y().execute(new j(this), 0);
        return;
    L11:
        return;
    L8:
        if (d1.e("dyres_had_move_dir") == true) goto L13;
        d1.u("dyres_had_move_dir", true);
        return;
    }

    private static final void s(DyResDownloader r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.I();
    }

    private final boolean t(DrDownloadInfo r6) {
        if (TextUtils.isEmpty(r6.a().d()) == false) goto L5;
        return false;
    L5:
        String r0 = kotlin.text.h.Z0(r6.a().d(), '.', null, 2, null);
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return false;
    L8:
        File r1 = z(new File(com.yy.base.utils.filestorage.b.l().h() + "/dynamic_resource/"), r0);
        if (r1 != null) goto L11;
    L22:
        return false;
    L11:
        if (w1.j(r1, r6.a().b(), 5000) == false) goto L22;
        File r2 = new File(r6.b());
        if (r2.exists() == true) goto L22;
        w1.s(r1, r2);     // Catch: Exception -> L17
        boolean r3 = true;
    L19:
        if (r3 == false) goto L22;
        w1.C(r1);
        return true;
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("DyResDownloader", "checkOldVersionFileValid copy file error: " + e, new Object[0]);
        r3 = false;
        goto L19
    }

    private final void u(com.yy.hiyo.dyres.inner.d r3, String r4) {
        w(r3).f(DrDownloadInfo.State.COMPLETE);
        List<com.yy.hiyo.dyres.inner.b> r0 = this.c.remove(r3);
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.dyres.inner.b r2 = (com.yy.hiyo.dyres.inner.b) r1.next();
        r2.a();
        M(r3, r4, r2.b());
    L8:
        n();
    }

    private final void v(String r4, com.yy.hiyo.dyres.inner.d r5) {
        com.yy.base.logger.m.l("DyResDownloader", "downloadRes start file: " + r4 + ' ' + r5.a() + ' ' + r5.d(), new Object[0]);
        com.yy.base.okhttp.g.n(r5.f(), r4, r5.b(), new b(this, r5));
    }

    private final ConcurrentHashMap<String, Boolean> x() {
        return (ConcurrentHashMap) this.h.getValue();
    }

    private final com.yy.base.taskexecutor.j y() {
        return (com.yy.base.taskexecutor.j) this.b.getValue();
    }

    private final File z(File r6, String r7) {
    L26:
        e = move-exception;
        com.yy.base.logger.m.d("DyResDownloader", "getOldVersionCacheFile error: " + e, new Object[0]);
        return null;
    L4:
        if (r6.exists() == true) goto L6;
        return null;
    L6:
        if (r6.isDirectory() == false) goto L40;
        File[] r8 = r6.listFiles();     // Catch: Exception -> L26
        if (r8 == null) goto L41;
        int r1 = r8.length;     // Catch: Exception -> L26
        int r2 = 0;
    L10:
        if (r2 >= r1) goto L42;
        File r3 = r8[r2];     // Catch: Exception -> L26
        if (r3.exists() == false) goto L25;
        if (r3.isFile() == false) goto L19;
        if (Intrinsics.c(r3.getName(), r7) == false) goto L19;
        return r3;
    L19:
        if (r3.isDirectory() == false) goto L25;
        Intrinsics.checkNotNullExpressionValue(r3, "it");     // Catch: Exception -> L26
        File r4 = z(r3, r7);     // Catch: Exception -> L26
        if (r4 == null) goto L25;
        if (r4.exists() == false) goto L25;
        return r4;
    L25:
        r2 = r2 + 1;
        goto L10
    L42:
        return null;
    L41:
        return null;
    L40:
        return null;
    }

    public final void A(@NotNull final com.yy.hiyo.dyres.inner.d r9, final long r10, @Nullable final com.yy.hiyo.dyres.api.b r12) {
        Intrinsics.checkNotNullParameter(r9, "dr");
        y().execute(new f(this, r9, r10, r12), 0);
    }

    public final void B(@NotNull com.yy.hiyo.dyres.inner.d r3, @Nullable com.yy.hiyo.dyres.api.b r4) {
        Intrinsics.checkNotNullParameter(r3, "dr");
        A(r3, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, r4);
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public Set<PauseStrategy> EK() {
        return s0.h(new PauseStrategy[]{PauseStrategy.CHANNEL_BACKGROUND, PauseStrategy.DRESS_MALL, PauseStrategy.CLOUD_GAME, PauseStrategy.CHANNEL_GAME_DOWNLOADING});
    }

    public final void F() {
        r();
        com.yy.hiyo.dyres.inner.c r0 = com.yy.hiyo.dyres.inner.c.a;
        r0.c(new d(this));
        final Set r1 = r.Z0(r0.a());
        y().execute(new i(r1, this), 0);
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public DownloadPauseBusiness FJ() {
        return DownloadPauseBusiness.DyResDownloader;
    }

    @Override // com.yy.base.download.pause.d
    public void Ml() {
    }

    public final void R(boolean r1) {
        this.i = r1;
    }

    @Override // com.yy.base.download.pause.d
    public void Wc() {
        y().execute(new e(this), 0);
    }

    @NotNull
    public final DrDownloadInfo w(@NotNull com.yy.hiyo.dyres.inner.d r3) {
        Intrinsics.checkNotNullParameter(r3, "dr");
        DrDownloadInfo r0 = this.d.get(r3);
        if (r0 != null) goto L6;
        DrDownloadInfo r1 = new DrDownloadInfo(r3, E(r3));
        this.d.put(r3, r1);
        return r1;
    L6:
        return r0;
    }
}
