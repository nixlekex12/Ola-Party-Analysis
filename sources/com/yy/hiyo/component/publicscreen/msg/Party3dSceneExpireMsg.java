package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class Party3dSceneExpireMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String gameName;
    private int leftMin;
    private int leftSecond;

    public Party3dSceneExpireMsg(@NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "gameName");
        this.gameName = r3;
        this.leftMin = r4;
        this.leftSecond = r5;
        setTs(j.r0() / ((long) 1000));
    }

    @NotNull
    public final String getGameName() {
        return this.gameName;
    }

    public final int getLeftMin() {
        return this.leftMin;
    }

    public final int getLeftSecond() {
        return this.leftSecond;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    public final void setGameName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameName = r2;
    }

    public final void setLeftMin(int r1) {
        this.leftMin = r1;
    }

    public final void setLeftSecond(int r1) {
        this.leftSecond = r1;
    }
}
