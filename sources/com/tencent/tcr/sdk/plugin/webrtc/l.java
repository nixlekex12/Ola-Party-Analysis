package com.tencent.tcr.sdk.plugin.webrtc;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.VideoFrameBufferCallback;
import com.tencent.tcr.sdk.plugin.bean.ClientMediaAck;
import com.tencent.tcr.sdk.plugin.bean.MobilePointerCmd;
import com.tencent.tcr.sdk.plugin.bean.PlanMeta;
import com.tencent.tcr.sdk.plugin.bean.ServerMediaAck;
import com.tencent.tcr.sdk.plugin.bean.ServerSession;
import com.tencent.tcr.sdk.plugin.bean.VideoProfile;
import com.tencent.tcr.sdk.plugin.impl.TcrSdkPlugin;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;
import org.twebrtc.AudioSource;
import org.twebrtc.AudioTrack;
import org.twebrtc.CameraEnumerator;
import org.twebrtc.CameraVideoCapturer;
import org.twebrtc.DataChannel;
import org.twebrtc.DefaultVideoDecoderFactory;
import org.twebrtc.DefaultVideoEncoderFactory;
import org.twebrtc.EglBase;
import org.twebrtc.Loggable;
import org.twebrtc.Logging;
import org.twebrtc.MediaStreamTrack;
import org.twebrtc.PeerConnection;
import org.twebrtc.PeerConnectionFactory;
import org.twebrtc.RtpTransceiver;
import org.twebrtc.SdpObserver;
import org.twebrtc.SessionDescription;
import org.twebrtc.SoftwareVideoDecoderFactory;
import org.twebrtc.SurfaceTextureHelper;
import org.twebrtc.VideoCapturer;
import org.twebrtc.VideoDecoderFactoryBase;
import org.twebrtc.VideoSink;
import org.twebrtc.VideoSource;
import org.twebrtc.VideoTrack;
import org.twebrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    public static final Executor v = null;
    public PeerConnectionFactory a;
    public PeerConnection b;
    public final r c;
    public i d;
    public j e;
    public final Map<String, DataChannel> f;
    public RtpTransceiver g;
    public VideoCapturer h;
    public VideoSource i;
    public SurfaceTextureHelper j;
    public final EglBase k;
    public VideoProfile l;
    public RtpTransceiver m;
    public AudioSource n;
    public VideoTrack o;
    public VideoSink p;
    public final Map<String, AudioTrack> q;
    public SessionDescription r;
    public boolean s;
    public com.tencent.tcr.sdk.plugin.manager.b t;
    public volatile JavaAudioDeviceModule u;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PeerConnection.PeerConnectionState.values().length];
            a = r0;
            r0[PeerConnection.PeerConnectionState.CONNECTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[PeerConnection.PeerConnectionState.DISCONNECTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[PeerConnection.PeerConnectionState.CLOSED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[PeerConnection.PeerConnectionState.FAILED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ l b;

        public b(l r1, g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.b;
            g r1 = this.a;
            r0.getClass();
            String r4 = "WebRTC-VideoJitterBufferMaxDelayMs/1000/WebRTC-ForceFastRender/Enabled/WebRTC-SEI-Callback/Enabled/";
            if (r1.f <= 0) goto L6;
            r4 = "WebRTC-VideoJitterBufferMaxDelayMs/1000/WebRTC-ForceFastRender/Enabled/WebRTC-SEI-Callback/Enabled/WebRTC-SoftDecodingThread/" + r1.f + "/";
        L6:
            if (r1.c == false) goto L14;
            String r2 = com.tencent.tcr.sdk.hide.h.a.getExternalFilesDir(null).getAbsolutePath() + File.separator + "tcg_streams";
            File r7 = new File(r2);
            if (r7.exists() == false) goto L10;
        L12:
            r4 = r4 + "WebRTC-DecoderDataDumpDirectory/" + r2.replace("/", ";") + "/";
            goto L14
        L10:
            if (com.tencent.component.utils.b.e(r7) == true) goto L12;
            com.tencent.component.utils.d.b("PeerConnectionClient", "createFactoryOptionsBuilder() mkdirs fail. dumpStreamDir=" + r2);
        L14:
            if (r1.d == false) goto L16;
            r4 = r4 + "WebRTC-Video-Low-Playout-Delay/Enabled/";
        L16:
            PeerConnectionFactory.InitializationOptions.Builder r3 = PeerConnectionFactory.InitializationOptions.builder(com.tencent.tcr.sdk.hide.h.a).setFieldTrials(r4);
            com.tencent.component.utils.d.a("PeerConnectionClient", "createFactoryOptionsBuilder() fieldTrails=" + r4);
            if (r1.b != null) goto L19;
            r1.b = new com.tencent.tcr.sdk.plugin.webrtc.d();
        L19:
            Loggable r5 = r1.b;
            int r6 = com.tencent.tcr.sdk.hide.a.a();
            if (r6 != 2) goto L22;
            Logging.Severity r8 = Logging.Severity.LS_VERBOSE;
        L26:
            r3.setInjectableLogger(r5, r8);
            if (TextUtils.isEmpty(r1.e) == true) goto L29;
            r3.setNativeLibraryLoader(new com.tencent.tcr.sdk.plugin.webrtc.c(r1.e));
        L29:
            PeerConnectionFactory.initialize(r3.createInitializationOptions());
            PeerConnectionFactory.Builder r9 = PeerConnectionFactory.builder();
            m r10 = new m(r0);
            if (r1.i == false) goto L32;
            com.tencent.component.utils.d.g("PeerConnectionClient", "ADM params: inputSampleRate: " + r1.j + ", useStereoInput: " + r1.k);
            JavaAudioDeviceModule.Builder r11 = JavaAudioDeviceModule.builder(com.tencent.tcr.sdk.hide.h.a).setUseStereoOutput(true).setAudioTrackStateCallback(r10).setUseStereoInput(r1.k).setInputSampleRate(r1.j).setEnableCustomAudioCapture(r1.i);
        L33:
            r0.u = r11.createAudioDeviceModule();
            r9.setAudioDeviceModule(r0.u);
            VideoFrameBufferCallback r12 = r1.g;
            if (r12 == null) goto L37;
            VideoDecoderFactoryBase r13 = new com.tencent.tcr.sdk.plugin.webrtc.b(r12);
        L40:
            r13.setDecoderObserver(new a0());
            r0.a = r9.setOptions(null).setVideoEncoderFactory(new DefaultVideoEncoderFactory(r0.k.getEglBaseContext(), true, false)).setVideoDecoderFactory(r13).createPeerConnectionFactory();
            PeerConnection.RTCConfiguration r14 = new PeerConnection.RTCConfiguration(Collections.emptyList());
            r14.audioJitterBufferMaxPackets = 20;
            r14.audioJitterBufferFastAccelerate = true;
            r14.bundlePolicy = PeerConnection.BundlePolicy.MAXBUNDLE;
            r14.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
            r14.enableImplicitRollback = true;
            PeerConnection r15 = r0.a.createPeerConnection(r14, r0.c);
            r0.b = r15;
            r0.g = r15.addTransceiver(MediaStreamTrack.MediaType.MEDIA_TYPE_VIDEO);
            r0.m = r0.b.addTransceiver(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO);
            return;
        L37:
            if (r1.a == false) goto L39;
            r13 = new DefaultVideoDecoderFactory(TcrSdkPlugin.getVideoDecoderEglBaseContext());
            goto L40
        L39:
            r13 = new SoftwareVideoDecoderFactory();
            goto L40
        L32:
            r11 = JavaAudioDeviceModule.builder(com.tencent.tcr.sdk.hide.h.a).setUseStereoOutput(true).setAudioTrackStateCallback(r10);
            goto L33
        L22:
            if (r6 == 3) goto L24;
            r8 = Logging.Severity.LS_WARNING;
            goto L26
        L24:
            r8 = Logging.Severity.LS_INFO;
            goto L26
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ SessionDescription a;
        public final /* synthetic */ l b;

        public c(l r1, SessionDescription r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.b;
            SessionDescription r1 = this.a;
            if (r0.s == false) goto L5;
            com.tencent.component.utils.d.l("PeerConnectionClient", "setRemoteDescriptionInner() mHasStop");
            return;
        L5:
            com.tencent.component.utils.d.g("PeerConnectionClient", "setRemoteDescriptionInner() sdp=" + r1);
            r0.r = r1;
            r0.b.setRemoteDescription(r0.d, r1);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ DataChannel.Observer b;
        public final /* synthetic */ l c;

        public d(l r1, String r2, DataChannel.Observer r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.c;
            String r1 = this.a;
            DataChannel.Observer r2 = this.b;
            if (r0.s == false) goto L7;
            String r3 = "createDataChannelInner() mHasStop";
        L5:
            com.tencent.component.utils.d.l("PeerConnectionClient", r3);
            return;
        L7:
            if (r0.f.containsKey(r1) == false) goto L9;
            r3 = "createDataChannelInner() label=" + r1 + " already exists.";
            goto L5
        L9:
            com.tencent.component.utils.d.g("PeerConnectionClient", "createDataChannelInner() label=" + r1);
            DataChannel r4 = r0.b.createDataChannel(r1, new DataChannel.Init());
            r4.registerObserver(r2);
            r0.f.put(r1, r4);
            if (r4.state() != DataChannel.State.OPEN) goto L14;
            r2.onStateChange();
            return;
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ ByteBuffer b;
        public final /* synthetic */ l c;

        public e(l r1, String r2, ByteBuffer r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.c;
            if (r0.s == false) goto L6;
            com.tencent.component.utils.d.l("PeerConnectionClient", "send() mHasStop");
            return;
        L6:
            DataChannel r1 = r0.f.get(this.a);
            if (r1 != null) goto L10;
            com.tencent.component.utils.d.l("PeerConnectionClient", "send() label=" + this.a + " channel null");
            return;
        L10:
            r1.send(new DataChannel.Buffer(this.b, false));
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ VideoSink a;
        public final /* synthetic */ l b;

        public f(l r1, VideoSink r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l r0 = this.b;
            VideoSink r1 = this.a;
            if (r0.s == false) goto L5;
            com.tencent.component.utils.d.l("PeerConnectionClient", "setRemoteVideoSinkInner() mHasStop");
            return;
        L5:
            VideoTrack r2 = r0.o;
            if (r2 != null) goto L9;
            r0.p = r1;
            String r3 = "setRemoteVideoSinkInner() cache";
        L8:
            com.tencent.component.utils.d.g("PeerConnectionClient", r3);
            return;
        L9:
            VideoSink r4 = r0.p;
            if (r4 == null) goto L12;
            r2.removeSink(r4);
            com.tencent.component.utils.d.g("PeerConnectionClient", "setRemoteVideoSinkInner() remove");
        L12:
            if (r1 == null) goto L16;
            r0.o.addSink(r1);
            r0.p = r1;
            r3 = "setRemoteVideoSinkInner() add";
            goto L8
        }
    }

    public static class g {
        public boolean a;
        public Loggable b;
        public boolean c;
        public boolean d;
        public String e;
        public int f;
        public VideoFrameBufferCallback g;
        public j h;
        public boolean i;
        public int j;
        public boolean k;

        public g() {
            this.a = true;
            this.b = new com.tencent.tcr.sdk.plugin.webrtc.d();
            this.c = false;
            this.d = false;
            this.e = "";
            this.f = -1;
        }

        public static /* synthetic */ j a(g r0) {
            return r0.h;
        }

        @NonNull
        public String toString() {
            return "Builder{, enableHwDecode=" + this.a + ", webrtcLogger=" + this.b + ", enableDumpStream=" + this.c + ", libraryPath='" + this.e + "', softDecodingThreadNum=" + this.f + ", videoFrameBufferCallback=" + this.g + ", enableLowLegacyRendering=" + this.d + ", peerConnectionEvents=" + this.h + '}';
        }
    }

    public final class h extends r {
        public final /* synthetic */ l a;

        public class a implements Runnable {
            public final /* synthetic */ h a;

            public a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.a.s == false) goto L6;
                com.tencent.component.utils.d.l("PeerConnectionClient", "onRenegotiationNeeded() mHasStop");
                return;
            L6:
                com.tencent.component.utils.d.g("PeerConnectionClient", "onRenegotiationNeeded() setLocalDescription");
                l r0 = this.a.a;
                r0.b.setLocalDescription(r0.d);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ PeerConnection.PeerConnectionState a;
            public final /* synthetic */ h b;

            public b(h r1, PeerConnection.PeerConnectionState r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.b;
                PeerConnection.PeerConnectionState r1 = this.a;
                l r2 = r0.a;
                if (r2.s == false) goto L6;
                String r3 = "PeerConnectionClient";
                String r4 = "onConnectionChangeInner() mHasStop";
            L5:
                com.tencent.component.utils.d.l(r3, r4);
                return;
            L6:
                j r5 = r2.e;
                if (r5 != null) goto L9;
                com.tencent.component.utils.d.g("PeerConnectionClient", "onConnectionChangeInner() mObserver=null newState=" + r1);
                return;
            L9:
                int r6 = a.a[r1.ordinal()];
                if (r6 != 1) goto L12;
                com.tencent.tcr.sdk.plugin.impl.m r7 = (com.tencent.tcr.sdk.plugin.impl.m) r5;
                byte[] r8 = r7.s;
                monitor-enter(r8);
            L71:
                th = move-exception;
                throw th;
            L50:
                if (r7.t != com.tencent.tcr.sdk.plugin.impl.m.j.b) goto L54;
                com.tencent.component.utils.d.g("TcrSessionImpl", "onConnected() mState=" + r7.t + " change to CONNECTED");     // Catch: Throwable -> L71
                com.tencent.tcr.sdk.plugin.impl.m.j r9 = com.tencent.tcr.sdk.plugin.impl.m.j.c;     // Catch: Throwable -> L71
            L52:
                r7.t = r9;     // Catch: Throwable -> L71
                r7.v = SystemClock.elapsedRealtime();     // Catch: Throwable -> L71
                r7.e();     // Catch: Throwable -> L71
                r7.g();     // Catch: Throwable -> L71
                monitor-exit(r8);     // Catch: Throwable -> L71
                com.tencent.tcr.sdk.plugin.impl.q r10 = com.tencent.tcr.sdk.plugin.impl.q.a.a;
                if (r10.b == false) goto L61;
                com.tencent.component.utils.d.a("TimeCost", "onConnected() mConnected=true");
            L62:
                String r11 = com.tencent.component.utils.h.a("log.tag.tcr.enable-remote-pointer", "");
                if (TextUtils.isEmpty(r11) == true) goto L83;
                boolean r12 = "true".equals(r11);
                if (r7.d == false) goto L67;
                r3 = "TcrSessionImpl";
                r4 = "mobileCmdPointer() is not supported.";
                goto L5
            L67:
                r7.i.a(new MobilePointerCmd(r12), null);
                return;
            L83:
                return;
            L61:
                long r13 = System.currentTimeMillis() - r10.a;
                com.tencent.component.utils.d.g("TimeCost", "Peer Connected cost: " + r13);
                int r14 = t.h;
                t.a.a.b.d = r13;
                r10.b = true;
                goto L62
            L54:
                if (r7.t != com.tencent.tcr.sdk.plugin.impl.m.j.e) goto L68;
                r7.k.cancel(false);     // Catch: Throwable -> L71
                r7.k = null;     // Catch: Throwable -> L71
                com.tencent.component.utils.d.g("TcrSessionImpl", "onConnected() mState=" + r7.t + " change to CONNECTED");     // Catch: Throwable -> L71
                r9 = com.tencent.tcr.sdk.plugin.impl.m.j.c;     // Catch: Throwable -> L71
                goto L52
            L68:
                com.tencent.component.utils.d.b("TcrSessionImpl", "onConnected() unexpected mState=" + r7.t);     // Catch: Throwable -> L71
                monitor-exit(r8);     // Catch: Throwable -> L71
                return;
            L12:
                if (r6 != 2) goto L14;
            L18:
                com.tencent.tcr.sdk.plugin.impl.m r15 = (com.tencent.tcr.sdk.plugin.impl.m) r5;
                byte[] r16 = r15.s;
                monitor-enter(r16);
            L44:
                th = move-exception;
                throw th;
            L21:
                if (r15.t != com.tencent.tcr.sdk.plugin.impl.m.j.c) goto L36;
                com.tencent.component.utils.d.g("TcrSessionImpl", "onDisconnection() mState=" + r15.t + " change to PENDING_RECONNECT");     // Catch: Throwable -> L44
                r15.t = com.tencent.tcr.sdk.plugin.impl.m.j.d;     // Catch: Throwable -> L44
                r15.a(TcrSession.Event.STATE_RECONNECTING, null);     // Catch: Throwable -> L44
                monitor-exit(r16);     // Catch: Throwable -> L44
                r15.u = false;
                com.tencent.tcr.sdk.plugin.manager.c r17 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
                monitor-enter(r17);
                r17.c = false;     // Catch: Throwable -> L32
                r17.a.clear();     // Catch: Throwable -> L32
                monitor-exit(r17);
                com.tencent.tcr.sdk.plugin.manager.g.e.a.a("disconnection", 1L);
                if (r15.k != null) goto L31;
                r15.k = com.tencent.tcr.sdk.hide.j.b.scheduleAtFixedRate(new com.tencent.tcr.sdk.plugin.impl.l(r15), 1, 3, TimeUnit.SECONDS);
                return;
            L31:
                com.tencent.component.utils.d.b("TcrSessionImpl", "onDisconnection() unexpected mReconnectFuture!=null");
                return;
            L32:
                th = move-exception;
                throw th;
            L36:
                if (r15.t != com.tencent.tcr.sdk.plugin.impl.m.j.f) goto L39;
                com.tencent.component.utils.d.g("TcrSessionImpl", "onDisconnection() mState=" + r15.t);     // Catch: Throwable -> L44
            L42:
                monitor-exit(r16);     // Catch: Throwable -> L44
                return;
            L39:
                if (r15.t != com.tencent.tcr.sdk.plugin.impl.m.j.e) goto L41;
                com.tencent.component.utils.d.g("TcrSessionImpl", "onDisconnection() mState=" + r15.t + " change to PENDING_RECONNECT");     // Catch: Throwable -> L44
                r15.t = com.tencent.tcr.sdk.plugin.impl.m.j.d;     // Catch: Throwable -> L44
                goto L42
            L41:
                com.tencent.component.utils.d.b("TcrSessionImpl", "onDisconnection() unexpected mState=" + r15.t);     // Catch: Throwable -> L44
                goto L42
            L14:
                if (r6 == 3) goto L18;
                if (r6 == 4) goto L18;
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ RtpTransceiver a;
            public final /* synthetic */ h b;

            public c(h r1, RtpTransceiver r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.b;
                RtpTransceiver r1 = this.a;
                if (r0.a.s == false) goto L5;
                com.tencent.component.utils.d.l("PeerConnectionClient", "onTrackInner() mHasStop");
                return;
            L5:
                r1.getReceiver().SetObserver(new q(r0));
                MediaStreamTrack r2 = r1.getReceiver().track();
                if ((r2 instanceof VideoTrack) == false) goto L11;
                l r3 = r0.a;
                VideoTrack r4 = (VideoTrack) r2;
                r3.o = r4;
                VideoSink r5 = r3.p;
                if (r5 == null) goto L11;
                r4.addSink(r5);
                com.tencent.component.utils.d.g("PeerConnectionClient", "onTrackInner() addSink");
            L11:
                if ((r2 instanceof AudioTrack) == false) goto L31;
                String r6 = r2.id();
                r0.a.q.put(r6, (AudioTrack) r2);
                com.tencent.component.utils.d.g("PeerConnectionClient", "onTrackInner() mRemoteAudioTracks.put() trackId=" + r6);
                int r7 = 0;
                if (TextUtils.isEmpty(r6) == true) goto L24;
                int r8 = 0;
            L17:
                if (r7 >= r6.length()) goto L22;
                if ('|' != r6.charAt(r7)) goto L21;
                r8 = r8 + 1;
            L21:
                r7 = r7 + 1;
                goto L17
            L22:
                r7 = r8;
            L24:
                if (r7 <= 1) goto L32;
                com.tencent.component.utils.d.b("PeerConnectionClient", "onTrackInner() trackId:" + r6 + " unexpected");
                return;
            L32:
                return;
            }
        }

        public h(l r1) {
            this.a = r1;
        }

        public /* synthetic */ h(l r1, b r2) {
            this(r1);
        }

        @Override // com.tencent.tcr.sdk.plugin.webrtc.r, org.twebrtc.PeerConnection.Observer
        public void onConnectionChange(PeerConnection.PeerConnectionState r4) {
            super.onConnectionChange(r4);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a("PeerConnectionClient onConnectionChange() " + r4);
            l.v.execute(new b(this, r4));
        }

        @Override // com.tencent.tcr.sdk.plugin.webrtc.r, org.twebrtc.PeerConnection.Observer
        public void onRenegotiationNeeded() {
            super.onRenegotiationNeeded();
            l.v.execute(new a(this));
        }

        @Override // com.tencent.tcr.sdk.plugin.webrtc.r, org.twebrtc.PeerConnection.Observer
        public void onTrack(@NonNull RtpTransceiver r3) {
            super.onTrack(r3);
            l.v.execute(new c(this, r3));
        }
    }

    public class i implements SdpObserver {
        public final /* synthetic */ l a;

        public class a implements Runnable {
            public final /* synthetic */ i a;

            public a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i r0 = this.a;
                if (r0.a.s == false) goto L5;
                com.tencent.component.utils.d.l("PeerConnectionClient", "onSetSuccessInner() mHasStop");
                return;
            L5:
                StringBuilder r3 = new StringBuilder();
                r3.append("onSetSuccessInner() RemoteNull=");
                if (r0.a.r != null) goto L8;
                boolean r4 = true;
            L9:
                r3.append(r4);
                com.tencent.component.utils.d.a("PeerConnectionClient", r3.toString());
                String r5 = null;
                if (r0.a.r == null) goto L18;
                com.tencent.component.utils.d.a("PeerConnectionClient", "remote SDP set successfully");
                l r2 = r0.a;
                SessionDescription.Type r6 = r2.r.type;
                if (r6 != SessionDescription.Type.ANSWER) goto L14;
            L17:
                ((com.tencent.tcr.sdk.plugin.impl.m) r2.e).f();
                r0.a.r = null;
                return;
            L14:
                if (r6 == SessionDescription.Type.PRANSWER) goto L17;
                r2.b.setLocalDescription(r2.d);
                r2 = r0.a;
                goto L17
            L18:
                com.tencent.component.utils.d.a("PeerConnectionClient", "Local SDP set successfully");
                SessionDescription r7 = r0.a.b.getLocalDescription();
                j r1 = r0.a.e;
                SessionDescription.Type r8 = r7.type;
                String[] r9 = r7.description.split("\r\n");
                int r10 = 0;
            L20:
                if (r10 >= r9.length) goto L25;
                if (r9[r10].contains("a=fmtp:111") == true) goto L23;
                r10 = r10 + 1;
                goto L20
            L23:
                r9[r10] = r9[r10] + ";stereo=1";
            L25:
                StringBuilder r11 = new StringBuilder();
                int r12 = r9.length;
                int r13 = 0;
            L26:
                if (r13 >= r12) goto L28;
                r11.append(r9[r13]);
                r11.append("\r\n");
                r13 = r13 + 1;
                goto L26
            L28:
                SessionDescription r14 = new SessionDescription(r8, r11.toString());
                com.tencent.tcr.sdk.plugin.impl.m r15 = (com.tencent.tcr.sdk.plugin.impl.m) r1;
                String r16 = "";
                int r17 = r15.t.ordinal();
                if (r17 == 0) goto L71;
                if (r17 == 2) goto L67;
                if (r17 == 4) goto L35;
                com.tencent.component.utils.d.l("TcrSessionImpl", "createAndSetSdp in an unexpected state!");
            L75:
                com.tencent.component.utils.d.a("TcrSessionImpl[SDP]", r16);
                com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r16);
                return;
            L35:
                if (r15.a("checkReconnect() createAndSetLocalDescription()") == true) goto L91;
                String r18 = "reconnect set local offer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r14.description);
                if (r15.d == false) goto L45;
                ServerSession r19 = r15.c;
                com.tencent.component.utils.d.g("TcrSessionImpl", "jetson reconnecting");
                String r20 = r19.planMeta.sessionId;
                String r21 = r19.requestID;
                String r22 = UUID.randomUUID().toString();
                r19.requestID = r22;
                PlanMeta r23 = r19.planMeta;
                r23.streamUrl = r23.streamUrl.replace(r21, r22);
                JSONObject r24 = new JSONObject();
                JSONObject r25 = new JSONObject();
                r25.put("type", "offer");     // Catch: JSONException -> L42
                r25.put("sdp", new JSONObject(com.tencent.tcr.sdk.plugin.utils.e.a(r14, r15.a)).get("sdp"));     // Catch: JSONException -> L42
                r24.put("streamurl", "webrtc://gs.liveplay.myqcloud.com/cloudgame?" + r19.planMeta.streamUrl);     // Catch: JSONException -> L42
                r24.put("sessionid", r20);     // Catch: JSONException -> L42
                r24.put("localsdp", r25);     // Catch: JSONException -> L42
                com.android.volley.toolbox.j r26 = new com.android.volley.toolbox.j(1, r19.serverIp + "/webrtc/v1/pullstream", r24, new com.tencent.tcr.sdk.plugin.impl.n(r15, r19), new com.tencent.tcr.sdk.plugin.impl.o(r15));
                r26.setRetryPolicy(new com.android.volley.c(12500, 3, 1.0f));
                TcrSdkPlugin.getRequestQueue().a(r26);
            L65:
                r16 = r18;
            L42:
                e = move-exception;
                com.tencent.component.utils.d.b("TcrSessionImpl", "requestReconnectJetson() e=" + e.getMessage());
                String r27 = "requestReconnectJetson() request e=" + e.getMessage();
            L44:
                r15.b(r27);
                goto L65
            L45:
                ServerSession r28 = r15.c;
                String r110 = r15.l;
                String r111 = r28.userID;
                String r112 = r28.serverIp;
                String r29 = r28.serverPort;
                String r113 = URLEncoder.encode(r111, "UTF-8");     // Catch: UnsupportedEncodingException -> L57
                if (TextUtils.isEmpty(r112) == false) goto L51;
                com.tencent.component.utils.d.b("TcrSessionImpl", "getReconnectUrl() serverIp=null");
            L61:
                String r114 = r5;
                if (TextUtils.isEmpty(r114) == false) goto L64;
                com.tencent.component.utils.d.b("TcrSessionImpl", "requestReconnect() url=null");
                r27 = "requestReconnect() url empty.";
                goto L44
            L64:
                com.tencent.component.utils.d.g("TcrSessionImpl", "requestReconnect() url=" + r114);
                com.tencent.tcr.sdk.plugin.impl.k r30 = new com.tencent.tcr.sdk.plugin.impl.k(r15, TcrSdkPlugin.getRequestQueue(), 1, r114, new com.tencent.tcr.sdk.plugin.impl.p(r15), new com.tencent.tcr.sdk.plugin.impl.j(r15), com.tencent.tcr.sdk.plugin.utils.e.a(r14, r15.a));
                r30.setRetryPolicy(new com.android.volley.c(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, 3, 1.0f));
                TcrSdkPlugin.getRequestQueue().a(r30);
                goto L65
            L51:
                if (TextUtils.isEmpty(r29) == false) goto L54;
                StringBuilder r31 = new StringBuilder();
                r31.append("getReconnectUrl() serverPort=");
            L59:
                r31.append(r29);
                String r32 = r31.toString();
            L60:
                com.tencent.component.utils.d.b("TcrSessionImpl", r32);
                goto L61
            L54:
                if (TextUtils.isEmpty(r110) == false) goto L56;
                r32 = "getReconnectUrl() token=" + r110;
                goto L60
            L56:
                r5 = String.format("https://cgproxy.cloud-gaming.myqcloud.com/reconnect?host=%s&port=%s&token=%s&uid=%s", new Object[]{r112, r29, r110, r113});
            L57:
                e = move-exception;
                r31 = new StringBuilder();
                r31.append("encode:");
                r31.append(r111);
                r31.append(" failed:");
                r29 = e.getMessage();
                goto L59
            L91:
                return;
            L67:
                if (r14.type != SessionDescription.Type.OFFER) goto L69;
                r16 = "SendMediaAck set local offer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r14.description);
                com.tencent.tcr.sdk.plugin.impl.c r33 = r15.i;
                Object r34 = new ClientMediaAck(r14.description);
            L70:
                r33.a(r34, null);
                goto L75
            L69:
                r16 = "receive ServerMediaAck set local answer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r14.description);
                com.tencent.component.utils.d.a("TcrSessionImpl", "send answer to  webrtc.");
                r33 = r15.i;
                r34 = new ServerMediaAck(r14.description);
                goto L70
            L71:
                r16 = "init() set local offer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r14.description);
                byte[] r35 = r15.s;
                monitor-enter(r35);
                com.tencent.component.utils.d.g("TcrSessionImpl", "onLocalDescription() mState=" + r15.t + " change to INITED");     // Catch: Throwable -> L77
                r15.t = com.tencent.tcr.sdk.plugin.impl.m.j.b;     // Catch: Throwable -> L77
                r15.a(TcrSession.Event.STATE_INITED, Base64.encodeToString(com.tencent.tcr.sdk.plugin.utils.e.a(r14, r15.a).getBytes(com.tencent.tcr.sdk.plugin.utils.f.a), 2));     // Catch: Throwable -> L77
                monitor-exit(r35);     // Catch: Throwable -> L77
            L77:
                th = move-exception;
                throw th;
            L8:
                r4 = false;
                goto L9
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ i b;

            public b(i r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                l r0 = this.b.a;
                if (r0.s == false) goto L6;
                com.tencent.component.utils.d.l("PeerConnectionClient", "onSetFailure() mHasStop");
                return;
            L6:
                j r1 = r0.e;
                String r2 = "setSDP error: " + this.a;
                com.tencent.tcr.sdk.plugin.impl.m r3 = (com.tencent.tcr.sdk.plugin.impl.m) r1;
                r3.getClass();
                r3.a(104007, "onPeerConnectionError() " + r2);
            }
        }

        public i(l r1) {
            this.a = r1;
        }

        public /* synthetic */ i(l r1, b r2) {
            this(r1);
        }

        @Override // org.twebrtc.SdpObserver
        public void onCreateFailure(String r1) {
        }

        @Override // org.twebrtc.SdpObserver
        public void onCreateSuccess(SessionDescription r1) {
        }

        @Override // org.twebrtc.SdpObserver
        public void onSetFailure(String r3) {
            l.v.execute(new b(this, r3));
        }

        @Override // org.twebrtc.SdpObserver
        public void onSetSuccess() {
            l.v.execute(new a(this));
        }
    }

    public interface j {
    }

    static {
        v = com.yy.base.taskexecutor.hook.a.h("\u200bcom.tencent.tcr.sdk.plugin.webrtc.l", "com.tencent.tcr.sdk.plugin.webrtc.l#<clinit>");
    }

    public l(g r9) {
        b r1 = null;
        this.c = new h(this, r1);
        this.d = new i(this, r1);
        this.f = new ConcurrentHashMap();
        this.k = org.twebrtc.g.d(null, EglBase.CONFIG_RGBA);
        this.l = new VideoProfile(640, 480, 30, 512, Segment.SHARE_MINIMUM, true);
        this.q = new HashMap();
        this.e = g.a(r9);
        this.t = new com.tencent.tcr.sdk.plugin.manager.b();
        v.execute(new b(this, r9));
    }

    @Nullable
    public static VideoCapturer a(@NonNull CameraEnumerator r6, boolean r7) {
        String[] r0 = r6.getDeviceNames();
        int r1 = 0;
        int r3 = r0.length;
        if (r7 == false) goto L11;
    L4:
        if (r1 >= r3) goto L18;
        String r4 = r0[r1];
        if (r6.isFrontFacing(r4) == false) goto L10;
        CameraVideoCapturer r5 = r6.createCapturer(r4, null);
        if (r5 == null) goto L10;
        return r5;
    L10:
        r1 = r1 + 1;
    L18:
        com.tencent.component.utils.d.l("PeerConnectionClient", "Desire camera not found, front:" + r7);
        return null;
    L11:
        if (r1 >= r3) goto L18;
        String r8 = r0[r1];
        if (r6.isFrontFacing(r8) == true) goto L17;
        CameraVideoCapturer r9 = r6.createCapturer(r8, null);
        if (r9 == null) goto L17;
        return r9;
    L17:
        r1 = r1 + 1;
        goto L11
    }

    public DataChannel.State a(@NonNull String r3) {
        DataChannel r0 = this.f.get(r3);
        if (r0 != null) goto L7;
        com.tencent.component.utils.d.l("PeerConnectionClient", "getDataChannelState() label=" + r3 + " channel null");
        return null;
    L7:
        return r0.state();
    }

    public void a(@NonNull String r3, ByteBuffer r4) {
        if (r4 != null) goto L4;
    L8:
        com.tencent.component.utils.d.l("PeerConnectionClient", "send() label=" + r3 + " buffer empty");
        return;
    L4:
        if (r4.hasRemaining() == false) goto L8;
        v.execute(new e(this, r3, r4));
    }

    public void a(@NonNull String r3, @NonNull DataChannel.Observer r4) {
        v.execute(new d(this, r3, r4));
    }

    public void a(@NonNull SessionDescription r3) {
        v.execute(new c(this, r3));
    }

    public void a(@Nullable VideoSink r3) {
        v.execute(new f(this, r3));
    }
}
