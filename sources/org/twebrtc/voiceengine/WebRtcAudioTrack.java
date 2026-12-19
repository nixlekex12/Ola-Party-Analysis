package org.twebrtc.voiceengine;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import androidx.annotation.Nullable;
import com.android.tools.r8.a;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import org.twebrtc.ContextUtils;
import org.twebrtc.Logging;
import org.twebrtc.ThreadUtils;
import org.twebrtc.audio.b;
import org.twebrtc.audio.y;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioTrack {

    @Nullable
    public static ErrorCallback errorCallback = null;

    @Nullable
    public static WebRtcAudioTrackErrorCallback errorCallbackOld = null;
    public static volatile boolean speakerMute = false;
    public static int usageAttribute = 2;
    public final AudioManager audioManager;

    @Nullable
    public AudioTrackThread audioThread;

    @Nullable
    public AudioTrack audioTrack;
    public ByteBuffer byteBuffer;
    public byte[] emptyBytes;
    public final long nativeAudioTrack;
    public final ThreadUtils.ThreadChecker threadChecker;

    public static final enum AudioTrackStartErrorCode extends Enum<AudioTrackStartErrorCode> {
        public static final /* synthetic */ AudioTrackStartErrorCode[] $VALUES = null;
        public static final AudioTrackStartErrorCode AUDIO_TRACK_START_EXCEPTION = null;
        public static final AudioTrackStartErrorCode AUDIO_TRACK_START_STATE_MISMATCH = null;

        static {
            AudioTrackStartErrorCode r0 = new AudioTrackStartErrorCode("AUDIO_TRACK_START_EXCEPTION", 0);
            AUDIO_TRACK_START_EXCEPTION = r0;
            AudioTrackStartErrorCode r1 = new AudioTrackStartErrorCode("AUDIO_TRACK_START_STATE_MISMATCH", 1);
            AUDIO_TRACK_START_STATE_MISMATCH = r1;
            $VALUES = new AudioTrackStartErrorCode[]{r0, r1};
        }

        public AudioTrackStartErrorCode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioTrackStartErrorCode valueOf(String r1) {
            return (AudioTrackStartErrorCode) Enum.valueOf(AudioTrackStartErrorCode.class, r1);
        }

        public static AudioTrackStartErrorCode[] values() {
            return (AudioTrackStartErrorCode[]) $VALUES.clone();
        }
    }

    public class AudioTrackThread extends Thread {
        public volatile boolean keepAlive;
        public final /* synthetic */ WebRtcAudioTrack this$0;

        public AudioTrackThread(WebRtcAudioTrack r1, String r2) {
            this.this$0 = r1;
            super(f.f(r2, "\u200borg.twebrtc.voiceengine.WebRtcAudioTrack$AudioTrackThread"));
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            Logging.d("WebRtcAudioTrack", "AudioTrackThread" + WebRtcAudioUtils.getThreadInfo());
            if (WebRtcAudioTrack.access$000(this.this$0).getPlayState() != 3) goto L5;
            boolean r0 = true;
        L6:
            WebRtcAudioTrack.access$100(r0);
            int r1 = WebRtcAudioTrack.access$200(this.this$0).capacity();
        L8:
            if (this.keepAlive == false) goto L23;
            WebRtcAudioTrack r4 = this.this$0;
            WebRtcAudioTrack.access$400(r4, r1, WebRtcAudioTrack.access$300(r4));
            if (r1 > WebRtcAudioTrack.access$200(this.this$0).remaining()) goto L12;
            boolean r5 = true;
        L13:
            WebRtcAudioTrack.access$100(r5);
            if (WebRtcAudioTrack.access$500() == false) goto L16;
            WebRtcAudioTrack.access$200(this.this$0).clear();
            WebRtcAudioTrack.access$200(this.this$0).put(WebRtcAudioTrack.access$600(this.this$0));
            WebRtcAudioTrack.access$200(this.this$0).position(0);
        L16:
            int r6 = WebRtcAudioTrack.access$000(this.this$0).write(WebRtcAudioTrack.access$200(this.this$0), r1, 0);
            if (r6 == r1) goto L21;
            Logging.e("WebRtcAudioTrack", "AudioTrack.write played invalid number of bytes: " + r6);
            if (r6 >= 0) goto L21;
            this.keepAlive = false;
            WebRtcAudioTrack.access$700(this.this$0, "AudioTrack.write failed: " + r6);
        L21:
            WebRtcAudioTrack.access$200(this.this$0).rewind();
            goto L8
        L12:
            r5 = false;
            goto L13
        L23:
            if (WebRtcAudioTrack.access$000(this.this$0) == null) goto L36;
            Logging.d("WebRtcAudioTrack", "Calling AudioTrack.stop...");
            WebRtcAudioTrack.access$000(this.this$0).stop();     // Catch: IllegalStateException -> L27
            Logging.d("WebRtcAudioTrack", "AudioTrack.stop is done.");     // Catch: IllegalStateException -> L27
            return;
        L27:
            e = move-exception;
            StringBuilder r2 = a.a("AudioTrack.stop failed: ");
            r2.append(e.getMessage());
            Logging.e("WebRtcAudioTrack", r2.toString());
            return;
        L36:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public void stopThread() {
            Logging.d("WebRtcAudioTrack", "stopThread");
            this.keepAlive = false;
        }
    }

    public interface ErrorCallback {
        void onWebRtcAudioTrackError(String r1);

        void onWebRtcAudioTrackInitError(String r1);

        void onWebRtcAudioTrackStartError(AudioTrackStartErrorCode r1, String r2);
    }

    @Deprecated
    public interface WebRtcAudioTrackErrorCallback {
        void onWebRtcAudioTrackError(String r1);

        void onWebRtcAudioTrackInitError(String r1);

        void onWebRtcAudioTrackStartError(String r1);
    }

    static {
    }

    public WebRtcAudioTrack(long r3) {
        ThreadUtils.ThreadChecker r0 = new ThreadUtils.ThreadChecker();
        this.threadChecker = r0;
        r0.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "ctor" + WebRtcAudioUtils.getThreadInfo());
        this.nativeAudioTrack = r3;
        this.audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
    }

    public static /* synthetic */ AudioTrack access$000(WebRtcAudioTrack r0) {
        return r0.audioTrack;
    }

    public static /* synthetic */ void access$100(boolean r0) {
        assertTrue(r0);
    }

    public static /* synthetic */ ByteBuffer access$200(WebRtcAudioTrack r0) {
        return r0.byteBuffer;
    }

    public static /* synthetic */ long access$300(WebRtcAudioTrack r2) {
        return r2.nativeAudioTrack;
    }

    public static /* synthetic */ void access$400(WebRtcAudioTrack r0, int r1, long r2) {
        r0.nativeGetPlayoutData(r1, r2);
    }

    public static /* synthetic */ boolean access$500() {
        return speakerMute;
    }

    public static /* synthetic */ byte[] access$600(WebRtcAudioTrack r0) {
        return r0.emptyBytes;
    }

    public static /* synthetic */ void access$700(WebRtcAudioTrack r0, String r1) {
        r0.reportWebRtcAudioTrackError(r1);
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

    public static AudioTrack createAudioTrack(int r9, int r10, int r11) {
        Logging.d("WebRtcAudioTrack", "createAudioTrack");
        int r1 = AudioTrack.getNativeOutputSampleRate(0);
        Logging.d("WebRtcAudioTrack", "nativeOutputSampleRate: " + r1);
        if (r9 == r1) goto L6;
        Logging.w("WebRtcAudioTrack", "Unable to use fast mode since requested sample rate is not native");
    L6:
        if (usageAttribute == 2) goto L9;
        StringBuilder r2 = a.a("A non default usage attribute is used: ");
        r2.append(usageAttribute);
        Logging.w("WebRtcAudioTrack", r2.toString());
    L9:
        return new AudioTrack(new AudioAttributes.Builder().setUsage(usageAttribute).setContentType(1).build(), new AudioFormat.Builder().setEncoding(2).setSampleRate(r9).setChannelMask(r10).build(), r11, 1, 0);
    }

    private int getBufferSizeInFrames() {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return -1;
    L5:
        return b.a(this.audioTrack);
    }

    private int getStreamMaxVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "getStreamMaxVolume");
        if (this.audioManager == null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        return this.audioManager.getStreamMaxVolume(0);
    L5:
        r0 = false;
        goto L6
    }

    private int getStreamVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "getStreamVolume");
        if (this.audioManager == null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        return this.audioManager.getStreamVolume(0);
    L5:
        r0 = false;
        goto L6
    }

    private int initPlayout(int r5, int r6, double r7) {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "initPlayout(sampleRate=" + r5 + ", channels=" + r6 + ", bufferSizeFactor=" + r7 + ")");
        this.byteBuffer = ByteBuffer.allocateDirect((r5 / 100) * (r6 * 2));
        StringBuilder r0 = a.a("byteBuffer.capacity: ");
        r0.append(this.byteBuffer.capacity());
        Logging.d("WebRtcAudioTrack", r0.toString());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioTrack);
        int r8 = channelCountToConfiguration(r6);
        int r9 = (int) (((double) AudioTrack.getMinBufferSize(r5, r8, 2)) * r7);
        Logging.d("WebRtcAudioTrack", "minBufferSizeInBytes: " + r9);
        if (r9 >= this.byteBuffer.capacity()) goto L7;
        reportWebRtcAudioTrackInitError("AudioTrack.getMinBufferSize returns an invalid value.");
        return -1;
    L7:
        if (this.audioTrack == null) goto L22;
        reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
        return -1;
    L22:
        AudioTrack r10 = createAudioTrack(r5, r8, r9);     // Catch: IllegalArgumentException -> L19
        this.audioTrack = r10;     // Catch: IllegalArgumentException -> L19
        if (r10 != null) goto L13;
    L17:
        reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
        releaseAudioResources();
        return -1;
    L13:
        if (r10.getState() != 1) goto L17;
        logMainParameters();
        logMainParametersExtended();
        return r9;
    L19:
        e = move-exception;
        reportWebRtcAudioTrackInitError(e.getMessage());
        releaseAudioResources();
        return -1;
    }

    private void logBufferCapacityInFrames() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        StringBuilder r0 = a.a("AudioTrack: buffer capacity in frames: ");
        r0.append(y.a(this.audioTrack));
        Logging.d("WebRtcAudioTrack", r0.toString());
        return;
    }

    private void logBufferSizeInFrames() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StringBuilder r0 = a.a("AudioTrack: buffer size in frames: ");
        r0.append(b.a(this.audioTrack));
        Logging.d("WebRtcAudioTrack", r0.toString());
        return;
    }

    private void logMainParameters() {
        StringBuilder r0 = a.a("AudioTrack: session ID: ");
        r0.append(this.audioTrack.getAudioSessionId());
        r0.append(", channels: ");
        r0.append(this.audioTrack.getChannelCount());
        r0.append(", sample rate: ");
        r0.append(this.audioTrack.getSampleRate());
        r0.append(", max gain: ");
        r0.append(AudioTrack.getMaxVolume());
        Logging.d("WebRtcAudioTrack", r0.toString());
    }

    private void logMainParametersExtended() {
        logBufferSizeInFrames();
        logBufferCapacityInFrames();
    }

    private void logUnderrunCount() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        StringBuilder r0 = a.a("underrun count: ");
        r0.append(org.twebrtc.audio.a.a(this.audioTrack));
        Logging.d("WebRtcAudioTrack", r0.toString());
        return;
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer r1, long r2);

    private native void nativeGetPlayoutData(int r1, long r2);

    private void releaseAudioResources() {
        Logging.d("WebRtcAudioTrack", "releaseAudioResources");
        AudioTrack r0 = this.audioTrack;
        if (r0 == null) goto L6;
        r0.release();
        this.audioTrack = null;
        return;
    }

    private void reportWebRtcAudioTrackError(String r3) {
        Logging.e("WebRtcAudioTrack", "Run-time playback error: " + r3);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback r0 = errorCallbackOld;
        if (r0 == null) goto L5;
        r0.onWebRtcAudioTrackError(r3);
    L5:
        ErrorCallback r1 = errorCallback;
        if (r1 == null) goto L9;
        r1.onWebRtcAudioTrackError(r3);
        return;
    }

    private void reportWebRtcAudioTrackInitError(String r3) {
        Logging.e("WebRtcAudioTrack", "Init playout error: " + r3);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback r0 = errorCallbackOld;
        if (r0 == null) goto L5;
        r0.onWebRtcAudioTrackInitError(r3);
    L5:
        ErrorCallback r1 = errorCallback;
        if (r1 == null) goto L9;
        r1.onWebRtcAudioTrackInitError(r3);
        return;
    }

    private void reportWebRtcAudioTrackStartError(AudioTrackStartErrorCode r3, String r4) {
        Logging.e("WebRtcAudioTrack", "Start playout error: " + r3 + ". " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
        WebRtcAudioTrackErrorCallback r0 = errorCallbackOld;
        if (r0 == null) goto L5;
        r0.onWebRtcAudioTrackStartError(r4);
    L5:
        ErrorCallback r1 = errorCallback;
        if (r1 == null) goto L9;
        r1.onWebRtcAudioTrackStartError(r3, r4);
        return;
    }

    public static synchronized void setAudioTrackUsageAttribute(int r3) {
        monitor-enter(WebRtcAudioTrack.class);
        Logging.w("WebRtcAudioTrack", "Default usage attribute is changed from: 2 to " + r3);     // Catch: Throwable -> L7
        usageAttribute = r3;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioTrack.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setErrorCallback(ErrorCallback r2) {
        Logging.d("WebRtcAudioTrack", "Set extended error callback");
        errorCallback = r2;
    }

    @Deprecated
    public static void setErrorCallback(WebRtcAudioTrackErrorCallback r2) {
        Logging.d("WebRtcAudioTrack", "Set error callback (deprecated");
        errorCallbackOld = r2;
    }

    public static void setSpeakerMute(boolean r2) {
        Logging.w("WebRtcAudioTrack", "setSpeakerMute(" + r2 + ")");
        speakerMute = r2;
    }

    private boolean setStreamVolume(int r5) {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "setStreamVolume(" + r5 + ")");
        if (this.audioManager == null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        if (this.audioManager.isVolumeFixed() == false) goto L10;
        Logging.e("WebRtcAudioTrack", "The device implements a fixed volume policy.");
        return false;
    L10:
        this.audioManager.setStreamVolume(0, r5, 0);
        return true;
    L5:
        r0 = false;
        goto L6
    }

    private boolean startPlayout() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "startPlayout");
        if (this.audioTrack == null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        if (this.audioThread != null) goto L9;
        boolean r1 = true;
    L10:
        assertTrue(r1);
        this.audioTrack.play();     // Catch: IllegalStateException -> L19
        if (this.audioTrack.getPlayState() == 3) goto L17;
        AudioTrackStartErrorCode r2 = AudioTrackStartErrorCode.AUDIO_TRACK_START_STATE_MISMATCH;
        StringBuilder r3 = a.a("AudioTrack.play failed - incorrect state :");
        r3.append(this.audioTrack.getPlayState());
        reportWebRtcAudioTrackStartError(r2, r3.toString());
    L15:
        releaseAudioResources();
        return false;
    L17:
        AudioTrackThread r4 = new AudioTrackThread(this, "AudioTrackJavaThread");
        this.audioThread = r4;
        f.h(r4, "\u200borg.twebrtc.voiceengine.WebRtcAudioTrack").start();
        return true;
    L19:
        e = move-exception;
        AudioTrackStartErrorCode r5 = AudioTrackStartErrorCode.AUDIO_TRACK_START_EXCEPTION;
        StringBuilder r6 = a.a("AudioTrack.play failed: ");
        r6.append(e.getMessage());
        reportWebRtcAudioTrackStartError(r5, r6.toString());
        goto L15
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    private boolean stopPlayout() {
        this.threadChecker.checkIsOnValidThread();
        Logging.d("WebRtcAudioTrack", "stopPlayout");
        if (this.audioThread == null) goto L5;
        boolean r1 = true;
    L6:
        assertTrue(r1);
        logUnderrunCount();
        this.audioThread.stopThread();
        Logging.d("WebRtcAudioTrack", "Stopping the AudioTrackThread...");
        this.audioThread.interrupt();
        if (ThreadUtils.joinUninterruptibly(this.audioThread, 2000) == true) goto L9;
        Logging.e("WebRtcAudioTrack", "Join of AudioTrackThread timed out.");
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrack");
    L9:
        Logging.d("WebRtcAudioTrack", "AudioTrackThread has now been stopped.");
        this.audioThread = null;
        releaseAudioResources();
        return true;
    L5:
        r1 = false;
        goto L6
    }
}
