package com.yy.hiyo.plugintools.voter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.plugintools.budredhead.callback.d;
import com.yy.hiyo.plugintools.budredhead.ui.w;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.plugintools.voter.ui.q;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.vote.VoteItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoterPresenter extends AbsPlayToolsPresenter {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @Nullable
    private h k;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private d l;

    @NotNull
    private final j m;

    @NotNull
    private final a n;

    @NotNull
    private final b o;

    public static final class a implements com.yy.hiyo.plugintools.base.voter.a {
        final /* synthetic */ VoterPresenter a;

        a(VoterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.base.voter.a
        public void J0() {
            VoterPresenter.pf(this.a);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ VoterPresenter a;

        b(VoterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            if (r1 == false) goto L5;
            VoterPresenter.nf(this.a).h7();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ VoterPresenter a;

        c(VoterPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            m.l("VoterPresenter", "showConfirmDialog confirm", new Object[0]);
            ((VotePanelPresenter) this.a.getPresenter(VotePanelPresenter.class)).Af();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("VoterPresenter", "showConfirmDialog cancel", new Object[0]);
        }
    }

    public VoterPresenter() {
        this.h = k.b(new VoterPresenter$mService$2(this));
        this.i = k.b(new VoterPresenter$mExtService$2(this));
        this.j = k.b(new VoterPresenter$mBinder$2(this));
        this.m = k.b(new VoterPresenter$mCountDownTimer$2(this));
        this.n = new a(this);
        this.o = new b(this);
    }

    private final void Bf() {
        vf();
    }

    private final com.yy.hiyo.channel.pk.b getMCountDownTimer() {
        return (com.yy.hiyo.channel.pk.b) this.m.getValue();
    }

    public static /* synthetic */ void mf(VoterPresenter r0, View r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.voter.service.a nf(VoterPresenter r0) {
        return r0.tf();
    }

    public static final /* synthetic */ void pf(VoterPresenter r0) {
        r0.yf();
    }

    private final h qf() {
        if (this.k != null) goto L5;
        this.k = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        h r0 = this.k;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.base.event.kvo.helper.a rf() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final com.yy.hiyo.plugintools.base.voter.b sf() {
        return (com.yy.hiyo.plugintools.base.voter.b) this.i.getValue();
    }

    private final com.yy.hiyo.plugintools.voter.service.a tf() {
        return (com.yy.hiyo.plugintools.voter.service.a) this.h.getValue();
    }

    private final d uf(View.OnClickListener r8) {
        if (xf() == false) goto L5;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        w r0 = new w(r2, r8);
        d.s3(r0, R.drawable.ic_voter_entrance_new, null, 2, null);
        r0.setBgRes(R.drawable.bg_voter_entrance_new);
        return r0;
    L5:
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        return new q(r3, r8, null, 4, null);
    }

    private final void vf() {
        ViewParent r2 = null;
        if (tf().getData().isVoterVisible() == false) goto L17;
        d r1 = this.l;
        if (r1 == null) goto L7;
        r2 = r1.getParent();
    L7:
        if (r2 != null) goto L25;
        this.l = uf(new com.yy.hiyo.plugintools.voter.b(this));
        PlayToolsTopPresenter r0 = (PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class);
        d r3 = this.l;
        Intrinsics.e(r3);
        r0.jf(r3);
        if (tf().getData().getStatus() != VoterStatus.END) goto L13;
        d r4 = this.l;
        if (r4 == null) goto L26;
        String r5 = x0.k(R.string.tips_look);
        String r6 = "getString(R.string.tips_look)";
    L16:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        r4.setData(r5);
        return;
    L26:
        return;
    L13:
        r4 = this.l;
        if (r4 == null) goto L27;
        r5 = x0.k(R.string.tips_voter_entrance_content);
        r6 = "getString(R.string.tips_voter_entrance_content)";
        goto L16
    L27:
        return;
    L25:
        return;
    L17:
        d r7 = this.l;
        if (r7 == null) goto L20;
        ViewParent r8 = r7.getParent();
    L21:
        if (r8 == null) goto L23;
        PlayToolsTopPresenter r9 = (PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class);
        d r10 = this.l;
        Intrinsics.e(r10);
        r9.lf(r10);
    L23:
        this.l = null;
        return;
    L20:
        r8 = null;
        goto L21
    }

    private static final void wf(VoterPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        m.l("VoterPresenter", "click entrance", new Object[0]);
        com.yy.hiyo.plugintools.voter.c.a.E(r2.cf());
        r2.yf();
    }

    private final boolean xf() {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final void yf() {
        com.yy.hiyo.plugintools.voter.service.a r0 = tf();
        Intrinsics.checkNotNullExpressionValue(r0, "mService");
        com.yy.hiyo.plugintools.voter.service.b.a.a(r0, tf().getData().getCurrentVoteId(), false, 2, null);
        if (tf().getData().isVoterVisible() == false) goto L6;
        ((VotePanelPresenter) getPresenter(VotePanelPresenter.class)).J0();
        return;
    }

    private final void zf() {
        e0 r0 = new e0();
        String r1 = x0.k(R.string.tips_budredhead_clean);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_budredhead_clean)");
        r0.q(r1);
        String r2 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_ok)");
        r0.s(r2);
        String r3 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dialog_btn_no)");
        r0.o(r3);
        r0.n(new c(this));
        qf().x(r0);
    }

    public final void Af(long r5) {
        boolean r0 = false;
        if (1 <= r5) goto L5;
    L7:
        if (r0 == false) goto L12;
        d r1 = this.l;
        if (r1 == null) goto L12;
        String r2 = com.yy.base.utils.m.d(r5);
        Intrinsics.checkNotNullExpressionValue(r2, "formatHmmssTime(surplusLen)");
        r1.setData(r2);
    L12:
        if (r5 > 0) goto L17;
        d r6 = this.l;
        if (r6 == null) goto L18;
        String r7 = x0.k(R.string.tips_look);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_look)");
        r6.setData(r7);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r5 >= 61) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        tf().m();
        tf().p0();
        tf().h7();
        sf().w0(this.n);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        rf().d(tf().getData());
        getChannel().R2().Y2(this.o);
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable final com.yy.appbase.callback.b<String> r5) {
        VoteItem r0 = tf().getData().getInfo();
        if (r0 == null) goto L5;
        String r1 = r0.vote_id;
    L6:
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L12;
        m.d("VoterPresenter", "onClose", new Object[0]);
        return;
    L12:
        tf().w4(new VoterPresenter$onClose$1(r5));
        BasePresenter r6 = getPresenter(VotePanelPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r6, "getPresenter(VotePanelPresenter::class.java)");
        VotePanelPresenter.xf((VotePanelPresenter) r6, false, 1, null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).Ph(RoomPluginType.RPT_VOTER.getValue()) == false) goto L5;
        zf();
        return;
    L5:
        ((VotePanelPresenter) getPresenter(VotePanelPresenter.class)).Af();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        rf().a();
        getChannel().R2().k1(this.o);
        this.l = null;
        tf().i();
        sf().w0(null);
    }

    @KvoMethodAnnotation(name = "key_voter_end_time", sourceClass = VoterData.class)
    public final void onEndTimeChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (tf().getData().isVoterVisible() == true) goto L5;
        return;
    L5:
        if (tf().getData().getVoteEndTime() <= 0) goto L7;
        getMCountDownTimer().h(tf().getData().getVoteEndTime());
        m.l("VoterPresenter", "startTimerByEndTime:" + tf().getData().getVoteEndTime(), new Object[0]);
        return;
    L7:
        getMCountDownTimer().i();
        if (tf().getData().getStatus() != VoterStatus.END) goto L12;
        d r6 = this.l;
        if (r6 == null) goto L19;
        String r0 = x0.k(R.string.tips_look);
        String r1 = "getString(R.string.tips_look)";
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        r6.setData(r0);
        return;
    L19:
        return;
    L12:
        r6 = this.l;
        if (r6 == null) goto L20;
        r0 = x0.k(R.string.tips_voter_entrance_content);
        r1 = "getString(R.string.tips_voter_entrance_content)";
        goto L15
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "key_voter_status_key", sourceClass = VoterData.class)
    public final void onStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Bf();
    }
}
