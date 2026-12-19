package com.yy.hiyo.plugintools.voter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.plugintools.voter.ui.VoterPanel;
import com.yy.hiyo.plugintools.voter.ui.creator.VoteCreatorPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.vote.EVoteMode;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VotePanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private VoteCreatorPanel k;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private VoterPanel l;

    @NotNull
    private final j m;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<q> n;

    public VotePanelPresenter() {
        this.h = k.b(new VotePanelPresenter$mService$2(this));
        this.i = k.b(new VotePanelPresenter$mBinder$2(this));
        this.j = k.b(new VotePanelPresenter$dialogManager$2(this));
        this.m = k.b(new VotePanelPresenter$callback$2(this));
        this.n = new a(this);
    }

    private final void Bf(long r2) {
        ToastUtils.r(x0.l(R.string.tips_voter_vote_diamond_success, new Object[]{Long.valueOf(r2)}));
    }

    private final void Cf() {
        VoterPanel r0 = this.l;
        if (r0 == null) goto L6;
        r0.D3(vf().getData().getVoteOptionList());
        r0.M3();
        r0.O3();
        r0.N3();
        r0.H3();
        r0.Q3();
        return;
    }

    public static /* synthetic */ void jf(VotePanelPresenter r0, q r1) {
        zf(r0, r1);
    }

    public static final /* synthetic */ void kf(VotePanelPresenter r0) {
        r0.rf();
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.voter.callback.a lf(VotePanelPresenter r0) {
        return r0.sf();
    }

    public static final /* synthetic */ h mf(VotePanelPresenter r0) {
        return r0.tf();
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.voter.service.a nf(VotePanelPresenter r0) {
        return r0.vf();
    }

    public static final /* synthetic */ boolean pf(VotePanelPresenter r0, int r1, int r2, long r3, String r5, List r6, List r7) {
        return r0.yf(r1, r2, r3, r5, r6, r7);
    }

    public static final /* synthetic */ void qf(VotePanelPresenter r0, long r1) {
        r0.Bf(r1);
    }

    private final void rf() {
        VoterPanel r0 = this.l;
        if (r0 == null) goto L5;
        r0.w3();
    L5:
        this.l = null;
    }

    private final com.yy.hiyo.plugintools.voter.callback.a sf() {
        return (com.yy.hiyo.plugintools.voter.callback.a) this.m.getValue();
    }

    private final h tf() {
        return (h) this.j.getValue();
    }

    private final com.yy.base.event.kvo.helper.a uf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final com.yy.hiyo.plugintools.voter.service.a vf() {
        return (com.yy.hiyo.plugintools.voter.service.a) this.h.getValue();
    }

    public static /* synthetic */ void xf(VotePanelPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.wf(r1);
    }

    private final boolean yf(int r6, int r7, long r8, String r10, List<Long> r11, List<String> r12) {
        if (TextUtils.isEmpty(r10) == false) goto L7;
        ToastUtils.l(g.b, R.string.tips_voter_entrance_panel_error_text);
        return true;
    L7:
        if (r6 != EVoteMode.MODE_USER.getValue()) goto L42;
        if (TextUtils.isEmpty(r10) == false) goto L12;
        ToastUtils.l(g.b, R.string.tips_voter_entrance_panel_error_text);
        return true;
    L12:
        if (r11 == null) goto L14;
        int r9 = r11.size();
    L15:
        if (r9 >= 2) goto L19;
        ToastUtils.n(g.b, x0.l(R.string.tips_voter_entrance_panel_number_min_limit, new Object[]{"2"}));
        return true;
    L19:
        if (r9 <= vf().getData().getMaxUserNumber()) goto L23;
        ToastUtils.n(g.b, x0.l(R.string.tips_voter_entrance_panel_number_max_limit, new Object[]{Integer.valueOf(vf().getData().getMaxUserNumber())}));
        return true;
    L23:
        if (r7 != EVoteStatWay.STAT_GIFT.getValue()) goto L61;
        if (r11 == null) goto L31;
        ArrayList r13 = new ArrayList();
        Iterator<T> r14 = r11.iterator();
    L27:
        if (r14.hasNext() == false) goto L32;
        Object r15 = r14.next();
        if (getChannel().T2().Fa(((Number) r15).longValue()) == false) goto L27;
        r13.add(r15);
    L32:
        if (r13 != null) goto L34;
    L37:
        boolean r16 = true;
    L38:
        if (r16 == false) goto L61;
        ToastUtils.l(g.b, R.string.tips_voter_entrance_panel_error_mic);
        return true;
    L34:
        if (r13.isEmpty() == true) goto L37;
        r16 = false;
        goto L38
    L31:
        r13 = null;
    L61:
        if (r8 >= vf().getData().getMinVoteTimeLen()) goto L64;
        ToastUtils.n(g.b, x0.l(R.string.tips_voter_entrance_panel_error_time, new Object[]{String.valueOf(vf().getData().getMinVoteTimeLen())}));
        return true;
    L64:
        return false;
    L14:
        r9 = 0;
        goto L15
    L42:
        if (r6 != EVoteMode.MODE_TEXT.getValue()) goto L65;
        if (r12 == null) goto L45;
        int r17 = r12.size();
    L47:
        if (r17 >= 2) goto L50;
        ToastUtils.l(g.b, R.string.tips_voter_entrance_panel_error_tips);
        return true;
    L50:
        Intrinsics.e(r12);
        Iterator<String> r18 = r12.iterator();
    L52:
        if (r18.hasNext() == false) goto L56;
        if (TextUtils.isEmpty(r18.next()) == false) goto L52;
        boolean r19 = true;
    L57:
        if (r19 == false) goto L61;
        ToastUtils.l(g.b, R.string.tips_voter_entrance_panel_error_tips);
        return true;
    L56:
        r19 = false;
        goto L57
    L45:
        r17 = 0;
        goto L47
    L65:
        m.d("VotePanelPresenter", "createVote unknown error!", new Object[0]);
        return true;
    }

    private static final void zf(VotePanelPresenter r2, q r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r0 = r3.b;
        if (r0 != q.b.f) goto L9;
        VoteCreatorPanel r4 = r2.k;
        if (r4 == null) goto L13;
        long r1 = r3.c.b.user;
        boolean r5 = false;
    L7:
        r4.id(r1, r5);
        return;
    L13:
        return;
    L9:
        if (r0 != q.b.e) goto L15;
        r4 = r2.k;
        if (r4 == null) goto L16;
        r1 = r3.c.a.user;
        r5 = true;
        goto L7
    L16:
        return;
    }

    public final void Af() {
        if (this.k != null) goto L5;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        this.k = new VoteCreatorPanel(r2, new VotePanelPresenter$showIntroPanel$1(this), null, 4, null);
    L5:
        VoteCreatorPanel r0 = this.k;
        if (r0 == null) goto L8;
        List<m1> r1 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.seatService.getSeatData().seatList");
        r0.kd(r1);
        r0.a0(ef());
    L8:
        c.a.v(cf());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        uf().d(getChannel().T2().g6());
        uf().d(vf().getData());
    }

    public final void J0() {
        if (this.l != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.l = new VoterPanel(r1, getChannel(), sf());
    L5:
        VoterPanel r0 = this.l;
        if (r0 == null) goto L8;
        r0.a0(ef());
    L8:
        Cf();
        if (vf().getData().getVoteStatWay() != EVoteStatWay.STAT_FREE.getValue()) goto L12;
        c.a.H(cf());
        return;
    L12:
        if (vf().getData().getVoteStatWay() != EVoteStatWay.STAT_PAID.getValue()) goto L15;
        c.a.C(cf());
        return;
    L15:
        if (vf().getData().getVoteStatWay() != EVoteStatWay.STAT_GIFT.getValue()) goto L20;
        c.a.J(cf());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().k3(this.n);
    }

    public final void j() {
        VoterPanel r0 = this.l;
        if (r0 == null) goto L5;
        r0.z3();
    L5:
        rf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        tf().a();
        uf().a();
        getChannel().e3(this.n);
    }

    @KvoMethodAnnotation(name = "key_voter_end_time", sourceClass = VoterData.class)
    public final void onEndTimeChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        VoterPanel r3 = this.l;
        if (r3 == null) goto L6;
        r3.y3();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class)
    public final void onSeatDataChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        VoteCreatorPanel r4 = this.k;
        if (r4 == null) goto L9;
        List<m1> r0 = getChannel().T2().g6().getSeatList();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.seatService.getSeatData().seatList");
        r4.kd(r0);
        return;
    }

    @KvoMethodAnnotation(name = "key_voter_list_update", sourceClass = VoterData.class)
    public final void onVoteListUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (vf().getData().getUpdateVoterList() == 0) goto L8;
        VoterPanel r3 = this.l;
        if (r3 == null) goto L9;
        r3.D3(vf().getData().getVoteOptionList());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "key_voter_joined_update", sourceClass = VoterData.class)
    public final void onVoteNumUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        VoterPanel r3 = this.l;
        if (r3 == null) goto L6;
        r3.H3();
        return;
    }

    @KvoMethodAnnotation(name = "key_voter_selected", sourceClass = VoterData.class)
    public final void onVoteSelectUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        VoterPanel r3 = this.l;
        if (r3 == null) goto L6;
        r3.O3();
        return;
    }

    @KvoMethodAnnotation(name = "key_voter_status_key", sourceClass = VoterData.class)
    public final void onVoteStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (vf().getData().getStatus() != VoterStatus.CLOSED) goto L5;
    L12:
        tf().a();
        j();
        return;
    L5:
        if (vf().getData().getStatus() == VoterStatus.NONE) goto L12;
        if (vf().getData().getStatus() != VoterStatus.END) goto L10;
        tf().a();
    L10:
        Cf();
    }

    @KvoMethodAnnotation(name = "key_voter_update", sourceClass = VoterData.class)
    public final void onVoteUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (vf().getData().getStatus() != VoterStatus.CLOSED) goto L5;
    L9:
        j();
        return;
    L5:
        if (vf().getData().getStatus() == VoterStatus.NONE) goto L9;
        Cf();
    }

    @KvoMethodAnnotation(name = "key_local_select_ids", sourceClass = VoterData.class)
    public final void updateSelectIds(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        VoterPanel r3 = this.l;
        if (r3 == null) goto L6;
        r3.Q3();
        return;
    }

    public final void wf(boolean r2) {
        VoteCreatorPanel r0 = this.k;
        if (r0 == null) goto L5;
        r0.j();
    L5:
        if (r2 == false) goto L8;
        this.k = null;
        return;
    }
}
