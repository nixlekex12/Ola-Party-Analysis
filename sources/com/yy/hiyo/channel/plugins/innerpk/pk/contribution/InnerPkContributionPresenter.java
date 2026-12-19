package com.yy.hiyo.channel.plugins.innerpk.pk.contribution;

import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.toast.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.innerpk.services.b;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.j;
import com.yy.hiyo.pk.base.audio.bean.m;
import com.yy.hiyo.pk.base.audio.d;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.c;
import com.yy.weight.span.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.TeamFlag;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InnerPkContributionPresenter extends PkContributionPresenter {
    private a v;

    @NotNull
    private com.yy.base.event.kvo.helper.a w;

    public InnerPkContributionPresenter() {
        this.w = new com.yy.base.event.kvo.helper.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ag(boolean r4) {
        if (g.N(((AudioPkContext) getMvpContext()).getContext()) == true) goto L7;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L7:
        if (jf().getOwnIsJoin() == false) goto L18;
        if (r4 == false) goto L10;
        int r0 = 18;
    L11:
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(r0);
        Pair<List<Long>, List<Long>> r2 = zg();
        if (r4 == false) goto L14;
        List<Long> r5 = r2.getFirst();
    L15:
        r1.setSelectedUid(r5);
        IRevenueToolsModulePresenter r6 = (IRevenueToolsModulePresenter) ((AudioPkContext) getMvpContext()).getPresenter(IRevenueToolsModulePresenter.class);
        if (r6 == null) goto L24;
        r6.zf(r1);
        return;
    L24:
        return;
    L14:
        r5 = r2.getSecond();
        goto L15
    L10:
        r0 = 19;
        goto L11
    L18:
        d r3 = ((AudioPkContext) getMvpContext()).o();
        String r7 = e();
        n<Integer, String, Long, Unit> r8 = new InnerPkContributionPresenter$onJoinClick$1(this);
        if (r4 == false) goto L21;
        TeamFlag r9 = TeamFlag.TF_LEFT;
    L22:
        r3.K1(r7, r8, r9.getValue());
        return;
    L21:
        r9 = TeamFlag.TF_RIGHT;
        goto L22
    }

    private final void Bg(boolean r6, YYTextView r7) {
        if (r6 == false) goto L13;
        IChainSpan r8 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.audio_pk_join)).c();
        m r0 = jf().getOwnTeam();
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        int r2 = R.drawable.audio_pk_contribution_ice_flag;
    L12:
        IChainSpan r9 = r8.q(r2, com.yy.weight.span.d.a(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue()), new c()).d();
        TextAppearanceSpan r3 = f.d().e(11).c(-1).a(false).b();
        Intrinsics.checkNotNullExpressionValue(r3, "of()\n                   …     .bold(false).build()");
        r7.setText(r9.w("+1", new Object[]{r3}).l());
        ViewGroup.LayoutParams r10 = r7.getLayoutParams();
        int r4 = 28;
    L14:
        r10.height = CommonExtensionsKt.d(Integer.valueOf(r4)).intValue();
        r7.setLayoutParams(r7.getLayoutParams());
        return;
    L11:
        r2 = R.drawable.audio_pk_contribution_fire_flag;
        goto L12
    L6:
        if (r0.d() != TeamTheme.TEAM_THEME_ICE.getValue()) goto L8;
        r1 = true;
        goto L9
    L13:
        r7.setText(x0.k(R.string.btn_profile_card_send_gift));
        r10 = r7.getLayoutParams();
        r4 = 22;
        goto L14
    }

    public static final /* synthetic */ void xg(InnerPkContributionPresenter r0, String r1) {
        r0.Sf(r1);
    }

    public static final /* synthetic */ void yg(InnerPkContributionPresenter r0, boolean r1) {
        r0.Ag(r1);
    }

    private final Pair<List<Long>, List<Long>> zg() {
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = ((b) getChannel().c3(b.class)).Nh(e()).getOtherSeats().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        j r4 = (j) r3.next();
        Long r8 = r4.d().uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.user.uid");
        if (r8.longValue() <= 0) goto L4;
        Long r5 = r4.d().uid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.user.uid");
        r2.add(r5);
        goto L4
    L8:
        Iterator<T> r0 = ((b) getChannel().c3(b.class)).Nh(e()).getOwnSeats().iterator();
    L10:
        if (r0.hasNext() == false) goto L15;
        j r6 = (j) r0.next();
        Long r7 = r6.d().uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.user.uid");
        if (r7.longValue() <= 0) goto L10;
        Long r9 = r6.d().uid;
        Intrinsics.checkNotNullExpressionValue(r9, "it.user.uid");
        r1.add(r9);
        goto L10
    L15:
        return new Pair(r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter
    public void Bf() {
        this.w.d(((b) getChannel().c3(b.class)).Nh(e()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter
    @NotNull
    public com.yy.hiyo.channel.plugins.audiopk.pk.contribution.m Hf() {
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        a r0 = new a(r1, this, new InnerPkContributionPresenter$createContributionView$1(this));
        this.v = r0;
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter
    public void ag() {
        boolean r0 = !jf().getOwnIsJoin();
        com.yy.base.logger.m.l("InnerPkContributionPresenter", "isNotJoin: " + r0, new Object[0]);
        a r1 = this.v;
        a r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("innerPkContributionView");
        r1 = null;
    L5:
        m r4 = jf().getOwnTeam();
        if (r4 == null) goto L8;
        int r5 = r4.d();
    L9:
        r1.f2(r0, r0, r5);
        a r3 = this.v;
        if (r3 != null) goto L12;
        Intrinsics.x("innerPkContributionView");
        r3 = null;
    L12:
        YYTextView r6 = r3.getLeftSupportBtn();
        if (r6 == null) goto L15;
        k.j(r6, 1000, new InnerPkContributionPresenter$setJoinBtnState$1(this));
    L15:
        a r7 = this.v;
        if (r7 != null) goto L18;
        Intrinsics.x("innerPkContributionView");
        r7 = null;
    L18:
        YYTextView r8 = r7.getRightSupportBtn();
        if (r8 == null) goto L21;
        k.j(r8, 1000, new InnerPkContributionPresenter$setJoinBtnState$2(this));
    L21:
        a r9 = this.v;
        if (r9 != null) goto L24;
        Intrinsics.x("innerPkContributionView");
        r9 = null;
    L24:
        YYTextView r10 = r9.getLeftSupportBtn();
        if (r10 == null) goto L27;
        Bg(r0, r10);
    L27:
        a r11 = this.v;
        if (r11 != null) goto L30;
        Intrinsics.x("innerPkContributionView");
    L31:
        YYTextView r12 = r2.getRightSupportBtn();
        if (r12 == null) goto L35;
        Bg(r0, r12);
        return;
    L35:
        return;
    L30:
        r2 = r11;
        goto L31
    L8:
        r5 = TeamTheme.TEAM_THEME_ICE.getValue();
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.w.a();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.PkContributionPresenter
    public void tg(boolean r1) {
        cg(r1);
    }

    @KvoMethodAnnotation(name = "kvo_pkContribution", sourceClass = AudioInnerPkDataImpl.class)
    public final void updateContribution(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ng();
    }

    @KvoMethodAnnotation(name = "kvo_pkJoinScoreData", sourceClass = AudioInnerPkDataImpl.class)
    public final void updateLastJoinValue(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.pk.base.audio.bean.d r3 = (com.yy.hiyo.pk.base.audio.bean.d) r2.o();
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.c() == false) goto L12;
        ng();
        return;
    }
}
