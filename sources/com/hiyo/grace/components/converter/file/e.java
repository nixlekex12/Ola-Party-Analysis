package com.hiyo.grace.components.converter.file;

import com.hiyo.grace.Grace;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.j;
import com.hiyo.grace.s1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class e<T> implements j<s1, T> {
    public e() {
    }

    @Override // com.hiyo.grace.j
    public /* bridge */ /* synthetic */ Object a(Grace r1, s1 r2, g r3, h r4, com.hiyo.grace.a r5) {
        return b(r1, r2, r3, r4, r5);
    }

    @Nullable
    public T b(@NotNull Grace r8, @NotNull s1 r9, @Nullable g<T> r10, @Nullable h<T> r11, @Nullable com.hiyo.grace.a r12) {
        Intrinsics.checkNotNullParameter(r8, "grace");
        Intrinsics.checkNotNullParameter(r9, "value");
        Intrinsics.e(r12);
        return (T) new c(r8, r10, r9, r11, r12).a();
    }
}
