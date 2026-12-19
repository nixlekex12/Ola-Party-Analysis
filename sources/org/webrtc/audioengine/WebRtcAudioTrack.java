package org.webrtc.audioengine;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import com.google.android.gms.internal.ads.x1;
import com.google.android.gms.internal.ads.y1;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
class WebRtcAudioTrack {
    private final AudioManager audioManager;
    private AudioTrackThread audioThread;
    private AudioTrack audioTrack;
    private int bufferedPlaySamples;
    private ByteBuffer byteBuffer;
    private int channel;
    private final Context context;
    final String logTag;
    private AudioRoutingChangedListener mAudioRoutingChangedListener;
    private boolean mIsAlreadyMute;
    private int mMinBufSize;
    private byte[] mMuteData;
    private final long nativeAudioTrack;
    private int playPosition;
    private int sampleRate;

    private class AudioTrackThread extends Thread {
        private volatile boolean keepAlive;
        final /* synthetic */ WebRtcAudioTrack this$0;

        public AudioTrackThread(WebRtcAudioTrack r1, String r2) {
            this.this$0 = r1;
            super(f.f(r2, "\u200borg.webrtc.audioengine.WebRtcAudioTrack$AudioTrackThread"));
            this.keepAlive = true;
        }

        @TargetApi(21)
        private int writeOnLollipop(AudioTrack r2, ByteBuffer r3, int r4) {
            return r2.write(r3, r4, 0);
        }

        private int writePreLollipop(AudioTrack r2, ByteBuffer r3, int r4) {
            return r2.write(r3.array(), r3.arrayOffset(), r4);
        }

        public void joinThread() {
            this.keepAlive = false;
        L4:
            if (isAlive() == false) goto L22;
            int r1 = 0;
        L7:
            if (r1 >= 3) goto L18;
            join(2000);     // Catch: InterruptedException -> L21
            if (isAlive() == false) goto L18;
            WebRtcAudioTrack.access$100(this.this$0, "AudioTrackThread " + getId() + " may block " + r1 + ", call stack :");     // Catch: InterruptedException -> L21
            StackTraceElement[] r2 = getStackTrace();     // Catch: InterruptedException -> L21
            if (r2 == null) goto L16;
            int r3 = r2.length;     // Catch: InterruptedException -> L21
            int r4 = 0;
        L14:
            if (r4 >= r3) goto L16;
            WebRtcAudioTrack.access$100(this.this$0, r2[r4].toString());     // Catch: InterruptedException -> L21
            r4 = r4 + 1;     // Catch: InterruptedException -> L21
        L16:
            r1 = r1 + 1;     // Catch: InterruptedException -> L21
        L18:
            if (isAlive() == false) goto L4;
            join();     // Catch: InterruptedException -> L21
            goto L4
        L22:
            WebRtcAudioTrack.access$100(this.this$0, "AudioTrack thread exist " + getId());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            WebRtcAudioTrack.access$100(this.this$0, "AudioTrackJava: Thread" + WebRtcAudioTrack.access$000());
            WebRtcAudioTrack.access$200(this.this$0).play();     // Catch: Exception -> L40
            boolean r2 = true;
            if (WebRtcAudioTrack.access$200(this.this$0).getPlayState() != 3) goto L6;
            boolean r0 = true;
        L7:
            WebRtcAudioTrack.access$300(r0);     // Catch: Exception -> L40
            int r1 = WebRtcAudioTrack.access$500(this.this$0).capacity();
        L10:
            if (this.keepAlive == false) goto L43;
            WebRtcAudioTrack r3 = this.this$0;
            WebRtcAudioTrack.access$800(r3, r1, WebRtcAudioTrack.access$600(r3), WebRtcAudioTrack.access$700(this.this$0));
            if (r1 > WebRtcAudioTrack.access$500(this.this$0).remaining()) goto L14;
            boolean r4 = true;
        L15:
            WebRtcAudioTrack.access$300(r4);
            if (WebRtcAudioTrack.runningOnLollipopOrHigher() == false) goto L18;
            int r5 = writeOnLollipop(WebRtcAudioTrack.access$200(this.this$0), WebRtcAudioTrack.access$500(this.this$0), r1);
        L19:
            WebRtcAudioTrack r6 = this.this$0;
            WebRtcAudioTrack.access$702(r6, WebRtcAudioTrack.access$700(r6) + (r5 >> 1));
            int r7 = WebRtcAudioTrack.access$200(this.this$0).getPlaybackHeadPosition() * WebRtcAudioTrack.access$900(this.this$0);
            if (r7 >= WebRtcAudioTrack.access$1000(this.this$0)) goto L22;
            WebRtcAudioTrack.access$1002(this.this$0, 0);
        L22:
            WebRtcAudioTrack r8 = this.this$0;
            WebRtcAudioTrack.access$702(r8, WebRtcAudioTrack.access$700(r8) - (r7 - WebRtcAudioTrack.access$1000(this.this$0)));
            WebRtcAudioTrack.access$1002(this.this$0, r7);
            WebRtcAudioTrack r9 = this.this$0;
            WebRtcAudioTrack.access$1100(r9, WebRtcAudioTrack.access$600(r9), WebRtcAudioTrack.access$1000(this.this$0));
            if (Build.VERSION.SDK_INT < 24) goto L25;
            int r10 = org.twebrtc.audio.a.a(WebRtcAudioTrack.access$200(this.this$0));
            WebRtcAudioTrack r11 = this.this$0;
            WebRtcAudioTrack.access$1200(r11, WebRtcAudioTrack.access$600(r11), r10);
        L25:
            if (r5 == r1) goto L29;
            WebRtcAudioTrack.access$400(this.this$0, "AudioTrack.write failed: " + r5);
            if (r5 != (-3)) goto L29;
            this.keepAlive = false;
        L29:
            WebRtcAudioTrack.access$500(this.this$0).rewind();
            goto L10
        L18:
            r5 = writePreLollipop(WebRtcAudioTrack.access$200(this.this$0), WebRtcAudioTrack.access$500(this.this$0), r1);
            goto L19
        L14:
            r4 = false;
            goto L15
        L43:
            WebRtcAudioTrack.access$200(this.this$0).stop();     // Catch: Exception -> L32
        L35:
            if (WebRtcAudioTrack.access$200(this.this$0).getPlayState() == 1) goto L38;
            r2 = false;
        L38:
            WebRtcAudioTrack.access$300(r2);
            WebRtcAudioTrack.access$200(this.this$0).flush();
            WebRtcAudioTrack r12 = this.this$0;
            WebRtcAudioTrack.access$1100(r12, WebRtcAudioTrack.access$600(r12), 0);
            return;
        L32:
            e = move-exception;
            WebRtcAudioTrack.access$400(this.this$0, "AudioTrack.stop failed: " + e.getMessage());
            goto L35
        L6:
            r0 = false;
        L40:
            e = move-exception;
            WebRtcAudioTrack.access$400(this.this$0, "AudioTrack.play failed: " + e.getMessage());
        }
    }

