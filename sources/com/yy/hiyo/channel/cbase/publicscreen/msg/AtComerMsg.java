package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class AtComerMsg extends BaseImMsg implements d {
    private long uid;

    public AtComerMsg(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "nick");
        this.uid = r2;
        setNick(r5);
        setAvatarUrl(r4);
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
