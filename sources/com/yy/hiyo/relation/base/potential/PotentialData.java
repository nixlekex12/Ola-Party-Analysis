package com.yy.hiyo.relation.base.potential;

import com.yy.appbase.unifyconfig.config.l5;
import com.yy.base.event.kvo.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PotentialData extends e {
    private long curTime;
    private int meInWhileListType;

    @NotNull
    private Map<Long, UserLabel> userLabel;

    public PotentialData() {
        this.meInWhileListType = -1;
        this.userLabel = new LinkedHashMap();
    }

    public final long getCurTime() {
        return this.curTime;
    }

    public final int getMeInWhileListType() {
        return this.meInWhileListType;
    }

    @NotNull
    public final Map<Long, UserLabel> getUserLabel() {
        return this.userLabel;
    }

    public final boolean hasUpdate() {
        if ((System.currentTimeMillis() - this.curTime) > (l5.b.b() * 60000)) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setCurTime(long r1) {
        this.curTime = r1;
    }

    public final void setMeInWhileListType(int r1) {
        this.meInWhileListType = r1;
    }

    public final void setUserLabel(@NotNull Map<Long, UserLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userLabel = r2;
    }
}
