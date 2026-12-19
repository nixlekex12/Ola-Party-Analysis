package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.roommsg.RoomMsgStyleBottom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RevenueBottomBtnMsg extends BaseImMsg implements d {

    @NotNull
    private final RoomMsgStyleBottom msgStyleBottom;

    public RevenueBottomBtnMsg(@NotNull RoomMsgStyleBottom r2) {
        Intrinsics.checkNotNullParameter(r2, "msgStyleBottom");
        this.msgStyleBottom = r2;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @NotNull
    public final RoomMsgStyleBottom getMsgStyleBottom() {
        return this.msgStyleBottom;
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
