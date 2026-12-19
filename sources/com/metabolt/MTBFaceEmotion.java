package com.metabolt;

import com.metabolt.impl.MTBTrackEngineImpl;
import com.metabolt.utils.ByteUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class MTBFaceEmotion {
    public byte[] mBs53Data;
    public long mFrameTs;
    public float[] mHeadPose;
    public float[] mNeckPose;
    private boolean mResetFlag;
    private byte[] mSerializeBin;
    public long mVenusTs;
    public final byte mVersion;

    public MTBFaceEmotion() {
        this.mVersion = 1;
    }

    public boolean isReset() {
        return this.mResetFlag;
    }

    public void resetFaceEmotion() {
        this.mResetFlag = true;
        this.mSerializeBin = MTBTrackEngineImpl.getResetBuffer();
        this.mBs53Data = null;
        this.mHeadPose = null;
    }

    public byte[] serializeToBin() {
        if (this.mResetFlag == true) goto L5;
        byte[] r0 = this.mSerializeBin;
        if (r0 == null) goto L9;
        return r0;
    L9:
        byte[] r1 = this.mBs53Data;
        if (r1 == null) goto L39;
        if (r1.length <= 0) goto L39;
        int r2 = r1.length + 1;
        float[] r3 = this.mHeadPose;
        if (r3 != null) goto L16;
    L18:
        float[] r4 = this.mNeckPose;
        if (r4 != null) goto L21;
    L23:
        ByteBuffer r5 = ByteBuffer.allocate(r2);
        r5.put((byte) 1);
        r5.put(this.mBs53Data);
        float[] r6 = this.mHeadPose;
        int r7 = 0;
        if (r6 != null) goto L26;
    L30:
        float[] r8 = this.mNeckPose;
        if (r8 != null) goto L33;
    L37:
        r5.rewind();
        this.mSerializeBin = r5.array();
        goto L39
    L33:
        if (r8.length <= 0) goto L37;
        int r9 = r8.length;
    L35:
        if (r7 >= r9) goto L37;
        float r10 = r8[r7];
        ByteUtil.fourBytesToFloat(r5, r5.position(), r10);
        r7 = r7 + 1;
        goto L35
    L26:
        if (r6.length <= 0) goto L30;
        int r11 = r6.length;
        int r12 = 0;
    L28:
        if (r12 >= r11) goto L30;
        float r13 = r6[r12];
        ByteUtil.fourBytesToFloat(r5, r5.position(), r13);
        r12 = r12 + 1;
        goto L28
    L21:
        if (r4.length <= 0) goto L23;
        r2 = r2 + (r4.length * 4);
        goto L23
    L16:
        if (r3.length <= 0) goto L18;
        r2 = r2 + (r3.length * 4);
    L39:
        return this.mSerializeBin;
    L5:
        return MTBTrackEngineImpl.getResetBuffer();
    }

    public int unserializeFromBin(byte[] r4) {
        if (r4 != null) goto L5;
        return -2;
    L5:
        this.mSerializeBin = r4;
        int r0 = r4.length;
        if (r0 < 1) goto L12;
        if (r4[0] != 0) goto L12;
        resetFaceEmotion();
        return 0;
    L12:
        if (r0 >= 54) goto L15;
        return -30;
    L15:
        return 0;
    }
}
