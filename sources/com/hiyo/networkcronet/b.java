package com.hiyo.networkcronet;

import com.hiyo.grace.k0;
import com.hiyo.grace.y;
import com.yy.hago.cronet.o;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b extends o {

    @NotNull
    private final y a;

    @Nullable
    private final com.yy.hago.cronet.k b;

    public b(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "formBody");
        this.a = r2;
        k0 r3 = r2.b();
        if (r3 != null) goto L5;
        com.yy.hago.cronet.k r4 = null;
    L6:
        this.b = r4;
        return;
    L5:
        r4 = com.yy.hago.cronet.k.b(r3.toString());
        goto L6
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
