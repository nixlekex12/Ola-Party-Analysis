package org.conscrypt.ct;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import okio.Utf8;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public class Serialization {
    private Serialization() {
    }

    public static byte readByte(InputStream r1) throws SerializationException {
        int r2 = r1.read();     // Catch: IOException -> L8
        if (r2 == (-1)) goto L7;
        return (byte) r2;
    L7:
        throw new SerializationException("Premature end of input, could not read byte.");     // Catch: IOException -> L8
    L8:
        e = move-exception;
        throw new SerializationException(e);
    }

    public static byte[] readDEROctetString(InputStream r3) throws SerializationException {
        int r0 = readByte(r3) & Utf8.REPLACEMENT_BYTE;
        if (r0 != 4) goto L10;
        int r1 = readNumber(r3, 1);
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L8;
        r1 = readNumber(r3, r1 & (-129));
    L8:
        return readFixedBytes(r3, r1);
    L10:
        throw new SerializationException("Wrong DER tag, expected OCTET STRING, got " + r0);
    }

    public static byte[] readDEROctetString(byte[] r1) throws SerializationException {
        return readDEROctetString(new ByteArrayInputStream(r1));
    }

    public static byte[] readFixedBytes(InputStream r3, int r4) throws SerializationException {
        if (r4 < 0) goto L11;
        byte[] r0 = new byte[r4];     // Catch: IOException -> L8
        int r5 = r3.read(r0);     // Catch: IOException -> L8
        if (r5 < r4) goto L7;
        return r0;
    L7:
        throw new SerializationException("Premature end of input, expected " + r4 + " bytes, only read " + r5);     // Catch: IOException -> L8
    L11:
        throw new SerializationException("Negative length: " + r4);     // Catch: IOException -> L8
    L8:
        e = move-exception;
        throw new SerializationException(e);
    }

    public static byte[][] readList(InputStream r1, int r2, int r3) throws SerializationException {
        ArrayList r0 = new ArrayList();
        ByteArrayInputStream r4 = new ByteArrayInputStream(readVariableBytes(r1, r2));
    L12:
    L9:
        e = move-exception;
        throw new SerializationException(e);
    L4:
        if (r4.available() <= 0) goto L8;
        r0.add(readVariableBytes(r4, r3));     // Catch: IOException -> L9
        goto L12
    L8:
        return (byte[][]) r0.toArray(new byte[r0.size()][]);
    }

    public static byte[][] readList(byte[] r1, int r2, int r3) throws SerializationException {
        return readList(new ByteArrayInputStream(r1), r2, r3);
    }

    public static long readLong(InputStream r6, int r7) throws SerializationException {
        if (r7 > 8) goto L10;
        if (r7 < 0) goto L10;
        long r1 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r7) goto L8;
        r1 = (r1 << 8) | ((long) (readByte(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r3 = r3 + 1;
        goto L6
    L8:
        return r1;
    L10:
        throw new IllegalArgumentException("Invalid width: " + r7);
    }

    public static int readNumber(InputStream r3, int r4) throws SerializationException {
        if (r4 > 4) goto L10;
        if (r4 < 0) goto L10;
        int r0 = 0;
        int r1 = 0;
    L6:
        if (r0 >= r4) goto L8;
        r1 = (r1 << 8) | (readByte(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r0 = r0 + 1;
        goto L6
    L8:
        return r1;
    L10:
        throw new SerializationException("Invalid width: " + r4);
    }

    public static byte[] readVariableBytes(InputStream r0, int r1) throws SerializationException {
        return readFixedBytes(r0, readNumber(r0, r1));
    }

    public static void writeFixedBytes(OutputStream r0, byte[] r1) throws SerializationException {
        r0.write(r1);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new SerializationException(e);
    }

    public static void writeNumber(OutputStream r5, long r6, int r8) throws SerializationException {
        if (r8 < 0) goto L22;
        if (r8 >= 8) goto L10;
        if (r6 < (1 << (r8 * 8))) goto L10;
        throw new SerializationException("Number too large, " + r6 + " does not fit in " + r8 + " bytes");
    L10:
        if (r8 <= 0) goto L20;
        long r0 = ((long) (r8 - 1)) * 8;
        if (r0 < 64) goto L23;
        r5.write(0);     // Catch: IOException -> L17
    L16:
        r8 = r8 - 1;
        goto L10
    L23:
        r5.write((byte) ((r6 >> ((int) r0)) & 255));     // Catch: IOException -> L17
    L17:
        e = move-exception;
        throw new SerializationException(e);
    L20:
        return;
    L22:
        throw new SerializationException("Negative width: " + r8);
    }

    public static void writeVariableBytes(OutputStream r2, byte[] r3, int r4) throws SerializationException {
        writeNumber(r2, r3.length, r4);
        writeFixedBytes(r2, r3);
    }
}
