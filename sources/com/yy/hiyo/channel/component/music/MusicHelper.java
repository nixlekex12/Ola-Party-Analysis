package com.yy.hiyo.channel.component.music;

import android.net.Uri;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.featurelog.d;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.b1;
import com.yy.base.utils.filestorage.FileOperatorQ;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.base.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MusicHelper {
    private static int a;
    private static List<MusicPlaylistDBBean> b;
    private static MusicPlaylistDBBean c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MusicStatus {
    }

    class a implements j.l<MusicPlaylistDBBean> {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.MusicHelper$a$a, reason: collision with other inner class name */
        class RunnableC1324a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.MusicHelper$a$a$a, reason: collision with other inner class name */
            class RunnableC1325a implements Runnable {
                final /* synthetic */ RunnableC1324a a;

                RunnableC1325a(RunnableC1324a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MusicHelper.b(new ArrayList());
                    MusicHelper.a().addAll(this.a.a);
                    Collections.sort(MusicHelper.a());
                    c r0 = this.a.b.a;
                    if (r0 == null) goto L6;
                    r0.a(MusicHelper.a());
                    return;
                }
            }

            RunnableC1324a(a r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.b("FTChannelBgm", "音乐歌曲列表 size：%s", new Object[]{Integer.valueOf(this.a.size())});
                Iterator r0 = this.a.iterator();
            L4:
                if (r0.hasNext() == false) goto L6;
                MusicPlaylistDBBean r1 = (MusicPlaylistDBBean) r0.next();
                r1.setFileExist(w1.j0(r1.getMusicPath()));
                goto L4
            L6:
                u.W(new RunnableC1325a(this));
            }
        }

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<MusicPlaylistDBBean> r2) {
            if (r2 != null) goto L4;
        L6:
            c r3 = this.a;
            if (r3 == null) goto L11;
            r3.a(MusicHelper.a());
            return;
        L11:
            return;
        L4:
            if (r2.isEmpty() == true) goto L6;
            u.q(new RunnableC1324a(this, r2));
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.a(MusicHelper.a());
            }
        }

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = MusicHelper.a().iterator();
        L4:
            if (r0.hasNext() == false) goto L12;
            MusicPlaylistDBBean r1 = (MusicPlaylistDBBean) r0.next();
            if (b1.c() == true) goto L8;
        L10:
            boolean r2 = w1.j0(r1.getMusicPath());
        L11:
            r1.setFileExist(r2);
            goto L4
        L8:
            if (w1.e0(r1.getContentUri()) == false) goto L10;
            r2 = FileOperatorQ.a.a(Uri.parse(r1.getContentUri()));
            goto L11
        L12:
            u.W(new a(this));
        }
    }

    public interface c {
        void a(List<MusicPlaylistDBBean> r1);
    }

    static {
    }

    static /* synthetic */ List a() {
        return b;
    }

    static /* synthetic */ List b(List r0) {
        b = r0;
        return r0;
    }

    public static int c() {
        return a;
    }

    public static String d(String r2) {
        if (r.e(r2) == false) goto L5;
        return "";
    L5:
        if (r2.contains(".") == true) goto L8;
        return "";
    L8:
        return r2.substring(r2.lastIndexOf("."));
    }

    public static List<MusicPlaylistDBBean> e() {
        return b;
    }

    public static MusicPlaylistDBBean f() {
        return c;
    }

    public static int g() {
        List<MusicPlaylistDBBean> r0 = b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    public static void h() {
        b = null;
        i(null);
    }

    public static synchronized void i(c r6) {
        monitor-enter(MusicHelper.class);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L22;
        d.b("FTChannelBgm", "拉取音乐歌曲列表", new Object[0]);     // Catch: Throwable -> L26
        c0 r2 = ServiceManagerProxy.d();     // Catch: Throwable -> L26
        if (r2 != null) goto L9;
    L17:
        d.a("FTChannelBgm", "service is null maybe not init finish", new Object[0]);     // Catch: Throwable -> L26
        if (r6 == null) goto L20;
        r6.a(b);     // Catch: Throwable -> L26
    L20:
        monitor-exit(MusicHelper.class);
        return;
    L9:
        if (r2.U(o.class) == null) goto L17;
        j r0 = ((o) r2.U(o.class)).Pk(MusicPlaylistDBBean.class);     // Catch: Throwable -> L26
        if (r0 == null) goto L14;
        r0.F(new a(r6));     // Catch: Throwable -> L26
    L24:
        monitor-exit(MusicHelper.class);
        return;
    L14:
        d.b("FTChannelBgm", "音乐：box is null", new Object[0]);     // Catch: Throwable -> L26
        if (r6 == null) goto L24;
        r6.a(b);     // Catch: Throwable -> L26
        goto L24
    L22:
        if (r6 == null) goto L24;
        u.q(new b(r6));     // Catch: Throwable -> L26
        goto L24
    }

    public static void j() {
        b = null;
        c = null;
        a = 0;
    }

    public static void k(int r0) {
        a = r0;
    }

    public static void l(List<MusicPlaylistDBBean> r1) {
        List<MusicPlaylistDBBean> r0 = b;
        if (r0 != null) goto L5;
        b = new ArrayList();
    L6:
        b.addAll(r1);
        return;
    L5:
        r0.clear();
        goto L6
    }

    public static void m(MusicPlaylistDBBean r0) {
        c = r0;
    }

    public static boolean n() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r1.R2().yf().mode != 19) goto L12;
        return true;
    L12:
        return false;
    }
}
