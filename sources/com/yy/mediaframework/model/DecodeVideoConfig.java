package com.yy.mediaframework.model;

import android.view.Surface;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class DecodeVideoConfig {
    public static final byte[] header = null;
    public int height;
    public String mCodecName;
    public String mCodecType;
    public Surface mRenderSurface;
    public byte[] pps;
    public byte[] sps;
    public byte[] spspps;
    public long streamId;
    public int width;

    static {
        header = new byte[]{0, 0, 0, 1};
    }

    public DecodeVideoConfig() {
        this.streamId = 1;
        this.mCodecName = "";
        this.mCodecType = "";
    }

    private static String byte2hex(byte[] r5) {
        String r0 = "";
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L9;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L8;
        r2 = "0" + r2;
    L8:
        r0 = r0 + " " + r2;
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    public void assign(DecodeVideoConfig r3) {
        this.width = r3.width;
        this.height = r3.height;
        this.streamId = r3.streamId;
        this.sps = r3.sps;
        this.pps = r3.pps;
        this.spspps = r3.spspps;
        this.mCodecName = r3.mCodecName;
        this.mCodecType = r3.mCodecType;
        this.mRenderSurface = r3.mRenderSurface;
    }

    public int byteArrayToInt(byte[] r3) {
        int r0 = r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r0;
    }

    public boolean equals(DecodeVideoConfig r6) {
        if (r6.streamId == this.streamId) goto L5;
    L7:
        return false;
    L5:
        if (Arrays.equals(this.spspps, r6.spspps) == false) goto L7;
        return true;
    }

    public boolean equals(Object r1) {
        return super.equals(r1);
    }

    public int getSpsLenght(byte[] r3) {
        int r0 = r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r0;
    }

    public void parseOutdoorSpsPps() {
        byte[] r0 = this.sps;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.pps == null) goto L10;
        byte[] r1 = new byte[r0.length + 4];
        byte[] r2 = header;
        System.arraycopy(r2, 0, r1, 0, 4);
        byte[] r4 = this.sps;
        System.arraycopy(r4, 0, r1, 4, r4.length);
        this.sps = r1;
        byte[] r3 = new byte[this.pps.length + 4];
        System.arraycopy(r2, 0, r3, 0, 4);
        byte[] r5 = this.pps;
        System.arraycopy(r5, 0, r3, 4, r5.length);
        this.pps = r3;
        return;
    }

    public void parseSpsPps() {
        byte[] r0 = this.spspps;
        if (r0 != null) goto L5;
    L9:
        YMFLog.info(this, "[Decoder ]", "got invalid spspps data.");
        return;
    L5:
        if (r0.length <= 0) goto L9;
        byte[] r2 = new byte[2];
        System.arraycopy(r0, 6, r2, 0, 2);
        int r1 = getSpsLenght(r2);
        byte[] r3 = new byte[r1 + 4];
        this.sps = r3;
        byte[] r4 = header;
        System.arraycopy(r4, 0, r3, 0, 4);
        System.arraycopy(this.spspps, 8, this.sps, 4, r1);
        byte[] r5 = new byte[2];
        int r6 = r1 + 8;
        System.arraycopy(this.spspps, r6 + 1, r5, 0, 2);
        int r7 = getSpsLenght(r5);
        byte[] r8 = new byte[r7 + 4];
        this.pps = r8;
        System.arraycopy(r4, 0, r8, 0, 4);
        System.arraycopy(this.spspps, r6 + 3, this.pps, 4, r7);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "DecodeVideoConfig: width = %d, height = %d\nsps= %s, \npps = %s", new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), byte2hex(this.sps), byte2hex(this.pps)});
    }
}
