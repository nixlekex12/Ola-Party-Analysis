package com.hiyo.networkokhttp;

import com.hiyo.grace.y;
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
public final class h extends RequestBody {

    @NotNull
    private final y a;

    @NotNull
    private final MediaType b;

    public h(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "formBody");
        this.a = r2;
        this.b = MediaType.Companion.get(String.valueOf(r2.b()));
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
