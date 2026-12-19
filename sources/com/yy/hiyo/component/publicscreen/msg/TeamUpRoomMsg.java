package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamUpRoomMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private final String gid;

    public TeamUpRoomMsg(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.gid = r5;
        setTs(j.r0() / ((long) 1000));
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }
}
