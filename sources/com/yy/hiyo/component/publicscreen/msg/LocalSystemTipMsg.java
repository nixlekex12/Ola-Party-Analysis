package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalSystemTipMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String gid;

    @Nullable
    private String jumpUrl;

    @NotNull
    private String senderName;

    @NotNull
    private String text;

    public LocalSystemTipMsg(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "senderName");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "gid");
        this.senderName = r2;
        this.text = r3;
        this.jumpUrl = r5;
        this.gid = r4;
        setTs(j.r0() / ((long) 1000));
    }

    public /* synthetic */ LocalSystemTipMsg(String r1, String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getSenderName() {
        return this.senderName;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setJumpUrl(@Nullable String r1) {
        this.jumpUrl = r1;
    }

    public final void setSenderName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.senderName = r2;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }
}
