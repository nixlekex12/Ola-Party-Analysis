package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.InflaterSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MessageInflater implements Closeable {

    @NotNull
    private final Buffer deflatedBytes;

    @NotNull
    private final Inflater inflater;

    @NotNull
    private final InflaterSource inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean r3) {
        this.noContextTakeover = r3;
        Buffer r4 = new Buffer();
        this.deflatedBytes = r4;
        Inflater r0 = new Inflater(true);
        this.inflater = r0;
        this.inflaterSource = new InflaterSource(r4, r0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(@NotNull Buffer r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "buffer");
        if (this.deflatedBytes.size() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L15;
        if (this.noContextTakeover == false) goto L10;
        this.inflater.reset();
    L10:
        this.deflatedBytes.writeAll(r6);
        this.deflatedBytes.writeInt(65535);
        long r1 = this.inflater.getBytesRead() + this.deflatedBytes.size();
    L11:
        this.inflaterSource.readOrInflate(r6, Long.MAX_VALUE);
        if (this.inflater.getBytesRead() < r1) goto L11;
        return;
    L15:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r0 = false;
        goto L6
    }
}
