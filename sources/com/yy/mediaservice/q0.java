package com.yy.mediaservice;

import com.thunder.livesdk.IThunderAudioFilePlayerEventCallback;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class q0 implements com.yy.mediaservice.rtc.api.d {

    @Nullable
    private final a a;

    @Nullable
    private ThunderAudioFilePlayer b;

    @NotNull
    private final CopyOnWriteArraySet<com.yy.mediaservice.rtc.api.a> c;

    @Nullable
    private volatile String d;
    private volatile boolean e;

    @NotNull
    private final b f;

    public interface a {
        void G(@NotNull com.yy.mediaservice.rtc.api.d r1);
    }

    @SourceDebugExtension
    public static final class b extends IThunderAudioFilePlayerEventCallback {
        final /* synthetic */ q0 a;

        b(q0 r1) {
            this.a = r1;
        }

        @Override // com.thunder.livesdk.IThunderAudioFilePlayerEventCallback
        public void onAudioFileStateChange(int r5, int r6) {
            super.onAudioFileStateChange(r5, r6);
            CopyOnWriteArraySet r0 = q0.j(this.a);
            q0 r1 = this.a;
            Iterator r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            ((com.yy.mediaservice.rtc.api.a) r2.next()).onAudioStateChange(q0.i(r1, r5), r6);
            goto L4
        }

        @Override // com.thunder.livesdk.IThunderAudioFilePlayerEventCallback
        public void onAudioFileVolume(long r10, long r12, long r14) {
            super.onAudioFileVolume(r10, r12, r14);
            Iterator r0 = q0.j(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.mediaservice.rtc.api.a) r0.next()).onVolumeChanged(r10, r12, r14);
            goto L4
        }
    }

    public q0(@NotNull com.yy.mediaservice.rtccomponent.c r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "rtcAudioComponent");
        this.a = r3;
        this.b = r2.createAudioFilePlayer();
        this.c = new CopyOnWriteArraySet();
        b r4 = new b(this);
        this.f = r4;
        ThunderAudioFilePlayer r5 = this.b;
        if (r5 == null) goto L6;
        r5.setPlayerEventCallback(r4);
        return;
    }

    public /* synthetic */ q0(com.yy.mediaservice.rtccomponent.c r1, a r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ AudioPlayerEvent i(q0 r0, int r1) {
        return r0.k(r1);
    }

    public static final /* synthetic */ CopyOnWriteArraySet j(q0 r0) {
        return r0.c;
    }

    private final AudioPlayerEvent k(int r1) {
        switch(r1) {
            case 1: goto L11;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            default: goto L12;
        };
    L12:
        return AudioPlayerEvent.UNKNOWN;
    L13:
        return AudioPlayerEvent.SEEK_COMPLETE;
    L14:
        return AudioPlayerEvent.END;
    L15:
        return AudioPlayerEvent.RESUME;
    L16:
        return AudioPlayerEvent.PAUSE;
    L17:
        return AudioPlayerEvent.STOP;
    L18:
        return AudioPlayerEvent.PLAY;
    L11:
        return AudioPlayerEvent.OPEN;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void a(@NotNull com.yy.mediaservice.rtc.api.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c.remove(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        if (this.d == null) goto L5;
        close();
    L5:
        this.d = r2;
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L9;
        r0.open(r2);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void c() {
        if (this.e == false) goto L6;
        stop();
    L6:
        if (this.d == null) goto L8;
    L12:
        this.e = true;
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L16;
        r0.play();
        return;
    L16:
        return;
    L8:
        if (com.yy.base.g.f == false) goto L12;
        throw new RuntimeException("调用play之前请先Open一个文件");
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void close() {
        this.d = null;
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.close();
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public long d() {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getTotalPlayTimeMS();
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void e(@NotNull com.yy.mediaservice.rtc.api.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c.add(r2);
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void f(int r2) {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.setPlayVolume(r2);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public long g() {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurrentPlayTimeMS();
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public boolean h() {
        return this.e;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void pause() {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void publish(boolean r2) {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.enablePublish(r2);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void release() {
        this.c.clear();
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L5;
        r0.destroyAudioFilePlayer();
    L5:
        this.b = null;
        a r1 = this.a;
        if (r1 == null) goto L9;
        r1.G(this);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void resume() {
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.d
    public void stop() {
        this.e = false;
        ThunderAudioFilePlayer r0 = this.b;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
