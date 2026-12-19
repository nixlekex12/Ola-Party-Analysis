package com.ycloud.mediacodec.format;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.ycloud.api.config.i;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediarecord.utils.MediaUtils;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaFormatStrategy implements IMediaFormatStrategy {
    private int mAudioBitrate;
    private int mAudioSampleRate;
    private int mFrameRate;
    private int mGopSize;
    VideoEncoderConfig mVideoEncoderConfig;

    public MediaFormatStrategy() {
        this.mAudioBitrate = 64000;
        this.mAudioSampleRate = 44100;
        this.mGopSize = 1;
        this.mFrameRate = 30;
        VideoEncoderConfig r0 = new VideoEncoderConfig();
        this.mVideoEncoderConfig = r0;
        r0.mEncodeParameter = i.d().c();
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public MediaFormat createAudioOutputFormat(MediaFormat r3) {
        int r4 = r3.getInteger("channel-count");
        MediaFormat r5 = MediaUtils.createAacFormat(this.mAudioSampleRate, r4);
        r5.setInteger("aac-profile", 2);
        r5.setInteger("bitrate", this.mAudioBitrate);
        return r5;
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public MediaFormat createVideoOutputFormat(MediaFormat r2) {
        return YYMediaFormatStrategy.getVideoFormatForEncoder(this.mVideoEncoderConfig, "video/avc");
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public void setBitrate(int r2) {
        this.mVideoEncoderConfig.setBitRate(r2);
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public void setDemension(int r2, int r3) {
        this.mVideoEncoderConfig.setEncodeSize(r2, r3);
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public void setFrameRate(int r2) {
        this.mVideoEncoderConfig.setFrameRate(r2);
    }

    @Override // com.ycloud.mediacodec.format.IMediaFormatStrategy
    public void setGopSize(int r2) {
        this.mVideoEncoderConfig.setGopSize(r2);
    }
}
