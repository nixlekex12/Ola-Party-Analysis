package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class FansClubCommonMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private final String avatar;

    @NotNull
    private String btnName;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String msg;

    public FansClubCommonMsg(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "avatar");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r4, "jumpUrl");
        Intrinsics.checkNotNullParameter(r5, "btnName");
        this.avatar = r2;
        this.msg = r3;
        this.jumpUrl = r4;
        this.btnName = r5;
    }

    public /* synthetic */ FansClubCommonMsg(String r2, String r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = "";
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = "";
    L11:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getBtnName() {
        return this.btnName;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final void setBtnName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.btnName = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.msg = r2;
    }
}
