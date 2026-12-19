package com.yy.mediaframework.filters;

import com.yy.mediaframework.IEncoderListener;
import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.CommonUtil;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class YMFLowStreamEncoderFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mContext;
    private List<VideoEncoderConfig> mEncoderConfigs;
    private IEncoderListener mEncoderListener;
    private List<X264SoftEncoderFilter> mEncoders;
    private ILiveSession mSession;
    private List<TransmitUploadFilter> mUploadFilters;

    public YMFLowStreamEncoderFilter(VideoLiveFilterContext r1, ILiveSession r2) {
        this.mSession = r2;
        this.mContext = r1;
        this.mEncoders = new LinkedList();
        this.mUploadFilters = new LinkedList();
        this.mEncoderConfigs = new LinkedList();
    }

    private VideoEncoderConfig assign(YMFLowStreamEncoderConfig r3) {
        VideoEncoderConfig r0 = new VideoEncoderConfig();
        r0.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r0.mEncodeWidth = r3.mEncodeWidth;
        r0.mEncodeHeight = r3.mEncodeHeight;
        r0.mBitRate = r3.mCodeRate;
        r0.mFrameRate = r3.mFrameRate;
        r0.mEncodeParameter = r3.mEncodeParam;
        r0.mLowDelay = this.mContext.isLowDelayMode();
        r0.mMaxBitRate = r3.mMaxCodeRate;
        return r0;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        r4.addRef();
        int r1 = 0;
    L4:
        if (r1 >= this.mEncoders.size()) goto L6;
        this.mEncoders.get(r1).processMediaSample(r4, r5);
        r1 = r1 + 1;
        goto L4
    L6:
        r4.decRef();
        return false;
    }

    public void requestSyncFrame() {
        int r0 = 0;
    L4:
        if (r0 >= this.mEncoders.size()) goto L6;
        this.mEncoders.get(r0).requestSyncFrame();
        r0 = r0 + 1;
        goto L4
    }

    public void setEncoderListener(IEncoderListener r1) {
        this.mEncoderListener = r1;
    }

    public boolean startEncode() {
        if (this.mContext.isLowStreamEncoderEnable() == true) goto L5;
        return true;
    L5:
        List<YMFLowStreamEncoderConfig> r0 = this.mContext.getLowStreamEncoderConfigs();
        int r3 = 0;
    L7:
        if (r3 >= r0.size()) goto L13;
        X264SoftEncoderFilter r4 = new X264SoftEncoderFilter(this.mContext);
        YMFLowStreamEncoderConfig r5 = r0.get(r3);
        VideoEncoderConfig r6 = assign(r5);
        r6.mLowDelay = this.mContext.getVideoEncoderConfig().mLowDelay;
        r4.setStreamId(r5.mConfigId);
        r4.setEncoderListener(this.mEncoderListener);
        if (r4.startEncode(r6) == false) goto L10;
        TransmitUploadFilter r7 = new TransmitUploadFilter(this.mContext, this.mEncoderListener);
        r4.addDownStream(r7);
        this.mEncoders.add(r4);
        this.mEncoderConfigs.add(r6);
        this.mUploadFilters.add(r7);
        r3 = r3 + 1;
        goto L7
    L10:
        r4.stopEncode();
        return false;
    L13:
        YMFLiveStatisticManager.getInstance().setVideoEncodeTypeId(1, CommonUtil.wrapperHiidoEncodeId(VideoEncoderType.SOFT_ENCODER_X264));
        YMFLiveStatisticManager.getInstance().setVideoEncodeWidth(1, r0.get(0).mEncodeWidth);
        YMFLiveStatisticManager.getInstance().setVideoEncodeHeight(1, r0.get(0).mEncodeHeight);
        YMFLiveStatisticManager.getInstance().setVideoDesiredEncodeBitrate(1, r0.get(0).mCodeRate);
        YMFLiveStatisticManager.getInstance().setVideoEncodeDesiredFps(1, r0.get(0).mFrameRate);
        return true;
    }

    public void stopEncoder() {
        int r0 = 0;
    L4:
        if (r0 >= this.mEncoders.size()) goto L6;
        this.mEncoders.get(r0).stopEncode();
        r0 = r0 + 1;
        goto L4
    L6:
        this.mEncoders.clear();
        this.mEncoderConfigs.clear();
        this.mUploadFilters.clear();
    }
}
