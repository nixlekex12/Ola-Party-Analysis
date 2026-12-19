package com.hiyo.grace.components.converter.file;

import com.hiyo.grace.bridge.l;
import com.hiyo.grace.j;
import com.hiyo.grace.n1;
import com.hiyo.grace.s1;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements j.a {
    public b() {
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<T, com.hiyo.grace.d> a(@Nullable com.hiyo.grace.bridge.c r1) {
        return null;
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<s1, T> b(@Nullable l r3) {
        if (r3 == null) goto L5;
        Object r4 = r3.a();
    L7:
        if (Intrinsics.c(r4, File.class) == true) goto L9;
        return null;
    L9:
        return new e();
    L5:
        r4 = null;
        goto L7
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> n1<T> c(@Nullable l r3) {
        if (r3 == null) goto L5;
        Object r4 = r3.a();
    L7:
        if (Intrinsics.c(r4, File.class) == true) goto L9;
        return null;
    L9:
        return new d();
    L5:
        r4 = null;
        goto L7
    }
}
