package com.yy.hiyo.channel.plugins.radio.video;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class VideoFollowPresenter$mGiftBroadcastCallback$2 extends Lambda implements Function0<com.yy.hiyo.channel.cbase.tools.f> {
    final /* synthetic */ VideoFollowPresenter this$0;

    VideoFollowPresenter$mGiftBroadcastCallback$2(VideoFollowPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(VideoFollowPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(VideoFollowPresenter r4, com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (VideoFollowPresenter.zf(r4) == true) goto L5;
        return;
    L5:
        if (r5.z() == true) goto L7;
        return;
    L7:
        if (r4.getChannel().getOwnerUid() != com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        if (com.yy.hiyo.channel.plugins.radio.i.a.a(r4.getChannel()) == false) goto L15;
        VideoFollowPresenter.Af(r4);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.channel.cbase.tools.f invoke() {
        final VideoFollowPresenter r0 = this.this$0;
        return new m(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.tools.f invoke() {
        return invoke();
    }
}
