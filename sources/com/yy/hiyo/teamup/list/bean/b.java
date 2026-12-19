package com.yy.hiyo.teamup.list.bean;

import com.yy.hiyo.channel.module.recommend.base.bean.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends n {
    private final long j;

    public b(long r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L9;
        return false;
    L9:
        if (this.j == ((b) r8).j) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.j);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "GangupHallGroup(id=" + this.j + ')';
    }
}
