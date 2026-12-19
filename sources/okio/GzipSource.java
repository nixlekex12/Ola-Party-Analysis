package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class GzipSource implements Source {

    @NotNull
    private final CRC32 crc;

    @NotNull
    private final Inflater inflater;

    @NotNull
    private final InflaterSource inflaterSource;
    private byte section;

    @NotNull
    private final RealBufferedSource source;

    public GzipSource(@NotNull Source r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        RealBufferedSource r0 = new RealBufferedSource(r3);
        this.source = r0;
        Inflater r4 = new Inflater(true);
        this.inflater = r4;
        this.inflaterSource = new InflaterSource(r0, r4);
        this.crc = new CRC32();
    }

    private final void checkEqual(String r5, int r6, int r7) {
        if (r7 != r6) goto L4;
        return;
    L4:
        String r8 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{r5, Integer.valueOf(r7), Integer.valueOf(r6)}, 3));
        Intrinsics.checkNotNullExpressionValue(r8, "format(this, *args)");
        throw new IOException(r8);
    }

    private final void consumeHeader() throws IOException {
        this.source.require(10);
        byte r7 = this.source.bufferField.getByte(3);
        boolean r8 = true;
        if (((r7 >> 1) & 1) != 1) goto L5;
        boolean r10 = true;
    L6:
        if (r10 == false) goto L8;
        updateCrc(this.source.bufferField, 0, 10);
    L8:
        checkEqual("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8);
        if (((r7 >> 2) & 1) != 1) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L21;
        this.source.require(2);
        if (r10 == false) goto L16;
        updateCrc(this.source.bufferField, 0, 2);
    L16:
        long r11 = this.source.bufferField.readShortLe();
        this.source.require(r11);
        if (r10 == false) goto L19;
        updateCrc(this.source.bufferField, 0, r11);
    L19:
        this.source.skip(r11);
    L21:
        if (((r7 >> 3) & 1) != 1) goto L23;
        boolean r1 = true;
    L25:
        if (r1 == false) goto L34;
        long r15 = this.source.indexOf((byte) 0);
        if (r15 == (-1)) goto L32;
        if (r10 == false) goto L30;
        updateCrc(this.source.bufferField, 0, r15 + 1);
    L30:
        this.source.skip(r15 + 1);
        goto L34
    L32:
        throw new EOFException();
    L34:
        if (((r7 >> 4) & 1) == 1) goto L37;
        r8 = false;
    L37:
        if (r8 == false) goto L45;
        long r9 = this.source.indexOf((byte) 0);
        if (r9 == (-1)) goto L44;
        if (r10 == false) goto L42;
        updateCrc(this.source.bufferField, 0, r9 + 1);
    L42:
        this.source.skip(r9 + 1);
        goto L45
    L44:
        throw new EOFException();
    L45:
        if (r10 == false) goto L48;
        checkEqual("FHCRC", this.source.readShortLe(), (short) this.crc.getValue());
        this.crc.reset();
        return;
    L48:
        return;
    L23:
        r1 = false;
        goto L25
    L11:
        r0 = false;
        goto L12
    L5:
        r10 = false;
        goto L6
    }

    private final void consumeTrailer() throws IOException {
        checkEqual("CRC", this.source.readIntLe(), (int) this.crc.getValue());
        checkEqual("ISIZE", this.source.readIntLe(), (int) this.inflater.getBytesWritten());
    }

    private final void updateCrc(Buffer r6, long r7, long r9) {
        Segment r8 = r6.head;
    L3:
        Intrinsics.e(r8);
        int r0 = r8.limit;
        int r1 = r8.pos;
        if (r7 < (r0 - r1)) goto L8;
        r7 = r7 - ((long) (r0 - r1));
        r8 = r8.next;
    L8:
        if (r9 <= 0) goto L10;
        int r10 = (int) (((long) r8.pos) + r7);
        int r11 = (int) Math.min(r8.limit - r10, r9);
        this.crc.update(r8.data, r10, r11);
        r9 = r9 - ((long) r11);
        r8 = r8.next;
        Intrinsics.e(r8);
        r7 = 0;
        goto L8
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    @Override // okio.Source
    public long read(@NotNull Buffer r12, long r13) throws IOException {
        Intrinsics.checkNotNullParameter(r12, "sink");
        if (r13 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L28;
        if (r13 != 0) goto L10;
        return 0;
    L10:
        if (this.section != 0) goto L13;
        consumeHeader();
        this.section = 1;
    L13:
        if (this.section != 1) goto L20;
        long r7 = r12.size();
        long r14 = this.inflaterSource.read(r12, r13);
        if (r14 == (-1)) goto L18;
        updateCrc(r12, r7, r14);
        return r14;
    L18:
        this.section = 2;
    L20:
        if (this.section != 2) goto L26;
        consumeTrailer();
        this.section = 3;
        if (this.source.exhausted() == true) goto L26;
        throw new IOException("gzip finished without exhausting source");
    L26:
        return -1;
    L28:
        throw new IllegalArgumentException(("byteCount < 0: " + r13).toString());
    L5:
        r4 = false;
        goto L6
    }

    @Override // okio.Source
    @NotNull
    public Timeout timeout() {
        return this.source.timeout();
    }
}
