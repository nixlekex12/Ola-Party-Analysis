package com.yy.hiyo.record;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.record.base.AudioUploadInfo;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
class o {
    private c a;
    private final PriorityQueue<d> b;
    private final ConcurrentHashMap<d, List<AudioUploadInfo>> c;
    private final AtomicInteger d;

    class a implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ o b;

        a(o r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.a(this.b, this.a);
        }
    }

    class b implements com.yy.appbase.service.oos.c {
        final /* synthetic */ d a;
        final /* synthetic */ o b;

        b(o r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.oos.c
        public void a(UploadObjectRequest r7, long r8, long r10) {
            o.b(this.b, this.a, r8, r10);
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            com.yy.base.logger.m.c("RecordUpload", "uploadAsync onFailure key: %s, errorCode: %s", r5, new Object[]{this.a, Integer.valueOf(r4)});
            o.d(this.b, this.a, r4, r5.getMessage());
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r4) {
            String r5 = r4.mUrl;
            com.yy.base.logger.m.l("RecordUpload", "uploadAsync onSelected key: %s, url: %s", new Object[]{this.a, r5});
            o.c(this.b, this.a, r5);
        }
    }

    interface c {
        y Pp();
    }

    private class d implements Comparable<d> {
        String a;
        String b;
        int c;
        final /* synthetic */ o d;

        d(o r1, String r2, String r3) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
        }

        public int a(@NonNull d r2) {
            return this.c - r2.c;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull d r1) {
            return a(r1);
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof d) == false) goto L10;
            d r4 = (d) r3;
            if (this.a.equals(r4.a) == true) goto L7;
            return false;
        L7:
            if (this.b.equals(r4.b) == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        public String toString() {
            return "UploadKey{urlPath='" + this.a + "', filePath='" + this.b + "'}";
        }
    }

    o(c r3) {
        this.b = new PriorityQueue();
        this.c = new ConcurrentHashMap();
        this.d = new AtomicInteger(0);
        this.a = r3;
    }

    static /* synthetic */ void a(o r0, d r1) {
        r0.m(r1);
    }

    static /* synthetic */ void b(o r0, d r1, long r2, long r4) {
        r0.g(r1, r2, r4);
    }

    static /* synthetic */ void c(o r0, d r1, String r2) {
        r0.k(r1, r2);
    }

    static /* synthetic */ void d(o r0, d r1, int r2, String r3) {
        r0.j(r1, r2, r3);
    }

    private void e() {
        if (this.d.get() < 1) goto L5;
        return;
    L5:
        if (this.b.isEmpty() == true) goto L14;
        d r0 = this.b.poll();
        this.d.incrementAndGet();
        if (u.O() == false) goto L10;
        u.q(new a(this, r0));
        return;
    L10:
        m(r0);
        return;
    }

    private boolean f(AudioUploadInfo r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.getState() == AudioUploadInfo.State.CANCEL) goto L10;
        return false;
    L10:
        return true;
    }

    private void g(d r7, long r8, long r10) {
        com.yy.base.logger.m.o();
        List<AudioUploadInfo> r9 = this.c.get(r7);
        if (r.f(r9) == false) goto L5;
        return;
    L5:
        Iterator<AudioUploadInfo> r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L15;
        AudioUploadInfo r0 = r11.next();
        if (f(r0) == true) goto L10;
        if (r0.getTotalSize() > 0) goto L14;
        r0.setTotalSize(r10);
        r0.setState(AudioUploadInfo.State.UPLOADING);
    L14:
        r0.setCurrentSize(r8);
        goto L7
    L10:
        r11.remove();
        goto L7
    }

    private void h(d r4) {
        com.yy.base.logger.m.l("RecordUpload", "onStartUpload key: %s", new Object[]{r4});
        i(r4, AudioUploadInfo.State.START);
    }

    private void i(d r3, AudioUploadInfo.State r4) {
        List<AudioUploadInfo> r5 = this.c.get(r3);
        if (r.f(r5) == false) goto L5;
        return;
    L5:
        Iterator<AudioUploadInfo> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L12;
        AudioUploadInfo r0 = r6.next();
        if (f(r0) == true) goto L10;
        r0.setState(r4);
        goto L7
    L10:
        r6.remove();
        goto L7
    }

    private void j(d r4, int r5, String r6) {
        com.yy.base.logger.m.l("RecordUpload", "onUploadError key: %s, code: %s, error: %s", new Object[]{r4, Integer.valueOf(r5), r6});
        List<AudioUploadInfo> r7 = this.c.remove(r4);
        this.d.decrementAndGet();
        if (r.f(r7) == false) goto L5;
        return;
    L5:
        Iterator<AudioUploadInfo> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L12;
        AudioUploadInfo r0 = r8.next();
        if (f(r0) == true) goto L10;
        r0.error = new com.yy.hiyo.record.base.a(r5, r6);
        r0.setState(AudioUploadInfo.State.FAILED);
        goto L7
    L10:
        r8.remove();
        goto L7
    L12:
        e();
    }

    private void k(d r4, @NonNull String r5) {
        com.yy.base.logger.m.l("RecordUpload", "onUploadFinish key: %s, url: %s", new Object[]{r4, r5});
        List<AudioUploadInfo> r6 = this.c.remove(r4);
        this.d.decrementAndGet();
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        Iterator<AudioUploadInfo> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        AudioUploadInfo r0 = r7.next();
        if (f(r0) == true) goto L10;
        r0.setUrl(r5);
        File r1 = new File(r0.getFilePath());
        com.yy.hiyo.record.a.f(r5).h(r5, r1);
        r1.delete();
        r0.setState(AudioUploadInfo.State.COMPLETE);
        goto L7
    L10:
        r7.remove();
        goto L7
    L12:
        e();
    }

    private void m(@NonNull d r5) {
        com.yy.base.logger.m.l("RecordUpload", "uploadAsync UploadKey key: %s", new Object[]{r5});
        h(r5);
        this.a.Pp().bf(r5.a, r5.b, new b(this, r5));
    }

    public void l(@NonNull AudioUploadInfo r4) {
        com.yy.base.logger.m.l("RecordUpload", "upload AudioUploadInfo: %s", new Object[]{r4});
        if (f(r4) == false) goto L5;
        return;
    L5:
        String r0 = r4.getFilePath();
        if (TextUtils.isEmpty(r0) == false) goto L9;
        r4.error = new com.yy.hiyo.record.base.a(600, "audio filePath is empty");
        r4.setState(AudioUploadInfo.State.FAILED);
        return;
    L9:
        d r1 = new d(this, r4.getUrlPath(), r0);
        List<AudioUploadInfo> r2 = this.c.get(r1);
        if (r2 != null) goto L13;
        CopyOnWriteArrayList r3 = new CopyOnWriteArrayList();
        r3.add(r4);
        this.c.put(r1, r3);
        this.b.add(r1);
    L15:
        e();
        return;
    L13:
        if (r2.contains(r4) == false) goto L15;
    }
}
