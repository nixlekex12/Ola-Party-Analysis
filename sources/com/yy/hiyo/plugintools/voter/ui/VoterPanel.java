package com.yy.hiyo.plugintools.voter.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.plugintools.voter.ui.vh.TextVoterVH;
import com.yy.hiyo.plugintools.voter.ui.vh.UserVoterVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.vote.EVoteStatWay;
import net.ihago.money.api.vote.VoteItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class VoterPanel extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j d;

    @NotNull
    private final com.yy.hiyo.plugintools.voter.callback.a f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.i h;

    @NotNull
    private final List<Object> i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private AbsChannelWindow k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private final kotlin.j r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;

    public static final class a extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ VoterPanel a;

        a(VoterPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getCallback().g();
        }
    }

    public VoterPanel(@NotNull final Context r4, @NotNull com.yy.hiyo.channel.base.service.j r5, @NotNull com.yy.hiyo.plugintools.voter.callback.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "channel");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = kotlin.k.b(new VoterPanel$mService$2(this));
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.i r8 = com.yy.hiyo.plugintools.databinding.i.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…terPanelBinding::inflate)");
        this.h = r8;
        this.i = new ArrayList();
        this.j = kotlin.k.b(new VoterPanel$mAdapter$2(this));
        this.l = kotlin.k.b(new VoterPanel$mCountDownTimer$2(this));
        this.m = kotlin.k.b(new VoterPanel$mPanel$2(r4));
        this.n = kotlin.k.b(new VoterPanel$title$2(this));
        this.o = kotlin.k.b(new VoterPanel$icClosed$2(this));
        this.p = kotlin.k.b(new VoterPanel$icTime$2(this));
        this.q = kotlin.k.b(new VoterPanel$downTimeTv$2(this));
        this.r = kotlin.k.b(new VoterPanel$icJoin$2(this));
        this.s = kotlin.k.b(new VoterPanel$joinNumTv$2(this));
        this.t = kotlin.k.b(new VoterPanel$bottomTv$2(this));
        this.u = kotlin.k.b(new VoterPanel$bgBottom$2(this));
        this.v = kotlin.k.b(new VoterPanel$icMore$2(this));
        this.w = kotlin.k.b(new VoterPanel$joinTipTv$2(this));
        this.x = kotlin.k.b(new VoterPanel$divider$2(this));
        this.y = kotlin.k.b(new VoterPanel$ticketTip$2(this));
        v3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.plugintools.databinding.i.c(r9, this, true);
        goto L7
    }

    private final boolean C3() {
        if (getMService().getData().getVoteStatWay() == EVoteStatWay.STAT_FREE.getValue()) goto L5;
    L9:
        return false;
    L5:
        if (getMService().getData().isSelected() == true) goto L9;
        if (getMService().getData().getStatus() != VoterStatus.VOTING) goto L9;
        return true;
    }

    private final void J3() {
        if (getMService().getData().getVoteStatWay() != EVoteStatWay.STAT_PAID.getValue()) goto L5;
    L11:
        getJoinTipTv().setVisibility(8);
        if (getMService().getData().getVoterTotal() != 0) goto L14;
    L13:
        getDivider().setVisibility(8);
        return;
    L14:
        getDivider().setVisibility(0);
        return;
    L5:
        if (getMService().getData().getVoteStatWay() == EVoteStatWay.STAT_GIFT.getValue()) goto L11;
        if (getMService().getData().getVoterTotal() != 0) goto L10;
        getJoinTipTv().setVisibility(8);
        goto L13
    L10:
        getJoinTipTv().setVisibility(0);
        goto L13
    }

    private static final void L3(VoterPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.h();
    }

    private static final void P3(VoterPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getMService().getData().getLocalSelects().isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r3 = new ArrayList();
        r3.addAll(r1.getMService().getData().getLocalSelects());
        r1.f.i(r3);
    }

    private final YYView getBgBottom() {
        return (YYView) this.u.getValue();
    }

    private final YYTextView getBottomTv() {
        return (YYTextView) this.t.getValue();
    }

    private final YYView getDivider() {
        return (YYView) this.x.getValue();
    }

    private final YYTextView getDownTimeTv() {
        return (YYTextView) this.q.getValue();
    }

    private final RecycleImageView getIcClosed() {
        return (RecycleImageView) this.o.getValue();
    }

    private final RecycleImageView getIcJoin() {
        return (RecycleImageView) this.r.getValue();
    }

    private final RecycleImageView getIcMore() {
        return (RecycleImageView) this.v.getValue();
    }

    private final RecycleImageView getIcTime() {
        return (RecycleImageView) this.p.getValue();
    }

    private final YYTextView getJoinNumTv() {
        return (YYTextView) this.s.getValue();
    }

    private final YYTextView getJoinTipTv() {
        return (YYTextView) this.w.getValue();
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.j.getValue();
    }

    private final com.yy.hiyo.channel.pk.b getMCountDownTimer() {
        return (com.yy.hiyo.channel.pk.b) this.l.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.m.getValue();
    }

    private final com.yy.hiyo.plugintools.voter.service.a getMService() {
        Object r0 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mService>(...)");
        return (com.yy.hiyo.plugintools.voter.service.a) r0;
    }

    private final YYTextView getTicketTip() {
        return (YYTextView) this.y.getValue();
    }

    private final YYTextView getTitle() {
        return (YYTextView) this.n.getValue();
    }

    public static /* synthetic */ void r3(VoterPanel r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void s3(VoterPanel r0, View r1) {
        P3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.databinding.i t3(VoterPanel r0) {
        return r0.h;
    }

    public static final /* synthetic */ List u3(VoterPanel r0) {
        return r0.i;
    }

    private final void v3() {
        getMAdapter().w(com.yy.hiyo.plugintools.voter.data.e.class, UserVoterVH.n.a(this.d, this.f));
        getMAdapter().w(com.yy.hiyo.plugintools.voter.data.d.class, TextVoterVH.l.a(this.d, this.f));
        this.h.n.setAdapter(getMAdapter());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.h.n.setLayoutManager(r0);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        getMPanel().setListener(new a(this));
        r1.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r1);
        K3();
    }

    public final void B3(long r2) {
        getDownTimeTv().setText(com.yy.base.utils.m.d(r2));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void D3(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "listOf");
        this.i.clear();
        this.i.addAll(r2);
        getMAdapter().notifyDataSetChanged();
    }

    public final void H3() {
        if (getMService().getData().getVoterTotal() != 0) goto L5;
        getJoinNumTv().setVisibility(8);
        getIcJoin().setVisibility(8);
        J3();
        return;
    L5:
        com.yy.weight.extensions.k.H(getJoinNumTv());
        getJoinNumTv().setVisibility(0);
        getIcJoin().setVisibility(0);
        J3();
        getJoinNumTv().setText(String.valueOf(getMService().getData().getVoterTotal()));
    }

    public final void K3() {
        RecycleImageView r0 = getIcMore();
        if (this.d.t3().O(com.yy.appbase.account.b.n()) == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        getIcMore().setOnClickListener(new l(this));
        return;
    L5:
        r1 = 8;
        goto L6
    }

    public final void M3() {
        String r2 = null;
        if (getMService().getData().getVoteStatWay() == EVoteStatWay.STAT_FREE.getValue()) goto L5;
        YYTextView r0 = getTitle();
        VoteItem r1 = getMService().getData().getInfo();
        if (r1 == null) goto L16;
        r2 = r1.theme;
    L16:
        r0.setText(r2);
    L18:
        if (getMService().getData().getStatus() != VoterStatus.END) goto L20;
        getIcClosed().setVisibility(0);
        getIcTime().setVisibility(8);
        getDownTimeTv().setVisibility(8);
        return;
    L20:
        getIcClosed().setVisibility(8);
        getIcTime().setVisibility(0);
        getDownTimeTv().setVisibility(0);
        return;
    L5:
        if (getMService().getData().isSupportMulti() == false) goto L9;
        YYTextView r3 = getTitle();
        StringBuilder r4 = new StringBuilder();
        r4.append(x0.k(R.string.tips_vote_item_selecte_multi));
        VoteItem r5 = getMService().getData().getInfo();
        if (r5 != null) goto L11;
    L12:
        r4.append(r2);
        r3.setText(r4.toString());
    L11:
        r2 = r5.theme;
        goto L12
    L9:
        r3 = getTitle();
        r4 = new StringBuilder();
        r4.append(x0.k(R.string.tips_vote_item_selected_single));
        r5 = getMService().getData().getInfo();
        if (r5 == null) goto L12;
        goto L11
    }

    public final void N3() {
        int r0 = getMService().getData().getVoteStatWay();
        EVoteStatWay r1 = EVoteStatWay.STAT_PAID;
        if (r0 != r1.getValue()) goto L5;
    L8:
        J3();
        getTicketTip().setVisibility(0);
        if (getMService().getData().getVoteStatWay() != r1.getValue()) goto L13;
        Drawable r2 = x0.e(R.drawable.icon_vote_type_diamond);
        r2.setBounds(0, 0, w0.d(15.0f), w0.d(15.0f));
        com.yy.weight.span.h r3 = new com.yy.weight.span.h(r2, 2, 0.0f);
        Drawable r4 = x0.e(R.drawable.ic_vote_ticket);
        r4.setBounds(0, 0, w0.d(15.0f), w0.d(15.0f));
        com.yy.weight.span.h r6 = new com.yy.weight.span.h(r4, 2, 0.0f);
        String r5 = "1 " + x0.k(R.string.tips_one_diamond) + " = 2 " + x0.k(R.string.tips_one_ticket);
        SpannableStringBuilder r7 = new SpannableStringBuilder();
    L11:
        SpannableStringBuilder r8 = r7.append(r5);
        r8.setSpan(r3, 0, 1, 1);
        Intrinsics.checkNotNullExpressionValue(r8, "spanBuilder");
        int r9 = kotlin.text.h.h0(r8, "2", 0, false, 6, null);
        r8.setSpan(r6, r9, r9 + 1, 1);
        getTicketTip().setText(r8);
        return;
    L13:
        if (getMService().getData().getVoteStatWay() != EVoteStatWay.STAT_GIFT.getValue()) goto L17;
        Drawable r10 = x0.e(R.drawable.icon_charm_vote_ticket);
        r10.setBounds(0, 0, w0.d(15.0f), w0.d(15.0f));
        r3 = new com.yy.weight.span.h(r10, 2, 0.0f);
        Drawable r11 = x0.e(R.drawable.ic_vote_ticket);
        r11.setBounds(0, 0, w0.d(15.0f), w0.d(15.0f));
        r6 = new com.yy.weight.span.h(r11, 2, 0.0f);
        r5 = "0 " + x0.k(R.string.tips_one_charm_value) + " = 2 " + x0.k(R.string.tips_one_ticket);
        r7 = new SpannableStringBuilder();
        goto L11
    L17:
        return;
    L5:
        if (getMService().getData().getVoteStatWay() == EVoteStatWay.STAT_GIFT.getValue()) goto L8;
        J3();
        getTicketTip().setVisibility(8);
    }

    public final void O3() {
        if (C3() == false) goto L5;
        getBottomTv().setVisibility(0);
        getBgBottom().setVisibility(0);
        getBottomTv().setOnClickListener(new k(this));
        return;
    L5:
        getBottomTv().setVisibility(8);
        getBgBottom().setVisibility(8);
    }

    public final void Q3() {
        if (getMService().getData().getLocalSelects().isEmpty() == false) goto L7;
        getBottomTv().setTextColor(com.yy.base.utils.i.e("#4D000000"));
        YYTextView r0 = getBottomTv();
        int r1 = R.drawable.bg_gray_corner_5;
    L5:
        r0.setBackground(x0.e(r1));
        return;
    L7:
        if (getMService().getData().isSupportMulti() == false) goto L9;
        YYTextView r2 = getBottomTv();
        String r3 = x0.l(R.string.tips_panel_bottom_vote_num, new Object[]{Integer.valueOf(getMService().getData().getLocalSelects().size())});
    L10:
        r2.setText(r3);
        getBottomTv().setTextColor(com.yy.base.utils.i.e("#FF000000"));
        r0 = getBottomTv();
        r1 = R.drawable.bg_ffef16_corner_5;
        goto L5
    L9:
        r2 = getBottomTv();
        r3 = x0.k(R.string.tips_panel_bottom_vote);
        goto L10
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.k = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.voter.callback.a getCallback() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j getChannel() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z3();
    }

    public final void w3() {
        getMCountDownTimer().i();
        this.k = null;
    }

    public final void y3() {
        if (getMService().getData().getVoteEndTime() <= 0) goto L5;
        getMCountDownTimer().h(getMService().getData().getVoteEndTime());
        return;
    L5:
        getDownTimeTv().setText("0:00:00");
    }

    public final void z3() {
        AbsChannelWindow r0 = this.k;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        w3();
    }
}
