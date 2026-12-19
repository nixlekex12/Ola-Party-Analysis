package com.yy.hiyo.channel.component.invite.friendV2.recommend;

import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RecommendPageService implements a {

    @NotNull
    private final RecommendPageData a;

    public RecommendPageService() {
        this.a = new RecommendPageData();
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recommend.a
    public void Mz() {
        k.w(this, new RecommendPageService$refreshing$1(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recommend.a
    public void U2(final long r8, @NotNull final g r10, @NotNull final com.yy.hiyo.channel.component.invite.friend.b r11) {
        Intrinsics.checkNotNullParameter(r10, "friendInviteBehavior");
        Intrinsics.checkNotNullParameter(r11, "friendListCallback");
        k.w(this, new RecommendPageService$sendNotifyTo$1(this, r8, r10, r11));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recommend.a
    @NotNull
    public RecommendPageData getData() {
        return this.a;
    }
}
