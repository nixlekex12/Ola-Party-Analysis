package com.yy.hiyo.component.publicscreen.holder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class BillboardMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String changeByNick;
    private long changeByUid;

    @NotNull
    private CharSequence content;

    public BillboardMsg(@NotNull PureTextMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.changeByNick = "";
        CharSequence r3 = r2.getMsgText();
        Intrinsics.checkNotNullExpressionValue(r3, "msg.msgText");
        this.content = r3;
    }

    @NotNull
    public final String getChangeByNick() {
        return this.changeByNick;
    }

    public final long getChangeByUid() {
        return this.changeByUid;
    }

    @NotNull
    public final CharSequence getContent() {
        return this.content;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public /* bridge */ /* synthetic */ CharSequence getSessionTips() {
        return (CharSequence) m772getSessionTips();
    }

    @Nullable
    /* JADX INFO: renamed from: getSessionTips, reason: collision with other method in class */
    public Void m772getSessionTips() {
        return null;
    }

    public final void setChangeByNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.changeByNick = r2;
    }

    public final void setChangeByUid(long r1) {
        this.changeByUid = r1;
    }

    public final void setContent(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.content = r2;
    }
}
