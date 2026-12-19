package com.yy.transvod.player.mediacodec;

import android.graphics.SurfaceTexture;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AudioSendStamp;
import com.yy.transvod.player.common.MixAudioExtraInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaSample {
    public long afterDecodeTick;
    public long afterRenderTick;
    public int audioVolume;
    public long avDelta;
    public AVframe avFrame;
    public long beforeDecodeTick;
    public long beforeRenderTick;
    public long capStamp;
    public int codecType;
    public int decodeInBitrate;
    public int decodeInHeight;
    public int decodeInWidth;
    public long dts;
    public boolean firstFrameOfStream;
    public boolean firstVideoRenderFrame;
    public boolean ignoreJank;
    private long index;
    public MediaInfo info;
    private MediaInfo infoMark;
    public boolean isAudio;
    public boolean isLastVideoFrame;
    public boolean isMute;
    public boolean isSeekAccurteFlag;
    public boolean isSeekVideoFrameLoad;
    public boolean keyFrame;
    public ArrayList<MixAudioExtraInfo> mAudioExtraInfoList;
    public ArrayList<AudioSendStamp> mSendStampsList;
    public long pendingDecodeQueueStamp;
    public long pendingRenderQueueStamp;
    public long pts;
    public long recvStamp;
    public int renderType;
    public long seq;
    public SurfaceTexture surfaceTexture;
    public String tag;

    public MediaSample() {
        this.info = MediaInfo.alloc();
        this.seq = 0;
        this.dts = 0;
        this.pts = 0;
        this.audioVolume = 0;
        this.decodeInBitrate = 0;
        this.decodeInWidth = 0;
        this.decodeInHeight = 0;
        this.codecType = 0;
        this.renderType = 0;
        this.capStamp = 0;
        this.recvStamp = 0;
        this.pendingDecodeQueueStamp = 0;
        this.afterDecodeTick = 0;
        this.beforeDecodeTick = 0;
        this.pendingRenderQueueStamp = 0;
        this.afterRenderTick = 0;
        this.beforeRenderTick = 0;
        this.avDelta = 0;
        this.isLastVideoFrame = false;
        this.isSeekAccurteFlag = true;
        this.isSeekVideoFrameLoad = true;
        this.isMute = false;
        this.ignoreJank = false;
        this.mAudioExtraInfoList = null;
        this.mSendStampsList = null;
        this.index = 0;
        this.infoMark = null;
    }

    public static MediaSample alloc(long r1) {
        MediaSample r0 = new MediaSample();
        r0.index = r1;
        return r0.reset();
    }

    public void copyPerf(MediaSample r3) {
        this.isAudio = r3.isAudio;
        this.keyFrame = r3.keyFrame;
        this.firstFrameOfStream = r3.firstFrameOfStream;
        this.firstVideoRenderFrame = r3.firstVideoRenderFrame;
        this.seq = r3.seq;
        this.dts = r3.dts;
        this.pts = r3.pts;
        this.capStamp = r3.capStamp;
        this.recvStamp = r3.recvStamp;
        this.audioVolume = r3.audioVolume;
        this.decodeInBitrate = r3.decodeInBitrate;
        this.decodeInWidth = r3.decodeInWidth;
        this.decodeInHeight = r3.decodeInHeight;
        this.codecType = r3.codecType;
        this.renderType = r3.renderType;
        this.pendingDecodeQueueStamp = r3.pendingDecodeQueueStamp;
        this.beforeDecodeTick = r3.beforeDecodeTick;
        this.afterDecodeTick = r3.afterDecodeTick;
        this.pendingRenderQueueStamp = r3.pendingRenderQueueStamp;
        this.beforeRenderTick = r3.beforeRenderTick;
        this.afterRenderTick = r3.afterRenderTick;
        this.avDelta = r3.avDelta;
        this.isLastVideoFrame = r3.isLastVideoFrame;
        this.isSeekVideoFrameLoad = r3.isSeekVideoFrameLoad;
        this.isSeekAccurteFlag = r3.isSeekAccurteFlag;
        this.isMute = r3.isMute;
        this.ignoreJank = r3.ignoreJank;
        this.mAudioExtraInfoList = r3.mAudioExtraInfoList;
        this.mSendStampsList = r3.mSendStampsList;
        this.surfaceTexture = r3.surfaceTexture;
    }

    public MediaSample markInfo(MediaInfo r2) {
        this.infoMark = this.info;
        this.info = r2;
        return this;
    }

    public MediaSample reset() {
        this.info.reset();
        this.tag = null;
        this.keyFrame = false;
        AVframe r2 = this.avFrame;
        if (r2 == null) goto L5;
        r2.freeData();
        this.avFrame = null;
    L5:
        this.isAudio = false;
        this.keyFrame = false;
        this.firstFrameOfStream = false;
        this.firstVideoRenderFrame = false;
        this.capStamp = 0;
        this.recvStamp = 0;
        this.audioVolume = 0;
        this.decodeInBitrate = 0;
        this.decodeInWidth = 0;
        this.decodeInHeight = 0;
        this.codecType = 0;
        this.renderType = 0;
        this.seq = -1;
        this.pts = 0;
        this.dts = 0;
        this.pendingDecodeQueueStamp = 0;
        this.beforeDecodeTick = 0;
        this.afterDecodeTick = 0;
        this.pendingRenderQueueStamp = 0;
        this.beforeRenderTick = 0;
        this.afterRenderTick = 0;
        this.isLastVideoFrame = false;
        this.isSeekVideoFrameLoad = true;
        this.isSeekAccurteFlag = true;
        this.isMute = false;
        this.mAudioExtraInfoList = null;
        this.mSendStampsList = null;
        this.surfaceTexture = null;
        return this;
    }

    public MediaSample resetInfo() {
        this.info = this.infoMark;
        this.infoMark = null;
        return this;
    }
}
