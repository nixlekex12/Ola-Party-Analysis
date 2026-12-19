package com.yy.hiyo.mixmodule.whatsappsticker.download;

import androidx.annotation.NonNull;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    private static f f;
    private com.yy.hiyo.mixmodule.whatsappsticker.download.a a;
    private int b;
    private int c;
    private int d;
    private StickerPack e;

    class a implements h<File> {
        final /* synthetic */ StickerDownloadInfo a;
        final /* synthetic */ f b;

        a(f r1, StickerDownloadInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(a r0) {
            r0.f();
        }

        public static /* synthetic */ void d(a r0) {
            r0.e();
        }

        private /* synthetic */ void e() {
            f.c(this.b, false);
        }

        private /* synthetic */ void f() {
            f.c(this.b, true);
        }

        @Override // com.hiyo.grace.h
        public void onFailure(g<File> r6, Throwable r7) {
            m.d("StickerDownloadManager", "downloadFile failed info: %s  ex: %s", new Object[]{this.a, r7});
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "downloadFile failed info: %s  ex: %s", new Object[]{this.a, r7});
            if (u.O() == false) goto L5;
            f.c(this.b, false);
            return;
        L5:
            u.W(new d(this));
        }

        @Override // com.hiyo.grace.h
        public void onResponse(g<File> r4, r1<File> r5) {
            m.l("StickerDownloadManager", "downloadFile success info: %s", new Object[]{this.a});
            com.yy.base.featurelog.d.b("FTQuicFileDownload", "downloadFile success info: %s", new Object[]{this.a});
            if (u.O() == false) goto L5;
            f.c(this.b, true);
            return;
        L5:
            u.W(new e(this));
        }
    }

    private f() {
    }

    public static /* synthetic */ void a(com.yy.hiyo.mixmodule.whatsappsticker.download.a r0, StickerPack r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.hiyo.mixmodule.whatsappsticker.download.a r0, StickerPack r1) {
        k(r0, r1);
    }

    static /* synthetic */ void c(f r0, boolean r1) {
        r0.d(r1);
    }

    private void d(boolean r5) {
        if (r5 == false) goto L5;
        this.c++;
    L6:
        m.l("StickerDownloadManager", "addDownLoadResult curSucDownload: %s  curErrDownload: %s  totalDownload: %s", new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.b)});
        int r6 = this.d;
        int r0 = this.c;
        int r1 = r6 + r0;
        com.yy.hiyo.mixmodule.whatsappsticker.download.a r2 = this.a;
        if (r2 == null) goto L16;
        r2.a(this.b, r0, r6);
        if (r1 == this.b) goto L11;
        return;
    L11:
        if (this.c > 0) goto L13;
        this.a.b(this.e);
    L14:
        l();
        return;
    L13:
        this.a.c(this.e);
        goto L14
    L16:
        return;
    L5:
        this.d++;
        goto L6
    }

    private void f(StickerDownloadInfo r3, String r4) {
        HttpUtil.downloadFile(r3.url, com.yy.hiyo.mixmodule.whatsappsticker.utils.b.a(r4) + File.separator + r3.name, new a(this, r3));
    }

    private List<StickerDownloadInfo> g(StickerPack r8) {
        ArrayList r0 = new ArrayList(r8.stickers.size());
        if (i(r8.trayImageFile, r8.identifier) == true) goto L5;
        r0.add(new StickerDownloadInfo(r8.trayImageFile, r8.trayImageUrl, true));
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r8.stickers.size()) goto L12;
        Sticker r4 = r8.stickers.get(r3);
        if (i(r4.imageFile, r8.identifier) == true) goto L11;
        r0.add(new StickerDownloadInfo(r4.imageFile, r4.downloadUrl, false));
    L11:
        r3 = r3 + 1;
        goto L7
    L12:
        m.l("StickerDownloadManager", "getNeedDownLoadFile downloadInfoList size: %s", new Object[]{Integer.valueOf(r.t(r0))});
        return r0;
    }

    public static f h() {
        if (f != null) goto L15;
        monitor-enter(f.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f != null) goto L9;
        f = new f();     // Catch: Throwable -> L11
    L9:
        monitor-exit(f.class);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    private boolean i(String r2, String r3) {
        if (new File(com.yy.hiyo.mixmodule.whatsappsticker.utils.b.a(r3) + File.separator + r2).exists() == false) goto L6;
        return true;
    L6:
        return false;
    }

    private static /* synthetic */ void j(com.yy.hiyo.mixmodule.whatsappsticker.download.a r0, StickerPack r1) {
        r0.b(r1);
    }

    private static /* synthetic */ void k(com.yy.hiyo.mixmodule.whatsappsticker.download.a r0, StickerPack r1) {
        r0.c(r1);
    }

    private void l() {
        m.l("StickerDownloadManager", "resetData", new Object[0]);
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = null;
    }

    public void e(@NonNull final StickerPack r4, @NonNull final com.yy.hiyo.mixmodule.whatsappsticker.download.a r5) {
        int r1 = 0;
        if (this.e == null) goto L5;
    L21:
        m.l("StickerDownloadManager", "checkAndDownLoadSticker running!!!!", new Object[0]);
        Runnable r0 = new b(r5, r4);
    L12:
        u.W(r0);
        return;
    L5:
        if (this.a != null) goto L21;
        if (this.b != 0) goto L21;
        List<StickerDownloadInfo> r2 = g(r4);
        if (r.f(r2) == false) goto L14;
        r0 = new c(r5, r4);
        goto L12
    L14:
        this.e = r4;
        this.a = r5;
        this.d = 0;
        this.c = 0;
        this.b = r2.size();
        File r3 = new File(com.yy.hiyo.mixmodule.whatsappsticker.utils.b.a(r4.identifier));
        if (r3.exists() == true) goto L18;
        r3.mkdirs();
    L18:
        if (r1 >= r2.size()) goto L20;
        f(r2.get(r1), r4.identifier);
        r1 = r1 + 1;
        goto L18
    }
}
