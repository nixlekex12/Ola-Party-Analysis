package com.tencent.tcr.sdk.plugin.manager;

import android.media.AudioTrack;
import androidx.annotation.NonNull;
import com.tencent.tcr.sdk.api.AudioSink;
import java.nio.ByteBuffer;
import org.twebrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public boolean a;
    public a b;

    public static class a {
        public AudioSink a;
        public boolean b;

        public a(AudioSink r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.manager.b$b, reason: collision with other inner class name */
    public class C0625b extends AudioTrack {
        public final AudioTrack a;
        public final /* synthetic */ b b;

        public C0625b(@NonNull b r8, AudioTrack r9) {
            this.b = r8;
            super(r9.getStreamType(), r9.getSampleRate(), r9.getChannelConfiguration(), r9.getAudioFormat(), AudioTrack.getMinBufferSize(r9.getSampleRate(), r9.getChannelConfiguration(), r9.getAudioFormat()), 1);
            this.a = r9;
        }

        @Override // android.media.AudioTrack
        public void release() {
            this.a.release();
            super.release();
        }

        @Override // android.media.AudioTrack
        public int write(@NonNull ByteBuffer r1, int r2, int r3) {
            return write(r1.array(), r1.arrayOffset(), r2);
        }

        @Override // android.media.AudioTrack
        public int write(@NonNull byte[] r5, int r6, int r7) {
            if (this.b.a == false) goto L5;
            this.a.write(r5, r6, r7);
        L5:
            a r0 = this.b.b;
            if (r0 == null) goto L13;
            AudioSink r1 = r0.a;
            if (r1 == null) goto L13;
            if (r0.b == true) goto L12;
            r0.b = true;
            r1.onAudioFormat(this.a.getAudioFormat(), this.a.getChannelConfiguration(), this.a.getSampleRate());
        L12:
            this.b.b.a.onAudioData(r5, r6, r7);
        L13:
            return r7;
        }
    }

    public b() {
        this.a = true;
    }

    public void a(JavaAudioDeviceModule r9) {
        Object r3 = com.tencent.tcr.sdk.hide.utils.a.a(JavaAudioDeviceModule.class, "audioOutput", r9, 2);
        if (r3 != null) goto L19;
        String r0 = "get webRtcAudioTrack from JavaAudioDeviceModule failed";
    L5:
        com.tencent.component.utils.d.b("AudioTrackManager", r0);
        return;
    L19:
        Object r2 = com.tencent.tcr.sdk.hide.utils.a.a(Class.forName("org.twebrtc.audio.WebRtcAudioTrack", true, b.class.getClassLoader()), "audioTrack", r3, 2);
    L12:
        if (r2 != null) goto L15;
        r0 = "get audioTrack from WebRtcAudioTrack failed";
        goto L5
    L15:
        if (com.tencent.tcr.sdk.hide.utils.a.a("org.twebrtc.audio.WebRtcAudioTrack", "audioTrack", r3, new C0625b(this, (AudioTrack) r2), 2, b.class.getClassLoader()) == false) goto L17;
        com.tencent.component.utils.d.g("AudioTrackManager", "set AudioTrackProxy to WebRtcAudioTrack success");
        return;
    L17:
        com.tencent.component.utils.d.b("AudioTrackManager", "set AudioTrackProxy to WebRtcAudioTrack failed");
        return;
    L10:
        th = move-exception;
        com.tencent.component.utils.d.l("ReflectUtils", "fail to get audioTrack of org.twebrtc.audio.WebRtcAudioTrack because " + th.getMessage() + " cause:" + th.getCause());
        r2 = null;
        goto L12
    }
}
