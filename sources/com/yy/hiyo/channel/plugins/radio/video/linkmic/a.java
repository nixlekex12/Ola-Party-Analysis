package com.yy.hiyo.channel.plugins.radio.video.linkmic;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.util.v;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.hiyo.linkmic.base.b {

    @NotNull
    private final UserLinkMicPresenter a;

    public a(@NotNull UserLinkMicPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    @Override // com.yy.hiyo.linkmic.base.b
    @NotNull
    public e0 a() {
        e0 r0 = this.a.ef().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "presenter.window.panelLayer");
        return r0;
    }

    @Override // com.yy.hiyo.linkmic.base.b
    public void b(long r3) {
        if (v.a() == false) goto L6;
        ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_LINK_MIC);
        return;
    }

    @Override // com.yy.hiyo.linkmic.base.b
    public boolean c() {
        if (this.a.isDestroyed() == false) goto L7;
        return false;
    L7:
        return this.a.getChannel().R2().yf().isPaidLive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.linkmic.base.b
    public void d(boolean r4) {
        m.l("UserLinkMicBehavior", "onCheckLinkMicStatus, isLinkMic=" + r4, new Object[0]);
        if (((ChannelPageContext) this.a.getMvpContext()).isDestroy() == true) goto L6;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).kf(r4, 1);
        return;
    }

    @Override // com.yy.hiyo.linkmic.base.b
    @NotNull
    public ViewGroup e() {
        return this.a.cg();
    }

    @Override // com.yy.hiyo.linkmic.base.b
    @NotNull
    public ViewGroup f() {
        return this.a.bg();
    }

    @Override // com.yy.hiyo.linkmic.base.b
    public void g() {
        this.a.qg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.linkmic.base.b
    @NotNull
    public FragmentActivity getContext() {
        FragmentActivity r0 = ((ChannelPageContext) this.a.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "presenter.mvpContext.context");
        return r0;
    }

    @Override // com.yy.hiyo.linkmic.base.b
    public long getOwnerUid() {
        if (this.a.isDestroyed() == false) goto L7;
        return 0;
    L7:
        return ((RadioNewPresenter) this.a.getPresenter(RadioNewPresenter.class)).Df();
    }

    @Override // com.yy.hiyo.linkmic.base.b
    public boolean h() {
        return this.a.Xf().u();
    }
}
