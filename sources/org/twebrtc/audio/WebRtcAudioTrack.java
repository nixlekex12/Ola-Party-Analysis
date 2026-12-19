package org.twebrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$Builder;
import android.os.Build;
import android.os.Process;
import androidx.annotation.Nullable;
import com.applovin.impl.az;
import com.applovin.impl.k30;
import com.applovin.impl.l30;
import com.applovin.impl.m30;
import com.applovin.impl.n30;
import com.applovin.impl.o30;
import com.applovin.impl.q30;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.nio.ByteBuffer;
import org.twebrtc.CalledByNative;
import org.twebrtc.Logging;
import org.twebrtc.ThreadUtils;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioTrack {
    public static final int DEFAULT_USAGE = 0;

    @Nullable
    public final AudioAttributes audioAttributes;
    public final AudioManager audioManager;

    @Nullable
    public AudioTrackThread audioThread;

    @Nullable
    public AudioTrack audioTrack;
    public ByteBuffer byteBuffer;
    public final Context context;
    public byte[] emptyBytes;

    @Nullable
    public final JavaAudioDeviceModule.AudioTrackErrorCallback errorCallback;
    public int initialBufferSizeInFrames;
    public long nativeAudioTrack;
    public volatile boolean speakerMute;

    @Nullable
    public final JavaAudioDeviceModule.AudioTrackStateCallback stateCallback;
    public final ThreadUtils.ThreadChecker threadChecker;
    public boolean useLowLatency;
    public final VolumeLogger volumeLogger;

    public class AudioTrackThread extends Thread {
        public LowLatencyAudioBufferManager bufferManager;
        public volatile boolean keepAlive;
        public final /* synthetic */ WebRtcAudioTrack this$0;

        public AudioTrackThread(WebRtcAudioTrack r1, String r2) {
            this.this$0 = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200borg.twebrtc.audio.WebRtcAudioTrack$AudioTrackThread"));
            this.keepAlive = true;
            this.bufferManager = new LowLatencyAudioBufferManager();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            Logging.d("WebRtcAudioTrackExternal", "AudioTrackThread" + WebRtcAudioUtils.getThreadInfo());
            if (WebRtcAudioTrack.access$000(this.this$0).getPlayState() != 3) goto L5;
            boolean r0 = true;
        L6:
            WebRtcAudioTrack.access$100(r0);
            WebRtcAudioTrack.access$200(this.this$0, 0);
            int r1 = WebRtcAudioTrack.access$300(this.this$0).capacity();
        L8:
            if (this.keepAlive == false) goto L25;
            WebRtcAudioTrack.access$500(WebRtcAudioTrack.access$400(this.this$0), r1);
            if (r1 > WebRtcAudioTrack.access$300(this.this$0).remaining()) goto L12;
            boolean r4 = true;
        L13:
            WebRtcAudioTrack.access$100(r4);
            if (WebRtcAudioTrack.access$600(this.this$0) == false) goto L16;
            WebRtcAudioTrack.access$300(this.this$0).clear();
            WebRtcAudioTrack.access$300(this.this$0).put(WebRtcAudioTrack.access$700(this.this$0));
            WebRtcAudioTrack.access$300(this.this$0).position(0);
        L16:
            int r5 = WebRtcAudioTrack.access$000(this.this$0).write(WebRtcAudioTrack.access$300(this.this$0), r1, 0);
            if (r5 == r1) goto L22;
            Logging.e("WebRtcAudioTrackExternal", "AudioTrack.write played invalid number of bytes: " + r5);
            if (r5 >= 0) goto L22;
            this.keepAlive = false;
            WebRtcAudioTrack.access$800(this.this$0, "AudioTrack.write failed: " + r5);
        L22:
            if (WebRtcAudioTrack.access$900(this.this$0) == false) goto L24;
            this.bufferManager.maybeAdjustBufferSize(WebRtcAudioTrack.access$000(this.this$0));
        L24:
            WebRtcAudioTrack.access$300(this.this$0).rewind();
            goto L8
        L12:
            r4 = false;
            goto L13
        L25:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public void stopThread() {
            Logging.d("WebRtcAudioTrackExternal", "stopThread");
            this.keepAlive = false;
        }
    }

    static {
        DEFAULT_USAGE = getDefaultUsageAttribute();
    }

    @CalledByNative
    public WebRtcAudioTrack(Context r9, AudioManager r10) {
        this(r9, r10, null, null, null, false, true);
    }

    public WebRtcAudioTrack(Context r2, AudioManager r3, @Nullable AudioAttributes r4, @Nullable JavaAudioDeviceModule.AudioTrackErrorCallback r5, @Nullable JavaAudioDeviceModule.AudioTrackStateCallback r6, boolean r7, boolean r8) {
        ThreadUtils.ThreadChecker r0 = new ThreadUtils.ThreadChecker();
        this.threadChecker = r0;
        r0.detachThread();
        this.context = r2;
        this.audioManager = r3;
        this.audioAttributes = r4;
        this.errorCallback = r5;
        this.stateCallback = r6;
        if (r8 == false) goto L5;
        VolumeLogger r9 = new VolumeLogger(r3);
    L6:
        this.volumeLogger = r9;
        this.useLowLatency = r7;
        StringBuilder r10 = com.android.tools.r8.a.a("ctor");
        r10.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioTrackExternal", r10.toString());
        return;
    L5:
        r9 = null;
        goto L6
    }

    @CalledByNative
    private int GetPlayoutUnderrunCount() {
        if (Build.VERSION.SDK_INT < 24) goto L10;
        AudioTrack r0 = this.audioTrack;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return a.a(r0);
    L10:
        return -2;
    }

    public static /* synthetic */ AudioTrack access$000(WebRtcAudioTrack r0) {
        return r0.audioTrack;
    }

    public static /* synthetic */ void access$100(boolean r0) {
        assertTrue(r0);
    }

    public static /* synthetic */ void access$200(WebRtcAudioTrack r0, int r1) {
        r0.doAudioTrackStateCallback(r1);
    }

    public static /* synthetic */ ByteBuffer access$300(WebRtcAudioTrack r0) {
        return r0.byteBuffer;
    }

    public static /* synthetic */ long access$400(WebRtcAudioTrack r2) {
        return r2.nativeAudioTrack;
    }

    public static /* synthetic */ void access$500(long r0, int r2) {
        nativeGetPlayoutData(r0, r2);
    }

    public static /* synthetic */ boolean access$600(WebRtcAudioTrack r0) {
        return r0.speakerMute;
    }

    public static /* synthetic */ byte[] access$700(WebRtcAudioTrack r0) {
        return r0.emptyBytes;
    }

    public static /* synthetic */ void access$800(WebRtcAudioTrack r0, String r1) {
        r0.reportWebRtcAudioTrackError(r1);
    }

    public static /* synthetic */ boolean access$900(WebRtcAudioTrack r0) {
        return r0.useLowLatency;
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    public static AudioAttributes.Builder applyAttributesOnQOrHigher(AudioAttributes.Builder r0, AudioAttributes r1) {
        return az.a(r0, x.a(r1));
    }

    public static void assertTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    private int channelCountToConfiguration(int r2) {
        if (r2 != 1) goto L5;
        return 4;
    L5:
        return 12;
    }

    private AudioTrack createAudioTrackBeforeLollipop(int r9, int r10, int r11, @Nullable AudioAttributes r12) {
        Logging.d("WebRtcAudioTrackExternal", "createAudioTrackBeforeLollipop");
        logNativeOutputSampleRate(r9);
        return new AudioTrack(3, r9, r10, 2, r11, 1);
    }

    public static AudioTrack createAudioTrackBeforeOreo(int r8, int r9, int r10, @Nullable AudioAttributes r11) {
        Logging.d("WebRtcAudioTrackExternal", "createAudioTrackBeforeOreo");
        logNativeOutputSampleRate(r8);
        return new AudioTrack(getAudioAttributes(r11), new AudioFormat.Builder().setEncoding(2).setSampleRate(r8).setChannelMask(r9).build(), r10, 1, 0);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public static AudioTrack createAudioTrackOnOreoOrHigher(int r2, int r3, int r4, @Nullable AudioAttributes r5) {
        Logging.d("WebRtcAudioTrackExternal", "createAudioTrackOnOreoOrHigher");
        logNativeOutputSampleRate(r2);
        return q30.a(o30.a(m30.a(z.a(n30.a(l30.a(k30.a(new AudioTrack$Builder(), getAudioAttributes(r5)), new AudioFormat.Builder().setEncoding(2).setSampleRate(r2).setChannelMask(r3).build()), r4), 1), 1), 0));
    }

    private void doAudioTrackStateCallback(int r4) {
        Logging.d("WebRtcAudioTrackExternal", "doAudioTrackStateCallback: " + r4);
        JavaAudioDeviceModule.AudioTrackStateCallback r0 = this.stateCallback;
        if (r0 == null) goto L11;
        if (r4 != 0) goto L7;
        r0.onWebRtcAudioTrackStart();
        return;
    L7:
        if (r4 != 1) goto L9;
        r0.onWebRtcAudioTrackStop();
        return;
    L9:
        Logging.e("WebRtcAudioTrackExternal", "Invalid audio state");
        return;
    }

    public static AudioAttributes getAudioAttributes(@Nullable AudioAttributes r3) {
        AudioAttributes.Builder r0 = new AudioAttributes.Builder().setUsage(DEFAULT_USAGE).setContentType(2);
        if (r3 == null) goto L14;
        if (r3.getUsage() == 0) goto L8;
        r0.setUsage(r3.getUsage());
    L8:
        if (r3.getContentType() == 0) goto L10;
        r0.setContentType(r3.getContentType());
    L10:
        r0.setFlags(r3.getFlags());
        if (Build.VERSION.SDK_INT < 29) goto L14;
        r0 = applyAttributesOnQOrHigher(r0, r3);
    L14:
        return r0.build();
    }

    @CalledByNative
    private int getBufferSizeInFrames() {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return -1;
    L5:
        return b.a(this.audioTrack);
    }

    public static int getDefaultUsageAttribute() {
        return 1;
    }

    @CalledByNative
    private int getInitialBufferSizeInFrames() {
        return this.initialBufferSizeInFrames;
    }

    @CalledByNative
    private int getStreamMaxVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrackExternal", "getStreamMaxVolume");
        return this.audioManager.getStreamMaxVolume(3);
    }

    @CalledByNative
    private int getStreamVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrackExternal", "getStreamVolume");
        return this.audioManager.getStreamVolume(3);
    }

    @CalledByNative
    private int initPlayout(int r6, int r7, double r8) {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrackExternal", "initPlayout(sampleRate=" + r6 + ", channels=" + r7 + ", bufferSizeFactor=" + r8 + ")");
        this.byteBuffer = ByteBuffer.allocateDirect((r6 / 100) * (r7 * 2));
        StringBuilder r0 = com.android.tools.r8.a.a("byteBuffer.capacity: ");
        r0.append(this.byteBuffer.capacity());
        Logging.d("WebRtcAudioTrackExternal", r0.toString());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.nativeAudioTrack, this.byteBuffer);
        int r9 = channelCountToConfiguration(r7);
        int r1 = (int) (((double) AudioTrack.getMinBufferSize(r6, r9, 2)) * r8);
        Logging.d("WebRtcAudioTrackExternal", "minBufferSizeInBytes: " + r1);
        if (r1 >= this.byteBuffer.capacity()) goto L7;
        reportWebRtcAudioTrackInitError("AudioTrack.getMinBufferSize returns an invalid value.");
        return -1;
    L7:
        if (r8 <= 1.0d) goto L10;
        this.useLowLatency = false;
    L10:
        if (this.audioTrack == null) goto L35;
        reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
        return -1;
    L35:
    L32:
        e = move-exception;
        reportWebRtcAudioTrackInitError(e.getMessage());
        releaseAudioResources();
        return -1;
    L14:
        if (this.useLowLatency == true) goto L16;
    L18:
        AudioTrack r10 = createAudioTrackBeforeOreo(r6, r9, r1, this.audioAttributes);     // Catch: IllegalArgumentException -> L32
    L19:
        this.audioTrack = r10;     // Catch: IllegalArgumentException -> L32
        if (r10 != null) goto L22;
    L30:
        reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
        releaseAudioResources();
        return -1;
    L22:
        if (r10.getState() != 1) goto L30;
        if (Build.VERSION.SDK_INT < 23) goto L27;
        this.initialBufferSizeInFrames = b.a(this.audioTrack);
    L28:
        logMainParameters();
        logMainParametersExtended();
        return r1;
    L27:
        this.initialBufferSizeInFrames = -1;
        goto L28
    L16:
        if (Build.VERSION.SDK_INT < 26) goto L18;
        r10 = createAudioTrackOnOreoOrHigher(r6, r9, r1, this.audioAttributes);     // Catch: IllegalArgumentException -> L32
        goto L19
    }

    private void logBufferCapacityInFrames() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        StringBuilder r0 = com.android.tools.r8.a.a("AudioTrack: buffer capacity in frames: ");
        r0.append(y.a(this.audioTrack));
        Logging.d("WebRtcAudioTrackExternal", r0.toString());
        return;
    }

    private void logBufferSizeInFrames() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StringBuilder r0 = com.android.tools.r8.a.a("AudioTrack: buffer size in frames: ");
        r0.append(b.a(this.audioTrack));
        Logging.d("WebRtcAudioTrackExternal", r0.toString());
        return;
    }

    private void logMainParameters() {
        StringBuilder r0 = com.android.tools.r8.a.a("AudioTrack: session ID: ");
        r0.append(this.audioTrack.getAudioSessionId());
        r0.append(", channels: ");
        r0.append(this.audioTrack.getChannelCount());
        r0.append(", sample rate: ");
        r0.append(this.audioTrack.getSampleRate());
        r0.append(", max gain: ");
        r0.append(AudioTrack.getMaxVolume());
        Logging.d("WebRtcAudioTrackExternal", r0.toString());
    }

    private void logMainParametersExtended() {
        logBufferSizeInFrames();
        logBufferCapacityInFrames();
    }

    public static void logNativeOutputSampleRate(int r3) {
        int r0 = AudioTrack.getNativeOutputSampleRate(3);
        Logging.d("WebRtcAudioTrackExternal", "nativeOutputSampleRate: " + r0);
        if (r3 == r0) goto L6;
        Logging.w("WebRtcAudioTrackExternal", "Unable to use fast mode since requested sample rate is not native");
        return;
    }

    private void logUnderrunCount() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        StringBuilder r0 = com.android.tools.r8.a.a("underrun count: ");
        r0.append(a.a(this.audioTrack));
        Logging.d("WebRtcAudioTrackExternal", r0.toString());
        return;
    }

    public static native void nativeCacheDirectBufferAddress(long r0, ByteBuffer r2);

    public static native void nativeGetPlayoutData(long r0, int r2);

    private void releaseAudioResources() {
        Logging.d("WebRtcAudioTrackExternal", "releaseAudioResources");
        AudioTrack r0 = this.audioTrack;
        if (r0 == null) goto L6;
        r0.release();
        this.audioTrack = null;
        return;
    }

    private void reportWebRtcAudioTrackError(String r4) {
        Logging.e("WebRtcAudioTrackExternal", "Run-time playback error: " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioTrackError(r4);
        return;
    }

    private void reportWebRtcAudioTrackInitError(String r4) {
        Logging.e("WebRtcAudioTrackExternal", "Init playout error: " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioTrackInitError(r4);
        return;
    }

    private void reportWebRtcAudioTrackStartError(JavaAudioDeviceModule.AudioTrackStartErrorCode r4, String r5) {
        Logging.e("WebRtcAudioTrackExternal", "Start playout error: " + r4 + ". " + r5);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioTrackStartError(r4, r5);
        return;
    }

    @CalledByNative
    private boolean setStreamVolume(int r4) {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrackExternal", "setStreamVolume(" + r4 + ")");
        if (this.audioManager.isVolumeFixed() == false) goto L6;
        Logging.e("WebRtcAudioTrackExternal", "The device implements a fixed volume policy.");
        return false;
    L6:
        this.audioManager.setStreamVolume(3, r4, 0);
        return true;
    }

    @CalledByNative
    private boolean startPlayout() {
        this.threadChecker.checkIsOnValidThread();
        VolumeLogger r0 = this.volumeLogger;
        if (r0 == null) goto L5;
        r0.start();
    L5:
        Logging.d("WebRtcAudioTrackExternal", "startPlayout");
        if (this.audioTrack == null) goto L8;
        boolean r1 = true;
    L9:
        assertTrue(r1);
        if (this.audioThread != null) goto L12;
        boolean r2 = true;
    L13:
        assertTrue(r2);
        this.audioTrack.play();     // Catch: IllegalStateException -> L22
        if (this.audioTrack.getPlayState() == 3) goto L20;
        JavaAudioDeviceModule.AudioTrackStartErrorCode r3 = JavaAudioDeviceModule.AudioTrackStartErrorCode.AUDIO_TRACK_START_STATE_MISMATCH;
        StringBuilder r4 = com.android.tools.r8.a.a("AudioTrack.play failed - incorrect state :");
        r4.append(this.audioTrack.getPlayState());
        reportWebRtcAudioTrackStartError(r3, r4.toString());
    L18:
        releaseAudioResources();
        return false;
    L20:
        AudioTrackThread r5 = new AudioTrackThread(this, "AudioTrackJavaThread");
        this.audioThread = r5;
        com.yy.base.taskexecutor.hook.f.h(r5, "\u200borg.twebrtc.audio.WebRtcAudioTrack").start();
        return true;
    L22:
        e = move-exception;
        JavaAudioDeviceModule.AudioTrackStartErrorCode r6 = JavaAudioDeviceModule.AudioTrackStartErrorCode.AUDIO_TRACK_START_EXCEPTION;
        StringBuilder r7 = com.android.tools.r8.a.a("AudioTrack.play failed: ");
        r7.append(e.getMessage());
        reportWebRtcAudioTrackStartError(r6, r7.toString());
        goto L18
    L12:
        r2 = false;
        goto L13
    L8:
        r1 = false;
        goto L9
    }

    @CalledByNative
    private boolean stopPlayout() {
        this.threadChecker.checkIsOnValidThread();
        VolumeLogger r0 = this.volumeLogger;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        Logging.d("WebRtcAudioTrackExternal", "stopPlayout");
        if (this.audioThread == null) goto L8;
        boolean r1 = true;
    L9:
        assertTrue(r1);
        logUnderrunCount();
        this.audioThread.stopThread();
        Logging.d("WebRtcAudioTrackExternal", "Stopping the AudioTrackThread...");
        this.audioThread.interrupt();
        if (ThreadUtils.joinUninterruptibly(this.audioThread, 2000) == true) goto L12;
        Logging.e("WebRtcAudioTrackExternal", "Join of AudioTrackThread timed out.");
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
    L12:
        Logging.d("WebRtcAudioTrackExternal", "AudioTrackThread has now been stopped.");
        this.audioThread = null;
        if (this.audioTrack == null) goto L19;
        Logging.d("WebRtcAudioTrackExternal", "Calling AudioTrack.stop...");
        this.audioTrack.stop();     // Catch: IllegalStateException -> L17
        Logging.d("WebRtcAudioTrackExternal", "AudioTrack.stop is done.");     // Catch: IllegalStateException -> L17
        doAudioTrackStateCallback(1);     // Catch: IllegalStateException -> L17
    L17:
        e = move-exception;
        StringBuilder r3 = com.android.tools.r8.a.a("AudioTrack.stop failed: ");
        r3.append(e.getMessage());
        Logging.e("WebRtcAudioTrackExternal", r3.toString());
    L19:
        releaseAudioResources();
        return true;
    L8:
        r1 = false;
        goto L9
    }

    @CalledByNative
    public void setNativeAudioTrack(long r1) {
        this.nativeAudioTrack = r1;
    }

    public void setSpeakerMute(boolean r3) {
        Logging.w("WebRtcAudioTrackExternal", "setSpeakerMute(" + r3 + ")");
        this.speakerMute = r3;
    }
}
