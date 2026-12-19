package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d1 extends n {
    private final long j;

    @NotNull
    private String k;

    @Nullable
    private n0 l;

    public d1(long r1) {
        this.j = r1;
        this.k = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> q() {
        ArrayList r0 = new ArrayList();
        n0 r1 = this.l;
        if (r1 == null) goto L5;
        r0.add(r1);
    L5:
        r0.addAll(a());
        return r0;
    }

    @NotNull
    public final String r() {
        return this.k;
    }

    @Nullable
    public final n0 s() {
        return this.l;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "SameCity(id=" + c() + ", name='" + d() + "', icon='" + this.k + "', officialChannel=" + this.l + ", channels=" + a() + ", pos=" + e() + ')';
    }

    public final void u(@Nullable n0 r1) {
        this.l = r1;
    }
}
