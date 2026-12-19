package tv.athena.live.component.business.broadcasting.accessibility.audioFilePlayer;

import android.os.Handler;
import android.os.Looper;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.IAudioFilePlayer;
import tv.athena.live.basesdk.thunderblotwrapper.d;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements IAudioFilePlayer {
    public static final C2854a d = null;

    @NotNull
    private final HashMap<String, ThunderAudioFilePlayer> a;
    private final Handler b;
    private final d c;

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.accessibility.audioFilePlayer.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2854a {
        private C2854a() {
        }

        public /* synthetic */ C2854a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements ThunderAudioFilePlayer.j {
        final /* synthetic */ a a;
        final /* synthetic */ IAudioFilePlayer.AudioPlayerCallback b;
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.accessibility.audioFilePlayer.a$b$a, reason: collision with other inner class name */
        @Metadata
        static final class RunnableC2855a implements Runnable {
            final /* synthetic */ b a;

            RunnableC2855a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                tv.athena.live.utils.a.f("AudioFilePlayerImpl", "AudioFilePlayerImpl  onAudioFilePlay Stop " + Thread.currentThread());
                ThunderAudioFilePlayer r0 = this.a.a.b().get(this.a.c);
                if (r0 == null) goto L6;
                r0.stop();
                return;
            }
        }

        b(a r1, IAudioFilePlayer.AudioPlayerCallback r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void a(int r1) {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void b() {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void c() {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void d() {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void e() {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void f(int r1) {
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void onAudioFilePlayEnd() {
            this.b.onAudioFilePlayEnd();
            a.a(this.a).post(new RunnableC2855a(this));
        }

        @Override // com.thunder.livesdk.ThunderAudioFilePlayer.j
        public void onAudioFileVolume(long r8, long r10, long r12) {
            this.b.onAudioFileVolume(r8, r10, r12);
        }
    }

    static {
        d = new C2854a(null);
    }

    public a(@Nullable d r2) {
        this.c = r2;
        this.a = new HashMap();
        this.b = new Handler(Looper.getMainLooper());
    }

    public static final /* synthetic */ Handler a(a r0) {
        return r0.b;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    @Deprecated
    public void addAudioPlayerCallback(@NotNull String r3, @NotNull IAudioFilePlayer.AudioPlayerCallback r4) {
        Intrinsics.g(r3, "audioPath");
        Intrinsics.g(r4, "callback");
        ThunderAudioFilePlayer r0 = this.a.get(r3);
        if (r0 == null) goto L6;
        r0.setPlayerNotify(new b(this, r4, r3));
        return;
    }

    @NotNull
    public final HashMap<String, ThunderAudioFilePlayer> b() {
        return this.a;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int close(@NotNull String r4) {
        Intrinsics.g(r4, "audioPath");
        ThunderAudioFilePlayer r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        r0.close();
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "close (" + r4 + ") success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "close failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int destroyAudioFilePlayer(@NotNull String r5) {
        Intrinsics.g(r5, "audioPath");
        ThunderAudioFilePlayer r0 = this.a.get(r5);
        if (r0 == null) goto L8;
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "destroyAudioFilePlayer (" + r5 + ") ; player = " + r0);
        d r6 = this.c;
        if (r6 == null) goto L7;
        Intrinsics.d(r0, "it");
        r6.f(r0);
    L7:
        return 0;
    L8:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "destroyAudioFilePlayer failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public void destroyAudioFilePlayer() {
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "destroyAudioFilePlayer ");
        Iterator<Map.Entry<String, ThunderAudioFilePlayer>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<String, ThunderAudioFilePlayer> r1 = r0.next();
        d r2 = this.c;
        if (r2 == null) goto L4;
        ThunderAudioFilePlayer r3 = this.a.get(r1.getKey());
        if (r3 != null) goto L10;
        Intrinsics.r();
    L10:
        Intrinsics.d(r3, "players[it.key]!!");
        r2.f(r3);
        goto L4
    L11:
        this.a.clear();
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int enablePublish(@NotNull String r3, boolean r4) {
        Intrinsics.g(r3, "audioPath");
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "enablePublish (" + r3 + ')');
        ThunderAudioFilePlayer r5 = this.a.get(r3);
        if (r5 == null) goto L5;
        r5.enablePublish(r4);
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "enablePublish success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "enablePublish failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    @Nullable
    public Long getCurrentPlayTimeMS(@NotNull String r3) {
        Intrinsics.g(r3, "audioPath");
        ThunderAudioFilePlayer r4 = this.a.get(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return Long.valueOf(r4.getCurrentPlayTimeMS());
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    @Nullable
    public Long getTotalPlayTimeMS(@NotNull String r3) {
        Intrinsics.g(r3, "audioPath");
        ThunderAudioFilePlayer r4 = this.a.get(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return Long.valueOf(r4.getTotalPlayTimeMS());
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int pause(@NotNull String r4) {
        Intrinsics.g(r4, "audioPath");
        ThunderAudioFilePlayer r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        r0.pause();
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "pause (" + r4 + ") success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "pause failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int play(@NotNull String r3) {
        Intrinsics.g(r3, "audioPath");
        return play(r3, null, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.thunder.livesdk.ThunderAudioFilePlayer] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r6v16, types: [T, com.thunder.livesdk.ThunderAudioFilePlayer] */
    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int play(@NotNull String r6, @Nullable ThunderAudioFilePlayer.j r7, @Nullable Boolean r8) {
        Intrinsics.g(r6, "audioPath");
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "play " + r6 + ", " + r7);
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        if (this.a.containsKey(r6) == false) goto L5;
        r0.element = this.a.get(r6);
    L13:
        if (r7 == null) goto L17;
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "play setPlayerNotify(" + r7 + ')');
        ThunderAudioFilePlayer r9 = (ThunderAudioFilePlayer) r0.element;
        if (r9 == null) goto L17;
        r9.setPlayerNotify(r7);
    L17:
        ThunderAudioFilePlayer r10 = (ThunderAudioFilePlayer) r0.element;
        if (r10 == null) goto L20;
        r10.play();
    L20:
        if (r8 == null) goto L26;
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "play enablePublish(" + r8.booleanValue() + ')');
        ThunderAudioFilePlayer r11 = (ThunderAudioFilePlayer) r0.element;
        if (r11 == null) goto L27;
        r11.enablePublish(true);
        return 0;
    L27:
        return 0;
    L26:
        return 0;
    L5:
        d r2 = this.c;
        if (r2 == null) goto L8;
        ?? r3 = r2.e();
    L9:
        r0.element = r3;
        ThunderAudioFilePlayer r4 = (ThunderAudioFilePlayer) r3;
        if (r3 == 0) goto L12;
        r3.open(r6);
    L12:
        this.a.put(r6, (ThunderAudioFilePlayer) r0.element);
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "play (" + r6 + ')');
        goto L13
    L8:
        r3 = 0;
        goto L9
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int resume(@NotNull String r4) {
        Intrinsics.g(r4, "audioPath");
        ThunderAudioFilePlayer r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        r0.resume();
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "resume (" + r4 + ") success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "resume failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public void setPlayVolume(@NotNull String r3, int r4) {
        Intrinsics.g(r3, "audioPath");
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "setPlayVolume " + r3 + ", " + r4 + ' ');
        ThunderAudioFilePlayer r5 = this.a.get(r3);
        if (r5 == null) goto L6;
        r5.setPlayVolume(r4);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int setPlayerNotify(@NotNull String r4, @NotNull ThunderAudioFilePlayer.j r5) {
        Intrinsics.g(r4, "audioPath");
        Intrinsics.g(r5, "callback");
        ThunderAudioFilePlayer r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        r0.setPlayerNotify(r5);
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "setPlayerNotify (" + r4 + ", " + r5 + ") success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "setPlayerNotify failed players don't container");
        return -1;
    }

    @Override // tv.athena.live.api.broadcast.IAudioFilePlayer
    public int stop(@NotNull String r4) {
        Intrinsics.g(r4, "audioPath");
        ThunderAudioFilePlayer r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        r0.stop();
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "stop (" + r4 + ") success");
        return 0;
    L5:
        tv.athena.live.utils.a.f("AudioFilePlayerImpl", "stop failed players don't container");
        return -1;
    }
}
