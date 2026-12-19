package com.yy.hiyo.channel.plugins.radio.video.pk;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.pk.base.video.create.e;
import com.yy.hiyo.voice.base.bean.c;
import com.yy.mediaservice.d0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b implements com.yy.hiyo.pk.base.video.create.a {

    @NotNull
    private final VideoPkPresenter a;

    @Nullable
    private e b;

    public b(@NotNull VideoPkPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    private final void k(c r3) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(d0.class);
        Intrinsics.e(r1);
        ((d0) r1).Ve(r3, null);
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public void a(boolean r3, boolean r4) {
        this.a.ig(r3);
        if (r4 == false) goto L6;
        VideoPkPresenter.pg(this.a, false, false, 2, null);
        this.a.ag();
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public boolean b() {
        return this.a.Ff();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.a
    public void c(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r10, "info");
        BasePresenter r1 = this.a.getPresenter(VideoPkPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r1, "presenter.getPresenter(V…oPkPresenter::class.java)");
        VideoPkPresenter.og((VideoPkPresenter) r1, r10, r11, false, 4, null);
        if (((ChannelPageContext) this.a.getMvpContext()).Eb(StickerPresenter.class) == false) goto L6;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).rf(0);
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public void d(@NotNull e r9) {
        Intrinsics.checkNotNullParameter(r9, "info");
        this.b = r9;
        k(new c(r9.a(), r9.e(), r9.c(), r9.b(), null, r9.d()));
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public boolean e() {
        if (((StreamAudiencePresenter) this.a.getPresenter(StreamAudiencePresenter.class)).bg() == false) goto L5;
    L8:
        return true;
    L5:
        if (((LinkStreamAudiencePresenter) this.a.getPresenter(LinkStreamAudiencePresenter.class)).pf() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public void f(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "id");
        e r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r11, r0.a()) == true) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L12;
        k(new c(r0.a(), "", "", r0.b(), null, null, 32, null));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.pk.base.video.create.a
    public void g(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).startLinkMic(r4);
        if (((ChannelPageContext) this.a.getMvpContext()).Eb(StickerPresenter.class) == false) goto L6;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).rf(8);
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public void h(@NotNull String r2, long r3, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (this.a.isDestroyed() == false) goto L5;
        return;
    L5:
        this.a.kg(r2, r3, r5);
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    public boolean i() {
        return ((UserLinkMicPresenter) this.a.getPresenter(UserLinkMicPresenter.class)).mf();
    }

    @Override // com.yy.hiyo.pk.base.video.create.a
    @Nullable
    public com.yy.hiyo.pk.base.video.create.bean.a j() {
        if (this.a.isDestroyed() == false) goto L7;
        return null;
    L7:
        return this.a.cg();
    }
}
