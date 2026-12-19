package com.ycloud.mediacodec.utils;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AvcCsdUtils {
    private static final byte[] AVC_START_CODE_3 = null;
    private static final byte[] AVC_START_CODE_4 = null;

    static {
        AVC_START_CODE_3 = new byte[]{0, 0, 1};
        AVC_START_CODE_4 = new byte[]{0, 0, 0, 1};
    }

    private AvcCsdUtils() {
        throw new RuntimeException();
    }

    @TargetApi(16)
    public static ByteBuffer getSpsBuffer(MediaFormat r2) {
        ByteBuffer r3 = r2.getByteBuffer("csd-0").asReadOnlyBuffer();
        ByteBuffer r0 = ByteBuffer.allocate(r3.limit()).order(r3.order());
        r0.put(r3);
        r0.flip();
        skipStartCode(r0);
        byte r4 = r0.get();
        if (r4 == 103) goto L12;
        if (r4 == 39) goto L12;
        if (r4 == 71) goto L12;
        throw new IllegalStateException("Got non SPS NAL data.");
    L12:
        return r0.slice();
    }

    private static void skipStartCode(ByteBuffer r3) {
        byte[] r1 = new byte[3];
        r3.get(r1);
        if (Arrays.equals(r1, AVC_START_CODE_3) == false) goto L5;
        return;
    L5:
        byte[] r2 = Arrays.copyOf(r1, 4);
        r2[3] = r3.get();
        if (Arrays.equals(r2, AVC_START_CODE_4) == false) goto L9;
        return;
    L9:
        throw new IllegalStateException("AVC NAL start code does not found in csd.");
    }
}
