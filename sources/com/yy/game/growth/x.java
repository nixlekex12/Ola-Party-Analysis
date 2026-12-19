package com.yy.game.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends j {

    @NotNull
    private final String b;
    private int c;
    private boolean d;
    private long e;

    @Nullable
    private Runnable f;

    public x(@NotNull AbsExperiment r2) {
        Intrinsics.checkNotNullParameter(r2, "experiment");
        super(r2);
        this.b = "homeStayInviteStrategy";
    }

    public static /* synthetic */ void d(x r0) {
        l(r0);
    }

    public static /* synthetic */ void e(x r0) {
        k(r0);
    }

    private final int f() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L8;
        return 2;
    L8:
        if (r1.a().k() != null) goto L10;
        return 2;
    L10:
        return r1.a().k().d();
    L5:
        r1 = null;
        goto L6
    }

    private final int g() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L8;
        return 10;
    L8:
        if (r1.a().k() != null) goto L10;
        return 10;
    L10:
        return r1.a().k().a();
    L5:
        r1 = null;
        goto L6
    }

    private final void i() {
        if (b().h() == false) goto L5;
    L7:
        Runnable r0 = this.f;
        if (r0 == null) goto L11;
        com.yy.base.taskexecutor.u.Z(r0);
        this.f = null;
        return;
    L11:
        return;
    L5:
        if (b().j() == true) goto L7;
    }

    private final void j() {
        if (b().h() == false) goto L5;
    L7:
        h();
        if ((System.currentTimeMillis() - this.e) <= 86400000) goto L10;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L13;
        n(true);
    L13:
        int r1 = f();
        if (this.c < r1) goto L16;
        return;
    L16:
        int r2 = g();
        Runnable r3 = this.f;
        if (r3 == null) goto L19;
        com.yy.base.taskexecutor.u.Z(r3);
        this.f = null;
    L19:
        Runnable r4 = new v(this);
        this.f = r4;
        com.yy.base.taskexecutor.u.r(r4, ((long) r2) * 1000);
        return;
    L10:
        r0 = false;
        goto L11
    L5:
        if (b().j() == true) goto L7;
    }

    private static final void k(final x r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c(new w(r1));
    }

    private static final void l(x r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m();
    }

    private final void m() {
        n(false);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086763").p("function_id", "home_stay_invite"));
    }

    @Override // com.yy.game.growth.y
    public void a(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        int r3 = r2.what;
        if (r3 != com.yy.appbase.growth.l.k) goto L6;
        j();
        return;
    L6:
        if (r3 != com.yy.appbase.growth.l.l) goto L10;
        i();
        return;
    }

    public void h() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.c = d1.l("key_game_invite_a_experi_times" + com.yy.appbase.account.b.n(), 0);
        this.e = d1.n("key_game_invite_a_experi_date" + com.yy.appbase.account.b.n(), 0);
        this.d = true;
    }

    public void n(boolean r4) {
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        this.c = r5;
        d1.w("key_game_invite_a_experi_times" + com.yy.appbase.account.b.n(), this.c);
        if (this.c != 1) goto L10;
        this.e = System.currentTimeMillis();
        d1.x("key_game_invite_a_experi_date" + com.yy.appbase.account.b.n(), this.e);
        return;
    L10:
        return;
    L5:
        r5 = this.c + 1;
        this.c = r5;
        goto L6
    }
}
