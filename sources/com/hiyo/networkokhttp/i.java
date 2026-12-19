package com.hiyo.networkokhttp;

import com.hiyo.grace.l0;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class i extends RequestBody {

    @NotNull
    private final l0 a;

    @NotNull
    private final MediaType b;

    public i(@NotNull l0 r2) {
        Intrinsics.checkNotNullParameter(r2, "multipartBody");
        this.a = r2;
        this.b = MediaType.Companion.get(r2.b().toString());
    }

    @Override // okhttp3.RequestBody
    @Nullable
    public MediaType contentType() {
        return this.b;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "sink");
        this.a.d(r2);
    }
}
