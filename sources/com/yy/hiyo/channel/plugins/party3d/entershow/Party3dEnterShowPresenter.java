package com.yy.hiyo.channel.plugins.party3d.entershow;

import com.duowan.hiyo.dress.base.bean.j;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.duowan.hiyo.soloshow.base.e;
import com.yy.appbase.extensions.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.soloshow.EnterShowInfo;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dEnterShowPresenter extends EntranceShowPresenter {

    @Nullable
    private e L;

    @NotNull
    private final com.yy.base.event.kvo.helper.a M;

    @NotNull
    private final String N;

    @NotNull
    private String O;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.a P;

    public static final class a implements com.duowan.hiyo.soloshow.base.a {
        final /* synthetic */ Party3dEnterShowPresenter a;

        a(Party3dEnterShowPresenter r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.base.a
        public void a(@NotNull com.duowan.hiyo.soloshow.base.b r5) {
            Intrinsics.checkNotNullParameter(r5, "status");
            if (r5.b() != 0) goto L8;
            if (Intrinsics.c(r5.a(), Party3dEnterShowPresenter.Tg(this.a)) == false) goto L8;
            m.l("Party3dEnterShowPresenter", "onNotify start play", new Object[0]);
        L8:
            if (r5.b() == 1) goto L10;
            return;
        L10:
            if (Intrinsics.c(r5.a(), Party3dEnterShowPresenter.Tg(this.a)) == false) goto L14;
            m.l("Party3dEnterShowPresenter", "onNotify finish play", new Object[0]);
            this.a.x5();
            return;
        }
    }

    public Party3dEnterShowPresenter() {
        this.M = new com.yy.base.event.kvo.helper.a(this);
        this.N = "Party3dEnterShowPresenter";
        this.O = "";
        this.P = new a(this);
    }

    public static /* synthetic */ void Qg(Party3dEnterShowPresenter r0) {
        Wg(r0);
    }

    public static /* synthetic */ void Rg(com.yy.hiyo.channel.component.profile.entranceshow.data.a r0, Party3dEnterShowPresenter r1, long r2) {
        Xg(r0, r1, r2);
    }

    public static /* synthetic */ void Sg(Function1 r0, j r1) {
        Vg(r0, r1);
    }

    public static final /* synthetic */ String Tg(Party3dEnterShowPresenter r0) {
        return r0.O;
    }

    private final void Ug(long r3, final Function1<? super String, Unit> r5) {
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ht(r3, new c(r5));
    }

    private static final void Vg(Function1 r2, j r3) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r3 != null) goto L5;
        return;
    L5:
        if ((!r3.a().isEmpty()) == false) goto L9;
        r2.invoke(String.valueOf(r3.a().get(0).a().getIdKey().b()));
        return;
    }

    private static final void Wg(Party3dEnterShowPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qg();
    }

    private static final void Xg(final com.yy.hiyo.channel.component.profile.entranceshow.data.a r5, final Party3dEnterShowPresenter r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "$notify");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5.a);
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…).getUserInfo(notify.uid)");
        boolean r1 = f.i(r0);
        if (r7 == 0) goto L8;
        if (r1 == false) goto L8;
        e r8 = r6.L;
        if (r8 == null) goto L10;
        r6.u = true;
        EnterShowInfo r9 = new EnterShowInfo(EnterShowType.PARTY_3D.getValue(), r5.a, r6.O);
        r8.j0(r6.N, r6.P);
        ((IGamePlayPresenter) r6.getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.PlayEnterShowNotify, r9);
        r6.Ug(r5.a, new Party3dEnterShowPresenter$show3dShow$1$1$1(r5, r6));
        return;
    L10:
        return;
    L8:
        m.l("Party3dEnterShowPresenter", "show3dShow uid = %s, personal close", new Object[]{Long.valueOf(r5.a)});
        r6.x5();
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        u.X(new b(this), 1000);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        e r0 = this.L;
        if (r0 == null) goto L5;
        r0.U0(this.N);
    L5:
        this.L = null;
        this.M.a();
    }

    @Override // com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter
    protected void qg() {
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L6;
        this.M.d(getChannel().M2().a());
        return;
    L6:
        super.qg();
    }

    @Override // com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowPresenter
    protected void yg(@NotNull final com.yy.hiyo.channel.component.profile.entranceshow.data.a r7) {
        Intrinsics.checkNotNullParameter(r7, "notify");
        m.l("Party3dEnterShowPresenter", "show3dShow uid = " + r7.a, new Object[0]);
        if (hf() == true) goto L7;
        x5();
        return;
    L7:
        if (this.L != null) goto L9;
        this.L = (e) ServiceManagerProxy.getService(e.class);
    L9:
        e r0 = this.L;
        Intrinsics.e(r0);
        if (r0.QL(SoloSceneType.PARTY_3D) == true) goto L14;
        m.l("Party3dEnterShowPresenter", "show3dShow uid = %s, scene close", new Object[]{Long.valueOf(r7.a)});
        x5();
        return;
    L14:
        if (((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Yc() == false) goto L18;
        m.l("Party3dEnterShowPresenter", "in dress page now", new Object[0]);
        x5();
        return;
    L18:
        if (getChannel().M2().J1().a().getShowFootballUI() == false) goto L21;
        m.l("Party3dEnterShowPresenter", "is in football, return", new Object[0]);
        return;
    L21:
        this.O = String.valueOf(r7.a);
        e r1 = this.L;
        Intrinsics.e(r1);
        r1.UN(r7.a, new com.yy.hiyo.channel.plugins.party3d.entershow.a(r7, this));
    }
}
