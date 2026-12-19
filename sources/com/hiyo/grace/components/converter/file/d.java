package com.hiyo.grace.components.converter.file;

import android.content.Context;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.n1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d<T> implements n1<T> {
    public d() {
    }

    @Override // com.hiyo.grace.n1
    @Nullable
    public Request<T> a(@NotNull Grace r3, @NotNull Request<T> r4, @NotNull g<T> r5, @Nullable h<T> r6) {
        Intrinsics.checkNotNullParameter(r3, "grace");
        Intrinsics.checkNotNullParameter(r4, "value");
        Intrinsics.checkNotNullParameter(r5, "call");
        c.a r7 = c.h;
        Context r8 = com.hiyo.grace.c.a(r3);
        String r0 = r4.g();
        Intrinsics.e(r0);
        long r9 = r7.e(r8, r0, r4.M());
        com.hago.kmmbase.g r10 = r3.r();
        if (r10 == null) goto L6;
        r10.i("FileRequest", "Download Request: " + r4.g() + " Range:" + r9);
    L6:
        return r4.H().addHeader("Range", "bytes=" + r9 + '-').addHeader("Accept-Encoding", "identity").build();
    }
}
