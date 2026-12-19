package com.yy.hiyo.ktvtool.model.downloader;

import androidx.annotation.NonNull;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.callback.e;
import com.yy.hiyo.ktvtool.base.callback.g;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.hiyo.ktvtool.base.common.f;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class KTVDownloader extends KTVBaseModel implements com.yy.hiyo.ktvtool.base.inter.download.a {
    private final com.yy.base.event.kvo.helper.a mBinder;
    private com.yy.hiyo.ktvtool.model.downloader.b mCurDownloader;
    private Set<g> mDownloaderListenerList;
    private List<KTVMusicInfo> mKtvMusicInfo;
    private List<d> mPreDownloadList;
    private j mTaskExecutor;
    private long mVersion;
    private int maxSongSize;
    private List<com.yy.hiyo.ktvtool.model.downloader.b> myKTVDownloaders;

    class a implements e<KTVMusicInfo> {
        final /* synthetic */ d a;
        final /* synthetic */ boolean b;
        final /* synthetic */ KTVDownloader c;

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.model.downloader.KTVDownloader$a$a, reason: collision with other inner class name */
        class RunnableC2001a implements Runnable {
            final /* synthetic */ KTVMusicInfo a;
            final /* synthetic */ boolean b;
            final /* synthetic */ a c;

            RunnableC2001a(a r1, KTVMusicInfo r2, boolean r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.c;
                KTVDownloader.access$200(r0.c, r0.a, this.a, this.b);
            }
        }

        a(KTVDownloader r1, d r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(KTVMusicInfo r6, boolean r7) {
            KTVDownloader r0 = this.c;
            if (KTVDownloader.access$100(r0, this.a.c, KTVDownloader.access$000(r0)) == true) goto L5;
            return;
        L5:
            u.q(new RunnableC2001a(this, r6, r7));
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(String r5) {
            KTVDownloader r6 = this.c;
            if (KTVDownloader.access$100(r6, this.a.c, KTVDownloader.access$000(r6)) == true) goto L6;
            return;
        L6:
            if (this.b == true) goto L9;
            KTVDownloader.access$300(this.c, true);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ boolean b;
        final /* synthetic */ KTVMusicInfo c;
        final /* synthetic */ KTVDownloader d;

        b(KTVDownloader r1, d r2, boolean r3, KTVMusicInfo r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            KTVDownloader.access$400(this.d).remove(this.a);
            if (this.b == true) goto L5;
        L18:
            KTVDownloader.access$300(this.d, false);
            return;
        L5:
            if (this.a.b.equals("Instrumental") == false) goto L8;
            String r0 = this.c.getInstrumentalUrl();
        L11:
            com.yy.base.featurelog.d.b("FTKTVDownLoader", "checkPreDownload,url: %s", new Object[]{r0});
            if (p1.G(r0) == false) goto L14;
            KTVDownloader.access$500(this.d).add(this.d.create(this.c, this.a.b, null));
            KTVDownloader.access$600(this.d);
            goto L18
        L14:
            Iterator r2 = KTVDownloader.access$700(this.d).iterator();
        L16:
            if (r2.hasNext() == false) goto L18;
            ((g) r2.next()).d(this.c, this.a.b, "download url error = " + r0);
            goto L16
        L8:
            if (this.a.b.equals("lyric") == false) goto L10;
            r0 = this.c.getLyricUrl();
            goto L11
        L10:
            r0 = this.c.getRhythmUrl();
            goto L11
        }
    }

    class c implements downloader.e {
        KTVMusicInfo a;
        String b;
        g c;
        final /* synthetic */ KTVDownloader d;

        class a implements Runnable {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ c b;

            a(c r1, downloader.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.featurelog.d.b("FTKTVDownLoader", "onComplete downloader=%s", new Object[]{this.a.h()});
                c r0 = this.b;
                g r3 = r0.c;
                if (r3 == null) goto L6;
                r3.c(r0.a, r0.b, this.a.d());
            L6:
                if (KTVDownloader.access$800(this.b.d) != null) goto L8;
                return;
            L8:
                if (this.a == KTVDownloader.access$800(this.b.d).a) goto L10;
                return;
            L10:
                if (com.yy.base.g.f == false) goto L12;
                ToastUtils.q(com.yy.base.g.b, KTVDownloader.access$800(this.b.d).b.getSongName() + "下载类型：" + KTVDownloader.access$800(this.b.d).c + "下载完成", 0);
            L12:
                com.yy.base.featurelog.d.b("FTKTVDownLoader", "onComplete startNextDownload", new Object[0]);
                Iterator r1 = KTVDownloader.access$700(this.b.d).iterator();
            L14:
                if (r1.hasNext() == false) goto L16;
                ((g) r1.next()).c(KTVDownloader.access$800(this.b.d).b, this.b.b, this.a.d());
                goto L14
            L16:
                KTVDownloader.access$500(this.b.d).remove(KTVDownloader.access$800(this.b.d));
                KTVDownloader.access$802(this.b.d, null);
                KTVDownloader.access$600(this.b.d);
            }
        }

        c(KTVDownloader r1, KTVMusicInfo r2, String r3, g r4) {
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
        public void b(downloader.c r4) {
            if (KTVDownloader.access$800(this.d) != null) goto L5;
            return;
        L5:
            if (r4 == KTVDownloader.access$800(this.d).a) goto L7;
            return;
        L7:
            if (com.yy.base.g.f == false) goto L9;
            ToastUtils.q(com.yy.base.g.b, KTVDownloader.access$800(this.d).b.getSongName() + "下载类型：" + KTVDownloader.access$800(this.d).c + "开始下载", 0);
        L9:
            Iterator r5 = KTVDownloader.access$700(this.d).iterator();
        L11:
            if (r5.hasNext() == false) goto L16;
            ((g) r5.next()).b(KTVDownloader.access$800(this.d).b, this.b);
            goto L11
        }

        @Override // downloader.e
        public void c(downloader.c r9, long r10, long r12) {
            Iterator r11 = KTVDownloader.access$700(this.d).iterator();
        L4:
            if (r11.hasNext() == false) goto L6;
            g r1 = (g) r11.next();
            m.l("KTVProgress", "songInfo:%s, total:%s, cur:%s", new Object[]{KTVDownloader.access$800(this.d).b, Long.valueOf(r10), Long.valueOf(r12)});
            r1.a(KTVDownloader.access$800(this.d).b, this.b, r10, r12);
            goto L4
        }

        @Override // downloader.e
        public void d(downloader.c r4, int r5, String r6) {
            com.yy.base.featurelog.d.a("FTKTVDownLoader", "onError mCurDownloader: %s", new Object[]{KTVDownloader.access$800(this.d)});
            if (KTVDownloader.access$800(this.d) != null) goto L5;
            return;
        L5:
            if (r4 == KTVDownloader.access$800(this.d).a) goto L7;
            return;
        L7:
            if (com.yy.base.g.f == false) goto L9;
            ToastUtils.q(com.yy.base.g.b, KTVDownloader.access$800(this.d).b.getSongName() + "下载类型：" + KTVDownloader.access$800(this.d).c + "下载失败", 0);
        L9:
            Iterator r7 = KTVDownloader.access$700(this.d).iterator();
        L11:
            if (r7.hasNext() == false) goto L13;
            ((g) r7.next()).d(KTVDownloader.access$800(this.d).b, this.b, r6);
            goto L11
        L13:
            KTVDownloader.access$500(this.d).remove(KTVDownloader.access$800(this.d));
            KTVDownloader.access$802(this.d, null);
            KTVDownloader.access$600(this.d);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r2) {
            u.W(new a(this, r2));
        }
    }

    public class d extends com.yy.hiyo.ktvtool.base.bean.c {
        public long c;
        final /* synthetic */ KTVDownloader d;

        public d(KTVDownloader r1) {
            this.d = r1;
        }

        public String toString() {
            return "PreDownloadInfo{version=" + this.c + ", resourceId='" + this.a + "', type='" + this.b + "'}";
        }
    }

    public KTVDownloader(com.yy.hiyo.ktvtool.base.common.d r3) {
        super(r3);
        this.mKtvMusicInfo = new CopyOnWriteArrayList();
        this.myKTVDownloaders = new CopyOnWriteArrayList();
        this.mPreDownloadList = new CopyOnWriteArrayList();
        this.maxSongSize = 2;
        this.mVersion = 0;
        this.mDownloaderListenerList = new HashSet();
        this.mBinder = new com.yy.base.event.kvo.helper.a(this);
    }

    static /* synthetic */ long access$000(KTVDownloader r2) {
        return r2.mVersion;
    }

    static /* synthetic */ boolean access$100(KTVDownloader r0, long r1, long r3) {
        return r0.checkVersion(r1, r3);
    }

    static /* synthetic */ void access$200(KTVDownloader r0, d r1, KTVMusicInfo r2, boolean r3) {
        r0.checkPreDownloadItemSuccess(r1, r2, r3);
    }

    static /* synthetic */ void access$300(KTVDownloader r0, boolean r1) {
        r0.checkPreDownload(r1);
    }

    static /* synthetic */ List access$400(KTVDownloader r0) {
        return r0.mPreDownloadList;
    }

    static /* synthetic */ List access$500(KTVDownloader r0) {
        return r0.myKTVDownloaders;
    }

    static /* synthetic */ void access$600(KTVDownloader r0) {
        r0.startDownload();
    }

    static /* synthetic */ Set access$700(KTVDownloader r0) {
        return r0.mDownloaderListenerList;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.model.downloader.b access$800(KTVDownloader r0) {
        return r0.mCurDownloader;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.model.downloader.b access$802(KTVDownloader r0, com.yy.hiyo.ktvtool.model.downloader.b r1) {
        r0.mCurDownloader = r1;
        return r1;
    }

    private void bindData() {
        this.mBinder.a();
        this.mBinder.d((KTVRoomServices) getKtvManager().a());
    }

    private void checkPreDownload(boolean r6) {
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "checkPreDownload,mPreDownloadList size:%s", new Object[]{Integer.valueOf(this.mPreDownloadList.size())});
        if (this.mPreDownloadList.size() <= 0) goto L6;
        d r1 = this.mPreDownloadList.get(0);
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "checkPreDownload,preDownloadInfo:%s", new Object[]{r1});
        getKtvManager().d().getMusicInfo(r1.a, new a(this, r1, r6));
        return;
    }

    private void checkPreDownloadItemSuccess(d r2, KTVMusicInfo r3, boolean r4) {
        u.W(new b(this, r2, isNeedDownload(r3, r2.b), r3));
    }

    private boolean checkVersion(long r2, long r4) {
        if (r2 != r4) goto L5;
        return true;
    L5:
        return false;
    }

    private void initDownLoader() {
        bindData();
    }

    private boolean isNeedDownload(KTVMusicInfo r6, String r7) {
        if ("Instrumental".equals(r7) == false) goto L8;
        if (checkInstrumentalVaild(r6) == 2) goto L17;
    L6:
        boolean r0 = true;
    L18:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "isNeedDownload：ktvSongInfo：%s，type：%s,isNeed:%s", new Object[]{r6, r7, Boolean.valueOf(r0)});
        return r0;
    L17:
        r0 = false;
        goto L18
    L8:
        if ("lyric".equals(r7) == false) goto L13;
        if (checkLyricVaild(r6) == 2) goto L17;
    L13:
        if ("rhythm".equals(r7) == false) goto L17;
        if (checkRhythmValid(r6) == 2) goto L17;
        goto L17
    }

    private void parsePreDownloaderList(List<KTVRoomSongInfo> r14) {
        long r0 = this.mVersion + 1;
        this.mVersion = r0;
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "onKTVRoomSongInfoListChanged+%d", new Object[]{Long.valueOf(r0)});
        this.mPreDownloadList.clear();
        this.myKTVDownloaders.clear();
        if (r14.size() > 0) goto L6;
        return;
    L6:
        if (r14.get(0).getUid() != com.yy.appbase.account.b.n()) goto L8;
        int r3 = this.maxSongSize;
    L9:
        Iterator<KTVRoomSongInfo> r4 = r14.iterator();
        int r5 = 0;
    L11:
        if (r4.hasNext() == false) goto L23;
        KTVRoomSongInfo r6 = r4.next();
        if (r6.getUid() != com.yy.appbase.account.b.n()) goto L19;
        if (r5 >= r3) goto L19;
        if (r14.indexOf(r6) > 10) goto L19;
        d r7 = new d(this);
        r7.a = r6.getResourceId();
        r7.b = "Instrumental";
        r7.c = this.mVersion;
        d r8 = new d(this);
        r8.a = r6.getResourceId();
        r8.b = "lyric";
        r8.c = this.mVersion;
        d r9 = new d(this);
        r9.a = r6.getResourceId();
        r9.b = "rhythm";
        r9.c = this.mVersion;
        r5 = r5 + 1;
        this.mPreDownloadList.add(r7);
        this.mPreDownloadList.add(r8);
        this.mPreDownloadList.add(r9);
    L19:
        if (r14.indexOf(r6) == 0) goto L22;
        if (r14.indexOf(r6) != 1) goto L11;
    L22:
        d r10 = new d(this);
        r10.a = r6.getResourceId();
        r10.b = "lyric";
        r10.c = this.mVersion;
        this.mPreDownloadList.add(r10);
        goto L11
    L23:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "mPreDownloadList :%s", new Object[]{this.mPreDownloadList});
        return;
    L8:
        r3 = 1;
        goto L9
    }

    private void startDownload() {
        if (this.myKTVDownloaders.size() > 0) goto L5;
        return;
    L5:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "startDownload", new Object[0]);
        com.yy.hiyo.ktvtool.model.downloader.b r1 = this.myKTVDownloaders.get(0);
        if (r1.a != null) goto L9;
        com.yy.base.featurelog.d.a("FTKTVDownLoader", "startDownload error download = null", new Object[0]);
        this.myKTVDownloaders.remove(r1);
        return;
    L9:
        com.yy.hiyo.ktvtool.model.downloader.b r3 = this.mCurDownloader;
        if (r3 != null) goto L13;
    L11:
        this.mCurDownloader = r1;
        r1.b();
        return;
    L13:
        if (com.yy.hiyo.ktvtool.model.downloader.b.a(r3, r1) == true) goto L15;
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "startDownload 停掉旧的下载", new Object[0]);
        stopCurDownloader();
        goto L11
    L15:
        com.yy.hiyo.ktvtool.model.downloader.b r2 = this.mCurDownloader;
        if (r2 == null) goto L20;
        this.myKTVDownloaders.set(0, r2);
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "startDownload 最高优先级已在下载已在下载中：%s", new Object[]{this.mCurDownloader.toString()});
        return;
    }

    private void stopCurDownloader() {
        com.yy.hiyo.ktvtool.model.downloader.b r0 = this.mCurDownloader;
        if (r0 == null) goto L5;
        r0.c();
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "stop %s", new Object[]{this.mCurDownloader.b.getSongId()});
    L5:
        this.mCurDownloader = null;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public int checkInstrumentalVaild(KTVMusicInfo r4) {
        String r0 = com.yy.hiyo.ktvtool.model.downloader.a.a.d(r4.getSongId(), r4.getInstrumentalUrl());
        if (w1.k(r0, r4.getInstrumentalMd5()) == false) goto L6;
        return 2;
    L6:
        return 4;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 4;
    L10:
        return 2;
    }

    public int checkLyricVaild(KTVMusicInfo r4) {
        String r0 = com.yy.hiyo.ktvtool.model.downloader.a.a.f(r4.getSongId(), r4.getLyricUrl());
        if (w1.k(r0, r4.getLyricMd5()) == false) goto L6;
        return 2;
    L6:
        return 4;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 4;
    L10:
        return 2;
    }

    public int checkRhythmValid(KTVMusicInfo r4) {
        String r0 = com.yy.hiyo.ktvtool.model.downloader.a.a.i(r4.getSongId(), r4.getRhythmUrl());
        if (w1.k(r0, r4.getRhythmMd5()) == false) goto L6;
        return 2;
    L6:
        return 4;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 4;
    L10:
        return 2;
    }

    public com.yy.hiyo.ktvtool.model.downloader.b create(KTVMusicInfo r12, String r13, g r14) {
        com.yy.hiyo.ktvtool.model.downloader.b r0 = new com.yy.hiyo.ktvtool.model.downloader.b();
        r0.b = r12;
        r0.c = r13;
        if (r13.equals("Instrumental") == false) goto L6;
        String r2 = r12.getInstrumentalUrl();
        com.yy.hiyo.ktvtool.model.downloader.a r4 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        String r5 = r4.c();
        String r6 = r4.b(r12.getSongId(), r2);
    L9:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "create downloader start parentPath:%s,fileName=%s,url =%s", new Object[]{r5, r6, r2});
        downloader.c.a r7 = new downloader.c.a(r2, r5, r6);     // Catch: IllegalStateException -> L21
        r7.j(100);     // Catch: IllegalStateException -> L21
        r7.m(true);     // Catch: IllegalStateException -> L21
        r7.n(DownloadBussinessGroup.i);     // Catch: IllegalStateException -> L21
        r7.q(r13);     // Catch: IllegalStateException -> L21
        if (r13.equals("Instrumental") == false) goto L16;
        String r1 = r12.getInstrumentalMd5();     // Catch: IllegalStateException -> L21
    L14:
        r7.h("md5", r1);     // Catch: IllegalStateException -> L21
        r7.f(new c(this, r12, r13, r14));     // Catch: IllegalStateException -> L21
        r0.a = r7.a();     // Catch: IllegalStateException -> L21
    L23:
        return r0;
    L16:
        if (r13.equals("lyric") == false) goto L18;
        r1 = r12.getLyricMd5();     // Catch: IllegalStateException -> L21
        goto L14
    L18:
        r1 = r12.getRhythmMd5();     // Catch: IllegalStateException -> L21
    L21:
        e = move-exception;
        com.yy.base.featurelog.d.a("FTKTVDownLoader", "error %s", new Object[]{e});
        goto L23
    L6:
        if (r13.equals("lyric") == false) goto L8;
        r2 = r12.getLyricUrl();
        com.yy.hiyo.ktvtool.model.downloader.a r8 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        r5 = r8.e();
        r6 = r8.k(r12.getSongId(), r2);
        goto L9
    L8:
        r2 = r12.getRhythmUrl();
        com.yy.hiyo.ktvtool.model.downloader.a r9 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        r5 = r9.h();
        r6 = r9.m(r12.getSongId(), r2);
        goto L9
    }

    public void downloadAsync(KTVMusicInfo r12, String r13, g r14) {
        m.l("FTKTVDownLoader", "downloadAsync songInfo:%s,typs=%s", new Object[]{r12, r13});
        com.yy.hiyo.ktvtool.model.downloader.b r1 = new com.yy.hiyo.ktvtool.model.downloader.b();
        r1.b = r12;
        r1.c = r13;
        if (r13.equals("Instrumental") == false) goto L6;
        com.yy.hiyo.ktvtool.model.downloader.a r6 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        String r8 = r6.c();
        String r7 = r6.a(r12.getSongId());
        String r9 = r12.getInstrumentalUrl();
    L10:
        m.l("FTKTVDownLoader", "downloadAsync start parentPath:%s,fileName=%s,url =%s", new Object[]{r8, r7, r9});
        downloader.c.a r0 = new downloader.c.a(r9, r8, r7);
        r0.j(100);
        r0.m(true);
        r0.n(DownloadBussinessGroup.i);
        r0.q(r13);
        if (r13.equals("Instrumental") == false) goto L15;
        String r2 = r12.getInstrumentalMd5();
    L13:
        r0.h("md5", r2);
        r0.f(new c(this, r12, r13, r14));
        downloader.c r15 = r0.a();
        r1.a = r15;
        r15.k();
        return;
    L15:
        if (r13.equals("lyric") == false) goto L17;
        r2 = r12.getLyricMd5();
        goto L13
    L17:
        r2 = r12.getRhythmMd5();
        goto L13
    L6:
        if (r13.equals("lyric") == false) goto L8;
        com.yy.hiyo.ktvtool.model.downloader.a r10 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        r8 = r10.e();
        r7 = r10.j(r12.getSongId());
    L9:
        r9 = r12.getLyricUrl();
        goto L10
    L8:
        com.yy.hiyo.ktvtool.model.downloader.a r11 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        r8 = r11.h();
        r7 = r11.l(r12.getSongId());
        goto L9
    }

    public com.yy.hiyo.ktvtool.base.bean.c getCurrentDownloadInfo() {
        com.yy.hiyo.ktvtool.model.downloader.b r0 = this.mCurDownloader;
        if (r0 != null) goto L5;
        return null;
    L5:
        return new com.yy.hiyo.ktvtool.base.bean.c(r0.b.getSongId(), this.mCurDownloader.c);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel
    public com.yy.hiyo.ktvtool.base.common.d getKtvManager() {
        return super.getKtvManager();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public String getLocalInstrumentalFilePath(KTVMusicInfo r3) {
        return getLocalInstrumentalFilePath(r3, false, null);
    }

    public String getLocalInstrumentalFilePath(KTVMusicInfo r3, boolean r4, g r5) {
        if (checkInstrumentalVaild(r3) != 2) goto L5;
        String r6 = com.yy.hiyo.ktvtool.model.downloader.a.a.d(r3.getSongId(), r3.getInstrumentalUrl());
    L8:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "获取伴唱路径：filepath：%s", new Object[]{r6});
        return r6;
    L5:
        if (r4 == false) goto L7;
        downloadAsync(r3, "Instrumental", r5);
    L7:
        r6 = "";
        goto L8
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public String getLocalLyricFilePath(KTVMusicInfo r4) {
        if (checkLyricVaild(r4) != 2) goto L5;
        String r5 = com.yy.hiyo.ktvtool.model.downloader.a.a.f(r4.getSongId(), r4.getLyricUrl());
    L6:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "获取歌词路径：filepath：%s", new Object[]{r5});
        return r5;
    L5:
        r5 = "";
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public String getLocalRhythmFilePath(KTVMusicInfo r4) {
        if (checkRhythmValid(r4) != 2) goto L5;
        String r5 = com.yy.hiyo.ktvtool.model.downloader.a.a.i(r4.getSongId(), r4.getRhythmUrl());
    L6:
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "获取节奏路径：filepath：%s", new Object[]{r5});
        return r5;
    L5:
        r5 = "";
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(f r3) {
        super.onCreate(r3);
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "KTVDownloader onCreate", new Object[0]);
        initDownLoader();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "KTVDownloader onDestroy", new Object[0]);
        this.mBinder.a();
        stopCurDownloader();
        this.mDownloaderListenerList.clear();
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class, thread = 1)
    public void onKTVRoomSongInfoListChanged(com.yy.base.event.kvo.b r5) {
        com.yy.base.featurelog.d.b("FTKTVDownLoader", "onKTVRoomSongInfoListChanged", new Object[0]);
        parsePreDownloaderList(((KTVRoomServices) r5.t()).getKTVRoomSongInfoList());
        checkPreDownload(false);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public void registerKTVDonwloadListener(@NonNull g r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mDownloaderListenerList.add(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.download.a
    public void unRegisterKTVDonwloadListener(@NonNull g r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mDownloaderListenerList.remove(r2);
    }
}