    WebRtcAudioTrack(Context r2, long r3) {
        this.sampleRate = 44100;
        this.channel = 2;
        this.logTag = "AudioTrackJava: ";
        this.context = r2;
        this.nativeAudioTrack = r3;
        this.audioManager = (AudioManager) r2.getSystemService("audio");
        if (isSupportRoutingChangedListener() == false) goto L6;
        this.mAudioRoutingChangedListener = new AudioRoutingChangedListener();
        return;
    }

    static /* synthetic */ String access$000() {
        return getThreadInfo();
    }

    static /* synthetic */ void access$100(WebRtcAudioTrack r0, String r1) {
        r0.doLog(r1);
    }

    static /* synthetic */ int access$1000(WebRtcAudioTrack r0) {
        return r0.playPosition;
    }

    static /* synthetic */ int access$1002(WebRtcAudioTrack r0, int r1) {
        r0.playPosition = r1;
        return r1;
    }

    static /* synthetic */ void access$1100(WebRtcAudioTrack r0, long r1, int r3) {
        r0.nativeSetPlayPos(r1, r3);
    }

    static /* synthetic */ void access$1200(WebRtcAudioTrack r0, long r1, int r3) {
        r0.nativeSetPlayUnderRunCount(r1, r3);
    }

    static /* synthetic */ AudioTrack access$200(WebRtcAudioTrack r0) {
        return r0.audioTrack;
    }

    static /* synthetic */ void access$300(boolean r0) {
        assertTrue(r0);
    }

    static /* synthetic */ void access$400(WebRtcAudioTrack r0, String r1) {
        r0.doLogErr(r1);
    }

    static /* synthetic */ ByteBuffer access$500(WebRtcAudioTrack r0) {
        return r0.byteBuffer;
    }

    static /* synthetic */ long access$600(WebRtcAudioTrack r2) {
        return r2.nativeAudioTrack;
    }

    static /* synthetic */ int access$700(WebRtcAudioTrack r0) {
        return r0.bufferedPlaySamples;
    }

    static /* synthetic */ int access$702(WebRtcAudioTrack r0, int r1) {
        r0.bufferedPlaySamples = r1;
        return r1;
    }

    static /* synthetic */ void access$800(WebRtcAudioTrack r0, int r1, long r2, int r4) {
        r0.nativeGetPlayoutData(r1, r2, r4);
    }

    static /* synthetic */ int access$900(WebRtcAudioTrack r0) {
        return r0.channel;
    }

    private static void assertTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    private void doLog(String r3) {
        AudioManagerAndroid.doLog("AudioTrackJava: " + r3);
    }

    private void doLogErr(String r3) {
        AudioManagerAndroid.doLog("AudioTrackJava: [Error]" + r3);
    }

    private int getNativeSampleRate() {
        if (runningOnJellyBeanMR1OrHigher() == true) goto L5;
        return 44100;
    L5:
        String r0 = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (r0 != null) goto L9;
        return 44100;
    L9:
        return Integer.parseInt(r0);
    }

