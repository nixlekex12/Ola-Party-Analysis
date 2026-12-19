package com.metabolt;

import android.util.Base64;
import com.metabolt.impl.MTBTrackEngineImpl;

/* JADX INFO: loaded from: classes4.dex */
public class MTBMusicBeatInfo {
    public String mBeatInfoBase64Str;
    private boolean mResetFlag;
    public byte[] mSerializeBin;

    public MTBMusicBeatInfo() {
    }

    public boolean isReset() {
        return this.mResetFlag;
    }

    public void resetMusicBeatInfo() {
        this.mResetFlag = true;
        this.mBeatInfoBase64Str = MTBTrackEngineImpl.getResetString();
    }

    public byte[] serializeToBin() {
        if (this.mResetFlag == true) goto L5;
        byte[] r0 = this.mSerializeBin;
        if (r0 == null) goto L9;
        return r0;
    L9:
        String r1 = this.mBeatInfoBase64Str;
        if (r1 != null) goto L12;
        return null;
    L12:
        return Base64.decode(r1, 2);
    L5:
        return MTBTrackEngineImpl.getResetBuffer();
    }

    public int unserializeFromBin(byte[] r4) {
        if (r4 != null) goto L6;
        return -2;
    L6:
        if (r4.length >= 1) goto L8;
    L11:
        this.mSerializeBin = r4;
        return 0;
    L8:
        if (r4[0] != 0) goto L11;
        resetMusicBeatInfo();
        return 0;
    }
}
