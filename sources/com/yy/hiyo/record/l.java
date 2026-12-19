package com.yy.hiyo.record;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.r1;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.record.base.AudioDownloadInfo;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
class l {
    private final PriorityQueue<String> a;
    private final ConcurrentHashMap<String, List<AudioDownloadInfo>> b;
    private final AtomicInteger c;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ l b;

        a(l r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.a(this.b, this.a);
        }
    }

    class b implements com.hiyo.grace.components.converter.file.a {
        final /* synthetic */ String a;
        final /* synthetic */ l b;

        b(l r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public boolean a() {
            return l.f(this.b, this.a);
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public void b(long r7, long r9) {
            l.b(this.b, this.a, r7 * r9, r9);
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<File> r4, @Nullable Throwable r5) {
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "Record download error: " + r5, new Object[0]);
            l.d(this.b, this.a, 510, "download error: " + r5.getMessage());
            l.e(this.b).decrementAndGet();
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<File> r3, @Nullable r1<File> r4) {
            com.yy.base.featurelog.d.b("FTQuicFileDownload", "Record download sucess", new Object[0]);
            File r5 = r4.c();
            if (r5 != null) goto L5;
            return;
        L5:
            l.c(this.b, r5, this.a);
        }
    }

    l() {
        this.a = new PriorityQueue();
        this.b = new ConcurrentHashMap();
        this.c = new AtomicInteger(0);
    }

    static /* synthetic */ void a(l r0, String r1) {
        r0.i(r1);
    }

    static /* synthetic */ void b(l r0, String r1, long r2, long r4) {
        r0.p(r1, r2, r4);
    }

    static /* synthetic */ void c(l r0, File r1, String r2) {
        r0.o(r1, r2);
    }

    static /* synthetic */ void d(l r0, String r1, int r2, String r3) {
        r0.n(r1, r2, r3);
    }

    static /* synthetic */ AtomicInteger e(l r0) {
        return r0.c;
    }

    static /* synthetic */ boolean f(l r0, String r1) {
        return r0.l(r1);
    }

    private void i(@NonNull String r4) {
        com.yy.base.logger.m.l("RecordDownload", "downloadAsync url: %s", new Object[]{r4});
        q(r4);
        HttpUtil.downloadFile(r4, k(r4), new b(this, r4));
    }

    private void j() {
        if (this.c.get() < 1) goto L5;
        return;
    L5:
        if (this.a.isEmpty() == true) goto L14;
        String r0 = this.a.poll();
        this.c.incrementAndGet();
        if (u.O() == false) goto L10;
        u.q(new a(this, r0));
        return;
    L10:
        i(r0);
        return;
    }

    private String k(String r3) {
        return (com.yy.appbase.record.a.f() + "downloadtmp/") + i.b(r3);
    }

    private boolean l(String r3) {
        List<AudioDownloadInfo> r4 = this.b.get(r3);
        if (r.f(r4) == false) goto L5;
        return true;
    L5:
        Iterator<AudioDownloadInfo> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L13;
        if (m(r5.next()) == false) goto L10;
        r5.remove();
        goto L7
    L10:
        return false;
    L13:
        return true;
    }

    private boolean m(AudioDownloadInfo r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.getState() == AudioDownloadInfo.State.CANCEL) goto L10;
        return false;
    L10:
        return true;
    }

    private void n(String r4, int r5, String r6) {
        com.yy.base.logger.m.l("RecordDownload", "onStartDownload url: %s, code: %s, error: %s", new Object[]{r4, Integer.valueOf(r5), r6});
        List<AudioDownloadInfo> r7 = this.b.remove(r4);
        if (r.f(r7) == false) goto L5;
        return;
    L5:
        Iterator<AudioDownloadInfo> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L12;
        AudioDownloadInfo r0 = r8.next();
        if (m(r0) == true) goto L10;
        r0.error = new com.yy.hiyo.record.base.a(r5, r6);
        r0.setState(AudioDownloadInfo.State.FAILED);
        goto L7
    L10:
        r8.remove();
        goto L7
    L12:
        j();
    }

    private void o(File r4, @NonNull String r5) {
        com.yy.base.logger.m.l("RecordDownload", "onDownloadFinish url: %s, file: %s", new Object[]{r5, r4});
        com.yy.hiyo.record.a.f(r5).h(r5, r4);
        File r0 = com.yy.hiyo.record.a.f(r5).d(r5);
        if (r0 == null) goto L14;
        r4.delete();
        List<AudioDownloadInfo> r6 = this.b.get(r5);
        if (r.f(r6) == false) goto L7;
        return;
    L7:
        Iterator<AudioDownloadInfo> r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L15;
        AudioDownloadInfo r1 = r7.next();
        if (m(r1) == true) goto L12;
        r1.setFilePath(r0.getAbsolutePath());
        r1.setState(AudioDownloadInfo.State.COMPLETE);
        goto L9
    L12:
        r7.remove();
    L15:
        this.b.remove(r5);
        this.c.decrementAndGet();
        j();
        return;
    L14:
        n(r5, 501, "download failed, can not found audio cache file ");
        goto L15
    }

    private void p(String r7, long r8, long r10) {
        com.yy.base.logger.m.o();
        List<AudioDownloadInfo> r9 = this.b.get(r7);
        if (r.f(r9) == false) goto L5;
        return;
    L5:
        Iterator<AudioDownloadInfo> r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L15;
        AudioDownloadInfo r0 = r11.next();
        if (m(r0) == true) goto L10;
        if (r0.getTotalSize() > 0) goto L14;
        r0.setTotalSize(r10);
        r0.setState(AudioDownloadInfo.State.DOWNLOADING);
    L14:
        r0.setCurrentSize(r8);
        goto L7
    L10:
        r11.remove();
        goto L7
    }

    private void q(String r4) {
        com.yy.base.logger.m.l("RecordDownload", "onStartDownload url: %s", new Object[]{r4});
        r(r4, AudioDownloadInfo.State.START);
    }

    private void r(String r3, AudioDownloadInfo.State r4) {
        List<AudioDownloadInfo> r5 = this.b.get(r3);
        if (r.f(r5) == false) goto L5;
        return;
    L5:
        Iterator<AudioDownloadInfo> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L12;
        AudioDownloadInfo r0 = r6.next();
        if (m(r0) == true) goto L10;
        r0.setState(r4);
        goto L7
    L10:
        r6.remove();
        goto L7
    }

    public void g(@NonNull AudioDownloadInfo r4) {
        com.yy.base.logger.m.l("RecordDownload", "cancel AudioDownloadInfo: %s", new Object[]{r4});
        String r0 = r4.getUrl();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        this.a.remove(r0);
        List<AudioDownloadInfo> r1 = this.b.get(r0);
        if (r1 == null) goto L8;
        r1.remove(r4);
    L8:
        r4.setState(AudioDownloadInfo.State.CANCEL);
    }

    public void h(@NonNull AudioDownloadInfo r4) {
        com.yy.base.logger.m.l("RecordDownload", "download AudioDownloadInfo: %s", new Object[]{r4});
        if (m(r4) == false) goto L5;
        return;
    L5:
        String r0 = r4.getUrl();
        if (TextUtils.isEmpty(r0) == false) goto L9;
        r4.error = new com.yy.hiyo.record.base.a(500, "download audio url is empty");
        r4.setState(AudioDownloadInfo.State.FAILED);
        return;
    L9:
        List<AudioDownloadInfo> r1 = this.b.get(r0);
        if (r1 != null) goto L13;
        CopyOnWriteArrayList r2 = new CopyOnWriteArrayList();
        r2.add(r4);
        this.b.put(r0, r2);
        this.a.add(r0);
    L15:
        j();
        return;
    L13:
        if (r1.contains(r4) == false) goto L15;
    }
}
