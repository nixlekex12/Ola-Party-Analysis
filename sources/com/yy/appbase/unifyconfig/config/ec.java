package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ec extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final BssCode d = null;

    @NotNull
    private final String a;

    @Nullable
    private fc b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final ec g() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(f());
            if ((r0 instanceof ec) == true) goto L7;
            return null;
        L7:
            return (ec) r0;
        }

        public final boolean a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            ec r0 = g();
            Object r1 = null;
            if (r0 == null) goto L16;
            fc r2 = r0.b();
            if (r2 == null) goto L16;
            List<String> r3 = r2.j();
            if (r3 == null) goto L16;
            Iterator<T> r4 = r3.iterator();
        L10:
            if (r4.hasNext() == false) goto L14;
            Object r6 = r4.next();
            if (Intrinsics.c((String) r6, r5) == false) goto L10;
            r1 = r6;
        L14:
            r1 = (String) r1;
        L16:
            if (r1 == null) goto L30;
            ec r7 = g();
            if (r7 == null) goto L22;
            fc r8 = r7.b();
            if (r8 == null) goto L22;
            int r9 = r8.a();
        L24:
            if (SceneOptConfigItem.isSwitchOnByPhoneType(r9) == false) goto L31;
            return true;
        L31:
            return false;
        L22:
            r9 = 0;
            goto L24
        L30:
            return false;
        }

        public final boolean b() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.k();
        L7:
            return false;
        }

        public final boolean c() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.b();
        L7:
            return true;
        }

        public final long d() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.h();
        L7:
            return 0;
        }

        public final long e() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.i();
        L7:
            return 15000;
        }

        @NotNull
        public final BssCode f() {
            return ec.a();
        }

        public final int h() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.d();
        L7:
            return 0;
        }

        public final long i() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.g();
        L7:
            return 0;
        }

        public final boolean j() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.c();
        L7:
            return false;
        }

        public final boolean k() {
            ec r0 = g();
            if (r0 == null) goto L7;
            fc r1 = r0.b();
            if (r1 == null) goto L7;
            return r1.e();
        L7:
            return false;
        }
    }

    static {
        c = new a(null);
        d = BssCode.TEAMUP_PERF_CONFIG;
    }

    public ec() {
        this.a = "TeamUpPerfConfig";
    }

    public static final /* synthetic */ BssCode a() {
        return d;
    }

    @Nullable
    public final fc b() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return d;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L25;
        this.b = (fc) com.yy.base.utils.json.a.j(r5, fc.class);     // Catch: Exception -> L20
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l(this.a, String.valueOf(r5), new Object[0]);     // Catch: Exception -> L20
    L14:
        fc r6 = this.b;     // Catch: Exception -> L20
        if (r6 == null) goto L17;
        boolean r7 = r6.f();     // Catch: Exception -> L20
    L18:
        downloader.c.g = r7;     // Catch: Exception -> L20
        return;
    L17:
        r7 = false;
        goto L18
    L13:
        com.yy.base.logger.m.l(this.a, "config length:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, String.valueOf(e.getMessage()), new Object[0]);
        return;
    L25:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
