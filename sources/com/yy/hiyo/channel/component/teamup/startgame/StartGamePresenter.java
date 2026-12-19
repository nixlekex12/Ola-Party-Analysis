package com.yy.hiyo.channel.component.teamup.startgame;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.yb;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.t0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.YYPlaceHolderView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class StartGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final a m = null;

    @NotNull
    private String h;

    @Nullable
    private com.yy.hiyo.channel.component.teamup.startgame.c i;

    @Nullable
    private h j;

    @NotNull
    private final j k;

    @Nullable
    private u<List<SeatItem>> l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ StartGamePresenter a;

        b(StartGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("StartGamePresenter", "showFloatWidPermissionDialog onCancel", new Object[0]);
            com.yy.hiyo.channel.cbase.module.teamup.a.a.g(this.a.e(), StartGamePresenter.lf(this.a), this.a.sf());
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("StartGamePresenter", "showFloatWidPermissionDialog onOk", new Object[0]);
            com.yy.appbase.permission.helper.e.n(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext());
            com.yy.hiyo.channel.cbase.module.teamup.a.a.h(this.a.e(), StartGamePresenter.lf(this.a), this.a.sf());
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ StartGamePresenter a;

        c(StartGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.channel.cbase.module.teamup.a.a.c(this.a.e(), StartGamePresenter.lf(this.a), this.a.sf());
            m.l("StartGamePresenter", "showGotoGpDialog onCancel", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("StartGamePresenter", "showGotoGpDialog onOk", new Object[0]);
            com.yy.hiyo.channel.cbase.module.teamup.a.a.d(this.a.e(), StartGamePresenter.lf(this.a), this.a.sf());
            Intent r1 = new Intent("android.intent.action.VIEW");
            r1.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + StartGamePresenter.mf(this.a)));
            r1.setPackage("com.android.vending");
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext().startActivity(r1);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.d("StartGamePresenter", "startActivity exception", new Object[0]);
            e.printStackTrace();
        }
    }

    static {
        m = new a(null);
    }

    public StartGamePresenter() {
        this.h = "";
        this.k = k.b(new StartGamePresenter$seatService$2(this));
    }

    private final void Df() {
        if (TextUtils.isEmpty(this.h) == true) goto L5;
        String r0 = this.h;
    L6:
        m.l("StartGamePresenter", "通用接口 唤起游戏 gotoGame pkgName:" + r0, new Object[0]);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().startActivity(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getPackageManager().getLaunchIntentForPackage(r0));
        com.yy.hiyo.channel.cbase.module.teamup.a.a.A(e(), qf(), sf(), rf());
        return;
    L5:
        r0 = Ff();
        goto L6
    }

    private final List<String> Ef() {
        return getChannel().s3().b1();
    }

    private final String Ff() {
        return getChannel().s3().T2();
    }

    private static final void Gf(StartGamePresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.A();
    }

    private final void If(boolean r10, String r11) {
        m.l("StartGamePresenter", "showGotoGpDialog", new Object[0]);
        if (this.j != null) goto L5;
        this.j = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        com.yy.hiyo.channel.cbase.module.teamup.a.a.e(e(), qf(), sf());
        f0 r12 = new f0(x0.k(R.string.tip_no_install_application), x0.k(R.string.minor_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new c(this));
        h r13 = this.j;
        if (r13 == null) goto L9;
        r13.x(r12);
        return;
    }

    private final boolean Jf() {
        int r0 = tf().Eb(com.yy.appbase.account.b.n());
        m.l("StartGamePresenter", "showStartButton index:" + r0, new Object[0]);
        if (yf() == false) goto L9;
        if (TextUtils.isEmpty(Ff()) == true) goto L13;
        if (r0 != 1) goto L14;
    L11:
        return true;
    L14:
        return false;
    L13:
        return false;
    L9:
        if (TextUtils.isEmpty(Ff()) == true) goto L15;
        if (r0 > 0) goto L11;
        return false;
    L15:
        return false;
    }

    private final void Lf() {
        u<List<SeatItem>> r0 = this.l;
        if (r0 == null) goto L5;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(r0);
    L5:
        this.l = null;
    }

    private final void Mf() {
        LiveData<List<SeatItem>> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        u<List<SeatItem>> r1 = new com.yy.hiyo.channel.component.teamup.startgame.a(this);
        this.l = r1;
        r0.j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), r1);
    }

    private static final void Nf(StartGamePresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r5 = 0;
        m.l("StartGamePresenter", "mSeatObs change", new Object[0]);
        boolean r0 = r3.Jf();
        com.yy.hiyo.channel.component.teamup.startgame.c r1 = r3.i;
        if (r1 == null) goto L9;
        if (r0 == true) goto L8;
        r5 = 8;
    L8:
        r1.setVisibility(r5);
    L9:
        if (r0 == false) goto L12;
        com.yy.hiyo.channel.cbase.module.teamup.a.a.F(r3.e(), r3.qf(), r3.sf(), r3.rf());
        return;
    }

    public static /* synthetic */ void jf(StartGamePresenter r0, View r1) {
        Gf(r0, r1);
    }

    public static /* synthetic */ void kf(StartGamePresenter r0, List r1) {
        Nf(r0, r1);
    }

    public static final /* synthetic */ String lf(StartGamePresenter r0) {
        return r0.qf();
    }

    public static final /* synthetic */ String mf(StartGamePresenter r0) {
        return r0.Ff();
    }

    private final String nf() {
        return getChannel().s3().Tb();
    }

    private final String qf() {
        String r0 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.cu…                .pluginId");
        return r0;
    }

    private final h1 tf() {
        return (h1) this.k.getValue();
    }

    private final void uf() {
        m.l("StartGamePresenter", "官方接口 gotoMLBB", new Object[0]);
        Intent r1 = new Intent();
        r1.setPackage("com.mobile.legends");
        r1.setAction("android.intent.action.VIEW");
        r1.setData(Uri.parse(getChannel().s3().d3()));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().startActivity(r1);     // Catch: Exception -> L5
        com.yy.hiyo.channel.cbase.module.teamup.a.a.A(e(), qf(), sf(), rf());     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.d("StartGamePresenter", "start mlbb exception", new Object[0]);
        e.printStackTrace();
    }

    private final void vf(boolean r4, String r5) {
        m.l("StartGamePresenter", "gotoGameWithOutDialog joinGame:" + r4, new Object[0]);
        if (yf() == true) goto L5;
    L7:
        Df();
    L8:
        Kf();
        return;
    L5:
        if (Intrinsics.c(qf(), "MLBB") == false) goto L7;
        Bf(r4, r5);
        goto L8
    }

    public static /* synthetic */ void xf(StartGamePresenter r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.wf(r1, r2);
    }

    private final boolean yf() {
        return getChannel().s3().X8();
    }

    private final boolean zf() {
        Iterator<T> r0 = Ef().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        String r1 = (String) r0.next();
        if (t0.d(g.b, r1) == false) goto L4;
        this.h = r1;
        return true;
    L9:
        return false;
    }

    public final void A() {
        getChannel().s3().nd();
        com.yy.hiyo.channel.cbase.module.teamup.a.a.b(e(), qf(), sf(), rf(), pf(), getChannel().s3().G1());
        xf(this, false, null, 2, null);
    }

    public final void Af(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "deepLink");
        m.l("StartGamePresenter", "官方接口 joinMLBB deepLink:" + r7, new Object[0]);
        String r8 = getChannel().s3().Mc(r7);
        if (CommonExtensionsKt.k(r8) == false) goto L12;
        Intent r0 = new Intent();
        r0.setPackage("com.mobile.legends");
        r0.setAction("android.intent.action.VIEW");
        r0.setData(Uri.parse(r8));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().startActivity(r0);     // Catch: Exception -> L7
        com.yy.hiyo.channel.cbase.module.teamup.a.a.A(e(), qf(), sf(), rf());     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.d("StartGamePresenter", "join mlbb exception", new Object[0]);
        e.printStackTrace();
        return;
    }

    public final void Bf(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "deepLink");
        if (r3 == true) goto L5;
        uf();
        return;
    L5:
        if (tf().Fa(com.yy.appbase.account.b.n()) == false) goto L7;
        Af(r4);
        return;
    L7:
        ToastUtils.m(g.b, R.string.team_up_uo_mic_tip, 0);
    }

    public final void Cf(boolean r2) {
        boolean r0 = getChannel().t3().N();
        if (r2 == false) goto L8;
        if (r0 == false) goto L18;
        Lf();
        com.yy.hiyo.channel.component.teamup.startgame.c r3 = this.i;
        if (r3 == null) goto L19;
        com.yy.weight.extensions.k.E(r3);
        return;
    L19:
        return;
    L18:
        return;
    L8:
        com.yy.hiyo.channel.component.teamup.startgame.c r4 = this.i;
        if (r4 != null) goto L12;
    L16:
        Mf();
        return;
    L12:
        if (Jf() == false) goto L14;
        int r1 = 0;
    L15:
        r4.setVisibility(r1);
        goto L16
    L14:
        r1 = 8;
        goto L15
    }

    public final void Hf() {
        m.l("StartGamePresenter", "showFloatWidPermissionDialog", new Object[0]);
        com.yy.hiyo.channel.cbase.module.teamup.a.a.f(e(), qf(), sf());
        if (this.j != null) goto L5;
        this.j = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        f0 r0 = new f0(x0.k(R.string.tip_hago_will_open_float_win), x0.k(R.string.tip_hago_open_float_win), x0.k(R.string.contact_dialog_cancel), true, false, new b(this));
        h r1 = this.j;
        if (r1 == null) goto L9;
        r1.x(r0);
        return;
    }

    public final void Kf() {
        getChannel().s3().gc(tf().Eb(com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Lf();
        this.i = null;
        this.j = null;
        getChannel().s3().j6(false);
    }

    @NotNull
    public final String pf() {
        if (getChannel().v().extra.containsKey("activeId") == true) goto L7;
        return "";
    L7:
        return String.valueOf(getChannel().v().extra.get("activeId"));
    }

    @NotNull
    public final String rf() {
        return String.valueOf(getChannel().T2().Af().size());
    }

    @NotNull
    public final String sf() {
        return String.valueOf(getChannel().t3().d4());
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.component.teamup.startgame.c r0 = new com.yy.hiyo.channel.component.teamup.startgame.c(r1);
        this.i = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.teamup.startgame.StartGameView");
        ((YYPlaceHolderView) r6).c(r0);
        com.yy.hiyo.channel.component.teamup.startgame.c r7 = this.i;
        if (r7 == null) goto L8;
        r7.setOnClickListener(new com.yy.hiyo.channel.component.teamup.startgame.b(this));
    L8:
        com.yy.hiyo.channel.component.teamup.startgame.c r8 = this.i;
        if (r8 != null) goto L12;
    L16:
        com.yy.hiyo.channel.component.teamup.startgame.c r9 = this.i;
        if (r9 == null) goto L19;
        d0 r2 = d0.a;
        String r3 = x0.k(R.string.tip_start_team_up_game);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tip_start_team_up_game)");
        String r4 = String.format(r3, Arrays.copyOf(new Object[]{nf()}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        r9.t3(r4);
    L19:
        String r10 = yb.b.d(qf());
        if (TextUtils.isEmpty(r10) == true) goto L24;
        com.yy.hiyo.channel.component.teamup.startgame.c r5 = this.i;
        if (r5 == null) goto L24;
        r5.s3(r10);
    L24:
        Mf();
        return;
    L12:
        if (Jf() == false) goto L14;
        int r11 = 0;
    L15:
        r8.setVisibility(r11);
        goto L16
    L14:
        r11 = 8;
        goto L15
    }

    public final void wf(boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "deepLink");
        boolean r0 = zf();
        m.l("StartGamePresenter", "gotoOutGame pkgname:" + Ff() + "  hasInstallPkgName:" + this.h + " isInstall:" + r0 + " deepLink:" + r6, new Object[0]);
        if (getChannel().s3().Pc() == false) goto L5;
        getChannel().s3().x3();
        Hf();
        return;
    L5:
        getChannel().s3().j6(true);
        if (r0 == false) goto L8;
        vf(r5, r6);
        return;
    L8:
        If(r5, r6);
    }
}
