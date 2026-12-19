package org.twebrtc;

import android.content.Context;
import android.os.Process;
import androidx.annotation.Nullable;
import java.util.List;
import org.twebrtc.audio.AudioDeviceModule;
import org.twebrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes12.dex */
public class PeerConnectionFactory {

    @Deprecated
    public static final String VIDEO_FRAME_EMIT_TRIAL = "VideoFrameEmit";
    public static volatile boolean internalTracerInitialized;

    @Nullable
    public static ThreadInfo staticNetworkThread;

    @Nullable
    public static ThreadInfo staticSignalingThread;

    @Nullable
    public static ThreadInfo staticWorkerThread;
    public long nativeFactory;

    @Nullable
    public volatile ThreadInfo networkThread;

    @Nullable
    public volatile ThreadInfo signalingThread;

    @Nullable
    public volatile ThreadInfo workerThread;

    /* JADX INFO: renamed from: org.twebrtc.PeerConnectionFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        public AudioDecoderFactoryFactory audioDecoderFactoryFactory;

        @Nullable
        public AudioDeviceModule audioDeviceModule;
        public AudioEncoderFactoryFactory audioEncoderFactoryFactory;

        @Nullable
        public AudioProcessingFactory audioProcessingFactory;

        @Nullable
        public FecControllerFactoryFactoryInterface fecControllerFactoryFactory;

        @Nullable
        public NetEqFactoryFactory neteqFactoryFactory;

        @Nullable
        public NetworkControllerFactoryFactory networkControllerFactoryFactory;

        @Nullable
        public NetworkStatePredictorFactoryFactory networkStatePredictorFactoryFactory;

        @Nullable
        public Options options;

        @Nullable
        public VideoDecoderFactory videoDecoderFactory;

        @Nullable
        public VideoEncoderFactory videoEncoderFactory;

        public Builder() {
            this.audioEncoderFactoryFactory = new BuiltinAudioEncoderFactoryFactory();
            this.audioDecoderFactoryFactory = new BuiltinAudioDecoderFactoryFactory();
        }

        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public PeerConnectionFactory createPeerConnectionFactory() {
            PeerConnectionFactory.access$100();
            if (this.audioDeviceModule != null) goto L5;
            this.audioDeviceModule = JavaAudioDeviceModule.builder(ContextUtils.getApplicationContext()).createAudioDeviceModule();
        L5:
            Context r2 = ContextUtils.getApplicationContext();
            Options r3 = this.options;
            long r4 = this.audioDeviceModule.getNativeAudioDeviceModulePointer();
            long r6 = this.audioEncoderFactoryFactory.createNativeAudioEncoderFactory();
            long r8 = this.audioDecoderFactoryFactory.createNativeAudioDecoderFactory();
            VideoEncoderFactory r10 = this.videoEncoderFactory;
            VideoDecoderFactory r11 = this.videoDecoderFactory;
            AudioProcessingFactory r1 = this.audioProcessingFactory;
            long r12 = 0;
            if (r1 != null) goto L8;
            long r14 = 0;
        L9:
            FecControllerFactoryFactoryInterface r5 = this.fecControllerFactoryFactory;
            if (r5 != null) goto L12;
            long r16 = 0;
        L13:
            NetworkControllerFactoryFactory r7 = this.networkControllerFactoryFactory;
            if (r7 != null) goto L16;
            long r18 = 0;
        L17:
            NetworkStatePredictorFactoryFactory r9 = this.networkStatePredictorFactoryFactory;
            if (r9 != null) goto L20;
            long r20 = 0;
        L21:
            NetEqFactoryFactory r13 = this.neteqFactoryFactory;
            if (r13 == null) goto L26;
            r12 = r13.createNativeNetEqFactory();
        L26:
            return PeerConnectionFactory.access$200(r2, r3, r4, r6, r8, r10, r11, r14, r16, r18, r20, r12);
        L20:
            r20 = r9.createNativeNetworkStatePredictorFactory();
            goto L21
        L16:
            r18 = r7.createNativeNetworkControllerFactory();
            goto L17
        L12:
            r16 = r5.createNative();
            goto L13
        L8:
            r14 = r1.createNative();
            goto L9
        }

        public Builder setAudioDecoderFactoryFactory(AudioDecoderFactoryFactory r2) {
            if (r2 == null) goto L6;
            this.audioDecoderFactoryFactory = r2;
            return this;
        L6:
            throw new IllegalArgumentException("PeerConnectionFactory.Builder does not accept a null AudioDecoderFactoryFactory.");
        }

        public Builder setAudioDeviceModule(AudioDeviceModule r1) {
            this.audioDeviceModule = r1;
            return this;
        }

        public Builder setAudioEncoderFactoryFactory(AudioEncoderFactoryFactory r2) {
            if (r2 == null) goto L6;
            this.audioEncoderFactoryFactory = r2;
            return this;
        L6:
            throw new IllegalArgumentException("PeerConnectionFactory.Builder does not accept a null AudioEncoderFactoryFactory.");
        }

        public Builder setAudioProcessingFactory(AudioProcessingFactory r2) {
            if (r2 == null) goto L6;
            this.audioProcessingFactory = r2;
            return this;
        L6:
            throw new NullPointerException("PeerConnectionFactory builder does not accept a null AudioProcessingFactory.");
        }

        public Builder setFecControllerFactoryFactoryInterface(FecControllerFactoryFactoryInterface r1) {
            this.fecControllerFactoryFactory = r1;
            return this;
        }

        public Builder setNetEqFactoryFactory(NetEqFactoryFactory r1) {
            this.neteqFactoryFactory = r1;
            return this;
        }

        public Builder setNetworkControllerFactoryFactory(NetworkControllerFactoryFactory r1) {
            this.networkControllerFactoryFactory = r1;
            return this;
        }

        public Builder setNetworkStatePredictorFactoryFactory(NetworkStatePredictorFactoryFactory r1) {
            this.networkStatePredictorFactoryFactory = r1;
            return this;
        }

        public Builder setOptions(Options r1) {
            this.options = r1;
            return this;
        }

        public Builder setVideoDecoderFactory(VideoDecoderFactory r1) {
            this.videoDecoderFactory = r1;
            return this;
        }

        public Builder setVideoEncoderFactory(VideoEncoderFactory r1) {
            this.videoEncoderFactory = r1;
            return this;
        }
    }

    public static class InitializationOptions {
        public final Context applicationContext;
        public final boolean enableInternalTracer;
        public final String fieldTrials;

        @Nullable
        public Loggable loggable;

        @Nullable
        public Logging.Severity loggableSeverity;
        public final NativeLibraryLoader nativeLibraryLoader;
        public final String nativeLibraryName;

        public static class Builder {
            public final Context applicationContext;
            public boolean enableInternalTracer;
            public String fieldTrials;

            @Nullable
            public Loggable loggable;

            @Nullable
            public Logging.Severity loggableSeverity;
            public NativeLibraryLoader nativeLibraryLoader;
            public String nativeLibraryName;

            public Builder(Context r2) {
                this.fieldTrials = "";
                this.nativeLibraryLoader = new NativeLibrary.DefaultLoader();
                this.nativeLibraryName = "twebrtc_so";
                this.applicationContext = r2;
            }

            public InitializationOptions createInitializationOptions() {
                return new InitializationOptions(this.applicationContext, this.fieldTrials, this.enableInternalTracer, this.nativeLibraryLoader, this.nativeLibraryName, this.loggable, this.loggableSeverity, null);
            }

            public Builder setEnableInternalTracer(boolean r1) {
                this.enableInternalTracer = r1;
                return this;
            }

            public Builder setFieldTrials(String r1) {
                this.fieldTrials = r1;
                return this;
            }

            public Builder setInjectableLogger(Loggable r1, Logging.Severity r2) {
                this.loggable = r1;
                this.loggableSeverity = r2;
                return this;
            }

            public Builder setNativeLibraryLoader(NativeLibraryLoader r1) {
                this.nativeLibraryLoader = r1;
                return this;
            }

            public Builder setNativeLibraryName(String r1) {
                this.nativeLibraryName = r1;
                return this;
            }
        }

        public InitializationOptions(Context r1, String r2, boolean r3, NativeLibraryLoader r4, String r5, @Nullable Loggable r6, @Nullable Logging.Severity r7) {
            this.applicationContext = r1;
            this.fieldTrials = r2;
            this.enableInternalTracer = r3;
            this.nativeLibraryLoader = r4;
            this.nativeLibraryName = r5;
            this.loggable = r6;
            this.loggableSeverity = r7;
        }

        public /* synthetic */ InitializationOptions(Context r1, String r2, boolean r3, NativeLibraryLoader r4, String r5, Loggable r6, Logging.Severity r7, AnonymousClass1 r8) {
            this(r1, r2, r3, r4, r5, r6, r7);
        }

