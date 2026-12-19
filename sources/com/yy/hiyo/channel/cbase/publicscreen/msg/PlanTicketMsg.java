package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PlanTicketMsg extends BaseImMsg {

    @Nullable
    private TicketContent content;

    public PlanTicketMsg() {
    }

    public PlanTicketMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
    }

    @Nullable
    public final TicketContent getContent() {
        return this.content;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setContent(@Nullable TicketContent r1) {
        this.content = r1;
    }
}
