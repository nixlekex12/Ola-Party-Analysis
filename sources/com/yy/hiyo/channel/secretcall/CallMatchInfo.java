package com.yy.hiyo.channel.secretcall;

import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CallMatchInfo extends e {
    private boolean isMatching;
    private long matchUid;

    @NotNull
    private String sid;

    public CallMatchInfo() {
        this.sid = "";
    }

    public final long getMatchUid() {
        return this.matchUid;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public final boolean isMatching() {
        return this.isMatching;
    }

    public final void setMatchUid(long r1) {
        this.matchUid = r1;
    }

    public final void setMatching(boolean r1) {
        this.isMatching = r1;
    }

    public final void setSid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sid = r2;
    }
}
