package com.yy.hiyo.channel.plugins.radio.lunmic;

import android.text.TextUtils;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.AnchorLoopMicTabPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.preview.AnchorPreviewPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.video.LoopMicVideoPresenter;
import com.yy.hiyo.proto.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.carousel.KickOffNotify;
import net.ihago.channel.srv.carousel.KickOffReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicPresenter extends RadioPresenter {

    @NotNull
    private final j w;

    @NotNull
    private final a x;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ LoopMicPresenter a;

        a(LoopMicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            if (r1 == false) goto L5;
            LoopMicPresenter.gg(this.a);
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

    public static final class b implements com.yy.hiyo.channel.plugins.radio.lunmic.service.f {
        final /* synthetic */ LoopMicPresenter a;

        b(LoopMicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.f
        public void a(@NotNull KickOffNotify r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (Intrinsics.c(this.a.e(), r6.cid) == false) goto L25;
            long r0 = com.yy.appbase.account.b.n();
            Long r2 = r6.uid;
            if (r2 != null) goto L10;
            return;
        L10:
            if (r0 != r2.longValue()) goto L28;
            Integer r1 = r6.reason;
            int r3 = KickOffReason.EKOR_AUTO_SHOW.getValue();
            if (r1 != null) goto L16;
        L22:
            LoopMicPresenter.fg(this.a);
            LoopMicPresenter.hg(this.a);
            return;
        L16:
            if (r1.intValue() != r3) goto L22;
            if (TextUtils.isEmpty(r6.go_back_cid) == true) goto L20;
            LoopMicPresenter r4 = this.a;
            String r7 = r6.go_back_cid;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.go_back_cid");
            r4.Bf(r7, com.yy.appbase.account.b.n());
        L21:
            LoopMicPresenter.fg(this.a);
            return;
        L20:
            com.hgrouter.service.b r8 = ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
            Intrinsics.checkNotNullExpressionValue(r8, "getService(ILoopMicService::class.java)");
            com.yy.hiyo.channel.plugins.radio.lunmic.service.c.a.c((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) r8, this.a.e(), null, 2, null);
            goto L21
        L28:
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.f
        public void b(long r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).Dx(this.a.e(), r3);
            ((AnchorLoopMicTabPresenter) this.a.getPresenter(AnchorLoopMicTabPresenter.class)).Bf();
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.f
        public void c(long r4, boolean r6) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (r4 != com.yy.appbase.account.b.n()) goto L10;
            ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).Kt(this.a.e(), r6);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.f
        public void d(@NotNull UserInfo r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r7, "user");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).J6(this.a.e(), r7);
            AnchorPreviewPresenter r0 = (AnchorPreviewPresenter) this.a.getPresenter(AnchorPreviewPresenter.class);
            Long r1 = r7.uid;
            long r2 = com.yy.appbase.account.b.n();
            if (r1 != null) goto L9;
        L13:
            LoopMicVideoPresenter r9 = (LoopMicVideoPresenter) this.a.getPresenter(LoopMicVideoPresenter.class);
            Long r10 = r7.uid;
            Intrinsics.checkNotNullExpressionValue(r10, "user.uid");
            r9.xf(r10.longValue());
            return;
        L9:
            if (r1.longValue() != r2) goto L13;
            if (r8 == false) goto L12;
            r0.Hf();
            goto L13
        L12:
            r0.If();
            goto L13
        }
    }

    public LoopMicPresenter() {
        this.w = k.b(new LoopMicPresenter$dialogLinkManager$2(this));
        this.x = new a(this);
    }

    public static /* synthetic */ void eg(LoopMicPresenter r0) {
        mg(r0);
    }

    public static final /* synthetic */ void fg(LoopMicPresenter r0) {
        r0.ig();
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.w.getValue();
    }

    public static final /* synthetic */ void gg(LoopMicPresenter r0) {
        r0.jg();
    }

    public static final /* synthetic */ void hg(LoopMicPresenter r0) {
        r0.lg();
    }

    private final void ig() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((LoopMicVideoPresenter) getPresenter(LoopMicVideoPresenter.class)).Af(com.yy.appbase.account.b.n());
    }

    private final void jg() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).eK(e(), new LoopMicPresenter$rejoinCheckData$1(this));
    }

    private final void lg() {
        k0 r0 = new k0(x0.k(R.string.radio_room_loop_mic_tips_be_remove), new h(this));
        r0.f(false);
        r0.e(x0.k(R.string.btn_ok));
        getDialogLinkManager().x(r0);
    }

    private static final void mg(LoopMicPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.kg();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter
    protected void Bf(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        if (getChannel().t3().N() == false) goto L5;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ILoopMicService::class.java)");
        com.yy.hiyo.channel.plugins.radio.lunmic.service.c.a.c((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) r0, e(), null, 2, null);
    L5:
        super.Bf(r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter
    protected void Nf() {
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).lk(e(), true, LoopMicPresenter$onCheckAutoShow$1.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter
    protected void Sf() {
        com.yy.hiyo.channel.plugins.radio.lunmic.service.e r0 = new com.yy.hiyo.channel.plugins.radio.lunmic.service.e(new b(this));
        Uf(new com.yy.hiyo.channel.plugins.radio.lunmic.service.d(r0));
        Rf(r0);
        r.o().B(Ef());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.x);
    }

    public final void kg() {
        com.yy.hiyo.channel.module.main.exit.b.b(getChannel(), null, getChannel().R2().yf());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        getChannel().R2().k1(this.x);
        if (getChannel().T2().W8() == false) goto L5;
        Zf(false);
    L5:
        super.onDestroy();
        ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).Q0(e());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.RadioPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
