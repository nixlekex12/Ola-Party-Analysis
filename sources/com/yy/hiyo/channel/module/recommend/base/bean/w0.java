package com.yy.hiyo.channel.module.recommend.base.bean;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 extends n {

    @NotNull
    public static final a n = null;
    private final long j;
    private int k;

    @NotNull
    private String l;

    @Nullable
    private GameInfo m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public w0(long r2, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.j = r2;
        this.k = r4;
        this.l = r5;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @Nullable
    public final GameInfo q() {
        return this.m;
    }

    @NotNull
    public final String r() {
        return this.l;
    }

    public final int s() {
        return this.k;
    }

    public final void t(@Nullable GameInfo r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "QuickJoinV2(id=" + c() + ", type=" + this.k + ", gid='" + this.l + "', game=" + this.m + ')';
    }
}
