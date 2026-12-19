package com.yy.base.logger;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements c {
    public a() {
    }

    @Override // com.yy.base.logger.c
    public void a(@Nullable Object r3, @Nullable String r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "args");
        b(com.yy.hago.xlog.i.e, r3, r4, Arrays.copyOf(r5, r5.length)).a();
    }

    public /* synthetic */ j b(int r1, Object r2, String r3, Object... r4) {
        return b.a(this, r1, r2, r3, r4);
    }

    @Override // com.yy.base.logger.c
    public void c(@Nullable Object r3, @Nullable String r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "args");
        b(com.yy.hago.xlog.i.b, r3, r4, Arrays.copyOf(r5, r5.length)).a();
    }

    @Override // com.yy.base.logger.c
    public void d(@Nullable Object r3, @Nullable String r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "args");
        b(com.yy.hago.xlog.i.d, r3, r4, Arrays.copyOf(r5, r5.length)).a();
    }

    @Override // com.yy.base.logger.c
    public void f(@Nullable Object r3, @Nullable String r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "args");
        b(com.yy.hago.xlog.i.c, r3, r4, Arrays.copyOf(r5, r5.length)).a();
    }

    @Override // com.yy.base.logger.c
    public void g() {
    }

    @Override // com.yy.base.logger.c
    public void h(@Nullable Object r4, @Nullable Throwable r5) {
        b(com.yy.hago.xlog.i.e, r4, null, new Object[0]).o(r5).a();
    }

    @Override // com.yy.base.logger.c
    public void i(@Nullable Object r1, @Nullable String r2) {
    }

    @Override // com.yy.base.logger.c
    public void j(@Nullable Object r3, @Nullable String r4, @Nullable Throwable r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r6, "args");
        b(com.yy.hago.xlog.i.e, r3, r4, Arrays.copyOf(r6, r6.length)).o(r5).a();
    }

    @Override // com.yy.base.logger.c
    public /* synthetic */ String tag(Object r1) {
        return b.b(this, r1);
    }
}
