package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.plugins.audiopk.invite.AudioPkInvitePresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PkSeatBottomPresenter extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.channel.plugins.audiopk.invite.data.e {

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a> h;

    @NotNull
    private String i;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.invite.data.a j;

    @Nullable
    private PkSeatBottomView k;

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.invite.e {
        final /* synthetic */ PkSeatBottomPresenter a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(PkSeatBottomPresenter r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.e
        public void a() {
            this.b.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.invite.e
        public void c(@NotNull String r6, long r7) {
            Intrinsics.checkNotNullParameter(r6, "inviteId");
            PkSeatBottomPresenter.sf(this.a, r6);
            this.b.invoke(Boolean.TRUE);
            this.a.vf().q(new PK_BOTTOM_WAITING_ACCEPT(this.a.zf(), this.a.yf(), (int) (r7 / ((long) 1000))));
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onError(int r1, @Nullable String r2) {
            this.a.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onSuccess() {
            this.a.invoke(Boolean.TRUE);
        }
    }

    public PkSeatBottomPresenter() {
        this.h = com.yy.appbase.safelivedata.a.m.a(new PK_BOTTOM_GONE());
        this.i = "";
    }

    private final void Bf(String r12) {
        com.yy.hiyo.pk.base.audio.bean.h r0 = jf().getPkPunishment();
        if (r0 == null) goto L20;
        boolean r3 = true;
        if (r0.b().length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
        String r4 = r0.b();
    L14:
        if (r4.length() == 0) goto L17;
        r3 = false;
    L17:
        if (r3 == false) goto L19;
        m.w("FTAPk.PkSeatBottom.Presenter", "onPkPunishState " + r12 + ", use default punish", new Object[0]);
        r4 = x0.k(R.string.tips_default_punish);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_default_punish)");
    L19:
        this.h.q(new PK_BOTTOM_PUNISH(r4, SystemClock.elapsedRealtime() + (jf().getStateLeftSeconds() * 1000)));
        m.l("FTAPk.PkSeatBottom.Presenter", "onPkPunish pkId: " + r12 + "，id: " + r0.a() + ", text: " + r0.b() + ", punishTips: " + r4, new Object[0]);
        Unit r1 = Unit.a;
    L21:
        if (r1 != null) goto L24;
        m.e("FTAPk.PkSeatBottom.Presenter", new IllegalStateException("onPkPunish empty pkId " + r12));
        return;
    L24:
        return;
    L10:
        com.yy.hiyo.channel.base.service.pluginservice.a r5 = getChannel().c3(com.yy.hiyo.channel.service.audiopk.a.class);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.service.AudioPkService");
        r4 = ((AudioPkService) r5).fi(r0.a());
        if (r4 != null) goto L14;
        r4 = "";
        goto L14
    L7:
        r2 = false;
        goto L8
    L20:
        r1 = null;
        goto L21
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Ff(View r6, PkSeatBottomPresenter r7, com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a r8) {
        Intrinsics.checkNotNullParameter(r6, "$container");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if ((r8 instanceof PK_BOTTOM_GONE) == true) goto L8;
        YYPlaceHolderView r9 = (YYPlaceHolderView) r6;
        if (r9.f() == true) goto L9;
        FragmentActivity r1 = ((AudioPkContext) r7.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        PkSeatBottomView r10 = new PkSeatBottomView(r1, null, 0, 6, null);
        r7.k = r10;
        Intrinsics.e(r10);
        r9.c(r10);
        PkSeatBottomView r11 = r7.k;
        Intrinsics.e(r11);
        r11.setViewModel(r7);
        return;
    L9:
        return;
    }

    private final void Gf(String r3, int r4, int r5) {
        m.l("FTAPk.PkSeatBottom.Presenter", "updateState pkId " + r3 + ", old " + r4 + ", new " + r5, new Object[0]);
        if (r5 != 301) goto L5;
        Bf(r3);
        return;
    L5:
        if (r5 == 500) goto L9;
        com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a> r6 = this.h;
        com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a r7 = new PK_BOTTOM_GONE();
    L7:
        r6.q(r7);
        return;
    L9:
        if (jf().getPkAgainState() == null) goto L16;
        com.yy.hiyo.pk.base.audio.bean.b r8 = jf().getPkAgainState();
        Intrinsics.e(r8);
        if (Intrinsics.c(r8.e(), e()) == false) goto L14;
        Cb(r8.e(), r8.d(), r8.a());
        return;
    L14:
        if (Intrinsics.c(r8.c(), e()) == false) goto L21;
        W9(r8.b(), r8.d(), r8.a());
        return;
    L21:
        return;
    L16:
        r6 = this.h;
        r7 = tf();
        goto L7
    }

    public static /* synthetic */ void qf(View r0, PkSeatBottomPresenter r1, com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a r2) {
        Ff(r0, r1, r2);
    }

    public static final /* synthetic */ void sf(PkSeatBottomPresenter r0, String r1) {
        r0.i = r1;
    }

    private final com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a tf() {
        boolean r0 = zf();
        m.l("FTAPk.PkSeatBottom.Presenter", "createPkInit isPkManager " + r0 + ", isNotLost " + yf(), new Object[0]);
        return new PK_BOTTOM_INIT(r0, yf());
    }

    public void Af(@NotNull AudioPkContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        uf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void Cb(@NotNull String r2, long r3, int r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        boolean r4 = zf();
        if (Intrinsics.c(r2, e()) == true) goto L5;
        return;
    L5:
        if (jf().getPkState() != 500) goto L13;
        if (r4 == true) goto L9;
        return;
    L9:
        if ((this.h.f() instanceof PK_BOTTOM_WAITING_ACCEPT) == true) goto L14;
        this.h.q(new PK_BOTTOM_WAITING_ACCEPT(r4, yf(), r5));
        return;
    L14:
        return;
    }

    public void Cf(@NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "next");
        m.l("FTAPk.PkSeatBottom.Presenter", "quit pk", new Object[0]);
        getChannel().R2().Dc(new b(r4));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    protected void Df() {
        com.yy.hiyo.pk.base.audio.b r0 = kf();
        if (r0 == null) goto L8;
        LiveData<com.yy.appbase.eventobserver.a<com.yy.hiyo.pk.base.audio.bean.f>> r1 = r0.d();
        if (r1 == null) goto L9;
        r1.j(getMvpContext(), new com.yy.appbase.eventobserver.b(new PkSeatBottomPresenter$registerDataObserve$1(this)));
        return;
    L9:
        return;
    }

    public final void Ef(@NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "next");
        m.l("FTAPk.PkSeatBottom.Presenter", "reject pk invitingId: %s", new Object[]{this.i});
        if (CommonExtensionsKt.k(this.i) == false) goto L6;
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).wb(this.i, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void Jc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        this.h.q(tf());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        Gf(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void W9(@NotNull String r3, long r4, int r6) {
        Intrinsics.checkNotNullParameter(r3, "inviteId");
        m.l("FTAPk.PkSeatBottom.Presenter", "onBeInvite " + r3 + ", " + r4 + ", " + r6 + " s, current state: " + this.h.f(), new Object[0]);
        this.i = r3;
        this.h.q(new PK_BOTTOM_RECEIVE_INVITE(r6));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Af((AudioPkContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.plugins.audiopk.invite.data.a r0 = this.j;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Af((AudioPkContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r2, int r3) {
        super.onMyRoleChanged(r2, r3);
        m.l("FTAPk.PkSeatBottom.Presenter", "onMyRoleChanged role " + r3, new Object[0]);
        com.yy.hiyo.pk.base.audio.a r4 = jf();
        Gf(r4.getPkId(), r4.getPkState(), r4.getPkState());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        jf().setPkAgainState(null);
    }

    public final void rf(@NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "next");
        m.l("FTAPk.PkSeatBottom.Presenter", "accept pk invitingId: %s", new Object[]{this.i});
        if (CommonExtensionsKt.k(this.i) == false) goto L6;
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).Ae(this.i, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull final View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.h.j(mo770getLifeCycleOwner(), new com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.b(r4, this));
        Df();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public boolean ua(int r1) {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void ub(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
    }

    protected void uf() {
        this.j = new com.yy.hiyo.channel.plugins.audiopk.invite.data.a(this, e());
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.invite.data.e
    public void v8(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a> vf() {
        return this.h;
    }

    protected void wf(@NotNull com.yy.hiyo.pk.base.audio.bean.f r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        if (this.k != null) goto L6;
        return;
    L6:
        if (r4.a() != 301) goto L11;
        PkSeatBottomView r0 = this.k;
        if (r0 == null) goto L12;
        r0.H3(r4.b());
        return;
    L12:
        return;
    }

    public void xf(@NotNull Function1<? super Boolean, Unit> r10) {
        Intrinsics.checkNotNullParameter(r10, "next");
        com.yy.hiyo.pk.base.audio.bean.h r0 = jf().getPkPunishment();
        if (r0 == null) goto L8;
        String r1 = r0.a();
        if (r1 == null) goto L8;
        String r5 = r1;
    L9:
        com.yy.hiyo.pk.base.audio.bean.m r2 = jf().getOtherTeam();
        if (r2 == null) goto L15;
        String r3 = r2.b();
        if (r3 == null) goto L15;
        String r7 = r3;
    L16:
        m.l("FTAPk.PkSeatBottom.Presenter", "invitePk, cid " + r7, new Object[0]);
        ((AudioPkInvitePresenter) getPresenter(AudioPkInvitePresenter.class)).If(0, r5, true, r7, new a(this, r10));
        return;
    L15:
        r7 = "";
    L8:
        r5 = "";
        goto L9
    }

    protected boolean yf() {
        String r0 = jf().getPkResultCid();
        com.yy.hiyo.pk.base.audio.bean.m r1 = jf().getOtherTeam();
        if (r1 == null) goto L5;
        String r2 = r1.b();
    L7:
        return !Intrinsics.c(r0, r2);
    L5:
        r2 = null;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final boolean zf() {
        d1 r0 = ((AudioPkContext) getMvpContext()).getChannel().t3();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.O(com.yy.appbase.account.b.n()));
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L15;
        d1 r2 = ((AudioPkContext) getMvpContext()).getChannel().t3();
        if (r2 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == true) goto L15;
        return false;
    L11:
        if (r2.J() != true) goto L13;
        r3 = true;
    L15:
        return true;
    L5:
        r1 = null;
        goto L7
    }
}
