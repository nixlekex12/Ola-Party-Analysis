package com.yy.framework.core.ui.gradienttextview;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final int a;
    private final int b;

    @NotNull
    private final List<Integer> c;
    private final boolean d;

    public a(int r2, int r3, @NotNull List<Integer> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "colors");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final List<Integer> a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }
}
