package com.yy.hiyo.sticker;

import android.text.TextUtils;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class j {
    private List<StickerData> a;
    private List<StickerData> b;
    private boolean c;

    class a implements downloader.e {
        final /* synthetic */ StickerData a;
        final /* synthetic */ b b;
        final /* synthetic */ String c;
        final /* synthetic */ j d;

        a(j r1, StickerData r2, b r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
        }

        @Override // downloader.e
        public void c(downloader.c r2, long r3, long r5) {
            com.yy.base.logger.m.d("StickerDownLoadManager", "totalSize:" + r3 + "curSize" + r5, new Object[0]);
        }

        @Override // downloader.e
        public void d(downloader.c r1, int r2, String r3) {
            j.f(this.d).remove(this.a);
            this.b.a();
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r5) {
            com.yy.base.logger.m.d("StickerDownLoadManager", r5.d(), new Object[0]);
            j.e(this.d, r5.d(), this.a, this.b, this.c);
            j.f(this.d).remove(this.a);
        }
    }

    class b implements d {
        d a;
        StickerData b;
        final /* synthetic */ j c;

        public b(j r1, StickerData r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.sticker.d
        public void a() {
            d r0 = this.a;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            this.b.setDownloadStatus(0);
        }

        void b() {
            d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.hiyo.sticker.d
        public void success(String r2) {
            d r0 = this.a;
            if (r0 == null) goto L5;
            r0.success(r2);
        L5:
            this.b.setDownloadStatus(0);
        }
    }

    interface c {
        void a();
    }

    public j() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public static /* synthetic */ void a(j r0) {
        r0.q();
    }

    public static /* synthetic */ void b(j r0, String r1, String r2, StickerData r3, d r4) {
        r0.o(r1, r2, r3, r4);
    }

    public static /* synthetic */ void c(j r0, String r1, StickerData r2, d r3) {
        r0.n(r1, r2, r3);
    }

    public static /* synthetic */ void d(j r0, c r1) {
        r0.p(r1);
    }

    static /* synthetic */ void e(j r0, String r1, StickerData r2, d r3, String r4) {
        r0.r(r1, r2, r3, r4);
    }

    static /* synthetic */ List f(j r0) {
        return r0.b;
    }

    private StickerData h(int r5) {
        Iterator<StickerData> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        StickerData r1 = r0.next();
        if (r1.getId() != r5) goto L4;
        if (new File(r1.getResourcePath()).exists() == false) goto L4;
        return r1;
    L10:
        return null;
    }

    private String i() {
        File r0 = new File(com.yy.base.g.b.getCacheDir(), "mask");
        if (r0.exists() == true) goto L10;
        if (r0.mkdirs() == false) goto L10;
        if (com.yy.base.g.f == false) goto L10;
        com.yy.base.logger.m.d("StickerDownLoadManager", "mkdirs error %s", new Object[]{r0});
    L10:
        return r0.getAbsolutePath() + File.separator + "maskloaded";
    }

    private String j(String r7) {
        return com.yy.base.utils.filestorage.b.l().g("mask" + File.separator + r7, true, false, false, 0).getAbsolutePath();
    }

    private String k(int r3) {
        return j("temp") + File.separator + r3;
    }

    private /* synthetic */ void n(String r2, StickerData r3, d r4) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        r3.setResourcePath(r2);
        this.a.add(r3);
        t();
        r4.success(r2);
        return;
    L5:
        r4.a();
    }

    private /* synthetic */ void o(String r8, String r9, final StickerData r10, final d r11) {
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L15
        String r2 = File.separator;     // Catch: Exception -> L15
        int r4 = 0;
        r1.append(r8.substring(0, r8.lastIndexOf(r2)));     // Catch: Exception -> L15
        r1.append(r2);     // Catch: Exception -> L15
        r1.append("temp");     // Catch: Exception -> L15
        String r3 = r1.toString();     // Catch: Exception -> L15
        w1.J0(r8, r3);     // Catch: Exception -> L15
        String[] r12 = new File(r3).list();     // Catch: Exception -> L15
        final String r5 = null;
        com.yy.base.logger.m.d("StickerDownLoadManager", Arrays.toString(r12), new Object[0]);     // Catch: Exception -> L15
        if (r12 != null) goto L6;
    L13:
        u.W(new f(this, r5, r10, r11));     // Catch: Exception -> L15
        return;
    L6:
        if (r12.length == 0) goto L13;
        int r6 = r12.length;     // Catch: Exception -> L15
    L8:
        if (r4 >= r6) goto L13;
        String r7 = r12[r4];     // Catch: Exception -> L15
        if (r9.equals(w1.L(r7)) == true) goto L11;
        r4 = r4 + 1;     // Catch: Exception -> L15
        goto L8
    L11:
        r5 = r3 + File.separator + r7;     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("StickerDownLoadManager", e);
    }

    private /* synthetic */ void p(final c r6) {
        this.c = true;     // Catch: Exception -> L5
        List r3 = com.yy.base.utils.json.a.i(p1.a(w1.q0(i())), StickerData.class);     // Catch: Exception -> L5
        this.a.addAll(r3);     // Catch: Exception -> L5
        com.yy.base.logger.m.l("StickerDownLoadManager", "readLocalLoaded=%s", new Object[]{Integer.valueOf(r3.size())});     // Catch: Exception -> L5
        Objects.requireNonNull(r6);     // Catch: Exception -> L5
        u.W(new i(r6));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("StickerDownLoadManager", "readLocalLoaded Failed", e, new Object[0]);
        Objects.requireNonNull(r6);
        u.W(new i(r6));
    }

    private /* synthetic */ void q() {
        w1.R0(com.yy.base.utils.s.b(i()), com.yy.base.utils.json.a.o(this.a).getBytes(), false);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("StickerDownLoadManager", "writeBytesToFile Failed", e, new Object[0]);
    }

    private void r(final String r8, final StickerData r9, final d r10, final String r11) {
        u.q(new e(this, r8, r11, r9, r10));
    }

    private void t() {
        u.q(new h(this));
    }

    public synchronized void g(StickerData r6, d r7, String r8) {
        monitor-enter(this);
        b r0 = new b(this, r6);     // Catch: Throwable -> L13
        r0.a = r7;     // Catch: Throwable -> L13
        if (this.b.contains(r6) == false) goto L10;
        r0.b();     // Catch: Throwable -> L13
        if (com.yy.base.g.f == false) goto L8;
        ToastUtils.q(com.yy.base.g.b, "current loading", 1);     // Catch: Throwable -> L13
    L8:
        monitor-exit(this);
        return;
    L10:
        this.b.add(r6);     // Catch: Throwable -> L13
        r6.setDownloadStatus(1);     // Catch: Throwable -> L13
        downloader.c r9 = new downloader.c.a(r6.getUrl(), k(r6.getId()), r6.getId() + "").a();     // Catch: Throwable -> L13
        r9.j(new a(this, r6, r0, r8));     // Catch: Throwable -> L13
        r9.k();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public boolean l(int r1, String r2) {
        StickerData r3 = h(r1);
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.getMd5().equals(r2) == true) goto L7;
        return true;
    }

    public String m(int r1) {
        StickerData r2 = h(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getResourcePath();
    }

    public void s(final c r2) {
        if (this.c == false) goto L6;
        r2.a();
        return;
    L6:
        u.q(new g(this, r2));
    }
}
