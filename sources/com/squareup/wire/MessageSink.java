package com.squareup.wire;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface MessageSink<T> extends Closeable {
    void cancel() throws IOException;

    void write(@NotNull T r1) throws IOException;
}
