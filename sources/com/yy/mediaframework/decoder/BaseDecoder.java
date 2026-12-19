package com.yy.mediaframework.decoder;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseDecoder {
    protected String IllegalStateExceptionTAG;
    protected String mCodecName;
    protected String mCodecType;
    protected int mDecodeHeight;
    DecodeVideoConfig mDecodeVideoConfig;
    protected int mDecodeWidth;

    protected BaseDecoder(@NonNull int r2, @NonNull int r3, @NonNull String r4, @NonNull String r5) {
        this.IllegalStateExceptionTAG = getClass().getSimpleName();
        this.mDecodeWidth = r2;
        this.mDecodeHeight = r3;
        this.mCodecName = r4;
        this.mCodecType = r5;
    }

    protected static boolean isCodecAvailable(String r0) {
        return !TextUtils.isEmpty(r0);
    }

    public abstract long drainDecoder(@NonNull DecodeVideoSample r1);

    public abstract long drainDecoder(@NonNull byte[] r1, int r2, boolean r3, long r4);

    public abstract int initDecoder(DecodeVideoConfig r1);

    public abstract void release();
}
