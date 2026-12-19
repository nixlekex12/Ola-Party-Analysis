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

/* JADX INFO: loaded from: classes5.dex */
public final class b extends j {

    @NotNull
    private final String b;
    private boolean c;
    private int d;
    private long e;
    private int f;
    private long g;

    public b(@NotNull AbsExperiment r2) {
        Intrinsics.checkNotNullParameter(r2, "experiment");
        super(r2);
        this.b = "backPressedInviteStrategy";
    }

    public static /* synthetic */ void d(b r0) {
        j(r0);
    }

    private final int e() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L8;
        return 5;
    L8:
        if (r1.a().k() != null) goto L10;
        return 5;
    L10:
        return r1.a().k().b();
    L5:
        r1 = null;
        goto L6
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
        return r1.a().k().c();
    L5:
        r1 = null;
        goto L6
    }

    private final void h() {
        if (b().i() == false) goto L5;
    L7:
        g();
        l(false);
        return;
    L5:
        if (b().j() == true) goto L7;
    }

    private final void i() {
        if (b().i() == false) goto L5;
    L7:
        g();
        if ((System.currentTimeMillis() - this.e) <= 86400000) goto L10;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L13;
        m(true);
    L13:
        l(true);
        int r1 = f();
        if (this.d < r1) goto L16;
        return;
    L16:
        int r2 = e();
        if (this.f < r2) goto L19;
        return;
    L19:
        c(new a(this));
        return;
    L10:
        r0 = false;
        goto L11
    L5:
        if (b().j() == true) goto L7;
    }

    private static final void j(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k();
    }

    private final void k() {
        m(false);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086763").p("function_id", "game_cnt_invite"));
    }

    private final void l(boolean r10) {
        long r0 = System.currentTimeMillis();
        int r4 = 0;
        if ((r0 - this.g) <= 86400000) goto L5;
        boolean r2 = true;
    L6:
        int r3 = this.f;
        if (r10 == false) goto L12;
        if (r2 == true) goto L11;
        r4 = r3;
    L11:
        this.f = r4;
    L17:
        if (this.f == r3) goto L20;
        d1.w("key_game_invite_join_success_times" + com.yy.appbase.account.b.n(), this.f);
    L20:
        if (this.f != 1) goto L23;
        this.g = r0;
        d1.x("key_game_invite_join_success_date" + com.yy.appbase.account.b.n(), this.g);
        return;
    L23:
        return;
    L12:
        if (r2 == false) goto L14;
        int r11 = 1;
    L15:
        this.f = r11;
        goto L17
    L14:
        r11 = r3 + 1;
        this.f = r11;
        goto L15
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.game.growth.y
    public void a(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        int r3 = r2.what;
        if (r3 != com.yy.appbase.growth.l.m) goto L6;
        h();
        return;
    L6:
        if (r3 != com.yy.appbase.growth.l.n) goto L10;
        i();
        return;
    }

    public void g() {
        if (this.c == false) goto L5;
        return;
    L5:
        this.d = d1.l("key_game_invite_b_experi_times" + com.yy.appbase.account.b.n(), 0);
        this.e = d1.n("key_game_invite_b_experi_date" + com.yy.appbase.account.b.n(), 0);
        this.f = d1.l("key_game_invite_join_success_times" + com.yy.appbase.account.b.n(), 0);
        this.g = d1.n("key_game_invite_join_success_date" + com.yy.appbase.account.b.n(), 0);
        this.c = true;
    }

    public void m(boolean r4) {
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        this.d = r5;
        d1.w("key_game_invite_b_experi_times" + com.yy.appbase.account.b.n(), this.d);
        if (this.d != 1) goto L10;
        this.e = System.currentTimeMillis();
        d1.x("key_game_invite_b_experi_date" + com.yy.appbase.account.b.n(), this.e);
        return;
    L10:
        return;
    L5:
        r5 = this.d + 1;
        this.d = r5;
        goto L6
    }
}