    private static String getThreadInfo() {
        return "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
    }

    private boolean initPlayout(int r12, int r13, int r14) {
        doLog("WebRtcAudioTrack:initPlayout(sampleRate=" + r12 + ", channels=" + r13 + ", streamType=" + r14 + ")");
        if (r13 != 2) goto L5;
        int r5 = 12;
    L6:
        int r1 = (r13 * 2) * (r12 / 100);
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1);
        this.byteBuffer = r2;
        this.mMuteData = new byte[r2.array().length];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioTrack);
        this.bufferedPlaySamples = 0;
        this.channel = r13;
        this.playPosition = 0;
        int r15 = AudioTrack.getMinBufferSize(r12, r5, 2);
        this.mMinBufSize = r15;
        if ((r15 % r1) == 0) goto L11;
        int r0 = ((r15 / r1) + 1) * r1;
        int r3 = r1 * 10;
        if (r0 >= r3) goto L21;
        r0 = r3;
    L21:
        this.audioTrack = new AudioTrack(r14, r12, r5, 2, r0, 1);     // Catch: IllegalArgumentException -> L18
        int r16 = (int) ((((((double) r0) * 1000.0d) / 2.0d) / ((double) this.channel)) / ((double) r12));
        doLog("AudioTrackJava: getMinBufferSize: " + r15 + ", playBufSize: " + r0 + ", bufferMs: " + r16 + ", streamType: " + r14);
        nativeSetTrackBufferSizeMs(r16);
        if (this.audioTrack.getState() == 1) goto L17;
        doLogErr("Initialization of audio track failed >> " + this.audioTrack.getState());
        this.audioTrack.release();
        this.audioTrack = null;
        return false;
    L17:
        return true;
    L18:
        e = move-exception;
        doLogErr(e.getMessage());
        return false;
    L11:
        r0 = r15;
        goto L21
    L5:
        r5 = 4;
        goto L6
    }

    private boolean isSupportRoutingChangedListener() {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        return true;
    L5:
        return false;
    }

    static String modeToString(int r1) {
        if (r1 != 0) goto L4;
        return "MODE_NORMAL";
    L4:
        if (r1 != 1) goto L6;
        return "MODE_RINGTONE";
    L6:
        if (r1 != 2) goto L8;
        return "MODE_IN_CALL";
    L8:
        if (r1 == 3) goto L11;
        return "MODE_INVALID";
    L11:
        return "MODE_IN_COMMUNICATION";
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer r1, long r2);

    private native void nativeGetPlayoutData(int r1, long r2, int r4);

    private native long nativeGetTickCount();

    private native void nativeSetPlayPos(long r1, int r3);

    private native void nativeSetPlayUnderRunCount(long r1, int r3);

    private native void nativeSetTrackBufferSizeMs(int r1);

    private static boolean runningOnJellyBeanMR1OrHigher() {
        return true;
    }

    private static boolean runningOnJellyBeanOrHigher() {
        return true;
    }

    public static boolean runningOnLollipopOrHigher() {
        return true;
    }

    private boolean startPlayout() {
        if (this.audioTrack == null) goto L16;
        doLog("startPlayout");
        if (this.audioThread != null) goto L7;
        boolean r0 = true;
    L8:
        assertTrue(r0);
        if (this.audioTrack.getState() == 1) goto L12;
        doLogErr("Audio track is not successfully initialized >> " + this.audioTrack.getState());
        this.audioTrack.release();
        this.audioTrack = null;
        return false;
    L12:
        AudioTrackThread r1 = new AudioTrackThread(this, "YY_Aud_Track_Java");
        this.audioThread = r1;
        f.h(r1, "\u200borg.webrtc.audioengine.WebRtcAudioTrack").start();
        if (isSupportRoutingChangedListener() == false) goto L15;
        x1.a(this.audioTrack, this.mAudioRoutingChangedListener, null);
    L15:
        return true;
    L7:
        r0 = false;
        goto L8
    L16:
        return false;
    }

    private boolean stopPlayout() {
        if (this.audioTrack == null) goto L19;
        doLog("stopPlayout...begin");
        if (this.audioThread == null) goto L7;
        boolean r0 = true;
    L8:
        assertTrue(r0);
        this.audioThread.joinThread();
        this.audioThread = null;
        if (Build.VERSION.SDK_INT < 24) goto L12;
        nativeSetPlayUnderRunCount(this.nativeAudioTrack, 0);
    L12:
        if (this.audioTrack != null) goto L14;
    L17:
        doLog("stopPlayout...end");
        this.mIsAlreadyMute = false;
        return true;
    L14:
        if (isSupportRoutingChangedListener() == false) goto L16;
        y1.a(this.audioTrack, this.mAudioRoutingChangedListener);
    L16:
        this.audioTrack.release();
        this.audioTrack = null;
        goto L17
    L7:
        r0 = false;
        goto L8
    L19:
        return false;
    }
}
