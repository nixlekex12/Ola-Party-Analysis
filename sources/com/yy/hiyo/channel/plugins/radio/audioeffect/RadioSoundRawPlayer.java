package com.yy.hiyo.channel.plugins.radio.audioeffect;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import com.yy.mediaservice.rtc.api.d;
import com.yy.mediaservice.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class RadioSoundRawPlayer {
    private c a;
    private int b;
    private d c;
    private com.yy.mediaservice.rtc.api.a d;

    public static final enum AudioPlayState extends Enum<AudioPlayState> {
        private static final /* synthetic */ AudioPlayState[] $VALUES = null;
        public static final AudioPlayState AUDIO_PLAY_COMPLETE = null;
        public static final AudioPlayState AUDIO_PLAY_ERROR = null;
        public static final AudioPlayState AUDIO_PLAY_NONE = null;
        public static final AudioPlayState AUDIO_PLAY_START = null;
        public static final AudioPlayState AUDIO_PLAY_STOP = null;

        static {
            AudioPlayState r0 = new AudioPlayState("AUDIO_PLAY_NONE", 0);
            AUDIO_PLAY_NONE = r0;
            AudioPlayState r1 = new AudioPlayState("AUDIO_PLAY_START", 1);
            AUDIO_PLAY_START = r1;
            AudioPlayState r3 = new AudioPlayState("AUDIO_PLAY_STOP", 2);
            AUDIO_PLAY_STOP = r3;
            AudioPlayState r5 = new AudioPlayState("AUDIO_PLAY_COMPLETE", 3);
            AUDIO_PLAY_COMPLETE = r5;
            AudioPlayState r7 = new AudioPlayState("AUDIO_PLAY_ERROR", 4);
            AUDIO_PLAY_ERROR = r7;
            $VALUES = new AudioPlayState[]{r0, r1, r3, r5, r7};
        }

        private AudioPlayState(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioPlayState valueOf(String r1) {
            return (AudioPlayState) Enum.valueOf(AudioPlayState.class, r1);
        }

        public static AudioPlayState[] values() {
            return (AudioPlayState[]) $VALUES.clone();
        }
    }

    class a implements com.yy.mediaservice.rtc.api.a {
        final /* synthetic */ RadioSoundRawPlayer a;

        a(RadioSoundRawPlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onAudioStateChange(@NotNull AudioPlayerEvent r1, int r2) {
            if (r1 != AudioPlayerEvent.END) goto L6;
            RadioSoundRawPlayer r3 = this.a;
            RadioSoundRawPlayer.b(r3, RadioSoundRawPlayer.a(r3));
            return;
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onVolumeChanged(long r1, long r3, long r5) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ RadioSoundRawPlayer c;

        b(RadioSoundRawPlayer r1, int r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            RadioSoundRawPlayer.c(this.c, this.a, this.b);
        }
    }

    public interface c {
        void a(AudioPlayState r1, int r2);
    }

    public RadioSoundRawPlayer(c r2) {
        this.b = -1;
        this.d = new a(this);
        this.a = r2;
    }

    static /* synthetic */ int a(RadioSoundRawPlayer r0) {
        return r0.b;
    }

    static /* synthetic */ void b(RadioSoundRawPlayer r0, int r1) {
        r0.g(r1);
    }

    static /* synthetic */ void c(RadioSoundRawPlayer r0, int r1, String r2) {
        r0.e(r1, r2);
    }

    private void d() {
        if (this.c != null) goto L11;
        com.yy.mediaservice.room.a r0 = f();
        if (r0 != null) goto L7;
        return;
    L7:
        d r1 = r0.X();
        this.c = r1;
        if (r1 == null) goto L12;
        r1.e(this.d);
        return;
    L12:
        return;
    }

    private synchronized void e(int r8, String r9) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r9) == false) goto L8;
        h(r8);     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L8:
        d();     // Catch: Throwable -> L19
        d r0 = this.c;     // Catch: Throwable -> L19
        if (r0 == null) goto L17;
        r0.b(r9);     // Catch: Throwable -> L19
        boolean r1 = p1.G(r9);     // Catch: Throwable -> L19
        m.l("fileplay", "isOpen:%b, path:%s", new Object[]{Boolean.valueOf(r1), r9});     // Catch: Throwable -> L19
        if (r1 == false) goto L16;
        com.yy.mediaservice.room.a r10 = f();     // Catch: Throwable -> L19
        if (r10 == null) goto L15;
        r10.U(2);     // Catch: Throwable -> L19
    L15:
        this.c.publish(true);     // Catch: Throwable -> L19
        this.c.c();     // Catch: Throwable -> L19
        i(r8);     // Catch: Throwable -> L19
        goto L17
    L16:
        h(r8);     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
    }

    private com.yy.mediaservice.room.a f() {
        l r0 = (l) ServiceManagerProxy.d().U(l.class);
        if (r0 != null) goto L5;
        return null;
    L5:
        j r1 = r0.T0();
        if (r1 != null) goto L8;
        return null;
    L8:
        String r2 = r1.e();
        if (r2 != null) goto L11;
        return null;
    L11:
        x r3 = (x) ServiceManagerProxy.d().U(x.class);
        if (r3 != null) goto L15;
        return null;
    L15:
        return r3.SE(r2, false);
    }

    private void g(int r4) {
        if (this.b == r4) goto L5;
        return;
    L5:
        c r0 = this.a;
        if (r0 == null) goto L9;
        if (r4 == (-1)) goto L9;
        r0.a(AudioPlayState.AUDIO_PLAY_COMPLETE, r4);
    L9:
        this.b = -1;
    }

    private void h(int r4) {
        if (this.b == r4) goto L5;
        return;
    L5:
        c r0 = this.a;
        if (r0 == null) goto L9;
        if (r4 == (-1)) goto L9;
        r0.a(AudioPlayState.AUDIO_PLAY_ERROR, r4);
    L9:
        this.b = -1;
    }

    private void i(int r3) {
        if (this.b == r3) goto L5;
        return;
    L5:
        c r0 = this.a;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r3 == (-1)) goto L12;
        r0.a(AudioPlayState.AUDIO_PLAY_START, r3);
        return;
    }

    private void j(int r4) {
        if (this.b == r4) goto L5;
        return;
    L5:
        c r0 = this.a;
        if (r0 == null) goto L9;
        if (r4 == (-1)) goto L9;
        r0.a(AudioPlayState.AUDIO_PLAY_STOP, r4);
    L9:
        this.b = -1;
    }

    public synchronized void k() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.c == null) goto L6;
        m.l("RadioSoundRawPlayer", "releasePlayer", new Object[0]);     // Catch: Throwable -> L9
        this.c.stop();     // Catch: Throwable -> L9
        this.c.close();     // Catch: Throwable -> L9
        this.c.release();     // Catch: Throwable -> L9
        this.c = null;     // Catch: Throwable -> L9
    L6:
        this.a = null;     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public synchronized void l(int r2, String r3) {
        monitor-enter(this);
        m();     // Catch: Throwable -> L6
        this.b = r2;     // Catch: Throwable -> L6
        u.q(new b(this, r2, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void m() {
        monitor-enter(this);
        d r0 = this.c;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.stop();     // Catch: Throwable -> L9
    L6:
        j(this.b);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
