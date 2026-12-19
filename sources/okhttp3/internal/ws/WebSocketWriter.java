package okhttp3.internal.ws;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;

    @Nullable
    private final Buffer.UnsafeCursor maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final Buffer messageBuffer;

    @Nullable
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;

    @NotNull
    private final Random random;

    @NotNull
    private final BufferedSink sink;

    @NotNull
    private final Buffer sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean r2, @NotNull BufferedSink r3, @NotNull Random r4, boolean r5, boolean r6, long r7) {
        Intrinsics.checkNotNullParameter(r3, "sink");
        Intrinsics.checkNotNullParameter(r4, "random");
        this.isClient = r2;
        this.sink = r3;
        this.random = r4;
        this.perMessageDeflate = r5;
        this.noContextTakeover = r6;
        this.minimumDeflateSize = r7;
        this.messageBuffer = new Buffer();
        this.sinkBuffer = r3.getBuffer();
        Buffer.UnsafeCursor r8 = null;
        if (r2 == false) goto L5;
        byte[] r9 = new byte[4];
    L6:
        this.maskKey = r9;
        if (r2 == false) goto L9;
        r8 = new Buffer.UnsafeCursor();
    L9:
        this.maskCursor = r8;
        return;
    L5:
        r9 = null;
        goto L6
    }

    private final void writeControlFrame(int r7, ByteString r8) throws IOException {
        if (this.writerClosed == true) goto L20;
        int r0 = r8.size();
        if (r0 > 125) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L18;
        this.sinkBuffer.writeByte(r7 | TJ.FLAG_FORCESSE3);
        if (this.isClient == false) goto L14;
        this.sinkBuffer.writeByte(r0 | TJ.FLAG_FORCESSE3);
        Random r9 = this.random;
        byte[] r2 = this.maskKey;
        Intrinsics.e(r2);
        r9.nextBytes(r2);
        this.sinkBuffer.write(this.maskKey);
        if (r0 <= 0) goto L15;
        long r3 = this.sinkBuffer.size();
        this.sinkBuffer.write(r8);
        Buffer r10 = this.sinkBuffer;
        Buffer.UnsafeCursor r11 = this.maskCursor;
        Intrinsics.e(r11);
        r10.readAndWriteUnsafe(r11);
        this.maskCursor.seek(r3);
        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
        this.maskCursor.close();
    L15:
        this.sink.flush();
        return;
    L14:
        this.sinkBuffer.writeByte(r0);
        this.sinkBuffer.write(r8);
        goto L15
    L18:
        throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
    L7:
        r1 = false;
        goto L8
    L20:
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        MessageDeflater r0 = this.messageDeflater;
        if (r0 == null) goto L7;
        r0.close();
        return;
    }

    @NotNull
    public final Random getRandom() {
        return this.random;
    }

    @NotNull
    public final BufferedSink getSink() {
        return this.sink;
    }

    public final void writeClose(int r2, @Nullable ByteString r3) throws IOException {
        ByteString r0 = ByteString.EMPTY;
        if (r2 != 0) goto L5;
        if (r3 != null) goto L5;
    L18:
        writeControlFrame(8, r0);     // Catch: Throwable -> L15
        this.writerClosed = true;
        return;
    L15:
        th = move-exception;
        this.writerClosed = true;
        throw th;
    L5:
        if (r2 == 0) goto L7;
        WebSocketProtocol.INSTANCE.validateCloseCode(r2);
    L7:
        Buffer r1 = new Buffer();
        r1.writeShort(r2);
        if (r3 == null) goto L10;
        r1.write(r3);
    L10:
        r0 = r1.readByteString();
        goto L18
    }

    public final void writeMessageFrame(int r6, @NotNull ByteString r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        if (this.writerClosed == true) goto L31;
        this.messageBuffer.write(r7);
        int r0 = TJ.FLAG_FORCESSE3;
        int r8 = r6 | TJ.FLAG_FORCESSE3;
        if (this.perMessageDeflate == true) goto L7;
    L12:
        long r1 = this.messageBuffer.size();
        this.sinkBuffer.writeByte(r8);
        if (this.isClient == true) goto L17;
        r0 = 0;
    L17:
        if (r1 > 125) goto L20;
        this.sinkBuffer.writeByte(((int) r1) | r0);
    L24:
        if (this.isClient == false) goto L28;
        Random r9 = this.random;
        byte[] r10 = this.maskKey;
        Intrinsics.e(r10);
        r9.nextBytes(r10);
        this.sinkBuffer.write(this.maskKey);
        if (r1 <= 0) goto L28;
        Buffer r2 = this.messageBuffer;
        Buffer.UnsafeCursor r3 = this.maskCursor;
        Intrinsics.e(r3);
        r2.readAndWriteUnsafe(r3);
        this.maskCursor.seek(0);
        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
        this.maskCursor.close();
    L28:
        this.sinkBuffer.write(this.messageBuffer, r1);
        this.sink.emit();
        return;
    L20:
        if (r1 > 65535) goto L22;
        this.sinkBuffer.writeByte(r0 | 126);
        this.sinkBuffer.writeShort((int) r1);
        goto L24
    L22:
        this.sinkBuffer.writeByte(r0 | 127);
        this.sinkBuffer.writeLong(r1);
        goto L24
    L7:
        if (r7.size() < this.minimumDeflateSize) goto L12;
        MessageDeflater r11 = this.messageDeflater;
        if (r11 != null) goto L11;
        r11 = new MessageDeflater(this.noContextTakeover);
        this.messageDeflater = r11;
    L11:
        r11.deflate(this.messageBuffer);
        r8 = r8 | 64;
        goto L12
    L31:
        throw new IOException("closed");
    }

    public final void writePing(@NotNull ByteString r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "payload");
        writeControlFrame(9, r2);
    }

    public final void writePong(@NotNull ByteString r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "payload");
        writeControlFrame(10, r2);
    }
}
