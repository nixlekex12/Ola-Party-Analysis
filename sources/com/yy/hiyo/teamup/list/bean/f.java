package com.yy.hiyo.teamup.list.bean;

import com.yy.hiyo.channel.module.recommend.base.bean.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends n {
    private final long j;

    @NotNull
    private final String k;

    @NotNull
    private final List<TeamUpPlayerBean> l;

    public f(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "dataExtra");
        this.j = r2;
        this.k = r4;
        ArrayList r3 = new ArrayList();
        this.l = r3;
        List r5 = com.yy.base.utils.json.a.i(r4, TeamUpPlayerBean.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "array");     // Catch: Exception -> L5
        r3.addAll(r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (this.j == r9.j) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.k, r9.k) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.j) * 31) + this.k.hashCode();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "TeamUpPlayerRecommendGroup(dataExtra = " + this.k + ')';
    }
}
