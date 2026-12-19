package com.yy.mediaframework.inteligence.framerate;

import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class AdjustFrameRateModify implements IFrameRateModify {
    public static final String TAG = "AdjustFrameRateModify";
    protected int mConfigCodeRate;
    protected int mConfigFrameRate;
    protected ResolutionModifyConfig mCurrentConfig;
    protected int mIdx;
    protected long mLastTimestampNanos;
    protected List<ResolutionModifyConfig> mModifyConfigList;
    protected int mNetworkCodeRate;
    protected float mNewFrameRate;
    protected long mStepNanos;

    static {
    }

    public AdjustFrameRateModify() {
    }

    protected ResolutionModifyConfig findConfigFromIdx(int r2) {
        return this.mModifyConfigList.get(r2);
    }

    protected ResolutionModifyConfig findConfigFromWH(int r4, int r5, int r6) {
        Iterator<ResolutionModifyConfig> r0 = this.mModifyConfigList.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        ResolutionModifyConfig r1 = r0.next();
        if (r4 != r1.width) goto L4;
        if (r5 != r1.height) goto L4;
        if (r6 < r1.minCodeRate) goto L4;
        if (r6 > r1.maxCodeRate) goto L4;
        return r1;
    L14:
        return null;
    }

    public int findConfigIdx(int r6, int r7, int r8) throws ResolutionModifyNotFoundException {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= this.mModifyConfigList.size()) goto L21;
        ResolutionModifyConfig r2 = this.mModifyConfigList.get(r1);
        if (r1 != 0) goto L11;
        if (r8 > r2.maxCodeRate) goto L11;
        return r1;
    L11:
        if (r8 <= r2.minCodeRate) goto L16;
        if (r8 > r2.maxCodeRate) goto L16;
        return r1;
    L16:
        if (r1 != (this.mModifyConfigList.size() - 1)) goto L20;
        if (r8 <= r2.maxCodeRate) goto L20;
        return r1;
    L20:
        r1 = r1 + 1;
        goto L4
    L21:
        YMFLog.info(this, "[Encoder ]", "findConfigIdx fail, width:" + r6 + ", height:" + r7 + ", codeRate:" + r8);
    L23:
        if (r0 >= this.mModifyConfigList.size()) goto L26;
        YMFLog.info(this, "[Encoder ]", "findConfigIdx fail, config part" + r0 + ":" + this.mModifyConfigList.get(r0).toString());
        r0 = r0 + 1;
        goto L23
    L26:
        throw new ResolutionModifyNotFoundException(r6, r7, r8);
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public float getLastFrameRate() {
        return this.mNewFrameRate;
    }

    public void init(int r5, int r6, int r7, int r8, List<ResolutionModifyConfig> r9) throws ResolutionModifyNotFoundException {
        this.mConfigFrameRate = r5;
        this.mConfigCodeRate = r6;
        this.mStepNanos = 1000000000 / ((long) r5);
        this.mModifyConfigList = r9;
        int r10 = findConfigIdx(r7, r8, r6);
        this.mIdx = r10;
        if (r10 < this.mModifyConfigList.size()) goto L5;
        this.mIdx = this.mModifyConfigList.size() - 1;
    L5:
        this.mCurrentConfig = findConfigFromIdx(this.mIdx);
        this.mLastTimestampNanos = -1;
        int r11 = 0;
        YMFLog.info(this, "[Encoder ]", "init ConfigFrameRate:%d ConfigCodeRate:%d idx:%d", new Object[]{Integer.valueOf(this.mConfigFrameRate), Integer.valueOf(this.mConfigCodeRate), Integer.valueOf(this.mIdx)});
    L7:
        if (r11 >= this.mModifyConfigList.size()) goto L9;
        YMFLog.info(this, "[Encoder ]", "init config.part" + r11 + ":" + this.mModifyConfigList.get(r11).toString());
        r11 = r11 + 1;
        goto L7
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public boolean onInterceptDoFrame(long r7) {
        long r8 = this.mStepNanos;
        long r0 = System.nanoTime();
        long r2 = this.mLastTimestampNanos;
        long r9 = r8 - (r0 - r2);
        if (r2 != (-1)) goto L5;
    L11:
        this.mLastTimestampNanos = System.nanoTime();
        return true;
    L5:
        if (r9 <= 0) goto L11;
        Thread.sleep(r9 / 1000000);     // Catch: InterruptedException -> L9
    L9:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "sleep exception:%s", new Object[]{e.toString()});
        goto L11
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentFrameRate(int r1) {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentResolution(int r3, int r4, int r5) {
        ResolutionModifyConfig r6 = findConfigFromWH(r3, r4, r5);
        if (r6 == null) goto L5;
        this.mCurrentConfig = r6;
    L5:
        YMFLog.info(this, "[Encoder ]", "publishCurrentResolution width:%d height:%d config:%s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), r6});
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishNetworkCodeRate(int r7) {
        this.mNetworkCodeRate = r7;
        ResolutionModifyConfig r1 = this.mCurrentConfig;
        int r2 = r1.minCodeRate;
        if (r7 >= r2) goto L5;
        int r3 = r2;
    L18:
        double r4 = ((double) (r3 - r2)) / ((double) (r1.maxCodeRate - r2));     // Catch: Exception -> L11
        int r5 = r1.maxFrameRate;     // Catch: Exception -> L11
        int r6 = r1.minFrameRate;     // Catch: Exception -> L11
        this.mNewFrameRate = ((r5 - r6) * ((float) r4)) + r6;     // Catch: Exception -> L11
    L14:
        if (this.mNewFrameRate >= 4.0f) goto L16;
        this.mNewFrameRate = 4.0f;
    L16:
        this.mStepNanos = (long) (1.0E9f / this.mNewFrameRate);
        VideoDataStat.getInstance().setDynamicEncodeFrameRate((long) this.mNewFrameRate);
        YMFLog.info(this, "[Encoder ]", "publishNetworkCodeRate NewFrameRate:%f networkCodeRate:%d mStepNanos:%d", new Object[]{Float.valueOf(this.mNewFrameRate), Integer.valueOf(r7), Long.valueOf(this.mStepNanos / 1000000)});
        return;
    L11:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "publishNetworkCodeRate exception:" + e.toString());
        goto L14
    L5:
        r3 = r1.maxCodeRate;
        if (r7 > r3) goto L18;
        r3 = r7;
        goto L18
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void release() {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void setLastFrameRate(float r6) {
        this.mNewFrameRate = r6;
        this.mStepNanos = (long) (1.0E9f / r6);
        YMFLog.info(this, "[Encoder ]", "setLastFrameRate NewFrameRate:%f  mStepNanos:%d", new Object[]{Float.valueOf(r6), Long.valueOf(this.mStepNanos / 1000000)});
    }
}