        public static Builder builder(Context r1) {
            return new Builder(r1);
        }
    }

    public static class Options {
        public boolean disableEncryption;
        public boolean disableNetworkMonitor;
        public int networkIgnoreMask;

        public Options() {
        }

        @CalledByNative("Options")
        public boolean getDisableEncryption() {
            return this.disableEncryption;
        }

        @CalledByNative("Options")
        public boolean getDisableNetworkMonitor() {
            return this.disableNetworkMonitor;
        }

        @CalledByNative("Options")
        public int getNetworkIgnoreMask() {
            return this.networkIgnoreMask;
        }
    }

    public static class ThreadInfo {
        public final Thread thread;
        public final int tid;

        public ThreadInfo(Thread r1, int r2) {
            this.thread = r1;
            this.tid = r2;
        }

        public static ThreadInfo getCurrent() {
            return new ThreadInfo(Thread.currentThread(), Process.myTid());
        }
    }

    @CalledByNative
    public PeerConnectionFactory(long r4) {
        checkInitializeHasBeenCalled();
        if (r4 == 0) goto L7;
        this.nativeFactory = r4;
        return;
    L7:
        throw new RuntimeException("Failed to initialize PeerConnectionFactory!");
    }

    public static /* synthetic */ void access$100() {
        checkInitializeHasBeenCalled();
    }

    public static /* synthetic */ PeerConnectionFactory access$200(Context r1, Options r2, long r3, long r5, long r7, VideoEncoderFactory r9, VideoDecoderFactory r10, long r11, long r13, long r15, long r17, long r19) {
        return nativeCreatePeerConnectionFactory(r1, r2, r3, r5, r7, r9, r10, r11, r13, r15, r17, r19);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public static void checkInitializeHasBeenCalled() {
        if (NativeLibrary.isLoaded() == false) goto L8;
        if (ContextUtils.getApplicationContext() == null) goto L8;
        return;
    L8:
        throw new IllegalStateException("PeerConnectionFactory.initialize was not called before creating a PeerConnectionFactory.");
    }

    private void checkPeerConnectionFactoryExists() {
        if (this.nativeFactory == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("PeerConnectionFactory has been disposed.");
    }

    public static String fieldTrialsFindFullName(String r1) {
        if (NativeLibrary.isLoaded() == true) goto L7;
        return "";
    L7:
        return nativeFindFieldTrialsFullName(r1);
    }

    public static void initialize(InitializationOptions r2) {
        ContextUtils.initialize(r2.applicationContext);
        NativeLibrary.initialize(r2.nativeLibraryLoader, r2.nativeLibraryName);
        nativeInitializeAndroidGlobals();
        nativeInitializeFieldTrials(r2.fieldTrials);
        if (r2.enableInternalTracer == true) goto L5;
    L7:
        Loggable r0 = r2.loggable;
        if (r0 == null) goto L10;
        Logging.injectLoggable(r0, r2.loggableSeverity);
        nativeInjectLoggable(new JNILogging(r2.loggable), r2.loggableSeverity.ordinal());
        return;
    L10:
        Logging.d("PeerConnectionFactory", "PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.");
        Logging.deleteInjectedLoggable();
        nativeDeleteLoggable();
        return;
    L5:
        if (internalTracerInitialized == true) goto L7;
        initializeInternalTracer();
        goto L7
    }

    @Deprecated
    public static void initializeFieldTrials(String r0) {
        nativeInitializeFieldTrials(r0);
    }

    public static void initializeInternalTracer() {
        internalTracerInitialized = true;
        nativeInitializeInternalTracer();
    }

    public static native long nativeCreateAudioSource(long r0, MediaConstraints r2);

    public static native long nativeCreateAudioTrack(long r0, String r2, long r3);

    public static native long nativeCreateLocalMediaStream(long r0, String r2);

    public static native long nativeCreatePeerConnection(long r0, PeerConnection.RTCConfiguration r2, MediaConstraints r3, long r4, SSLCertificateVerifier r6);

    public static native PeerConnectionFactory nativeCreatePeerConnectionFactory(Context r0, Options r1, long r2, long r4, long r6, VideoEncoderFactory r8, VideoDecoderFactory r9, long r10, long r12, long r14, long r16, long r18);

    public static native long nativeCreateVideoSource(long r0, boolean r2, boolean r3);

    public static native long nativeCreateVideoTrack(long r0, String r2, long r3);

    public static native void nativeDeleteLoggable();

    public static native String nativeFindFieldTrialsFullName(String r0);

    public static native void nativeFreeFactory(long r0);

    public static native long nativeGetNativePeerConnectionFactory(long r0);

    public static native void nativeInitializeAndroidGlobals();

    public static native void nativeInitializeFieldTrials(String r0);

    public static native void nativeInitializeInternalTracer();

    public static native void nativeInjectLoggable(JNILogging r0, int r1);

    public static native void nativePrintStackTrace(int r0);

    public static native void nativeShutdownInternalTracer();

    public static native boolean nativeStartAecDump(long r0, int r2, int r3);

    public static native boolean nativeStartInternalTracingCapture(String r0);

    public static native void nativeStopAecDump(long r0);

    public static native void nativeStopInternalTracingCapture();

    @CalledByNative
    private void onNetworkThreadReady() {
        this.networkThread = ThreadInfo.getCurrent();
        staticNetworkThread = this.networkThread;
        Logging.d("PeerConnectionFactory", "onNetworkThreadReady");
    }

    @CalledByNative
    private void onSignalingThreadReady() {
        this.signalingThread = ThreadInfo.getCurrent();
        staticSignalingThread = this.signalingThread;
        Logging.d("PeerConnectionFactory", "onSignalingThreadReady");
    }

    @CalledByNative
    private void onWorkerThreadReady() {
        this.workerThread = ThreadInfo.getCurrent();
        staticWorkerThread = this.workerThread;
        Logging.d("PeerConnectionFactory", "onWorkerThreadReady");
    }

    public static void printStackTrace(@Nullable ThreadInfo r6, boolean r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        String r0 = r6.thread.getName();
        StackTraceElement[] r1 = r6.thread.getStackTrace();
        if (r1.length <= 0) goto L9;
        Logging.w("PeerConnectionFactory", r0 + " stacktrace:");
        int r2 = r1.length;
        int r4 = 0;
    L7:
        if (r4 >= r2) goto L9;
        Logging.w("PeerConnectionFactory", r1[r4].toString());
        r4 = r4 + 1;
    L9:
        if (r7 == false) goto L13;
        Logging.w("PeerConnectionFactory", "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***");
        Logging.w("PeerConnectionFactory", "pid: " + Process.myPid() + ", tid: " + r6.tid + ", name: " + r0 + "  >>> WebRTC <<<");
        nativePrintStackTrace(r6.tid);
        return;
    }

    @Deprecated
    public static void printStackTraces() {
        printStackTrace(staticNetworkThread, false);
        printStackTrace(staticWorkerThread, false);
        printStackTrace(staticSignalingThread, false);
    }

    public static void shutdownInternalTracer() {
        internalTracerInitialized = false;
        nativeShutdownInternalTracer();
    }

    public static boolean startInternalTracingCapture(String r0) {
        return nativeStartInternalTracingCapture(r0);
    }

    public static void stopInternalTracingCapture() {
        nativeStopInternalTracingCapture();
    }

    public AudioSource createAudioSource(MediaConstraints r4) {
        checkPeerConnectionFactoryExists();
        return new AudioSource(nativeCreateAudioSource(this.nativeFactory, r4));
    }

    public AudioTrack createAudioTrack(String r6, AudioSource r7) {
        checkPeerConnectionFactoryExists();
        return new AudioTrack(nativeCreateAudioTrack(this.nativeFactory, r6, r7.getNativeAudioSource()));
    }

    public MediaStream createLocalMediaStream(String r4) {
        checkPeerConnectionFactoryExists();
        return new MediaStream(nativeCreateLocalMediaStream(this.nativeFactory, r4));
    }

    @Nullable
    @Deprecated
    public PeerConnection createPeerConnection(List<PeerConnection.IceServer> r2, MediaConstraints r3, PeerConnection.Observer r4) {
        PeerConnection.RTCConfiguration r0 = new PeerConnection.RTCConfiguration(r2);
        r0.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
        return createPeerConnection(r0, r3, r4);
    }

    @Nullable
    public PeerConnection createPeerConnection(List<PeerConnection.IceServer> r2, PeerConnection.Observer r3) {
        PeerConnection.RTCConfiguration r0 = new PeerConnection.RTCConfiguration(r2);
        r0.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
        return createPeerConnection(r0, r3);
    }

    @Nullable
    @Deprecated
    public PeerConnection createPeerConnection(PeerConnection.RTCConfiguration r2, MediaConstraints r3, PeerConnection.Observer r4) {
        return createPeerConnectionInternal(r2, r3, r4, null);
    }

    @Nullable
    public PeerConnection createPeerConnection(PeerConnection.RTCConfiguration r2, PeerConnection.Observer r3) {
        return createPeerConnection(r2, null, r3);
    }

    @Nullable
    public PeerConnection createPeerConnection(PeerConnection.RTCConfiguration r3, PeerConnectionDependencies r4) {
        return createPeerConnectionInternal(r3, null, r4.getObserver(), r4.getSSLCertificateVerifier());
    }

    @Nullable
    public PeerConnection createPeerConnectionInternal(PeerConnection.RTCConfiguration r10, MediaConstraints r11, PeerConnection.Observer r12, SSLCertificateVerifier r13) {
        checkPeerConnectionFactoryExists();
        long r4 = PeerConnection.createNativePeerConnectionObserver(r12);
        if (r4 != 0) goto L5;
        return null;
    L5:
        long r14 = nativeCreatePeerConnection(this.nativeFactory, r10, r11, r4, r13);
        if (r14 != 0) goto L9;
        return null;
    L9:
        return new PeerConnection(r14);
    }

    public VideoSource createVideoSource(boolean r2) {
        return createVideoSource(r2, true);
    }

    public VideoSource createVideoSource(boolean r4, boolean r5) {
        checkPeerConnectionFactoryExists();
        return new VideoSource(nativeCreateVideoSource(this.nativeFactory, r4, r5));
    }

    public VideoTrack createVideoTrack(String r6, VideoSource r7) {
        checkPeerConnectionFactoryExists();
        return new VideoTrack(nativeCreateVideoTrack(this.nativeFactory, r6, r7.getNativeVideoTrackSource()));
    }

    public void dispose() {
        checkPeerConnectionFactoryExists();
        nativeFreeFactory(this.nativeFactory);
        this.networkThread = null;
        this.workerThread = null;
        this.signalingThread = null;
        this.nativeFactory = 0;
    }

    public long getNativeOwnedFactoryAndThreads() {
        checkPeerConnectionFactoryExists();
        return this.nativeFactory;
    }

    public long getNativePeerConnectionFactory() {
        checkPeerConnectionFactoryExists();
        return nativeGetNativePeerConnectionFactory(this.nativeFactory);
    }

    public void printInternalStackTraces(boolean r2) {
        printStackTrace(this.signalingThread, r2);
        printStackTrace(this.workerThread, r2);
        printStackTrace(this.networkThread, r2);
    }

    public boolean startAecDump(int r3, int r4) {
        checkPeerConnectionFactoryExists();
        return nativeStartAecDump(this.nativeFactory, r3, r4);
    }

    public void stopAecDump() {
        checkPeerConnectionFactoryExists();
        nativeStopAecDump(this.nativeFactory);
    }
}
