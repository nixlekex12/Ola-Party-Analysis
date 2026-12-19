package com.yy.mediaframework.inteligence.coderate;

import android.os.Handler;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultCodeRateByFrame implements ICodeRateByFrame {
    protected int mConfigCodeRate;
    protected int mConfigFrameRate;
    protected int mCurrentCodeRate;
    protected int mCurrentCodeRatePerFrame;
    protected int mCurrentFrameRate;
    protected int mLastSuggestCodeRate;
    protected int mNotifyStep;
    protected float mRatio;
    protected int mSuggestCodeRate;

    public DefaultCodeRateByFrame() {
    }

    @Override // com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame
    public int getSuggestCodeRate() {
        return this.mSuggestCodeRate;
    }

    @Override // com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame
    public void init(int r4, int r5, int r6, Handler r7) {
        YMFLog.info(this, "[Encoder ]", "init coderate:%d, framerate:%d, notifystep:%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
        if (r7 == null) goto L12;
        if (r4 <= 0) goto L10;
        if (r5 <= 0) goto L10;
        if (r6 <= 0) goto L10;
        this.mConfigCodeRate = r4;
        this.mConfigFrameRate = r5;
        this.mNotifyStep = r6;
        this.mSuggestCodeRate = r4;
        this.mCurrentFrameRate = r5;
        this.mCurrentCodeRate = r4;
        this.mCurrentCodeRatePerFrame = r4 / r5;
        this.mLastSuggestCodeRate = r4;
        this.mRatio = 1.0f;
        return;
    L10:
        throw new RuntimeException("coderate/framerate/notifystep must not less than 0");
    L12:
        throw new RuntimeException("handler must not be null");
    }

    @Override // com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame
    public void publishCurrentFrameRate(int r9, int r10) {
        if (r9 > 0) goto L6;
        YMFLog.error(this, "[Encoder ]", "publish currentFrameRate less than 0");
        return;
    L6:
        this.mCurrentFrameRate = r9;
        this.mCurrentCodeRate = r10;
        int r1 = r10 / r9;
        this.mCurrentCodeRatePerFrame = r1;
        int r2 = this.mLastSuggestCodeRate / this.mConfigFrameRate;
        float r3 = r2 / r1;
        this.mRatio = r3;
        if (r3 <= 1.2d) goto L11;
        float r4 = 1.2f;
    L9:
        this.mRatio = r4;
    L13:
        YMFLog.info(this, "[Encoder ]", "Current SuggestCodeRate:%d LastSuggestCodeRate:%d currentCodeRate:%d currentFrameRate:%d lastSuggestCodeRatePerFrame:%d CurrentCodeRatePerFrame:%d ratio:%f", new Object[]{Integer.valueOf(this.mSuggestCodeRate), Integer.valueOf(this.mLastSuggestCodeRate), Integer.valueOf(r10), Integer.valueOf(r9), Integer.valueOf(r2), Integer.valueOf(this.mCurrentCodeRatePerFrame), Float.valueOf(this.mRatio)});
        this.mLastSuggestCodeRate = this.mSuggestCodeRate;
        return;
    L11:
        if (r3 >= 0.8d) goto L13;
        r4 = 0.8f;
        goto L9
    }

    @Override // com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame
    public void publishNetworkCodeRate(int r8) {
        YMFLog.info(this, "[Encoder ]", "Network notify CodeRate:%d CurrentCodeRate:%d suggestCodeRate:%d", new Object[]{Integer.valueOf(r8), Integer.valueOf(this.mCurrentCodeRate), Integer.valueOf(this.mSuggestCodeRate)});
        int r0 = this.mCurrentFrameRate;
        if (r0 <= 0) goto L19;
        int r5 = this.mConfigFrameRate;
        if (r5 <= 0) goto L19;
        if (r0 != r5) goto L10;
        YMFLog.info(null, "[Encoder ]", "Network current FrameRate equals to config FrameRate");
        this.mSuggestCodeRate = r8;
    L17:
        YMFLog.info(null, "[Encoder ]", "Network adjust CodeRate:%d ratio:%f", new Object[]{Integer.valueOf(this.mSuggestCodeRate), Float.valueOf(this.mRatio)});
        return;
    L10:
        int r9 = (int) (((r8 / r0) * r5) * this.mRatio);
        this.mSuggestCodeRate = r9;
        if (r9 > 0) goto L14;
        this.mSuggestCodeRate = 800000;
    L16:
        YMFLog.info(null, "[Encoder ]", "setNetworkBitrateSuggest do codeByFrame:" + this.mSuggestCodeRate);
        goto L17
    L14:
        if (r9 <= 2000000) goto L16;
        this.mSuggestCodeRate = 2000000;
    L19:
        YMFLog.warn(this, "[Encoder ]", "Error current:%d or config framerate:%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mConfigFrameRate)});
    }

    @Override // com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame
    public void release() {
        YMFLog.info(null, "[Encoder ]", "release");
    }
}
