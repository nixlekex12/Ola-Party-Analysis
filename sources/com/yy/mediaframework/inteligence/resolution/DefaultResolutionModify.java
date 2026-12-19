package com.yy.mediaframework.inteligence.resolution;

import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultResolutionModify implements IResolutionModify {
    public static final String TAG = "DefaultResolutionModify";
    protected int mConfigCodeRate;
    protected int mConfigFrameRate;
    protected int mCurrentFrameRate;
    protected int mIdx;
    protected long mLastTimestampNanos;
    protected List<ResolutionModifyConfig> mModifyConfigList;
    protected int mNetworkCodeRate;
    protected long mResolutionChangeInterval;
    protected ResolutionModifyListener mResolutionModifyListener;

    static {
    }

    public DefaultResolutionModify() {
        this.mResolutionChangeInterval = 10000000000L;
    }

    protected int findBestConfigIdx(int r2, boolean r3, int r4) {
        if (r3 == false) goto L20;
        if (r4 >= (this.mModifyConfigList.size() - 2)) goto L16;
        int r5 = r4 + 1;
    L8:
        if (r5 >= this.mModifyConfigList.size()) goto L14;
        if (r2 <= this.mModifyConfigList.get(r5).maxCodeRate) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return r5;
    L14:
        return this.mModifyConfigList.size() - 1;
    L16:
        if (r4 == (this.mModifyConfigList.size() - 2)) goto L18;
        return r4;
    L18:
        return r4 + 1;
    L20:
        if (r4 <= 1) goto L27;
        int r6 = r4 - 1;
    L22:
        if (r6 < 0) goto L27;
        if (r2 >= this.mModifyConfigList.get(r6).minCodeRate) goto L25;
        r6 = r6 - 1;
        goto L22
    L25:
        return r6;
    L27:
        return 0;
    }

    protected ResolutionModifyConfig findConfigFromIdx(int r2) {
        return this.mModifyConfigList.get(r2);
    }

    protected int findConfigIdx(int r6, int r7, int r8) throws ResolutionModifyNotFoundException {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= this.mModifyConfigList.size()) goto L21;
        ResolutionModifyConfig r2 = this.mModifyConfigList.get(r1);
        if (r1 != 0) goto L11;
        if (r8 > r2.minCodeRate) goto L11;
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

    public long getLastTimestampNanos() {
        return this.mLastTimestampNanos;
    }

    public void init(int r1, int r2, int r3, int r4, int r5, List<ResolutionModifyConfig> r6, ResolutionModifyListener r7) throws ResolutionModifyNotFoundException {
        this.mConfigFrameRate = r1;
        this.mConfigCodeRate = r2;
        this.mCurrentFrameRate = 0;
        this.mModifyConfigList = r6;
        this.mIdx = findConfigIdx(r3, r4, r2);
        this.mLastTimestampNanos = System.nanoTime();
        this.mResolutionModifyListener = r7;
        this.mResolutionChangeInterval = ((long) r5) * 1000000000;
        YMFLog.info(this, "[Encoder ]", "init cfr:%d ccr:%d idx:%d interval:%d config:%s", new Object[]{Integer.valueOf(this.mConfigFrameRate), Integer.valueOf(this.mConfigCodeRate), Integer.valueOf(this.mIdx), Long.valueOf(this.mResolutionChangeInterval), Arrays.toString(this.mModifyConfigList.toArray())});
    }

    protected void notifyToListener(int r10, int r11) {
        ResolutionModifyConfig r0 = findConfigFromIdx(r10);
        if (r0 != null) goto L5;
        YMFLog.warn(this, "[Encoder ]", "cannot find config idx:%d", new Object[]{Integer.valueOf(r10)});
    L12:
        this.mLastTimestampNanos = System.nanoTime();
        return;
    L5:
        YMFLog.info(this, "[Encoder ]", "notify to modify resolution idx:" + r10 + " config:" + r0.toString());
        ResolutionModifyListener r2 = this.mResolutionModifyListener;
        if (r2 == null) goto L12;
        int r3 = r0.width;
        int r4 = r0.height;
        int r5 = r0.maxFrameRate;
        String r6 = r0.encoderParams;
        VideoEncoderType r7 = r0.videoEncoderType;
        if (r7 == VideoEncoderType.SOFT_ENCODER_X264) goto L11;
        r11 = r0.maxCodeRate;
    L11:
        r2.onReceiveSuggestResolution(r3, r4, r5, r6, r7, r11);
        goto L12
    }

    @Override // com.yy.mediaframework.inteligence.resolution.IResolutionModify
    public void publishCurrentFrameRate(int r1) {
        this.mCurrentFrameRate = r1;
    }

    @Override // com.yy.mediaframework.inteligence.resolution.IResolutionModify
    public void publishNetworkCodeRate(int r10) {
        this.mNetworkCodeRate = r10;
        if (this.mIdx < this.mModifyConfigList.size()) goto L6;
        YMFLog.info(this, "[Encoder ]", "publishNetworkCodeRate index error, index:" + this.mIdx + ", size:" + this.mModifyConfigList.size());
        return;
    L6:
        ResolutionModifyConfig r11 = findConfigFromIdx(this.mIdx);
        YMFLog.info(this, "[Encoder ]", "publishNetworkCodeRate config min:" + r11.minCodeRate + ", max:" + r11.maxCodeRate + ", current:" + this.mNetworkCodeRate);
        int r0 = this.mNetworkCodeRate;
        if (r0 >= r11.minCodeRate) goto L14;
        if ((System.nanoTime() - this.mLastTimestampNanos) <= this.mResolutionChangeInterval) goto L22;
        int r12 = this.mIdx;
        int r1 = findBestConfigIdx(this.mNetworkCodeRate, false, r12);
        this.mIdx = r1;
        if (r1 == r12) goto L23;
        notifyToListener(r1, this.mNetworkCodeRate);
        StringBuilder r2 = new StringBuilder();
    L20:
        r2.append("publishNetworkCodeRate config index change:");
        r2.append(r12);
        r2.append(" -> ");
        r2.append(this.mIdx);
        YMFLog.info(this, "[Encoder ]", r2.toString());
        return;
    L23:
        return;
    L22:
        return;
    L14:
        if (r0 > r11.maxCodeRate) goto L16;
        return;
    L16:
        if ((System.nanoTime() - this.mLastTimestampNanos) <= this.mResolutionChangeInterval) goto L25;
        r12 = this.mIdx;
        int r3 = findBestConfigIdx(this.mNetworkCodeRate, true, r12);
        this.mIdx = r3;
        if (r3 == r12) goto L26;
        notifyToListener(r3, this.mNetworkCodeRate);
        r2 = new StringBuilder();
        goto L20
    L26:
        return;
    }

    @Override // com.yy.mediaframework.inteligence.resolution.IResolutionModify
    public void release() {
        this.mResolutionModifyListener = null;
    }

    public void setLastTimestampNanos() {
        this.mLastTimestampNanos = System.nanoTime();
    }
}
