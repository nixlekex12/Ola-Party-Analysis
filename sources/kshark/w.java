package kshark;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface w extends Closeable {
    long P(@NotNull Buffer r1, long r2, long r4) throws IOException;
}
