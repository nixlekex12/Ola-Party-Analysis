package com.google.firebase.installations;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class RandomFidGenerator {
    private static final byte FID_4BIT_PREFIX = 0;
    private static final byte REMOVE_PREFIX_MASK = 0;

    static {
        FID_4BIT_PREFIX = Byte.parseByte("01110000", 2);
        REMOVE_PREFIX_MASK = Byte.parseByte("00001111", 2);
    }

    public RandomFidGenerator() {
    }

    private static String encodeFidBase64UrlSafe(byte[] r2) {
        return new String(Base64.encode(r2, 11), Charset.defaultCharset()).substring(0, 22);
    }

    private static byte[] getBytesFromUUID(UUID r2, byte[] r3) {
        ByteBuffer r4 = ByteBuffer.wrap(r3);
        r4.putLong(r2.getMostSignificantBits());
        r4.putLong(r2.getLeastSignificantBits());
        return r4.array();
    }

    @NonNull
    public String createRandomFid() {
        byte[] r0 = getBytesFromUUID(UUID.randomUUID(), new byte[17]);
        byte r2 = r0[0];
        r0[16] = r2;
        r0[0] = (byte) ((r2 & REMOVE_PREFIX_MASK) | FID_4BIT_PREFIX);
        return encodeFidBase64UrlSafe(r0);
    }
}
