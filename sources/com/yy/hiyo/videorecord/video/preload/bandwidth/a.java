package com.yy.hiyo.videorecord.video.preload.bandwidth;

import com.yy.appbase.data.GameSaveDataDBBean_;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.network.g;
import com.yy.hiyo.videorecord.video.preload.e;
import com.yy.transvod.downloader.MediaDownloader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static d b;

    static {
        a = new a();
        b = new d(3000);
    }

    private a() {
    }

    private final long c() {
        MediaDownloader r0 = e.a.f();
        if (r0 == null) goto L5;
        int r1 = r0.getMaxQuality();
    L6:
        m.l("DownloadSpeedMonitor", "getBandWidthInner: dash abr: bandwidth = " + r1, new Object[0]);
        return r1;
    L5:
        r1 = 0;
        goto L6
    }

    private final String d() {
        if (g.Q(com.yy.base.g.b) == false) goto L6;
        return g.J(com.yy.base.g.b);
    L6:
        return g.F(com.yy.base.g.b);
    }

    public final void a(long r4, long r6) {
        if (r6 <= 5000) goto L5;
        return;
    L5:
        int r0 = (int) Math.sqrt(r4);
        m.l("DownloadSpeedMonitor", "addSpeedSample data=" + r4 + ", weight=" + r0 + ", value=" + GameSaveDataDBBean_.value, new Object[0]);
        b.c(r0, r6);
    }

    public final long b() {
        long r0 = c();
        if (r0 <= 0) goto L5;
        d1.x("key_video_net_band_width" + d(), r0);
        return r0;
    L5:
        return d1.n("key_video_net_band_width" + d(), 0);
    }
}
