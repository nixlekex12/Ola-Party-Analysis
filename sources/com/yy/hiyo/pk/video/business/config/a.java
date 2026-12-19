package com.yy.hiyo.pk.video.business.config;

import androidx.lifecycle.t;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TextureConfig;
import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static Map<String, C2213a> b;

    @NotNull
    private static final ResDownloadUtils c = null;

    @NotNull
    private static final String d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    @NotNull
    private static final List<String> g = null;
    private static boolean h;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.config.a$a, reason: collision with other inner class name */
    public static final class C2213a {

        @NotNull
        private String a;

        @NotNull
        private t<Integer> b;

        @NotNull
        private t<String> c;

        public C2213a() {
            this.a = "";
            this.b = new t();
            this.c = new t();
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final t<String> b() {
            return this.c;
        }

        @NotNull
        public final t<Integer> c() {
            return this.b;
        }

        public final void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ C2213a a;

        b(C2213a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(com.yy.appbase.extensions.b.a(this), "errCode" + r3 + ", msg:" + r4, new Object[0]);
            this.a.c().q(3);
            a.a().remove(this.a.a());
            a.b(a.a);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.b().q(r2);
            this.a.c().q(1);
            a.a().remove(this.a.a());
            a.b(a.a);
        }
    }

    static {
        a = new a();
        b = new LinkedHashMap();
        c = ResDownloadUtils.a.b(ResDownloadUtils.d, null, 1, null);
        d = "winlope";
        e = "loseeffect5";
        f = "loselope";
        g = r.r(new String[]{"winlope", "loseeffect5", "loselope"});
    }

    private a() {
    }

    public static final /* synthetic */ List a() {
        return g;
    }

    public static final /* synthetic */ void b(a r0) {
        r0.l();
    }

    private final void c(String r3, C2213a r4) {
        String r5 = i(r3);
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r4.c().q(0);
        return;
    L11:
        a.e(r5, r4);
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final synchronized void e(String r3, C2213a r4) {
        monitor-enter(this);
        Integer r0 = r4.c().f();     // Catch: Throwable -> L13
        if (r0 != null) goto L7;
    L10:
        r4.c().q(2);     // Catch: Throwable -> L13
        c.v(r3, new b(r4));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L7:
        if (2 != r0.intValue()) goto L10;
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private final List<TextureConfig.ResData> f() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEXTURE_CONFIG);
        if ((r0 instanceof TextureConfig) == false) goto L5;
        TextureConfig r1 = (TextureConfig) r0;
    L6:
        if (r1 == null) goto L10;
        List<TextureConfig.ResData> r2 = r1.a();
        if (r2 == null) goto L10;
        return r2;
    L10:
        return new CopyOnWriteArrayList();
    L5:
        r1 = null;
        goto L6
    }

    private final String i(String r4) {
        Iterator<T> r0 = f().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        TextureConfig.ResData r1 = (TextureConfig.ResData) r0.next();
        if (Intrinsics.c(r1.getKey(), r4) == false) goto L4;
        return r1.getUrl();
    L9:
        return null;
    }

    private final void l() {
        List<String> r0 = g;
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        j(r0.remove(0));
    }

    public final void d() {
        if (h == false) goto L5;
        return;
    L5:
        h = true;
        l();
    }

    @NotNull
    public final String g() {
        return e;
    }

    @NotNull
    public final String h() {
        return f;
    }

    @NotNull
    public final synchronized C2213a j(@NotNull String r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "key");     // Catch: Throwable -> L22
        C2213a r0 = b.get(r4);     // Catch: Throwable -> L22
        if (r0 != null) goto L6;
        r0 = new C2213a();     // Catch: Throwable -> L22
        r0.d(r4);     // Catch: Throwable -> L22
        c(r4, r0);     // Catch: Throwable -> L22
        b.put(r4, r0);     // Catch: Throwable -> L22
    L19:
        C2213a r1 = r0;     // Catch: Throwable -> L22
        monitor-exit(this);
        return r1;
    L6:
        Integer r2 = r0.c().f();     // Catch: Throwable -> L22
        if (r2 != null) goto L10;
    L16:
        String r5 = i(r4);     // Catch: Throwable -> L22
        if (r5 == null) goto L19;
        a.e(r5, r0);     // Catch: Throwable -> L22
        goto L19
    L10:
        if (r2.intValue() != 1) goto L16;
        Integer r3 = r0.c().f();     // Catch: Throwable -> L22
        if (r3 == null) goto L16;
        if (r3.intValue() == 2) goto L19;
    L22:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String k() {
        return d;
    }
}
