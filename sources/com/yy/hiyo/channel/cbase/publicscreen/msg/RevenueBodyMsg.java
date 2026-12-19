package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.roommsg.RoomMsgStyleBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RevenueBodyMsg extends BaseImMsg implements d {

    @NotNull
    private final RoomMsgStyleBody msgStyleBody;

    public RevenueBodyMsg(@NotNull RoomMsgStyleBody r2) {
        Intrinsics.checkNotNullParameter(r2, "msgStyleBody");
        this.msgStyleBody = r2;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @NotNull
    public final RoomMsgStyleBody getMsgStyleBody() {
        return this.msgStyleBody;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public String toString() {
        String r0 = super.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "super.toString()");
        return r0;
    }
}
