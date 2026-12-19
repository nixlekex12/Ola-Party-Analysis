package com.ycloud.mediafilters;

import com.ycloud.audio.FFTProcessor;
import com.ycloud.mediarecord.audio.AudioRecordWrapper;
import com.ycloud.mediarecord.audio.IPcmFrameListener;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class AudioCaptureFilter extends AbstractYYMediaFilter {
    private AudioRecordWrapper mAudioRecordWrapper;
    AtomicBoolean mEncodeEnable;
    private FFTProcessor mFFTProcessor;
    private AudioFilterContext mFilterContext;
    AtomicBoolean mInited;
    private IPcmFrameListener mPcmListener;
    private int mRecordAudioVolume;
    private long mRecordStartTime;

    public AudioCaptureFilter(AudioFilterContext r5) {
        this.mInited = new AtomicBoolean(false);
        this.mEncodeEnable = new AtomicBoolean(false);
        this.mAudioRecordWrapper = null;
        this.mFilterContext = null;
        this.mRecordStartTime = 0;
        this.mFFTProcessor = new FFTProcessor();
        this.mRecordAudioVolume = 0;
        this.mPcmListener = new AnonymousClass1(this);
        this.mFilterContext = r5;
    }

    static /* synthetic */ FFTProcessor access$000(AudioCaptureFilter r0) {
        return r0.mFFTProcessor;
    }

    static /* synthetic */ int access$102(AudioCaptureFilter r0, int r1) {
        r0.mRecordAudioVolume = r1;
        return r1;
    }

    static /* synthetic */ AudioFilterContext access$200(AudioCaptureFilter r0) {
        return r0.mFilterContext;
    }

    static /* synthetic */ long access$300(AudioCaptureFilter r2) {
        return r2.mRecordStartTime;
    }

    public int audioFrequencyData(float[] r2, int r3) {
        if (this.mEncodeEnable.get() == true) goto L5;
        return 0;
    L5:
        return this.mFFTProcessor.d(r2, r3);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        c.j(this, "[tracer] AudioCaptureFilter deinit begin!!!");
        super.deInit();
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[tracer] AudioCaptureFilter deinit, but it is not initialized state!!!";
    L5:
        c.j(this, r0);
        return;
    L7:
        monitor-enter(this);
        AudioRecordWrapper r1 = this.mAudioRecordWrapper;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.release();     // Catch: Throwable -> L13
        this.mAudioRecordWrapper = null;     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        this.mFFTProcessor.b();
        r0 = "[tracer] AudioCaptureFilter deinit success!!!";
    L13:
        th = move-exception;
        throw th;
    }

    public void enableAudioFrequencyCalculate(boolean r2) {
        this.mFFTProcessor.h(r2);
        this.mFFTProcessor.c();
    }

    public int getRecordAudioVolume() {
        return this.mRecordAudioVolume;
    }

    public void init() {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "AudioCaptureFilter is initialized already, so just return");
        return;
    L6:
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.mInited.get() == false) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L11:
        this.mFFTProcessor.e(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L17
        if (this.mFilterContext.getRecordConfig().getEnableAudioRecord() == false) goto L14;
        AudioRecordWrapper r0 = new AudioRecordWrapper();     // Catch: Throwable -> L17
        this.mAudioRecordWrapper = r0;     // Catch: Throwable -> L17
        r0.setAudioInfoErrorListerner(new AnonymousClass2(this));     // Catch: Throwable -> L17
        this.mAudioRecordWrapper.setAudioDataListener(this.mPcmListener);     // Catch: Throwable -> L17
        this.mAudioRecordWrapper.setAudioRecordListener(this.mFilterContext.getRecordConfig().getAudioRecordListener());     // Catch: Throwable -> L17
    L14:
        c.j(this, "AudioCaptureFilter init success!!");     // Catch: Throwable -> L17
        this.mInited.set(true);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return super.processMediaSample(r1, r2);
    }

    public void setEncodeEnable(boolean r3) {
        this.mEncodeEnable.set(r3);
        this.mRecordStartTime = System.nanoTime();
        this.mFFTProcessor.c();
    }

    public void startCapture() {
        c.j(this, "AudioCaptureFilter startCapture");
        AudioRecordWrapper r0 = this.mAudioRecordWrapper;
        if (r0 == null) goto L5;
        r0.startAudioCapture();
    L5:
        this.mRecordAudioVolume = 0;
    }

    public void stopCapture() {
        c.j(this, "AudioCaptureFilter stopCapture");
        AudioRecordWrapper r0 = this.mAudioRecordWrapper;
        if (r0 == null) goto L5;
        r0.stopAudioCapture();
    L5:
        this.mRecordAudioVolume = 0;
    }
}
