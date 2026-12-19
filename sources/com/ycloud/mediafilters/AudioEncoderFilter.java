package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.process.b;
import com.ycloud.mediacodec.audiocodec.AudioEncodeListener;
import com.ycloud.mediacodec.audiocodec.AudioEncoder;
import com.ycloud.mediacodec.audiocodec.FFmpegAacEncoder;
import com.ycloud.mediarecord.audio.AudioRecordConstant;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class AudioEncoderFilter extends AbstractYYMediaFilter implements AudioEncodeListener {
    private int mAudioBitrate;
    private int mAudioChannels;
    AudioEncoder mAudioEncoder;
    private int mAudioSampleRate;
    AudioFilterContext mFilterContext;
    private boolean mHaveOutputFormat;
    AtomicBoolean mInited;
    private long mLastEncodedPts;
    private b mMediaListener;
    AtomicBoolean mRecording;
    private long mSamplesHaveReceived;

    public AudioEncoderFilter(AudioFilterContext r5) {
        this.mInited = new AtomicBoolean(false);
        this.mRecording = new AtomicBoolean(false);
        this.mAudioBitrate = 64000;
        this.mAudioChannels = AudioRecordConstant.CHANNELS;
        this.mAudioSampleRate = AudioRecordConstant.SAMPLE_RATE;
        this.mSamplesHaveReceived = 0;
        this.mLastEncodedPts = 0;
        this.mHaveOutputFormat = false;
        this.mMediaListener = null;
        this.mFilterContext = r5;
    }

    @TargetApi(16)
    private MediaFormat getAudioFormat() {
        MediaFormat r0 = MediaFormat.createAudioFormat("audio/mp4a-latm", this.mAudioSampleRate, this.mAudioChannels);
        r0.setInteger("aac-profile", 2);
        r0.setInteger("bitrate", this.mAudioBitrate);
        if (this.mAudioChannels != 1) goto L6;
        r0.setInteger("channel-mask", 16);
        r0.setInteger("channel-count", 1);
    L6:
        if (this.mAudioChannels != 2) goto L8;
        r0.setInteger("channel-mask", 12);
        r0.setInteger("channel-count", 2);
    L8:
        return r0;
    }

    private synchronized boolean initAudioEncoder(boolean r4) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.mAudioEncoder != null) goto L6;
        FFmpegAacEncoder r0 = new FFmpegAacEncoder(getAudioFormat());     // Catch: Throwable -> L18
        this.mAudioEncoder = r0;     // Catch: Throwable -> L18
        r0.setEncodeListener(this);     // Catch: Throwable -> L18
    L6:
        if (r4 == false) goto L16;
        this.mAudioEncoder.init();     // Catch: Exception -> L10 Throwable -> L18
        this.mHaveOutputFormat = false;     // Catch: Exception -> L10 Throwable -> L18
    L10:
        e = move-exception;
        c.j(this, " init hard audio encoder error: " + e.toString());     // Catch: Throwable -> L18
        if (switchEncoder() == true) goto L16;
        return false;
    L16:
        monitor-exit(this);
        return true;
    }

    private boolean switchEncoder() {
        this.mAudioEncoder.releaseEncoder();
        FFmpegAacEncoder r0 = new FFmpegAacEncoder(getAudioFormat());
        this.mAudioEncoder = r0;
        r0.setEncodeListener(this);
        this.mAudioEncoder.init();     // Catch: Exception -> L6
        return true;
    L6:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        if (this.mInited.getAndSet(false) == true) goto L5;
        return;
    L5:
        c.j(this, "AudioEncoderFilter deinit begin.........");
        AudioEncoder r0 = this.mAudioEncoder;
        if (r0 == null) goto L8;
        r0.releaseEncoder();
        this.mAudioEncoder = null;
    L8:
        c.j(this, "AudioEncoderFilter deinit end.........");
    }

    public void init() {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "AudioEncoderFilter is initialized already, so just return");
        return;
    L6:
        initAudioEncoder(false);
        c.j(this, "AudioEncoderFilter init success!!!");
        this.mInited.set(true);
    }

    public void init(int r3, int r4) {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "AudioEncoderFilter is initialized already, so just return");
        return;
    L6:
        this.mAudioChannels = r4;
        this.mAudioSampleRate = r3;
        initAudioEncoder(false);
        c.j(this, "AudioEncoderFilter init success samplerate:" + r3 + ", channels:" + r4);
        this.mInited.set(true);
    }

    public boolean isRecording() {
        return this.mRecording.get();
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncodeListener
    @TargetApi(16)
    public void onEncodeOutputBuffer(ByteBuffer r4, MediaCodec.BufferInfo r5, long r6, MediaFormat r8) {
        if (this.mLastEncodedPts <= r6) goto L5;
        return;
    L5:
        this.mLastEncodedPts = r6;
        YYMediaSample r0 = this.mFilterContext.getAllocator().alloc();
        r0.mSampleType = SampleType.AUDIO;
        r0.mDataByteBuffer = r4;
        r0.mBufferOffset = r5.offset;
        r0.mBufferSize = r5.size;
        r0.mBufferFlag = r5.flags;
        r0.mMediaFormat = r8;
        r0.mAndoridPtsNanos = r6 * 1000;
        r0.mYYPtsMillions = r6 / 1000;
        r0.mDtsMillions = 0;
        deliverToDownStream(r0);
        r0.decRef();
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncodeListener
    public void onEncoderFormatChanged(MediaFormat r3) {
        if (this.mHaveOutputFormat == true) goto L6;
        YYMediaSample r0 = this.mFilterContext.getAllocator().alloc();
        r0.mSampleType = SampleType.AUDIO;
        r0.mMediaFormat = r3;
        deliverToDownStream(r0);
        r0.decRef();
        this.mHaveOutputFormat = true;
        return;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncodeListener
    public void onEndOfInputStream() {
        c.j(this, "[Encoder]AudioEncoderFilter onEndOfInputStream");
        YYMediaSample r0 = this.mFilterContext.getAllocator().alloc();
        r0.mSampleType = SampleType.AUDIO;
        r0.mEndOfStream = true;
        r0.mBufferFlag |= 4;
        deliverToDownStream(r0);
        r0.decRef();
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncodeListener
    public void onError(int r3, String r4) {
        c.e(this, "[Encoder]AudioEncoderFilter error: " + r4);
        b r0 = this.mMediaListener;
        if (r0 == null) goto L6;
        r0.onError(r3, r4);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r5, Object r6) {
        if (r5.mSampleType == SampleType.AUDIO) goto L5;
    L21:
        return false;
    L5:
        if (this.mRecording.get() == false) goto L21;
        if (r5.mDeliverToEncoder == false) goto L21;
        r5.mAndoridPtsNanos = (long) (((this.mSamplesHaveReceived / this.mAudioChannels) / this.mAudioSampleRate) * 1.0E9f);
        this.mAudioEncoder.pushToEncoder(r5);     // Catch: Exception -> L11
    L20:
        this.mSamplesHaveReceived += (long) (r5.mBufferSize / 2);
    L11:
        e = move-exception;
        c.j(this, " mAudioEncoder push to encoder error " + e.toString());
        if (switchEncoder() == true) goto L24;
        onError(-19, "audio hard encode failed!");
        return false;
    L24:
        this.mAudioEncoder.pushToEncoder(r5);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L20
    }

    public void setMediaListener(b r1) {
        this.mMediaListener = r1;
    }

    public boolean startAudioEncode() {
        if (this.mInited.get() == true) goto L5;
    L11:
        return false;
    L5:
        if (this.mAudioEncoder == null) goto L11;
        if (initAudioEncoder(true) == true) goto L9;
        return false;
    L9:
        this.mRecording.set(true);
        this.mSamplesHaveReceived = 0;
        this.mLastEncodedPts = 0;
        c.j(this, "AudioEncoderFilter startAudioEncode!!!");
        return true;
    }

    public void stopAudioEncode(boolean r3) {
        if (this.mInited.get() == true) goto L5;
    L9:
        this.mRecording.set(false);
        if (r3 == true) goto L12;
        initAudioEncoder(true);
    L12:
        c.j(this, "AudioEncoderFilter stopAudioEncode!!!");
        return;
    L5:
        if (this.mAudioEncoder == null) goto L9;
        if (this.mRecording.get() == false) goto L9;
        this.mAudioEncoder.stopAudioRecord();
        this.mAudioEncoder = null;
        goto L9
    }
}
