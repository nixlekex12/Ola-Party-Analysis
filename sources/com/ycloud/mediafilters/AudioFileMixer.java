package com.ycloud.mediafilters;

import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.process.b;
import com.ycloud.audio.a;
import com.ycloud.audio.g;
import com.ycloud.audio.m;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class AudioFileMixer {
    private a aacFileWriter;
    private AudioEncoderFilter mAudioEncoderFilter;
    AudioFilterContext mAudioFilterContext;
    String mBgmMusicPath;
    float mBgmVolume;
    String mCacheDir;
    private int mDebugCnt;
    double mDuration;
    LinkedBlockingQueue<byte[]> mEncodedFrame;
    private EncodedFrameReceiver mEncodedFrameReceiver;
    private Object mFinishLock;
    InterLeaveSyncer.InterleaveStreamChecker mInterleaveChecker;
    private boolean mIsFinish;
    String mMagicAudioPath;
    MediaFormat mMediaFormat;
    private b mMediaListener;
    MediaMuxerFilter mMediaMuxFilter;
    MixedAudioDataManagerFilter mMusicDataManagerFilter;
    String mPureAudioPath;
    private boolean mStoped;
    float mVideoVolume;

    /* JADX INFO: renamed from: com.ycloud.mediafilters.AudioFileMixer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class EncodedFrameReceiver extends AbstractYYMediaFilter {
        final /* synthetic */ AudioFileMixer this$0;

        private EncodedFrameReceiver(AudioFileMixer r1) {
            this.this$0 = r1;
        }

        /* synthetic */ EncodedFrameReceiver(AudioFileMixer r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
        public boolean processMediaSample(YYMediaSample r2, Object r3) {
            if (r2.mDataByteBuffer != null) goto L5;
            AudioFileMixer r4 = this.this$0;
            r4.mMediaFormat = r2.mMediaFormat;
            c.b(this, "[audio] AudioFileMixer recv audio encode fomart data!!");
        L5:
            AudioFileMixer r5 = this.this$0;
            if (r5.mMediaMuxFilter != null) goto L8;
            return true;
        L8:
            if ((AudioFileMixer.access$108(r5) % 50) != 0) goto L10;
            c.b(this, "[audio] AudioFileMixer recv audio encode data");
        L10:
            this.this$0.mMediaMuxFilter.processMediaSample(r2, this);
            return true;
        }
    }

    public AudioFileMixer(String r4, AudioFilterContext r5) {
        this.mBgmVolume = 1.0f;
        this.mVideoVolume = 1.0f;
        this.mEncodedFrame = new LinkedBlockingQueue();
        this.mMediaMuxFilter = null;
        this.mInterleaveChecker = null;
        this.mMusicDataManagerFilter = new MixedAudioDataManagerFilter();
        this.mFinishLock = new Object();
        this.mIsFinish = false;
        this.mAudioEncoderFilter = null;
        this.mEncodedFrameReceiver = new EncodedFrameReceiver(this, null);
        this.mStoped = false;
        this.mDebugCnt = 0;
        this.mMediaListener = null;
        this.mCacheDir = r4;
        this.mAudioFilterContext = r5;
        this.mAudioEncoderFilter = new AudioEncoderFilter(r5);
        if (r5.getInterleaveSyncer() == null) goto L6;
        this.mInterleaveChecker = r5.getInterleaveSyncer().createStreamChecker(SampleType.AUDIO);
        return;
    }

    static /* synthetic */ int access$108(AudioFileMixer r2) {
        int r0 = r2.mDebugCnt;
        r2.mDebugCnt = r0 + 1;
        return r0;
    }

    private boolean audioToWav(String r2, String r3, double r4) {
        com.ycloud.mediaprocess.c r0 = new com.ycloud.mediaprocess.c();
        r0.setPath(r2, r3);
        r0.h(0.0d, r4);
        return r0.g();
    }

    private boolean processAudioFile(String r21, float r22) {
        File r2 = new File(r21);
        int r6 = 0;
        boolean r7 = true;
        if (r2.exists() == true) goto L8;
        c.f("AudioFileMixer", " file not exist %s ", new Object[]{r21});
        b r0 = this.mMediaListener;
        if (r0 == null) goto L7;
        r0.onError(-16, "file not exist.");
    L7:
        return false;
    L8:
        YYMediaSample r3 = this.mAudioFilterContext.getAllocator().alloc();
        m r8 = new m();
        long r11 = 0;
        if (r8.g(r2.getPath()) != 0) goto L14;
        c.e("AudioFileMixer", "parse wav file failed!");
        b r4 = this.mMediaListener;
        if (r4 == null) goto L13;
        r4.onError(-16, "parse wav file failed!");
    L13:
        return false;
    L14:
        int r5 = r8.c();
        int r9 = r8.d();
        c.k("AudioFileMixer", "processAudioFile begin path: %d %d %s", new Object[]{Integer.valueOf(r9), Integer.valueOf(r5), r21});
        this.mAudioEncoderFilter.init(r9, 2);
        if (this.mAudioEncoderFilter.startAudioEncode() == true) goto L20;
        c.e("AudioFileMixer", "start audio encode failed!");
        b r10 = this.mMediaListener;
        if (r10 == null) goto L19;
        r10.onError(-17, "start audio encode failed!");
    L19:
        return false;
    L20:
        this.mAudioEncoderFilter.addDownStream(this.mEncodedFrameReceiver);
        int r1 = (r5 * Segment.SHARE_MINIMUM) * 2;
        int r12 = (r9 * r5) * 2;
        byte[] r13 = new byte[r1];
        if (r5 != 1) goto L23;
        byte[] r14 = new byte[r1 * 2];
    L46:
    L42:
        e = move-exception;
        e.printStackTrace();
        return true;
    L25:
        if (this.mStoped == true) goto L40;
        InterLeaveSyncer.InterleaveStreamChecker r15 = this.mInterleaveChecker;     // Catch: Exception -> L42
        if (r15 == null) goto L29;
        r15.check();     // Catch: Exception -> L42
    L29:
        int r16 = r8.h(r13, r1);     // Catch: Exception -> L42
        if (r16 < 0) goto L31;
        g.d(r13, r6, r16, r22);     // Catch: Exception -> L42
        if (r5 != r7) goto L35;
        g.c(r13, r14, r16);     // Catch: Exception -> L42
        r3.mDataBytes = r14;     // Catch: Exception -> L42
        r3.mBufferSize = r16 * 2;     // Catch: Exception -> L42
    L36:
        r3.mSampleType = SampleType.AUDIO;     // Catch: Exception -> L42
        byte[] r17 = r14;
        long r18 = (1000000000 * r11) / ((long) r12);     // Catch: Exception -> L42
        r3.mAndoridPtsNanos = r18;     // Catch: Exception -> L42
        r3.mDeliverToEncoder = r7;     // Catch: Exception -> L42
        InterLeaveSyncer.InterleaveStreamChecker r19 = this.mInterleaveChecker;     // Catch: Exception -> L42
        if (r19 == null) goto L39;
        r19.setLastDts(r18 / 1000000);     // Catch: Exception -> L42
    L39:
        this.mAudioEncoderFilter.processMediaSample(r3, null);     // Catch: Exception -> L42
        r11 = r11 + ((long) r16);     // Catch: Exception -> L42
        r14 = r17;
        r6 = 0;
        r7 = true;
        goto L46
    L35:
        r3.mDataBytes = r13;     // Catch: Exception -> L42
        r3.mBufferSize = r16;     // Catch: Exception -> L42
        goto L36
    L31:
        this.mAudioEncoderFilter.stopAudioEncode(r7);     // Catch: Exception -> L42
    L40:
        r3.decRef();     // Catch: Exception -> L42
        this.mAudioEncoderFilter.deInit();     // Catch: Exception -> L42
        r8.b();     // Catch: Exception -> L42
        return true;
    L23:
        r14 = null;
        goto L46
    }

    private void startProcess(String r1, float r2) {
        if (processAudioFile(r1, r2) == true) goto L9;
        MediaMuxerFilter r3 = this.mMediaMuxFilter;
        if (r3 == null) goto L7;
        r3.setEnableAudio(false);
    L7:
        c.e("AudioFileMixer", "process audio file failed!");
        return;
    }

    public void enableDumpRawMp4(boolean r2) {
        MixedAudioDataManagerFilter r0 = this.mMusicDataManagerFilter;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        this.mAudioEncoderFilter.addDownStream(r0);
        return;
    L6:
        this.mAudioEncoderFilter.removeDownStream(r0);
        return;
    }

    public MediaFormat getFormat() {
        return this.mMediaFormat;
    }

    public boolean haveAudio() {
        if (this.mBgmMusicPath == null) goto L5;
    L10:
        return true;
    L5:
        if (this.mPureAudioPath != null) goto L10;
        if (this.mMagicAudioPath != null) goto L10;
        return false;
    }

    public boolean isFinish() {
        return this.mIsFinish;
    }

    public void mix() {
        MixedAudioDataManagerFilter r0 = this.mMusicDataManagerFilter;
        if (r0 == null) goto L6;
        r0.init();
        this.mMusicDataManagerFilter.startRecord();
    L6:
        if (this.mDuration <= 0.001d) goto L117;
        Object r1 = this.mFinishLock;
        monitor-enter(r1);
        this.mIsFinish = false;     // Catch: Throwable -> L114
        monitor-exit(r1);     // Catch: Throwable -> L114
        MediaMuxerFilter r2 = this.mMediaMuxFilter;
        if (r2 == null) goto L14;
        r2.setEnableAudio(true);
    L14:
        AudioFilterContext r3 = this.mAudioFilterContext;
        if (r3 == null) goto L17;
        r3.getRecordConfig().setEnableAudioRecord(true);
    L17:
        String r4 = this.mBgmMusicPath;
        if (r4 != null) goto L20;
    L22:
        int r5 = 0;
    L23:
        String r6 = this.mMagicAudioPath;
        if (r6 != null) goto L26;
    L28:
        String r7 = this.mPureAudioPath;
        if (r7 != null) goto L31;
    L33:
        Object[] r8 = new Object[5];
        r8[0] = Integer.valueOf((int) this.mDuration);
        r8[1] = Float.valueOf(this.mVideoVolume);
        String r9 = this.mBgmMusicPath;
        if (r9 != null) goto L37;
        r9 = "";
    L37:
        r8[2] = r9;
        String r10 = this.mMagicAudioPath;
        if (r10 != null) goto L41;
        r10 = "";
    L41:
        r8[3] = r10;
        String r11 = this.mPureAudioPath;
        if (r11 != null) goto L45;
        r11 = "";
    L45:
        r8[4] = r11;
        c.k("AudioFileMixer", " duration %d volume %f mix Bgm:%s Magic: %s Pure: %s", r8);
        String r12 = this.mCacheDir + "transcodeAudio.wav";
        if (r5 <= 1) goto L77;
        com.ycloud.mediaprocess.a r13 = new com.ycloud.mediaprocess.a();
        String r14 = this.mCacheDir + "mixAudio.wav";
        r13.l(r14);
        String r15 = this.mPureAudioPath;
        if (r15 == null) goto L50;
        r13.h(r15, 0.0d, 0.0d, this.mVideoVolume);
        boolean r16 = false;
    L51:
        String r17 = this.mBgmMusicPath;
        if (r17 == null) goto L54;
        r13.h(r17, 0.0d, 0.0d, this.mBgmVolume);
    L54:
        String r18 = this.mMagicAudioPath;
        if (r18 == null) goto L58;
        r13.h(r18, 0.0d, 0.0d, 1.0f);
    L58:
        if (r13.i() == true) goto L66;
        MediaMuxerFilter r19 = this.mMediaMuxFilter;
        if (r19 == null) goto L62;
        r19.setEnableAudio(false);
    L62:
        c.e("AudioFileMixer", "AudioMixInternal fail!");
        b r20 = this.mMediaListener;
        if (r20 == null) goto L106;
        int r21 = -13;
        String r22 = "audio mix failed!";
    L65:
        r20.onError(r21, r22);
    L106:
        Object r23 = this.mFinishLock;
        monitor-enter(r23);
        this.mIsFinish = true;     // Catch: Throwable -> L111
        monitor-exit(r23);     // Catch: Throwable -> L111
    L120:
        MixedAudioDataManagerFilter r24 = this.mMusicDataManagerFilter;
        if (r24 == null) goto L128;
        r24.stopRecord();
        this.mMusicDataManagerFilter.deInit();
        return;
    L128:
        return;
    L111:
        th = move-exception;
        throw th;
    L66:
        if (r16 == true) goto L68;
        startProcess(r14, 1.0f);
        goto L106
    L68:
        if (audioToWav(r14, r12, this.mDuration) == false) goto L70;
        startProcess(r12, 1.0f);
        goto L106
    L70:
        MediaMuxerFilter r25 = this.mMediaMuxFilter;
        if (r25 == null) goto L73;
        r25.setEnableAudio(false);
    L73:
        c.e("AudioFileMixer", "audioToWav fail!");
        r20 = this.mMediaListener;
        if (r20 == null) goto L106;
        r21 = -14;
        r22 = "audio clip failed!";
        goto L65
    L50:
        r16 = true;
        goto L51
    L77:
        if (r5 != 1) goto L103;
        String r26 = this.mBgmMusicPath;
        if (r26 != null) goto L81;
    L89:
        String r27 = this.mMagicAudioPath;
        if (r27 != null) goto L92;
    L100:
        String r28 = this.mPureAudioPath;
        if (r28 == null) goto L106;
        startProcess(r28, this.mVideoVolume);
        goto L106
    L92:
        if (audioToWav(r27, r12, this.mDuration) == false) goto L94;
        startProcess(r12, 1.0f);
        goto L100
    L94:
        MediaMuxerFilter r29 = this.mMediaMuxFilter;
        if (r29 == null) goto L97;
        r29.setEnableAudio(false);
    L97:
        c.e("AudioFileMixer", "magic music convert to wav failed!");
        b r30 = this.mMediaListener;
        if (r30 == null) goto L100;
        r30.onError(-15, "magic music convert to wav failed!");
        goto L100
    L81:
        if (audioToWav(r26, r12, this.mDuration) == false) goto L83;
        startProcess(r12, this.mBgmVolume);
        goto L89
    L83:
        MediaMuxerFilter r31 = this.mMediaMuxFilter;
        if (r31 == null) goto L86;
        r31.setEnableAudio(false);
    L86:
        c.e("AudioFileMixer", "bgm music convert to wav failed!");
        b r32 = this.mMediaListener;
        if (r32 == null) goto L89;
        r32.onError(-15, "bgm music convert to wav failed!");
        goto L89
    L103:
        MediaMuxerFilter r33 = this.mMediaMuxFilter;
        if (r33 == null) goto L106;
        r33.setEnableAudio(false);
        this.mAudioFilterContext.getRecordConfig().setEnableAudioRecord(false);
        goto L106
    L31:
        if (r7.isEmpty() == true) goto L33;
        r5 = r5 + 1;
        goto L33
    L26:
        if (r6.isEmpty() == true) goto L28;
        r5 = r5 + 1;
        goto L28
    L20:
        if (r4.isEmpty() == true) goto L22;
        r5 = 1;
    L114:
        th = move-exception;
        throw th;
    L117:
        MediaMuxerFilter r34 = this.mMediaMuxFilter;
        if (r34 == null) goto L120;
        r34.setEnableAudio(false);
        this.mAudioFilterContext.getRecordConfig().setEnableAudioRecord(false);
        goto L120
    }

    public byte[] readFrame() {
        Object r0 = this.mFinishLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsFinish == true) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return this.mEncodedFrame.poll(1000, TimeUnit.MILLISECONDS);
    L13:
        e = move-exception;
        e.printStackTrace();
        return null;
    L7:
        if (this.mEncodedFrame.isEmpty() == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return null;
    }

    public void setBgmMusicPath(String r2, float r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L9;
        this.mBgmMusicPath = r2;
        this.mBgmVolume = r3;
        return;
    }

    public void setDuration(double r3) {
        c.j(this, "AudioFileMixer setDuration:" + r3);
        this.mDuration = r3;
    }

    public void setMagicAudioPath(String r1) {
        this.mMagicAudioPath = r1;
    }

    public void setMediaListener(b r2) {
        this.mMediaListener = r2;
        AudioEncoderFilter r0 = this.mAudioEncoderFilter;
        if (r0 == null) goto L6;
        r0.setMediaListener(r2);
        return;
    }

    public void setMediaMuxer(MediaMuxerFilter r1) {
        this.mMediaMuxFilter = r1;
    }

    public void setPureAudioPath(String r1) {
        this.mPureAudioPath = r1;
    }

    public void setVideoVolume(float r1) {
        this.mVideoVolume = r1;
    }

    public void stop() {
        this.mStoped = true;
        InterLeaveSyncer.InterleaveStreamChecker r0 = this.mInterleaveChecker;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
