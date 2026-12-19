package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelNearbyPeopleMsg extends BaseImMsg implements d {

    @NotNull
    private final String sendMsg;

    @NotNull
    private final String tip;

    @NotNull
    private final UserInfoKS user;

    public ChannelNearbyPeopleMsg(@NotNull UserInfoKS r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "user");
        Intrinsics.checkNotNullParameter(r3, "tip");
        Intrinsics.checkNotNullParameter(r4, "sendMsg");
        this.user = r2;
        this.tip = r3;
        this.sendMsg = r4;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @NotNull
    public final String getSendMsg() {
        return this.sendMsg;
    }

    @NotNull
    public final String getTip() {
        return this.tip;
    }

    @NotNull
    public final UserInfoKS getUser() {
        return this.user;
    }
}
