package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class WelcomeNewComerMsg extends BaseImMsg implements d {

    @NotNull
    private String ownerAvatar;

    @NotNull
    private String ownerNick;
    private long ownerUid;

    public WelcomeNewComerMsg(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "ownerAvatar");
        Intrinsics.checkNotNullParameter(r5, "ownerNick");
        this.ownerUid = r2;
        this.ownerAvatar = r4;
        this.ownerNick = r5;
        setNick(r5);
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @NotNull
    public final String getOwnerAvatar() {
        return this.ownerAvatar;
    }

    @NotNull
    public final String getOwnerNick() {
        return this.ownerNick;
    }

    public final long getOwnerUid() {
        return this.ownerUid;
    }

    public final void setOwnerAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerAvatar = r2;
    }

    public final void setOwnerNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerNick = r2;
    }

    public final void setOwnerUid(long r1) {
        this.ownerUid = r1;
    }
}
