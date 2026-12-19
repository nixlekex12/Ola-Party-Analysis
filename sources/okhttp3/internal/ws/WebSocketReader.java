package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class WebSocketReader implements Closeable {
    private boolean closed;

    @NotNull
    private final Buffer controlFrameBuffer;

    @NotNull
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;

    @Nullable
    private final Buffer.UnsafeCursor maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final Buffer messageFrameBuffer;

    @Nullable
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;

    @NotNull
    private final BufferedSource source;

    @Metadata
    public interface FrameCallback {
        void onReadClose(int r1, @NotNull String r2);

        void onReadMessage(@NotNull String r1) throws IOException;

        void onReadMessage(@NotNull ByteString r1) throws IOException;

        void onReadPing(@NotNull ByteString r1);

        void onReadPong(@NotNull ByteString r1);
    }

    public WebSocketReader(boolean r2, @NotNull BufferedSource r3, @NotNull FrameCallback r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "source");
        Intrinsics.checkNotNullParameter(r4, "frameCallback");
        this.isClient = r2;
        this.source = r3;
        this.frameCallback = r4;
        this.perMessageDeflate = r5;
        this.noContextTakeover = r6;
        this.controlFrameBuffer = new Buffer();
        this.messageFrameBuffer = new Buffer();
        Buffer.UnsafeCursor r7 = null;
        if (r2 == false) goto L5;
        byte[] r8 = null;
    L6:
        this.maskKey = r8;
        if (r2 == true) goto L10;
        r7 = new Buffer.UnsafeCursor();
    L10:
        this.maskCursor = r7;
        return;
    L5:
        r8 = new byte[4];
        goto L6
    }

    private final void readControlFrame() throws IOException {
        long r0 = this.frameLength;
        if (r0 <= 0) goto L8;
        this.source.readFully(this.controlFrameBuffer, r0);
        if (this.isClient == true) goto L8;
        Buffer r1 = this.controlFrameBuffer;
        Buffer.UnsafeCursor r2 = this.maskCursor;
        Intrinsics.e(r2);
        r1.readAndWriteUnsafe(r2);
        this.maskCursor.seek(0);
        WebSocketProtocol r3 = WebSocketProtocol.INSTANCE;
        Buffer.UnsafeCursor r4 = this.maskCursor;
        byte[] r5 = this.maskKey;
        Intrinsics.e(r5);
        r3.toggleMask(r4, r5);
        this.maskCursor.close();
    L8:
        switch(this.opcode) {
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            default: goto L10;
        };
    L11:
        this.frameCallback.onReadPong(this.controlFrameBuffer.readByteString());
        return;
    L12:
        this.frameCallback.onReadPing(this.controlFrameBuffer.readByteString());
        return;
    L13:
        short r6 = 1005;
        long r7 = this.controlFrameBuffer.size();
        if (r7 == 1) goto L26;
        if (r7 == 0) goto L22;
        r6 = this.controlFrameBuffer.readShort();
        String r8 = this.controlFrameBuffer.readUtf8();
        String r9 = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(r6);
        if (r9 != null) goto L21;
    L23:
        this.frameCallback.onReadClose(r6, r8);
        this.closed = true;
        return;
    L21:
        throw new ProtocolException(r9);
    L22:
        r8 = "";
        goto L23
    L26:
        throw new ProtocolException("Malformed close payload length of 1.");
    L10:
        throw new ProtocolException(Intrinsics.o("Unknown control opcode: ", Util.toHexString(this.opcode)));
    }

    private final void readHeader() throws IOException, ProtocolException {
        if (this.closed == true) goto L89;
        long r0 = this.source.timeout().timeoutNanos();
        this.source.timeout().clearTimeout();
        int r2 = Util.and(this.source.readByte(), 255);     // Catch: Throwable -> L85
        this.source.timeout().timeout(r0, TimeUnit.NANOSECONDS);
        int r1 = r2 & 15;
        this.opcode = r1;
        boolean r4 = false;
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        boolean r3 = true;
    L10:
        this.isFinalFrame = r3;
        if ((r2 & 8) == 0) goto L13;
        boolean r6 = true;
    L14:
        this.isControlFrame = r6;
        if (r6 == false) goto L21;
        if (r3 == true) goto L21;
        throw new ProtocolException("Control frames must be final.");
    L21:
        if ((r2 & 64) == 0) goto L23;
        boolean r5 = true;
    L25:
        if (r1 != 1) goto L27;
    L32:
        if (r5 == true) goto L34;
        boolean r7 = false;
    L39:
        this.readingCompressedMessage = r7;
    L41:
        if ((r2 & 32) == 0) goto L43;
        boolean r8 = true;
    L44:
        if (r8 == true) goto L84;
        if ((r2 & 16) == 0) goto L48;
        boolean r9 = true;
    L49:
        if (r9 == true) goto L82;
        int r10 = Util.and(this.source.readByte(), 255);
        if ((r10 & TJ.FLAG_FORCESSE3) == 0) goto L54;
        r4 = true;
    L54:
        if (r4 == this.isClient) goto L56;
        long r11 = r10 & 127;
        this.frameLength = r11;
        if (r11 != 126) goto L65;
        this.frameLength = Util.and(this.source.readShort(), 65535);
    L72:
        if (this.isControlFrame == true) goto L74;
    L78:
        if (r4 == false) goto L92;
        BufferedSource r12 = this.source;
        byte[] r13 = this.maskKey;
        Intrinsics.e(r13);
        r12.readFully(r13);
        return;
    L92:
        return;
    L74:
        if (this.frameLength <= 125) goto L78;
        throw new ProtocolException("Control frame must be less than 125B.");
    L65:
        if (r11 != 127) goto L72;
        long r14 = this.source.readLong();
        this.frameLength = r14;
        if (r14 >= 0) goto L72;
        throw new ProtocolException("Frame length 0x" + Util.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
    L56:
        if (this.isClient == false) goto L58;
        String r15 = "Server-sent frames must not be masked.";
    L60:
        throw new ProtocolException(r15);
    L58:
        r15 = "Client-sent frames must be masked.";
        goto L60
    L82:
        throw new ProtocolException("Unexpected rsv3 flag");
    L48:
        r9 = false;
        goto L49
    L84:
        throw new ProtocolException("Unexpected rsv2 flag");
    L43:
        r8 = false;
        goto L44
    L34:
        if (this.perMessageDeflate == false) goto L37;
        r7 = true;
        goto L39
    L37:
        throw new ProtocolException("Unexpected rsv1 flag");
    L27:
        if (r1 == 2) goto L32;
        if (r5 == false) goto L41;
        throw new ProtocolException("Unexpected rsv1 flag");
    L23:
        r5 = false;
        goto L25
    L13:
        r6 = false;
        goto L14
    L9:
        r3 = false;
    L85:
        th = move-exception;
        this.source.timeout().timeout(r0, TimeUnit.NANOSECONDS);
        throw th;
    L89:
        throw new IOException("closed");
    }

    private final void readMessage() throws IOException {
    L3:
        if (this.closed == true) goto L18;
        long r0 = this.frameLength;
        if (r0 <= 0) goto L10;
        this.source.readFully(this.messageFrameBuffer, r0);
        if (this.isClient == true) goto L10;
        Buffer r1 = this.messageFrameBuffer;
        Buffer.UnsafeCursor r2 = this.maskCursor;
        Intrinsics.e(r2);
        r1.readAndWriteUnsafe(r2);
        this.maskCursor.seek(this.messageFrameBuffer.size() - this.frameLength);
        WebSocketProtocol r3 = WebSocketProtocol.INSTANCE;
        Buffer.UnsafeCursor r4 = this.maskCursor;
        byte[] r5 = this.maskKey;
        Intrinsics.e(r5);
        r3.toggleMask(r4, r5);
        this.maskCursor.close();
    L10:
        if (this.isFinalFrame == true) goto L11;
        readUntilNonControlFrame();
        if (this.opcode == 0) goto L3;
        throw new ProtocolException(Intrinsics.o("Expected continuation opcode. Got: ", Util.toHexString(this.opcode)));
    L11:
        return;
    L18:
        throw new IOException("closed");
    }

    private final void readMessageFrame() throws IOException {
        int r0 = this.opcode;
        if (r0 != 1) goto L5;
    L9:
        readMessage();
        if (this.readingCompressedMessage == false) goto L15;
        MessageInflater r2 = this.messageInflater;
        if (r2 != null) goto L14;
        r2 = new MessageInflater(this.noContextTakeover);
        this.messageInflater = r2;
    L14:
        r2.inflate(this.messageFrameBuffer);
    L15:
        if (r0 != 1) goto L17;
        this.frameCallback.onReadMessage(this.messageFrameBuffer.readUtf8());
        return;
    L17:
        this.frameCallback.onReadMessage(this.messageFrameBuffer.readByteString());
        return;
    L5:
        if (r0 == 2) goto L9;
        throw new ProtocolException(Intrinsics.o("Unknown opcode: ", Util.toHexString(r0)));
    }

    private final void readUntilNonControlFrame() throws IOException {
    L3:
        if (this.closed == true) goto L8;
        readHeader();
        if (this.isControlFrame == false) goto L11;
        readControlFrame();
        goto L3
    L11:
        return;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        MessageInflater r0 = this.messageInflater;
        if (r0 == null) goto L7;
        r0.close();
        return;
    }

    @NotNull
    public final BufferedSource getSource() {
        return this.source;
    }

    public final void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame == false) goto L5;
        readControlFrame();
        return;
    L5:
        readMessageFrame();
    }
}
