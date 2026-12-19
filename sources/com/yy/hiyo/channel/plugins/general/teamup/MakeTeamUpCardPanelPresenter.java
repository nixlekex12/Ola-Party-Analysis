package com.yy.hiyo.channel.plugins.general.teamup;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FinishTeamUpCardMsg;
import com.yy.hiyo.channel.base.bean.TeamUpCardItemList;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.plugins.general.teamup.ui.TeamUpCardPanel;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.YYPlaceHolderView;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MakeTeamUpCardPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, ITeamUpGameProfileService.d, t {

    @NotNull
    public static final a o = null;

    @Nullable
    private e h;

    @NotNull
    private final j i;

    @NotNull
    private final m1 j;

    @NotNull
    private final j k;

    @Nullable
    private TeamUpCardPanel l;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.teamup.ui.c m;

    @Nullable
    private View n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        o = new a(null);
    }

    public MakeTeamUpCardPanelPresenter() {
        this.i = k.b(new MakeTeamUpCardPanelPresenter$mBinder$2(this));
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(m1.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ITeamUpGameService::class.java)");
        this.j = (m1) r0;
        this.k = k.b(new MakeTeamUpCardPanelPresenter$mDialogLinkManager$2(this));
    }

    public static /* synthetic */ void jf(MakeTeamUpCardPanelPresenter r0, View r1) {
        tf(r0, r1);
    }

    public static /* synthetic */ void kf(MakeTeamUpCardPanelPresenter r0, View r1) {
        qf(r0, r1);
    }

    private final void lf() {
        Iterator<z1> r0 = this.j.wq(e()).getGameInfoList().iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        z1 r1 = r0.next();
        if (r1.e() != com.yy.appbase.account.b.n()) goto L4;
        if (r1.h().size() != r1.g()) goto L4;
        mf(r1.i(), r1.c(), r1.d());
        return;
    }

    private final void mf(String r3, String r4, String r5) {
        Bundle r0 = new Bundle();
        r0.putString("gid", r4);
        r0.putString("room_name", r3);
        r0.putString("parentCid", e());
        r0.putString("card_id", r5);
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.N0;
        r6.setData(r0);
        v.r().v(r6);
    }

    private final com.yy.base.event.kvo.helper.a nf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final h pf() {
        return (h) this.k.getValue();
    }

    private static final void qf(MakeTeamUpCardPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.rf();
    }

    private final void rf() {
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Mf(true, false, this.j.jA(e()));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.A(e());
    }

    private static final void tf(MakeTeamUpCardPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.pf().a();
        r0.rf();
    }

    private final void uf() {
        View r0 = this.n;
        Boolean r1 = null;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L7:
        if ((r2 instanceof ConstraintLayout.LayoutParams) == false) goto L19;
        ChannelDetailInfo r3 = Ze();
        if (r3 == null) goto L13;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L13;
        r1 = Boolean.valueOf(r4.isFamily());
    L13:
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r2;
        if (com.yy.appbase.extension.a.a(r1) == false) goto L16;
        int r6 = w0.d(45.0f);
    L17:
        ((ViewGroup.MarginLayoutParams) r5).topMargin = r6;
        return;
    L16:
        r6 = 0;
        goto L17
    L19:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void vf() {
        m.l("MakeTeamUpCardPanelPresenter", "showCompleteDialog", new Object[0]);
        if (this.m != null) goto L5;
        this.m = new com.yy.hiyo.channel.plugins.general.teamup.ui.c(getChannel(), this.j.a().getFinishTeamUpCardMsg());
    L5:
        h r0 = pf();
        if (r0 == null) goto L8;
        r0.a();
    L8:
        h r1 = pf();
        if (r1 == null) goto L11;
        r1.x(this.m);
    L11:
        com.yy.hiyo.channel.plugins.general.teamup.ui.c r2 = this.m;
        if (r2 == null) goto L15;
        r2.j();
        return;
    }

    private final void wf() {
        m.l("MakeTeamUpCardPanelPresenter", "updateCardList", new Object[0]);
        TeamUpCardItemList r0 = this.j.wq(e());
        e r1 = this.h;
        if (r1 == null) goto L5;
        r1.setCardListData(r0.getGameInfoList());
    L5:
        ((MakeTeamUpEntPresenter) getPresenter(MakeTeamUpEntPresenter.class)).lf(Integer.valueOf(r0.getGameInfoList().size()));
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void Fa(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "title");
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "id");
        mf(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void Nb(long r3) {
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_PUBLICSCREEN);
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void T6(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        this.j.Fm(e(), r3);
    }

    public final void initView() {
        e r0 = this.h;
        if (r0 == null) goto L5;
        r0.setCardsSize(0);
    L5:
        e r1 = this.h;
        if (r1 == null) goto L8;
        r1.setCreateListener(new com.yy.hiyo.channel.plugins.general.teamup.a(this));
    L8:
        TeamUpCardItemList r2 = this.j.wq(e());
        this.j.ho(e(), r2);
        wf();
        nf().d(r2);
        nf().d(this.j.a());
        uf();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = false;
        if (r5 != null) goto L5;
    L7:
        if (r0 == false) goto L17;
        Object r6 = r5.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        String r7 = (String) r6;
        if (r.e(r7) == false) goto L11;
        return;
    L11:
        com.yy.hiyo.channel.base.service.j r1 = ((l) ServiceManagerProxy.getService(l.class)).tm(r7);
        if (Intrinsics.c(r1.v().extra.get("create_team_up_from_channel"), Boolean.TRUE) == true) goto L14;
        return;
    L14:
        if ((r1.v().extra.get("key_team_up_card_id") instanceof String) == false) goto L19;
        Object r2 = r1.v().extra.get("key_team_up_card_id");
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.String");
        m1 r3 = this.j;
        r3.pv((String) r2, r7);
        HashMap<String, Object> r8 = r1.v().extra;
        Intrinsics.checkNotNullExpressionValue(r8, "createChannel.enterParam.extra");
        r8.put("key_team_up_card_id", null);
        return;
    L19:
        return;
    L17:
        return;
    L5:
        if (r5.a != com.yy.appbase.notify.a.H) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(com.yy.appbase.notify.a.H, this);
        this.j.xJ();
        this.j.wq(e()).getGameInfoList().clear();
        this.j.wq(e()).getSourceInfoList().clear();
        nf().a();
        this.h = null;
        pf().a();
        this.l = null;
        this.m = null;
    }

    @KvoMethodAnnotation(name = "kvo_completed_fetch_team_up_card_list", sourceClass = TeamUpGameData.class)
    public final void onFetchTeamUpCardFinish(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r4.i() == false) goto L6;
        return;
    L6:
        if (this.j.a().getCompletedFetchCardList() == false) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z0(e(), this.j.wq(e()).getSourceInfoList().size(), String.valueOf(getChannel().t3().d4()));
        return;
    }

    @KvoMethodAnnotation(name = "kvo_team_up_card_list", sourceClass = TeamUpCardItemList.class)
    public final void onTeamUpCardsChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == false) goto L5;
        return;
    L5:
        wf();
        lf();
    }

    @KvoMethodAnnotation(name = "kvo_team_up_card_finish", sourceClass = TeamUpGameData.class)
    public final void onTeamUpCardsFinish(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        if (r6.i() == false) goto L5;
        return;
    L5:
        FinishTeamUpCardMsg r7 = this.j.a().getFinishTeamUpCardMsg();
        if (r7.getFromUid() != com.yy.appbase.account.b.n()) goto L8;
        return;
    L8:
        if (r7.isMeJoin() == false) goto L12;
        vf();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void q7() {
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Mf(true, true, this.j.jA(e()));
    }

    public final void sf() {
        if (this.l != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.l = new TeamUpCardPanel(r1, this, getChannel());
    L5:
        pf().a();
        pf().x(this.l);
        TeamUpCardPanel r0 = this.l;
        if (r0 == null) goto L8;
        r0.s();
    L8:
        TeamUpCardPanel r2 = this.l;
        if (r2 == null) goto L12;
        r2.r(new b(this));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.n = r4;
        z.i().p(com.yy.appbase.notify.a.H, this);
        this.j.hK();
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        e r0 = new e(r1, this, getChannel());
        this.h = r0;
        r0.setVisibility(0);
        e r2 = this.h;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.teamup.MakeTeamUpCardPanelView");
        ((YYPlaceHolderView) r4).c(r2);
        initView();
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void u3() {
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void v3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        this.j.WD(e(), r3);
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
    public void we(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        this.j.K9(e(), r3);
    }
}
