package com.hiyo.grace;

import android.content.Context;
import com.hiyo.grace.exception.GraceContextNullException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {
    @NotNull
    public static final Context a(@NotNull Grace r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Object r2 = r1.f();
        if ((r2 instanceof Context) == false) goto L5;
        Context r3 = (Context) r2;
    L6:
        if (r3 == null) goto L9;
        return r3;
    L9:
        throw new GraceContextNullException();
    L5:
        r3 = null;
        goto L6
    }
}
