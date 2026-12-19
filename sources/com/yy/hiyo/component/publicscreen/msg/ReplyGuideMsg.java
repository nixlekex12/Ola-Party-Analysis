package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ReplyGuideMsg extends BaseImMsg {

    @NotNull
    private String guideMsgId;

    public ReplyGuideMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.guideMsgId = "";
    }

    public ReplyGuideMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "guideMsgId");
        this.guideMsgId = r2;
    }

    @NotNull
    public final String getGuideMsgId() {
        return this.guideMsgId;
    }

    public final void setGuideMsgId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.guideMsgId = r2;
    }
}
