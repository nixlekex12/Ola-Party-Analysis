package com.yy.hiyo.channel.component.textgroup.data;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Comparable<a> {

    @Nullable
    private GameInfo a;

    @Nullable
    private Long b;

    public a() {
        this.b = 0L;
    }

    public int a(@NotNull a r5) {
        Intrinsics.checkNotNullParameter(r5, "other");
        Long r0 = this.b;
        Intrinsics.e(r0);
        long r1 = r0.longValue();
        Long r6 = r5.b;
        Intrinsics.e(r6);
        return -Intrinsics.i(r1, r6.longValue());
    }

    @Nullable
    public final GameInfo b() {
        return this.a;
    }

    public final void c(@Nullable Long r1) {
        this.b = r1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r1) {
        return a(r1);
    }

    public final void d(@Nullable GameInfo r1) {
        this.a = r1;
    }
}
