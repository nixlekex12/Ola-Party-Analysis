package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class DressPropReceiveMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String dressName;

    @NotNull
    private String dressUrl;

    @NotNull
    private String receiveName;

    @NotNull
    private String senderName;

    public DressPropReceiveMsg(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "senderName");
        Intrinsics.checkNotNullParameter(r3, "receiveName");
        Intrinsics.checkNotNullParameter(r4, "dressName");
        Intrinsics.checkNotNullParameter(r5, "dressUrl");
        this.senderName = r2;
        this.receiveName = r3;
        this.dressName = r4;
        this.dressUrl = r5;
        setTs(j.r0() / ((long) 1000));
    }

    @NotNull
    public final String getDressName() {
        return this.dressName;
    }

    @NotNull
    public final String getDressUrl() {
        return this.dressUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getReceiveName() {
        return this.receiveName;
    }

    @NotNull
    public final String getSenderName() {
        return this.senderName;
    }

    public final void setDressName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dressName = r2;
    }

    public final void setDressUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.dressUrl = r2;
    }

    public final void setReceiveName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.receiveName = r2;
    }

    public final void setSenderName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.senderName = r2;
    }
}
