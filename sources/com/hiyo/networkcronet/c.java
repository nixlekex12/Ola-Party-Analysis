package com.hiyo.networkcronet;

import com.hiyo.grace.l0;
import com.yy.hago.cronet.o;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c extends o {

    @NotNull
    private final l0 a;

    @Nullable
    private final com.yy.hago.cronet.k b;

    public c(@NotNull l0 r2) {
        Intrinsics.checkNotNullParameter(r2, "multipartBody");
        this.a = r2;
        this.b = com.yy.hago.cronet.k.b(r2.b().toString());
    }

    @Override // com.yy.hago.cronet.o
    @Nullable
    public com.yy.hago.cronet.k c() {
        return this.b;
    }

    @Override // com.yy.hago.cronet.o
    public void f(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "sink");
        this.a.d(r2);
    }
}
