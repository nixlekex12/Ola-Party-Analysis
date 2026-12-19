package com.yy.hiyo.videorecord.video.preload.request;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.videorecord.video.preload.LoadStatus;
import com.yy.transvod.downloader.MediaDownloader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements c {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.videorecord.video.preload.d a;

    @NotNull
    private final MediaDownloader b;

    @NotNull
    private LoadStatus c;
    private int d;
    private int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public d(@NotNull com.yy.hiyo.videorecord.video.preload.d r2, @NotNull MediaDownloader r3) {
        Intrinsics.checkNotNullParameter(r2, "preloadData");
        Intrinsics.checkNotNullParameter(r3, "mediaDownloader");
        this.a = r2;
        this.b = r3;
        this.c = LoadStatus.UNKNOWN;
        this.d = -1;
        this.e = 10;
    }

    private final void g() {
        m.d("PreLoadManager", "--------  stop download : " + this.a.b() + "  ---------", new Object[0]);
        this.b.stopDownloadMedia(this.a.a());
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public void a(int r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public boolean b() {
        if (this.c != LoadStatus.COMPLETED) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public int c() {
        return this.e;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public int d() {
        return this.d;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public void e() {
        m.d("PreLoadManager", "begin --------  start download : " + this.a.b() + "  ---------", new Object[0]);
        this.b.startDownloadMedia(this.a.a());
        this.c = LoadStatus.STARTED;
    }

    public void f(int r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public boolean isFinished() {
        if (this.c != LoadStatus.FINISHED) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.a
    public void onDownloaderCompletion(@NotNull MediaDownloader r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "downloader");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        m.l("PreLoadManager", "--------  " + r4 + " wws download completion  ------ ", new Object[0]);
        f(100);
        this.c = LoadStatus.COMPLETED;
        b.a.c(r4, this);
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.a
    public void onDownloaderProgressUpdate(@NotNull MediaDownloader r5, @NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "downloader");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        int r9 = (int) ((((double) r7) / ((double) r8)) * ((double) 100));
        m.l("PreLoadManager", r6 + " download progress  " + r7 + "  " + r8 + "  percent: " + r9 + " %", new Object[0]);
        this.c = LoadStatus.LOADING;
        f(r9);
        b.a.c(r6, this);
        if (r9 < c()) goto L6;
        m.d("PreLoadManager", this.a.b() + ": stop download " + r9 + " > " + c() + ' ', new Object[0]);
        stop();
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.preload.request.c
    public void stop() {
        this.c = LoadStatus.FINISHED;
        g();
    }

    @NotNull
    public String toString() {
        return this.a.b() + " , downloadedPercent: " + d() + ", level: " + c();
    }
}
