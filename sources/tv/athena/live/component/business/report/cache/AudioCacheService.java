package tv.athena.live.component.business.report.cache;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes12.dex */
public final enum AudioCacheService extends Enum<AudioCacheService> {
    private static final /* synthetic */ AudioCacheService[] $VALUES = null;
    public static final AudioCacheService INSTANCE = null;
    private HashMap<String, c> mAudioData;
    private final AtomicInteger mLogAtomicInteger;

    static {
        AudioCacheService r0 = new AudioCacheService("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AudioCacheService[]{r0};
    }

    private AudioCacheService(String r1, int r2) {
        super(r1, r2);
        this.mAudioData = new HashMap();
        this.mLogAtomicInteger = new AtomicInteger();
    }

    public static AudioCacheService valueOf(String r1) {
        return (AudioCacheService) Enum.valueOf(AudioCacheService.class, r1);
    }

    public static AudioCacheService[] values() {
        return (AudioCacheService[]) $VALUES.clone();
    }

    public synchronized void cacheAudioData(String r4, Long r5, byte[] r6, long r7) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.mLogAtomicInteger.incrementAndGet() < 500) goto L7;
        this.mLogAtomicInteger.set(0);     // Catch: Throwable -> L16
        tv.athena.live.utils.a.f("AudioCacheService", "cacheAudioData roomId: " + r4 + ", uid: " + r5 + ", duration: " + r7);     // Catch: Throwable -> L16
    L7:
        if (TextUtils.isEmpty(r4) == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        c r0 = this.mAudioData.get(r4);     // Catch: Throwable -> L16
        if (r0 != null) goto L13;
        r0 = new c();     // Catch: Throwable -> L16
        this.mAudioData.put(r4, r0);     // Catch: Throwable -> L16
    L13:
        r0.c(r5, r6, r7);     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public synchronized void clearRoomCache(String r4) {
        monitor-enter(this);
        tv.athena.live.utils.a.f("AudioCacheService", "clear room cahce, roomId: " + r4);     // Catch: Throwable -> L8
        c r5 = this.mAudioData.remove(r4);     // Catch: Throwable -> L8
        if (r5 == null) goto L6;
        r5.g();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized byte[] getCachedUserAudio(String r2, long r3, long r5) {
        monitor-enter(this);
        c r4 = this.mAudioData.get(r2);     // Catch: Throwable -> L11
        if (r4 == null) goto L9;
        byte[] r6 = r4.f(r3, r5);     // Catch: Throwable -> L11
        tv.athena.live.utils.a.f("AudioCacheService", "after getusercache, cached size: " + a.b);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized HashMap<Long, byte[]> getRoomCachedAudio(String r3, long r4) {
        monitor-enter(this);
        c r5 = this.mAudioData.get(r3);     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        HashMap<Long, byte[]> r6 = r5.e(r4);     // Catch: Throwable -> L11
        tv.athena.live.utils.a.f("AudioCacheService", "after getroomcache, cached size: " + a.b);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }
}
