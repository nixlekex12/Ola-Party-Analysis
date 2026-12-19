package com.hiyo.grace.components.converter.gson;

import com.google.gson.e;
import com.google.gson.r;
import com.google.gson.stream.JsonToken;
import com.hiyo.grace.Grace;
import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.j;
import com.hiyo.grace.s1;
import com.hiyo.grace.t1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b<T> implements j<s1, T> {

    @NotNull
    private final e a;

    @NotNull
    private final r<T> b;

    public b(@NotNull e r2, @NotNull r<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "gson");
        Intrinsics.checkNotNullParameter(r3, "adapter");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.hiyo.grace.j
    public /* bridge */ /* synthetic */ Object a(Grace r1, s1 r2, g r3, h r4, com.hiyo.grace.a r5) {
        return b(r1, r2, r3, r4, r5);
    }

    @Nullable
    public T b(@NotNull Grace r8, @NotNull s1 r9, @Nullable g<T> r10, @Nullable h<T> r11, @Nullable com.hiyo.grace.a r12) {
        Intrinsics.checkNotNullParameter(r8, "grace");
        Intrinsics.checkNotNullParameter(r9, "value");
        com.google.gson.stream.a r13 = this.a.r(t1.a(r9));
        T r14 = this.b.read(r13);     // Catch: Throwable -> L9
        if (r13.R() != JsonToken.END_DOCUMENT) goto L8;
        kotlin.io.b.a(r9, null);
        return r14;
    L8:
        throw new GraceCodeException(38, "JSON document was not fully consumed", null, 4, null);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        kotlin.io.b.a(r9, th);
        throw th;
    }
}
