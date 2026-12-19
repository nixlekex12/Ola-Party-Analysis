package tv.athena.live.player.vodplayer;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.transvod.downloader.MediaDownloader;
import com.yy.transvod.downloader.MediaDownloaderOptions;
import com.yy.transvod.player.DataSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.player.IAthLivePlayerEngine;
import tv.athena.live.player.IAthLivePlayerStatisticsService;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = IAthLivePlayerEngine.class)
@Metadata
public final class c implements IAthLivePlayerEngine {
    public static final b e = null;
    private Context a;
    private String b;
    private MediaDownloader c;
    private ConcurrentHashMap<String, a> d;

    @Metadata
    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        private final boolean c;

        @NotNull
        private final DataSource d;

        public a(@NotNull String r2, @NotNull String r3, boolean r4, @NotNull DataSource r5) {
            Intrinsics.g(r2, "uuid");
            Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r5, "dataSource");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final DataSource a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
        L19:
            return true;
        L5:
            if ((r5 instanceof a) == false) goto L18;
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == false) goto L18;
            if (Intrinsics.c(this.b, r6.b) == false) goto L18;
            if (this.c != r6.c) goto L13;
            boolean r1 = true;
        L14:
            if (r1 == false) goto L18;
            if (Intrinsics.c(this.d, r6.d) == false) goto L18;
        L13:
            r1 = false;
        L18:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v8 */
        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            int r3 = r2 * 31;
            String r4 = this.b;
            if (r4 == null) goto L9;
            int r5 = r4.hashCode();
        L10:
            int r6 = (r3 + r5) * 31;
            boolean r7 = this.c;
            ?? r8 = r7;
            if (r7 == false) goto L13;
            r8 = 1;
        L13:
            int r9 = (r6 + r8) * 31;
            DataSource r10 = this.d;
            if (r10 == null) goto L17;
            r1 = r10.hashCode();
        L17:
            return r9 + r1;
        L9:
            r5 = 0;
            goto L10
        L5:
            r2 = 0;
            goto L6
        }

        @NotNull
        public String toString() {
            return "AthDownloadDataSource(uuid=" + this.a + ", url=" + this.b + ", isSupportQuic=" + this.c + ", dataSource=" + this.d + ")";
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new b(null);
    }

    public c() {
        this.d = new ConcurrentHashMap();
    }

    private final void a() {
        MediaDownloaderOptions r0 = new MediaDownloaderOptions();
        r0.mApplicationContext = getApplicationContext();
        if (TextUtils.isEmpty(this.b) == false) goto L5;
        String r1 = "/sdcard/yy_video/";
    L6:
        r0.mCacheDir = r1;
        this.c = new MediaDownloader(r0);
        return;
    L5:
        r1 = this.b;
        goto L6
    }

    private final boolean b(String r5, String r6) {
        if ((!this.d.isEmpty()) == false) goto L13;
        Iterator<Map.Entry<String, a>> r0 = this.d.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L19;
        Map.Entry<String, a> r2 = r0.next();
        String r3 = r2.getKey();
        a r4 = r2.getValue();
        if (TextUtils.equals(r3, r5) == true) goto L11;
        if (TextUtils.equals(r4.b(), r6) == false) goto L6;
    L11:
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "isHasDownload find-------------------");
        return true;
    L19:
        return false;
    L13:
        return false;
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    @NotNull
    public tv.athena.live.player.c createPlayer(@NotNull String r13, @NotNull String r14, int r15, boolean r16, boolean r17, boolean r18, boolean r19) {
        Intrinsics.g(r13, "uuid");
        Intrinsics.g(r14, "userUUID");
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "createPlayer ---------- " + this.a);
        return AthLiveMediaPlayerFactory.g.a().e(this.a, this.b, r13, r14, r15, r16, r17, r18, r19);
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void deInitialize() {
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void destroyPlayer(@NotNull tv.athena.live.player.c r2, @NotNull String r3, @NotNull String r4, boolean r5) {
        Intrinsics.g(r2, "player");
        Intrinsics.g(r3, "uuid");
        Intrinsics.g(r4, "userUUID");
        AthLiveMediaPlayerFactory.g.a().f(r3, r4, r5);
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    @Nullable
    public Context getApplicationContext() {
        return this.a;
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void initialize(@NotNull Context r1, @NotNull String r2, long r3, int r5, @Nullable String r6, @Nullable Looper r7) {
        Intrinsics.g(r1, "context");
        Intrinsics.g(r2, "appId");
        tv.athena.live.basesdk.liveroom.b.k().y();
        this.a = r1.getApplicationContext();
        this.b = r6;
        tv.athena.live.player.statistics.common.a r4 = tv.athena.live.player.statistics.common.a.d;
        r4.d(r2);
        String r8 = r1.getPackageName();
        Intrinsics.d(r8, "context.packageName");
        r4.f(r8);
        r4.e(r1.getApplicationContext());
        d.c.b();
        IAthLivePlayerStatisticsService r9 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r9 == null) goto L5;
        r9.init(r1.getPackageName(), r1);
    L5:
        a();
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void setVodConfigs(@Nullable HashMap<String, String> r3) {
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "setVodConfigs map = " + r3);
        d.c.c(r3);
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void startDownloadMedia(@NotNull String r12, @NotNull String r13, boolean r14, boolean r15) {
        Intrinsics.g(r12, "uuid");
        Intrinsics.g(r13, RemoteMessageConst.Notification.URL);
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "startDownloadMedia before uuid = " + r12 + ",url = " + r13 + " ,isSupportQuic = " + r14 + ",mDataSources size = " + this.d.size());
        if (b(r12, r13) == false) goto L7;
        String r16 = "uuid =" + r12 + " has startDownloadMedia-------- ";
    L5:
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", r16);
        return;
    L7:
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "uuid =" + r12 + " not startDownloadMedia-------- ");
        if (r15 == false) goto L10;
        int r8 = 3;
    L12:
        if (r15 == false) goto L14;
        int r9 = 0;
    L15:
        if (r14 == true) goto L19;
        if (r15 == true) goto L19;
        int r7 = 0;
    L20:
        DataSource r17 = new DataSource(r13, r7, r8, r9, true);
        MediaDownloader r0 = this.c;
        if (r0 == null) goto L23;
        r0.startDownloadMedia(r17);
    L23:
        this.d.put(r12, new a(r12, r13, r14, r17));
        r16 = "startDownloadMedia after uuid = " + r12 + ",url = " + r13 + " ,isSupportQuic = " + r14 + ",mDataSources size = " + this.d.size();
    L19:
        r7 = 100;
        goto L20
    L14:
        r9 = 2;
        goto L15
    L10:
        r8 = 2;
        goto L12
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void startPlayerEngine(@NotNull String r2) {
        Intrinsics.g(r2, "uid");
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void stopDownloadMedia(@NotNull String r11, @NotNull String r12) {
        Intrinsics.g(r11, "uuid");
        Intrinsics.g(r12, RemoteMessageConst.Notification.URL);
        StringBuilder r0 = new StringBuilder();
        r0.append("stopDownloadMedia before uuid = ");
        r0.append(r11);
        r0.append(",url = ");
        r0.append(r12);
        r0.append(',');
        r0.append("size = ");
        ConcurrentHashMap<String, a> r4 = this.d;
        Integer r5 = null;
        if (r4 == null) goto L5;
        Integer r6 = Integer.valueOf(r4.size());
    L6:
        r0.append(r6.intValue());
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", r0.toString());
        ConcurrentHashMap<String, a> r1 = this.d;
        if (r1 != null) goto L9;
    L23:
        StringBuilder r2 = new StringBuilder();
        r2.append("stopDownloadMedia after uuid = ");
        r2.append(r11);
        r2.append(",url = ");
        r2.append(r12);
        r2.append(',');
        r2.append("size = ");
        ConcurrentHashMap<String, a> r13 = this.d;
        if (r13 == null) goto L26;
        r5 = Integer.valueOf(r13.size());
    L26:
        r2.append(r5.intValue());
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", r2.toString());
        return;
    L9:
        if ((!r1.isEmpty()) == false) goto L23;
        ConcurrentHashMap<String, a> r7 = new ConcurrentHashMap();
        Iterator<Map.Entry<String, a>> r3 = r1.entrySet().iterator();
    L12:
        if (r3.hasNext() == false) goto L22;
        Map.Entry<String, a> r8 = r3.next();
        String r9 = r8.getKey();
        a r10 = r8.getValue();
        if (TextUtils.equals(r9, r11) == true) goto L19;
        if (TextUtils.equals(r10.b(), r12) == true) goto L19;
        r7.put(r9, r10);
    L19:
        tv.athena.live.utils.a.f("VodPlayerEngineImpl", "stopDownloadMedia find --------------");
        MediaDownloader r14 = this.c;
        if (r14 == null) goto L12;
        r14.stopDownloadMedia(r10.a());
        goto L12
    L22:
        this.d.clear();
        this.d = r7;
        goto L23
    L5:
        r6 = null;
        goto L6
    }

    @Override // tv.athena.live.player.IAthLivePlayerEngine
    public void stopPlayerEngine() {
    }
}
