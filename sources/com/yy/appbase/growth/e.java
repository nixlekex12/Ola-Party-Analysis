package com.yy.appbase.growth;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements com.yy.appbase.unifyconfig.e<com.yy.appbase.unifyconfig.config.a> {

    @NotNull
    private String a;

    @Nullable
    private com.yy.appbase.unifyconfig.config.a b;

    @Nullable
    private com.yy.appbase.abtest.j<?> c;

    public e() {
        this.a = "BaseGrowth";
    }

    public final void a(@NotNull com.yy.appbase.abtest.j<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "abConfig");
        this.c = r2;
    }

    @Nullable
    public final com.yy.appbase.abtest.j<?> b() {
        return this.c;
    }

    @Nullable
    public final com.yy.appbase.unifyconfig.config.a c(@NotNull BssCode r2) {
        Intrinsics.checkNotNullParameter(r2, "bssCode");
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(r2, this);
        this.b = r3;
        return r3;
    }

    @Nullable
    public final h5 d() {
        com.yy.appbase.unifyconfig.config.a r0 = c(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == true) goto L7;
        return null;
    L7:
        return (h5) r0;
    }

    @NotNull
    public final h5 e() {
        h5 r0 = d();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new h5();
    }

    @NotNull
    protected final String f() {
        return this.a;
    }

    public final boolean g() {
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h() {
        com.yy.appbase.abtest.j<?> r0 = this.c;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.matchA();
    }

    public boolean i() {
        com.yy.appbase.abtest.j<?> r0 = this.c;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.matchB();
    }

    public boolean j() {
        com.yy.appbase.abtest.j<?> r0 = this.c;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.matchC();
    }

    public void k(@NotNull h5 r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
    }

    public void l(@NotNull com.yy.appbase.unifyconfig.config.a r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
    }

    @Override // com.yy.appbase.unifyconfig.e
    public final void le(@Nullable com.yy.appbase.unifyconfig.config.a r2) {
        if (this.b == r2) goto L10;
        if (r2 == null) goto L11;
        this.b = r2;
        if ((r2 instanceof h5) == false) goto L8;
        k((h5) r2);
        return;
    L8:
        l(r2);
        return;
    L11:
        return;
    }

    protected final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
    }
}
