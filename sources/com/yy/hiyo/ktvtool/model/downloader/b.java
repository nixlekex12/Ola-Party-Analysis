package com.yy.hiyo.ktvtool.model.downloader;

import com.yy.base.featurelog.d;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVDef$KTVDownloadType;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import downloader.c;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    c a;

    @Nonnull
    KTVMusicInfo b;

    @KTVDef$KTVDownloadType
    String c;
    private volatile boolean d;

    public b() {
    }

    static boolean a(b r2, b r3) {
        if (r2.b.getSongId().equals(r3.b.getSongId()) == true) goto L5;
    L7:
        return false;
    L5:
        if (r2.c.equals(r3.c) == false) goto L7;
        return true;
    }

    public synchronized void b() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.d == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        d.b("FTKTVDownLoader", "startDownload，开始下载，mCurDownloader:%s", new Object[]{this});     // Catch: Throwable -> L12
        c r0 = this.a;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        r0.k();     // Catch: Throwable -> L12
        this.d = true;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
    }

    public synchronized void c() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.d == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        d.b("FTKTVDownLoader", "stop %s ,type:%s, ", new Object[]{this.b, this.c});     // Catch: Throwable -> L12
        c r0 = this.a;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        r0.a();     // Catch: Throwable -> L12
        this.d = false;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
    }

    public String toString() {
        return "MyKTVDownloader{, mSongInfo=" + this.b + ", mType='" + this.c + "', started=" + this.d + '}';
    }
}
