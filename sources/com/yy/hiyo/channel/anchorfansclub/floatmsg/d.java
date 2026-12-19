package com.yy.hiyo.channel.anchorfansclub.floatmsg;

import com.yy.appbase.roomfloat.JumpType;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.ChannelInvitation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.yy.appbase.roomfloat.a {
    private final int x;

    @NotNull
    private final ChannelInvitation y;

    public d(int r21, @NotNull ChannelInvitation r22) {
        Intrinsics.checkNotNullParameter(r22, "channelInfo");
        super(Integer.valueOf(r21), "", "", "", "", "", "follow", JumpType.Unkown, "", null, null, 0, 0, 0, 15872, null);
        this.x = r21;
        this.y = r22;
    }

    @NotNull
    public final ChannelInvitation c0() {
        return this.y;
    }
}
