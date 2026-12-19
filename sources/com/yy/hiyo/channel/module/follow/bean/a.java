package com.yy.hiyo.channel.module.follow.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.roomfloat.JumpType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.appbase.roomfloat.a {

    @Nullable
    private final UserInfoKS x;

    public a(@Nullable Integer r21, @Nullable String r22, @Nullable String r23, @Nullable UserInfoKS r24, long r25) {
        super(r21, r22, "", r23, "", "", "follow", JumpType.Unkown, "", null, null, 0, 0, 0, 15872, null);
        this.x = r24;
        E(r25);
    }

    @Nullable
    public final UserInfoKS c0() {
        return this.x;
    }
}
