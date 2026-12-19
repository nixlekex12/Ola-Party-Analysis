package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 extends n {

    @NotNull
    public static final a p = null;
    private final long j;

    @NotNull
    private final String k;

    @NotNull
    private final String l;
    private final long m;
    private final int n;
    private final int o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.k;
    }

    @NotNull
    public final String r() {
        return this.l;
    }

    public final long s() {
        return this.m;
    }

    public final int t() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "Nation(type=" + this.o + ", code='" + this.k + "', name='" + d() + "', flagUrl='" + this.l + "')";
    }

    public final int u() {
        return this.o;
    }
}
