package com.yy.hiyo.videorecord.video.preload;

import android.content.Context;
import android.util.LruCache;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.videorecord.w;
import com.yy.transvod.downloader.MediaDownloader;
import com.yy.transvod.downloader.MediaDownloaderOptions;
import com.yy.transvod.downloader.OnDownloaderCompletionListener;
import com.yy.transvod.downloader.OnDownloaderErrorListener;
import com.yy.transvod.downloader.OnDownloaderProgressUpdateListener;
import com.yy.transvod.downloader.OnDownloaderSpeedUpdateListener;
import com.yy.transvod.downloader.OnDownloaderVideoInfoListener;
import com.yy.transvod.player.DataSource;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e implements OnDownloaderSpeedUpdateListener, OnDownloaderProgressUpdateListener, OnDownloaderErrorListener, OnDownloaderVideoInfoListener, OnDownloaderCompletionListener, b {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final LinkedList<c> b = null;

    @NotNull
    private static LinkedList<w> c;

    @NotNull
    private static final LruCache<String, Integer> d = null;
    private static int e;

    @Nullable
    private static MediaDownloader f;
    private static int g;
    private static int h;
    private static volatile boolean i;

    static {
        a = new e();
        b = new LinkedList();
        c = new LinkedList();
        d = new LruCache(20);
        e = 10;
        g = -1;
        h = -1;
        m.d("PreLoadManager", "video load isSucess " + com.yy.hiyo.videorecord.video.common.impl.g.j(), new Object[0]);
    }

    private e() {
    }

    private final void b() {
        m.l("PreLoadManager", "startNextDownload, start next download : ", new Object[0]);
        if (c.isEmpty() == false) goto L6;
        m.l("PreLoadManager", "beginFromStart, data list is empty !!!", new Object[0]);
        return;
    L6:
        Iterator<w> r1 = c.iterator();
        int r3 = 0;
    L7:
        Unit r5 = null;
        if (r1.hasNext() == false) goto L17;
        r3 = r3 + 1;
        w r4 = r1.next();
        com.yy.hiyo.videorecord.video.preload.request.b r6 = com.yy.hiyo.videorecord.video.preload.request.b.a;
        com.yy.hiyo.videorecord.video.preload.request.c r7 = r6.b(r4.c());
        if (r7 == null) goto L11;
        if (r7.d() >= e) goto L7;
        m.l("PreLoadManager", "startNextDownload: now  " + r3 + " , total:  " + c.size() + ' ' + r4.c() + ", already downloaded percent : " + r7.d() + " < " + e + ' ', new Object[0]);
    L18:
        if (r7 == null) goto L21;
        m.l("PreLoadManager", "startNextDownload, 当前档位还有未下载  ", new Object[0]);
        r7.e();
        return;
    L21:
        c r2 = b.poll();
        if (r2 == null) goto L24;
        m.d("PreLoadManager", "level " + e + " has all preloaded, start next level : " + r2, new Object[0]);
        e r8 = a;
        r8.l(r2);
        r8.b();
        r5 = Unit.a;
    L24:
        if (r5 != null) goto L31;
        m.d("PreLoadManager", " all level already preloaded", new Object[0]);
        return;
    L31:
        return;
    L11:
        m.d("PreLoadManager", "startNextDownload, " + r4.c() + " have no downloadTask , check !!!!", new Object[0]);
        d r9 = c(r4);
        MediaDownloader r10 = f();
        if (r10 == null) goto L17;
        com.yy.hiyo.videorecord.video.preload.request.d r11 = new com.yy.hiyo.videorecord.video.preload.request.d(r9, r10);
        r6.c(r9.b(), r11);
        r7 = r11;
    L17:
        r7 = null;
        goto L18
    }

    private final d c(w r9) {
        String r0 = h.a.b(r9);
        if (r0 != null) goto L5;
        r0 = r9.c();
    L5:
        String r2 = r0;
        int r1 = f.a.a();
        if (kotlin.text.h.U(r2, ".mpd", false, 2, null) == false) goto L8;
        int r3 = 3;
    L10:
        return new d(r2, r9, new DataSource(r2, r1, r3, 1), null, 8, null);
    L8:
        r3 = 1;
        goto L10
    }

    private final void d(String r4) {
        Iterator<w> r0 = c.iterator();
        Intrinsics.checkNotNullExpressionValue(r0, "preloadUrlList.iterator()");
    L4:
        if (r0.hasNext() == false) goto L9;
        w r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "iterator.next()");
        if (Intrinsics.c(h.c(r1.c()), r4) == false) goto L4;
        r0.remove();
        goto L4
    L9:
        if ((!c.isEmpty()) == false) goto L11;
        b();
        return;
    L11:
        m.l("PreLoadManager", "all data is preloaded completed !!!", new Object[0]);
    }

    private final String e(w r2) {
        if (f.a.b() == false) goto L9;
        String r0 = r2.a();
        if (r0 == null) goto L7;
        return r0;
    L7:
        return r2.c();
    L9:
        return r2.c();
    }

    private final void g() {
        LinkedList<c> r0 = b;
        r0.clear();
        if (com.yy.base.utils.network.g.G(com.yy.base.g.b) != 1) goto L5;
        r0.add(new c(10));
        r0.add(new c(20));
        c r1 = new c(100);
    L6:
        r0.add(r1);
        return;
    L5:
        r1 = new c(10);
        goto L6
    }

    private final void i(LinkedList<w> r7) {
        m.l("PreLoadManager", "prepareData, source data size:  " + r7.size(), new Object[0]);
        c.clear();
        g();
        Iterator<w> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L17;
        w r0 = r8.next();
        String r2 = r0.c();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        if (Intrinsics.c(e(r0), com.yy.hiyo.videorecord.video.common.impl.c.x().z()) == true) goto L7;
        com.yy.hiyo.videorecord.video.preload.request.b r4 = com.yy.hiyo.videorecord.video.preload.request.b.a;
        com.yy.hiyo.videorecord.video.preload.request.c r5 = r4.b(r2);
        if (r5 == null) goto L10;
        if (r5.b() == true) goto L15;
        c.add(r0);
        goto L4
    L15:
        m.l("PreLoadManager", "prepareData, " + r2 + " already preload completed !!!", new Object[0]);
        goto L4
    L10:
        c.add(r0);
        d r1 = c(r0);
        MediaDownloader r3 = f();
        if (r3 == null) goto L4;
        com.yy.hiyo.videorecord.video.preload.request.d r6 = new com.yy.hiyo.videorecord.video.preload.request.d(r1, r3);
        r6.a(b.getFirst().a());
        r4.c(r1.b(), r6);
        goto L4
    L7:
        m.d("PreLoadManager", "prepareData: " + e(r0) + " playing !!!!!  no need preload !!!!!!", new Object[0]);
        goto L4
    L17:
        c r9 = b.poll();
        if (r9 == null) goto L21;
        e = r9.a();
    L21:
        if (com.yy.base.g.f == true) goto L39;
        m.l("PreLoadManager", " prepareData: all data；:  " + c.size() + ", currentPeLoadPercent = " + e, new Object[0]);
        return;
    }

    private final void k() {
        if (c.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator<T> r0 = c.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        w r1 = (w) r0.next();
        com.yy.hiyo.videorecord.video.preload.request.c r2 = com.yy.hiyo.videorecord.video.preload.request.b.a.b(r1.c());
        if (r2 == null) goto L7;
        r2.stop();
        goto L7
    }

    private final void l(c r5) {
        e = r5.a();
        Iterator<T> r0 = c.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        w r1 = (w) r0.next();
        com.yy.hiyo.videorecord.video.preload.request.c r2 = com.yy.hiyo.videorecord.video.preload.request.b.a.b(r1.c());
        if (r2 == null) goto L4;
        if (r2.c() >= r5.a()) goto L4;
        r2.a(r5.a());
        goto L4
    }

    @Override // com.yy.hiyo.videorecord.video.preload.b
    public void a(@NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        if (r8 != 100) goto L7;
        LruCache<String, Integer> r1 = d;
        if (r1.get(r6) != null) goto L7;
        r1.put(r6, 100);
    L7:
        Integer r0 = d.get(r6);
        if (r0 == null) goto L11;
        r8 = r0.intValue();
    L11:
        g = r7;
        h = r8;
        boolean r2 = g.a.a(r7, r8);
        if (r2 == true) goto L14;
    L16:
        if (r2 == false) goto L18;
        return;
    L18:
        if (i == true) goto L23;
        m.l("PreLoadManager", "playing, " + r6 + ", no enough cache, " + r7 + " < " + r8 + ",  stop preload!!!", new Object[0]);
        k();
        i = true;
        return;
    L23:
        return;
    L14:
        if (i == false) goto L16;
        m.l("PreLoadManager", "playing, " + r6 + ",  have  enough cache, " + r7 + " > " + r8 + " resume preload!!!", new Object[0]);
        b();
        i = false;
    }

    @Nullable
    public final MediaDownloader f() {
        MediaDownloader r0 = f;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (com.yy.hiyo.videorecord.video.common.impl.g.j() == true) goto L10;
        return null;
    L10:
        if (f != null) goto L15;
        if (com.yy.hiyo.videorecord.video.common.impl.g.j() == false) goto L15;
        MediaDownloaderOptions r1 = new MediaDownloaderOptions();
        Context r2 = com.yy.base.g.b;
        r1.mApplicationContext = r2;
        r1.mCacheDir = com.yy.hiyo.videorecord.utils.d.c(r2);
        MediaDownloader r3 = new MediaDownloader(r1);
        r3.setOnDownloaderCompletionListener(this);
        r3.setOnDownloadErrorListener(this);
        r3.setOnDownloadSpeedListener(this);
        r3.setOnDownloadProgressListener(this);
        r3.setOnDownloaderVideoInfoListener(this);
        f = r3;
        com.yy.hiyo.videorecord.video.common.impl.c.x().S(this);
    L15:
        return f;
    }

    public final void h(@NotNull LinkedList<w> r8) {
        Intrinsics.checkNotNullParameter(r8, "dataList");
        if (f.a.d() == true) goto L6;
        return;
    L6:
        if (r8.isEmpty() == false) goto L8;
        return;
    L8:
        m.l("PreLoadManager", "开始预加载", new Object[0]);
        boolean r1 = com.yy.hiyo.videorecord.video.common.impl.c.x().isPlaying();
        String r3 = com.yy.hiyo.videorecord.video.common.impl.c.x().z();
        boolean r4 = g.a.a(g, h);
        i(r8);
        if (com.yy.base.g.f == true) goto L12;
        m.l("PreLoadManager", " start preload,  size : " + c.size() + ",  " + r3 + ",  video is playing: " + r1 + ", is have enough cache : " + r4 + " , " + g + ", " + h, new Object[0]);
    L12:
        if (r1 == false) goto L15;
        if (r4 == false) goto L15;
    L16:
        b();
        return;
    L15:
        if (r1 == false) goto L16;
        m.d("PreLoadManager", "can not start preload", new Object[0]);
    }

    public final void j() {
        m.d("PreLoadManager", " --------- stop all preload !!!! ---------", new Object[0]);
        k();
        c.clear();
        b.clear();
    }

    @Override // com.yy.transvod.downloader.OnDownloaderCompletionListener
    public void onDownloaderCompletion(@NotNull MediaDownloader r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.hiyo.videorecord.video.preload.request.c r0 = com.yy.hiyo.videorecord.video.preload.request.b.a(r3);
        if (r0 == null) goto L6;
        r0.onDownloaderCompletion(r2, r3);
        a.d(r3);
        return;
    }

    @Override // com.yy.transvod.downloader.OnDownloaderErrorListener
    public void onDownloaderError(@Nullable MediaDownloader r2, @NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        m.d("PreLoadManager", r3 + "  download error: " + r4 + ", " + r5, new Object[0]);
        if (com.yy.hiyo.videorecord.video.preload.request.b.a(r3) == null) goto L6;
        m.d("PreLoadManager", "download error !!! start next download ---- ", new Object[0]);
        a.d(r3);
        return;
    }

    @Override // com.yy.transvod.downloader.OnDownloaderProgressUpdateListener
    public void onDownloaderProgressUpdate(@NotNull MediaDownloader r2, @NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.hiyo.videorecord.video.preload.request.c r0 = com.yy.hiyo.videorecord.video.preload.request.b.a(r3);
        if (r0 == null) goto L8;
        r0.onDownloaderProgressUpdate(r2, r3, r4, r5);
        if (r0.isFinished() == false) goto L9;
        a.b();
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.downloader.OnDownloaderSpeedUpdateListener
    public void onDownloaderSpeedUpdate(@Nullable MediaDownloader r5, @Nullable String r6, int r7, int r8) {
        com.yy.hiyo.videorecord.video.preload.bandwidth.a r9 = com.yy.hiyo.videorecord.video.preload.bandwidth.a.a;
        r9.a(r7 * r8, r7);
        m.l("PreLoadManager", r6 + " download speed  " + r7 + ", costTime: " + r8 + ", bandwidth=" + r9.b(), new Object[0]);
    }

    @Override // com.yy.transvod.downloader.OnDownloaderVideoInfoListener
    public void onDownloaderVideoSize(@Nullable MediaDownloader r1, @NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
    }
}
