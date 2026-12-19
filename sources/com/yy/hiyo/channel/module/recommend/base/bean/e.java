package com.yy.hiyo.channel.module.recommend.base.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends n {
    private final long j;

    public e(long r1) {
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
        if ((r8 instanceof e) == true) goto L9;
        return false;
    L9:
        if (this.j == ((e) r8).j) goto L11;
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
        return "ChatThemeRoom(size = " + a().size() + ')';
    }
}
