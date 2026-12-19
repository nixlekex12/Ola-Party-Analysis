package com.yy.appbase.service.dres;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ResDownloadUtils {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final j<ConcurrentHashMap<String, WeakReference<ResDownloadUtils>>> e = null;

    @NotNull
    private final String a;

    @Nullable
    private ResPersistUtils.Dir b;

    @NotNull
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<com.yy.appbase.service.dres.a>> c;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ ResDownloadUtils b(a r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = "";
        L6:
            return r0.a(r1);
        }

        private final ConcurrentHashMap<String, WeakReference<ResDownloadUtils>> c() {
            return (ConcurrentHashMap) ResDownloadUtils.f().getValue();
        }

        @JvmStatic
        @NotNull
        public final ResDownloadUtils a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "dirPath");
            if (r4.length() != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L8;
            r4 = com.yy.base.utils.filestorage.b.l().m("res-download").getAbsolutePath();
        L8:
            WeakReference<ResDownloadUtils> r1 = c().get(r4);
            DefaultConstructorMarker r2 = null;
            if (r1 == null) goto L11;
            ResDownloadUtils r3 = r1.get();
        L12:
            if (r3 == null) goto L14;
            return r3;
        L14:
            Intrinsics.checkNotNullExpressionValue(r4, "path");
            ResDownloadUtils r5 = new ResDownloadUtils(r4, r2);
            ResDownloadUtils.j(r5, ResPersistUtils.j(r4));
            c().put(r4, new WeakReference(r5));
            return r5;
        L11:
            r3 = null;
            goto L12
        L5:
            r0 = false;
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.service.dres.a.InterfaceC0767a {
        final /* synthetic */ ResDownloadUtils a;

        b(ResDownloadUtils r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.dres.a.InterfaceC0767a
        public void a(@NotNull com.yy.appbase.service.dres.a r4) {
            Intrinsics.checkNotNullParameter(r4, "task");
            ResDownloadUtils.i(this.a, r4, -1, "wait timeout");
        }
    }

    public static final class c implements h<File> {
        final /* synthetic */ ResDownloadUtils a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        c(ResDownloadUtils r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<File> r5, @Nullable Throwable r6) {
            m.c("ResDownloadUtils", "downloadRes error", r6, new Object[0]);
            ResDownloadUtils.g(this.a, this.b, com.yy.base.utils.network.g.s(r6), "download fail " + r6);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<File> r4, @Nullable r1<File> r5) {
            Object[] r6 = new Object[1];
            File r0 = null;
            if (r5 == null) goto L7;
            File r1 = r5.c();
            if (r1 == null) goto L7;
            String r2 = r1.getAbsolutePath();
        L8:
            r6[0] = r2;
            m.l("ResDownloadUtils", "downloadRes onResponse file: %s", r6);
            if (r5 == null) goto L11;
            r0 = r5.c();
        L11:
            ResDownloadUtils r7 = this.a;
            String r8 = this.b;
            if (r0 != null) goto L14;
            ResDownloadUtils.g(r7, r8, -1, "return not content");
            return;
        L14:
            ResDownloadUtils.h(r7, r8, this.c);
            return;
        L7:
            r2 = null;
            goto L8
        }
    }

    static {
        d = new a(null);
        e = k.b(ResDownloadUtils$Companion$instances$2.INSTANCE);
    }

    private ResDownloadUtils(String r1) {
        this.a = r1;
        this.c = new ConcurrentHashMap();
    }

    public /* synthetic */ ResDownloadUtils(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    private final void A(String r3, int r4, String r5) {
        CopyOnWriteArrayList<com.yy.appbase.service.dres.a> r6 = this.c.remove(r3);
        if (r6 == null) goto L8;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        com.yy.appbase.service.dres.a r0 = (com.yy.appbase.service.dres.a) r7.next();
        u.Z(r0);
        l(r0.a(), r0.b(), r4, r5);
        goto L6
    L10:
        return;
    }

    private final void B(String r2, String r3) {
        CopyOnWriteArrayList<com.yy.appbase.service.dres.a> r4 = this.c.remove(r2);
        if (r4 == null) goto L8;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        com.yy.appbase.service.dres.a r0 = (com.yy.appbase.service.dres.a) r5.next();
        u.Z(r0);
        n(r0.a(), r3);
        goto L6
    L10:
        return;
    }

    private final void C(com.yy.appbase.service.dres.a r4, int r5, String r6) {
        CopyOnWriteArrayList<com.yy.appbase.service.dres.a> r0 = this.c.get(r4.b());
        if (r0 == null) goto L5;
        r0.remove(r4);
    L5:
        l(r4.a(), r4.b(), r5, r6);
        if (r.f(r0) == false) goto L9;
        this.c.remove(r4.b());
        return;
    }

    public static /* synthetic */ void a(ResDownloadUtils r0, String r1, String r2, com.yy.appbase.callback.b r3) {
        x(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(com.yy.appbase.callback.b r0, String r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(ResDownloadUtils r0, String r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void d(com.yy.appbase.callback.b r0, int r1, String r2) {
        m(r0, r1, r2);
    }

    public static final /* synthetic */ void e(ResDownloadUtils r0, String r1, String r2, com.yy.appbase.callback.b r3) {
        r0.t(r1, r2, r3);
    }

    public static final /* synthetic */ j f() {
        return e;
    }

    public static final /* synthetic */ void g(ResDownloadUtils r0, String r1, int r2, String r3) {
        r0.A(r1, r2, r3);
    }

    public static final /* synthetic */ void h(ResDownloadUtils r0, String r1, String r2) {
        r0.B(r1, r2);
    }

    public static final /* synthetic */ void i(ResDownloadUtils r0, com.yy.appbase.service.dres.a r1, int r2, String r3) {
        r0.C(r1, r2, r3);
    }

    public static final /* synthetic */ void j(ResDownloadUtils r0, ResPersistUtils.Dir r1) {
        r0.b = r1;
    }

    private final void k(String r4, String r5, com.yy.appbase.callback.b<String> r6) {
        CopyOnWriteArrayList<com.yy.appbase.service.dres.a> r0 = this.c.get(r4);
        if (r0 != null) goto L5;
        r0 = new CopyOnWriteArrayList();
        this.c.put(r4, r0);
    L5:
        com.yy.appbase.service.dres.a r1 = new com.yy.appbase.service.dres.a(r4, r5, r6, new b(this));
        u.X(r1, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        r0.add(r1);
    }

    private final void l(final com.yy.appbase.callback.b<String> r4, String r5, final int r6, final String r7) {
        m.l("ResDownloadUtils", "fetchFile fail code: %d, url: %s, msg: %s", new Object[]{Integer.valueOf(r6), r5, r7});
        if (r4 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r4.W8(r6, r7, new Object[0]);
        return;
    L8:
        u.W(new com.yy.appbase.service.dres.c(r4, r6, r7));
    }

    private static final void m(com.yy.appbase.callback.b r1, int r2, String r3) {
        Intrinsics.checkNotNullParameter(r3, "$msg");
        r1.W8(r2, r3, new Object[0]);
    }

    private final void n(final com.yy.appbase.callback.b<String> r5, final String r6) {
        m.l("ResDownloadUtils", "fetchFile success path: %s", new Object[]{r6});
        if (r5 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r5.O1(r6, new Object[0]);
        return;
    L8:
        u.W(new d(r5, r6));
    }

    private static final void o(com.yy.appbase.callback.b r1, String r2) {
        Intrinsics.checkNotNullParameter(r2, "$path");
        r1.O1(r2, new Object[0]);
    }

    @JvmStatic
    @NotNull
    public static final ResDownloadUtils p(@NotNull String r1) {
        return d.a(r1);
    }

    private final void q(final String r2, String r3) {
        if (r2.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        HttpUtil.downloadFile(r2, r3, new c(this, r2, r3));
        return;
    L8:
        u.W(new e(this, r2));
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void r(ResDownloadUtils r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$url");
        r2.A(r3, 35, "download fail, url empty");
    }

    private final void s(final String r4, final String r5, final com.yy.appbase.callback.b<String> r6) {
        ResPersistUtils.e(this.b, r4, CommonExtensionsKt.k(r5), new ResDownloadUtils$downloadByPersist$1(r6, this, r5, r4));
    }

    private final void t(String r6, String r7, com.yy.appbase.callback.b<String> r8) {
        if (TextUtils.isEmpty(r6) == true) goto L5;
        String r9 = n0.g(r7) + r6;
    L6:
        String r0 = this.a;
        String r1 = File.separator;
        Intrinsics.checkNotNullExpressionValue(r1, "separator");
        if (kotlin.text.h.y(r0, r1, false, 2, null) == false) goto L9;
        StringBuilder r2 = new StringBuilder();
        r1 = this.a;
    L10:
        r2.append(r1);
        r2.append(r9);
        String r10 = r2.toString();
        if (w1.j0(r10) == false) goto L14;
        n(r8, r10);
        return;
    L14:
        if (r8 == null) goto L16;
        k(r7, r10, r8);
    L16:
        q(r7, r10);
        return;
    L9:
        r2 = new StringBuilder();
        r2.append(this.a);
        goto L10
    L5:
        r9 = n0.g(r7);
        goto L6
    }

    @WorkerThread
    private final void u(String r4, String r5, com.yy.appbase.callback.b<String> r6) {
        if (this.b == null) goto L10;
        if (r5 != null) goto L6;
    L9:
        s(r4, r5, r6);
        return;
    L6:
        if (kotlin.text.h.y(r4, r5, false, 2, null) == true) goto L9;
        t(r5, r4, r6);
        return;
    L10:
        t(r5, r4, r6);
    }

    private static final void x(ResDownloadUtils r1, String r2, String r3, com.yy.appbase.callback.b r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        r1.u(r2, r3, r4);
    }

    private final String z(String r3) {
        String r4 = this.a + n0.g(r3);
        if (w1.j0(r4) == false) goto L5;
        return r4;
    L5:
        return null;
    }

    public final void v(@NotNull String r2, @Nullable com.yy.appbase.callback.b<String> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        w(r2, null, r3);
    }

    public final void w(@NotNull final String r4, @Nullable final String r5, @Nullable final com.yy.appbase.callback.b<String> r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        m.l("ResDownloadUtils", "fetchFile url: %s", new Object[]{r4});
        if (TextUtils.isEmpty(r4) == false) goto L6;
        l(r6, r4, -1, "url is empty");
    L6:
        if (u.O() == false) goto L8;
        u.q(new com.yy.appbase.service.dres.b(this, r4, r5, r6));
        return;
    L8:
        u(r4, r5, r6);
    }

    @WorkerThread
    @Nullable
    public final String y(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        ResPersistUtils.Dir r0 = this.b;
        if (r0 == null) goto L12;
        String r1 = ResPersistUtils.f(r0, r3);
        if (r1.length() != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L10;
        return r1;
    L10:
        return z(r3);
    L7:
        r2 = false;
        goto L8
    L12:
        return z(r3);
    }
}
