package com.yy.hiyo.channel.plugins.general.innerpresenter;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.seat.VoiceChatSeatPresenter;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InviteVoiceCallPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a n = null;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private boolean l;

    @NotNull
    private final d m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.e {
        final /* synthetic */ InviteVoiceCallPresenter a;

        b(InviteVoiceCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("InviteVoiceCallPresenter", "checkHasPermissionFromNet fail:" + r2 + ", msg:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r5) {
            boolean r1 = false;
            m.l("InviteVoiceCallPresenter", "checkHasPermissionFromNet success:" + r5, new Object[0]);
            if (this.a.isDestroyed() == false) goto L6;
            m.d("InviteVoiceCallPresenter", "has destroy!!!", new Object[0]);
            return;
        L6:
            InviteVoiceCallPresenter.pf(this.a, true);
            if (r5 != null) goto L9;
        L11:
            if (r1 == false) goto L13;
            InviteVoiceCallPresenter.qf(this.a, true);
        L13:
            InviteVoiceCallPresenter.lf(this.a);
            InviteVoiceCallPresenter.sf(this.a);
            return;
        L9:
            if (r5.canOpenVoiceChat != true) goto L11;
            r1 = true;
            goto L11
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ InviteVoiceCallPresenter a;

        c(InviteVoiceCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            m.d("InviteVoiceCallPresenter", "getMyRole error!!! channelId:" + r3 + ", code:" + r4 + ", msg:" + r5 + ", e:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            m.l("InviteVoiceCallPresenter", "getMyRole success, channelId:" + r3 + ", roleType:" + r4, new Object[0]);
            InviteVoiceCallPresenter.rf(this.a, r4);
            InviteVoiceCallPresenter.nf(this.a, true);
            InviteVoiceCallPresenter.lf(this.a);
            InviteVoiceCallPresenter.sf(this.a);
        }
    }

    public static final class d implements u<List<? extends SeatItem>> {
        final /* synthetic */ InviteVoiceCallPresenter a;

        d(InviteVoiceCallPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends SeatItem> r2) {
            if (r2 != null) goto L4;
        L6:
            InviteVoiceCallPresenter.mf(this.a);
            InviteVoiceCallPresenter.lf(this.a);
            InviteVoiceCallPresenter.sf(this.a);
            return;
        L4:
            if ((!r2.isEmpty()) == false) goto L6;
            InviteVoiceCallPresenter.pf(this.a, true);
            InviteVoiceCallPresenter.qf(this.a, true);
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(List<? extends SeatItem> r1) {
            a(r1);
        }
    }

    static {
        n = new a(null);
    }

    public InviteVoiceCallPresenter() {
        this.k = -1;
        this.m = new d(this);
    }

    private final void Af() {
        if (this.i == true) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L28;
        boolean r0 = getChannel().T2().Fa(com.yy.appbase.account.b.n());
        boolean r1 = getChannel().T2().I2();
        int r2 = 3;
        if (r0 == false) goto L20;
        int r3 = getChannel().x().U5(null).baseInfo.openVoiceChatMode;
        int r5 = this.k;
        if (r5 != 15) goto L12;
    L16:
        if (r1 == true) goto L25;
        r2 = 2;
    L25:
        this.j = r2;
        ((VoiceChatSeatPresenter) getPresenter(VoiceChatSeatPresenter.class)).Yg(this.j, this.k);
        return;
    L12:
        if (r5 == 10) goto L16;
        if (r3 == 1) goto L15;
    L24:
        r2 = 0;
        goto L25
    L15:
        if (r5 != 5) goto L24;
    L20:
        if (getChannel().T2().T9() == false) goto L24;
        if (r1 == true) goto L25;
        r2 = 1;
        goto L25
    }

    public static /* synthetic */ void jf(long r0) {
        zf(r0);
    }

    public static /* synthetic */ void kf(w1 r0) {
        yf(r0);
    }

    public static final /* synthetic */ void lf(InviteVoiceCallPresenter r0) {
        r0.tf();
    }

    public static final /* synthetic */ void mf(InviteVoiceCallPresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ void nf(InviteVoiceCallPresenter r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void pf(InviteVoiceCallPresenter r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void qf(InviteVoiceCallPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void rf(InviteVoiceCallPresenter r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void sf(InviteVoiceCallPresenter r0) {
        r0.Af();
    }

    private final void tf() {
        if (this.i == true) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L20;
        LiveData<List<SeatItem>> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        boolean r1 = true;
        if (r0 == null) goto L14;
        List<SeatItem> r2 = r0.f();
        if (r2 == null) goto L14;
        if (r2.isEmpty() != true) goto L14;
    L15:
        if (r1 == false) goto L19;
        m.l("InviteVoiceCallPresenter", "addChatView empty seat, hasCheckMyRole:" + this.l + ", my role:" + this.k, new Object[0]);
        return;
    L19:
        return;
    L14:
        r1 = false;
        goto L15
    }

    private final void uf() {
        if (this.i == false) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L16;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L14;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L15;
        r1.SJ(new b(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void vf() {
        LiveData<List<SeatItem>> r0 = ((VoiceChatSeatPresenter) getPresenter(VoiceChatSeatPresenter.class)).U8();
        if (r0 != null) goto L5;
    L9:
        r0.j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.m);
        uf();
        tf();
        Af();
        return;
    L5:
        if (r0.f() == null) goto L9;
        List<SeatItem> r1 = r0.f();
        Intrinsics.e(r1);
        if (r1.isEmpty() == false) goto L9;
        this.h = true;
        this.i = true;
        goto L9
    }

    private final void wf() {
        getChannel().t3().wd(new c(this));
    }

    private static final void yf(w1 r2) {
        m.l("InviteVoiceCallPresenter", "onSitDown data:" + r2, new Object[0]);
    }

    private static final void zf(long r0) {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        super.g5(r1, r2);
        Af();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        wf();
        vf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.m);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(@Nullable String r3, long r4, int r6) {
        super.onRoleChanged(r3, r4, r6);
        if (r4 != com.yy.appbase.account.b.n()) goto L6;
        m.l("InviteVoiceCallPresenter", "on my role change role:" + r6, new Object[0]);
        this.k = r6;
        this.l = true;
        uf();
        tf();
        Af();
        return;
    }

    public final void xf() {
        boolean r1 = false;
        m.l("InviteVoiceCallPresenter", "clickJoin", new Object[0]);
        int r2 = this.j;
        if (r2 != 0) goto L5;
        m.d("InviteVoiceCallPresenter", "not valid ", new Object[0]);
        return;
    L5:
        if (r2 == 1) goto L29;
        if (r2 != 2) goto L8;
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Wf(new com.yy.hiyo.channel.component.invite.channel.d(getChannel()));
    L27:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.G3();
        return;
    L8:
        if (r2 != 3) goto L62;
        m.d("InviteVoiceCallPresenter", "openVoiceChat STATE_FULL", new Object[0]);
        com.yy.hiyo.channel.base.service.plugin.a r3 = getChannel().R2();
        if (r3 == null) goto L17;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L17;
        if (r4.mode != 1) goto L17;
        r1 = true;
    L17:
        if (r1 == false) goto L20;
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        int r5 = R.string.tips_channel_group_voice_chat_full;
    L19:
        ToastUtils.l(r0, r5);
        return;
    L20:
        int r6 = this.k;
        if (r6 == 10) goto L25;
        if (r6 == 15) goto L25;
        r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        r5 = R.string.tips_voice_chat_full;
    L25:
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.NONE, new com.yy.hiyo.channel.plugins.general.innerpresenter.c());
        goto L27
    L62:
        return;
    L29:
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L32;
        ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_channel_group_guest_limit_vc, 0);
        return;
    L32:
        e0 r7 = getChannel();
        if (r7 == null) goto L41;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r7.R2();
        if (r8 == null) goto L41;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L41;
        if (r9.mode != 1) goto L41;
        boolean r10 = true;
    L42:
        if (r10 == true) goto L44;
    L56:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I3();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).a9(-1, new com.yy.hiyo.channel.plugins.general.innerpresenter.b());
        return;
    L44:
        if (this.k == 1) goto L46;
    L49:
        int r11 = this.k;
        if (r11 == 10) goto L56;
        if (r11 == 15) goto L56;
        if (Ze().baseInfo.voiceEnterMode != 2) goto L56;
        com.yy.framework.core.ui.dialog.frame.h r12 = new com.yy.framework.core.ui.dialog.frame.h(getChannel().getContext());
        k0 r13 = new k0(x0.k(R.string.tips_channel_voice_enter_mode_2), true, null);
        r13.f(false);
        r12.x(r13);
        return;
    L46:
        if (Ze().baseInfo.voiceEnterMode != 1) goto L49;
        com.yy.framework.core.ui.dialog.frame.h r14 = new com.yy.framework.core.ui.dialog.frame.h(getChannel().getContext());
        k0 r15 = new k0(x0.k(R.string.tips_channel_voice_enter_mode_1), true, null);
        r15.f(false);
        r14.x(r15);
        return;
    L41:
        r10 = false;
        goto L42
    }
}
