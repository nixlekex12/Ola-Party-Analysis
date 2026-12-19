package com.yy.hiyo.channel.component.invite.friendV2.recent;

import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ShareRecentPlayerService implements a {

    @NotNull
    private final ShareRecentPlayerData a;
    private boolean b;
    private long c;

    @NotNull
    private String d;

    public ShareRecentPlayerService() {
        this.a = new ShareRecentPlayerData();
        this.d = "";
    }

    public static final /* synthetic */ String b(ShareRecentPlayerService r0) {
        return r0.d;
    }

    public static final /* synthetic */ long c(ShareRecentPlayerService r2) {
        return r2.c;
    }

    public static final /* synthetic */ boolean d(ShareRecentPlayerService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(ShareRecentPlayerService r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void f(ShareRecentPlayerService r0, long r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void h(ShareRecentPlayerService r0, boolean r1) {
        r0.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recent.a
    public void U2(final long r8, @NotNull final com.yy.hiyo.channel.component.invite.friend.behavior.g r10, @NotNull final com.yy.hiyo.channel.component.invite.friend.b r11) {
        Intrinsics.checkNotNullParameter(r10, "friendInviteBehavior");
        Intrinsics.checkNotNullParameter(r11, "friendListCallback");
        k.w(this, new ShareRecentPlayerService$sendNotifyTo$1(this, r8, r10, r11));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recent.a
    public void Xq() {
        k.w(this, new ShareRecentPlayerService$clearData$1(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recent.a
    @NotNull
    public ShareRecentPlayerData getData() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recent.a
    public void loadMore() {
        k.w(this, new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.recent.a
    public void refresh(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        k.w(this, new C40211(this, r2));
    }
}
