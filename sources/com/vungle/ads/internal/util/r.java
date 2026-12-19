package com.vungle.ads.internal.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class r extends ObjectInputStream {

    @Nullable
    private final List<Class<?>> allowed;

    /* JADX WARN: Multi-variable type inference failed */
    public r(@Nullable InputStream r1, @Nullable List<? extends Class<?>> r2) {
        super(r1);
        this.allowed = r2;
    }

    @Override // java.io.ObjectInputStream
    @NotNull
    protected Class<?> resolveClass(@NotNull ObjectStreamClass r4) throws ClassNotFoundException, IOException {
        Intrinsics.checkNotNullParameter(r4, "desc");
        Class<?> r0 = super.resolveClass(r4);
        if (this.allowed != null) goto L5;
    L17:
        Intrinsics.checkNotNullExpressionValue(r0, "c");
        return r0;
    L5:
        if (Number.class.isAssignableFrom(r0) == true) goto L17;
        if (Intrinsics.c(String.class, r0) == true) goto L17;
        if (Intrinsics.c(Boolean.class, r0) == true) goto L17;
        if (r0.isArray() == true) goto L17;
        if (this.allowed.contains(r0) == true) goto L17;
        throw new IOException("Deserialization is not allowed for " + r4.getName());
    }
}
