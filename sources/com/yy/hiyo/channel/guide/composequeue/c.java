package com.yy.hiyo.channel.guide.composequeue;

import com.yy.hiyo.channel.base.service.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class c extends v {
    private final int c;

    @NotNull
    private final v d;
    private final int e;

    public c(int r2, @NotNull v r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "task");
        super(r4);
        this.c = r2;
        this.d = r3;
        this.e = r4;
    }

    public /* synthetic */ c(int r1, v r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = r2.a();
    L5:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v
    public int a() {
        return this.e;
    }

    @Override // com.yy.hiyo.channel.base.service.v
    public void b(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        this.d.b(r2);
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final v d() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return "index " + this.c + ", priority " + a() + ", task " + this.d;
    }
}
