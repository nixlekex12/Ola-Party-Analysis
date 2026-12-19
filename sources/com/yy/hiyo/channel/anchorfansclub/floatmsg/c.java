package com.yy.hiyo.channel.anchorfansclub.floatmsg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.roomfloat.JumpType;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.FansClubInvitationFloatingMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.appbase.roomfloat.a {

    @NotNull
    private final FansClubInvitationFloatingMsg x;

    public c(@NotNull FansClubInvitationFloatingMsg r22, @NotNull String r23) {
        Intrinsics.checkNotNullParameter(r22, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r23, "body");
        super(0, "", "", r23, r22.avatar, "", null, JumpType.NewWinH5, "", null, null, 0, 0, 0, 15872, null);
        this.x = r22;
    }

    @NotNull
    public final FansClubInvitationFloatingMsg c0() {
        return this.x;
    }
}
