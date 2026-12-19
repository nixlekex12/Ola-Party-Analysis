package com.yy.hiyo.channel.plugins.micup.impl;

import android.content.Context;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.sword.SwordHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo;
import com.yy.mediaservice.l0;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import com.yy.mediaservice.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class b implements com.yy.hiyo.channel.plugins.micup.interfaces.a {
    private Context a;
    private com.yy.hiyo.channel.plugins.micup.bean.c b;
    private com.yy.mediaservice.rtc.callback.b c;
    private long d;
    private long e;
    private h f;
    private i g;
    private com.yy.hiyo.channel.plugins.micup.bean.f h;
    private com.yy.hiyo.channel.plugins.micup.bean.f i;
    private com.yy.hiyo.channel.plugins.micup.interfaces.m j;
    private com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.micup.bean.g> k;
    private com.yy.hiyo.channel.plugins.micup.interfaces.h l;
    private com.yy.mediaservice.rtc.api.a m;

    class a extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onAudioCapturePcmData(@Nullable byte[] r2, int r3, int r4, int r5) {
            super.onAudioCapturePcmData(r2, r3, r4, r5);
            b.i(this.a, r2, r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.impl.b$b, reason: collision with other inner class name */
    class C1594b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.micup.bean.g> {
        final /* synthetic */ b a;

        C1594b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.micup.bean.g r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r5, String r6, Object... r7) {
            if (r7 != null) goto L5;
        L7:
            com.yy.hiyo.channel.plugins.micup.bean.g r8 = null;
        L8:
            Object[] r2 = new Object[3];
            if (r8 == null) goto L11;
            String r9 = r8.a.e;
        L12:
            r2[0] = r9;
            r2[1] = Integer.valueOf(r5);
            r2[2] = r6;
            com.yy.base.logger.m.l("FTMicUpAudioManager", "downloadSong error, url:%s, errorType:%d, errorInfo:%s", r2);
            return;
        L11:
            r9 = "";
            goto L12
        L5:
            if (r7.length < 1) goto L7;
            r8 = (com.yy.hiyo.channel.plugins.micup.bean.g) r7[0];
            r8.b = 3;
            goto L8
        }

        public void a(com.yy.hiyo.channel.plugins.micup.bean.g r6, Object... r7) {
            r6.b = 2;
            String r8 = (String) r7[0];
            r6.c = r8;
            com.yy.base.logger.m.l("FTMicUpAudioManager", "downloadSong complete, url:%s, toFilePath:%s", new Object[]{r6.a.e, r8});
            if (b.j(this.a) != null) goto L5;
        L7:
            Object[] r0 = new Object[2];
            if (b.j(this.a) == null) goto L10;
            String r2 = i.a(b.j(this.a)).a;
        L11:
            r0[0] = r2;
            r0[1] = r6.a.a;
            com.yy.base.logger.m.d("FTMicUpAudioManager", "cache song play miss!!!, cur:%s, downloaded:%s", r0);
            return;
        L10:
            r2 = "";
            goto L11
        L5:
            if (i.a(b.j(this.a)).a.equals(r6.a.a) == false) goto L7;
            com.yy.base.logger.m.l("FTMicUpAudioManager", "cache song downloaded ,start play:%s", new Object[]{i.a(b.j(this.a))});
            b r9 = this.a;
            r9.c(i.a(b.j(r9)), i.b(b.j(this.a)));
        }
    }

    class c implements com.yy.hiyo.channel.plugins.micup.interfaces.h {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void a(com.yy.hiyo.channel.plugins.micup.bean.e r1) {
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void b(int r1) {
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void c(List<PlayerInfo> r1, int r2, String r3) {
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public /* synthetic */ void d(int r1, int r2) {
            com.yy.hiyo.channel.plugins.micup.interfaces.g.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.plugins.micup.interfaces.g.a(this);
        }

        @Override // com.yy.hiyo.channel.plugins.micup.interfaces.h
        public void f(long r1, int r3, String r4, String r5) {
        }
    }

    class d implements com.yy.mediaservice.rtc.api.a {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onAudioStateChange(@NotNull AudioPlayerEvent r2, int r3) {
            int r4 = g.a[r2.ordinal()];
            if (r4 == 1) goto L12;
            if (r4 != 2) goto L7;
        L16:
            b r5 = this.a;
            if (r3 == 0) goto L19;
            b.m(r5, r3);
        L24:
            b.m(this.a, r3);
            return;
        L19:
            if (b.k(r5) == null) goto L24;
            if (b.l(this.a) == null) goto L24;
            b.k(this.a).b(b.l(this.a));
            goto L24
        L7:
            if (r4 == 3) goto L16;
            if (r4 == 4) goto L24;
            return;
        L12:
            if (b.k(this.a) == null) goto L16;
            if (b.l(this.a) == null) goto L16;
            b.k(this.a).a(b.l(this.a));
            goto L16
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onVolumeChanged(long r1, long r3, long r5) {
        }
    }

    class e implements Runnable {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(this.a.n(), p1.p("这首歌由于格式问题播不出来！！！(%s)", new Object[]{b.l(this.a).d}), 0);
        }
    }

    class f implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.bean.f a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.bean.a b;
        final /* synthetic */ b c;

        f(b r1, com.yy.hiyo.channel.plugins.micup.bean.f r2, com.yy.hiyo.channel.plugins.micup.bean.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = h.a(this.a);
            String r1 = h.b(this.a);
            if (new File(h.c()).exists() == true) goto L5;
            w1.n0(h.c());
        L5:
            File r2 = new File(r0);
            byte[] r3 = this.b.d;
            w1.O0(r2, r3, 0, r3.length);
            File r4 = new File(r1);
            byte[] r5 = this.b.c;
            w1.O0(r4, r5, 0, r5.length);
            this.b.a = r0;
        }
    }

    static /* synthetic */ class g {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AudioPlayerEvent.values().length];
            a = r0;
            r0[AudioPlayerEvent.END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[AudioPlayerEvent.OPEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[AudioPlayerEvent.UNKNOWN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[AudioPlayerEvent.PLAY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private static class h {
        private static String a;
        private static String b;
        private static String c;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ com.yy.hiyo.channel.plugins.micup.bean.g b;
            final /* synthetic */ com.yy.appbase.callback.b c;
            final /* synthetic */ h d;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.impl.b$h$a$a, reason: collision with other inner class name */
            class RunnableC1595a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1595a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.a;
                    r0.c.O1(r0.b, new Object[]{r0.a});
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.impl.b$h$a$b, reason: collision with other inner class name */
            class RunnableC1596b implements Runnable {
                final /* synthetic */ a a;

                /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.impl.b$h$a$b$a, reason: collision with other inner class name */
                class C1597a implements downloader.e {
                    final /* synthetic */ RunnableC1596b a;

                    C1597a(RunnableC1596b r1) {
                        this.a = r1;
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
                        if (com.yy.base.g.f == false) goto L6;
                        com.yy.base.logger.m.l("FTMicUpAudioManager", "gameDownloadFile, onProgressChange: totalSize:%d, curSize:%s", new Object[]{Long.valueOf(r3), Long.valueOf(r5)});
                        return;
                    }

                    @Override // downloader.e
                    public void d(downloader.c r4, int r5, String r6) {
                        a r7 = this.a.a;
                        r7.c.W8(r5, r6, new Object[]{r7.b});
                    }

                    @Override // downloader.e
                    public /* synthetic */ void e(downloader.c r1) {
                        downloader.d.a(this, r1);
                    }

                    @Override // downloader.e
                    public void f(downloader.c r5) {
                        a r6 = this.a.a;
                        r6.c.O1(r6.b, new Object[]{r6.a});
                    }
                }

                RunnableC1596b(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.yy.hiyo.channel.plugins.micup.bean.f r0 = this.a.b.a;
                    if (r0 != null) goto L5;
                L9:
                    com.yy.base.logger.m.d("FTMicUpAudioManager", "song url null!!!", new Object[0]);
                    a r2 = this.a;
                    r2.c.W8(-1, "song url null!!!", new Object[]{r2.b});
                    return;
                L5:
                    if (p1.E(r0.e) == true) goto L9;
                    downloader.c.a r1 = new downloader.c.a(this.a.b.a.e, h.d(), h.e(this.a.b.a));
                    r1.m(true);
                    int r3 = DownloadBussinessGroup.k;
                    r1.n(r3);
                    r1.o(String.valueOf(DownloadBussinessGroup.b(r3)));
                    r1.f(new C1597a(this));
                    r1.a().k();
                }
            }

            a(h r1, String r2, com.yy.hiyo.channel.plugins.micup.bean.g r3, com.yy.appbase.callback.b r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (new File(this.a).exists() == false) goto L7;
                com.yy.base.logger.m.l("FTMicUpAudioManager", "song is in cache,song:%s, path:%s", new Object[]{this.b, this.a});
                Runnable r0 = new RunnableC1595a(this);
            L5:
                u.W(r0);
                return;
            L7:
                r0 = new RunnableC1596b(this);
                goto L5
            }
        }

        private h() {
        }

        /* synthetic */ h(a r1) {
            this();
        }

        static /* synthetic */ String a(com.yy.hiyo.channel.plugins.micup.bean.f r0) {
            return j(r0);
        }

        static /* synthetic */ String b(com.yy.hiyo.channel.plugins.micup.bean.f r0) {
            return k(r0);
        }

        static /* synthetic */ String c() {
            return c;
        }

        static /* synthetic */ String d() {
            return b;
        }

        static /* synthetic */ String e(com.yy.hiyo.channel.plugins.micup.bean.f r0) {
            return l(r0);
        }

        static /* synthetic */ void f(Context r0) {
            n(r0);
        }

        static /* synthetic */ void g(h r0, com.yy.hiyo.channel.plugins.micup.bean.g r1, com.yy.appbase.callback.b r2) {
            r0.i(r1, r2);
        }

        private void i(com.yy.hiyo.channel.plugins.micup.bean.g r5, com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.micup.bean.g> r6) {
            String r0 = m(r5.a);
            com.yy.base.logger.m.l("FTMicUpAudioManager", "song downloading,song:%s", new Object[]{r5.a});
            u.q(new a(this, r0, r5, r6));
        }

        private static String j(com.yy.hiyo.channel.plugins.micup.bean.f r2) {
            return c + r2.d + "_" + r2.a + ".aac";
        }

        private static String k(com.yy.hiyo.channel.plugins.micup.bean.f r2) {
            return c + r2.d + "_" + r2.a + ".pcm";
        }

        private static String l(com.yy.hiyo.channel.plugins.micup.bean.f r3) {
            String r0 = r3.e;
            if (p1.G(r0) == false) goto L9;
            int r1 = r0.lastIndexOf(".");
            if (r1 <= 0) goto L9;
            String r2 = r0.substring(r1);
            if (p1.G(r2) == false) goto L9;
        L11:
            return r3.d + "_" + r3.a + r2;
        L9:
            r2 = ".aac";
            goto L11
        }

        private static String m(com.yy.hiyo.channel.plugins.micup.bean.f r2) {
            String r3 = b + l(r2);
            SwordHelper.INSTANCE.extendLife(r3);
            return r3;
        }

        private static void n(Context r2) {
            StringBuilder r0 = new StringBuilder();
            r0.append(r2.getFilesDir().getAbsolutePath());
            String r3 = File.separator;
            r0.append(r3);
            r0.append("micUp");
            r0.append(r3);
            a = r0.toString();
            b = a + "preSong" + r3;
            c = a + "selfAudio" + r3;
        }

        public void h() {
            downloader.b.u().B(DownloadBussinessGroup.k);
        }
    }

    private static class i {
        private com.yy.hiyo.channel.plugins.micup.bean.f a;
        private com.yy.hiyo.channel.plugins.micup.interfaces.m b;

        public i(com.yy.hiyo.channel.plugins.micup.bean.f r1, com.yy.hiyo.channel.plugins.micup.interfaces.m r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ com.yy.hiyo.channel.plugins.micup.bean.f a(i r0) {
            return r0.a;
        }

        static /* synthetic */ com.yy.hiyo.channel.plugins.micup.interfaces.m b(i r0) {
            return r0.b;
        }
    }

    public b(com.yy.hiyo.channel.plugins.micup.bean.c r3) {
        this.c = new a(this);
        this.d = 0;
        this.e = 0;
        this.i = null;
        this.j = null;
        this.k = new C1594b(this);
        this.l = new c(this);
        this.m = new d(this);
        this.b = r3;
        com.yy.mediaservice.room.a r4 = r3.l().D3().N8();
        if (r4 == null) goto L6;
        r4.c0(this.c);
        return;
    }

    static /* synthetic */ void i(b r0, byte[] r1, int r2, int r3, int r4) {
        r0.q(r1, r2, r3, r4);
    }

    static /* synthetic */ i j(b r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.interfaces.m k(b r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.bean.f l(b r0) {
        return r0.i;
    }

    static /* synthetic */ void m(b r0, int r1) {
        r0.r(r1);
    }

    private com.yy.hiyo.channel.plugins.micup.bean.c o() {
        return this.b;
    }

    private com.yy.mediaservice.room.a p() {
        return ((x) ServiceManagerProxy.d().U(x.class)).SE(this.b.l().e(), false);
    }

    private void q(byte[] r6, int r7, int r8, int r9) {
        if (this.h == null) goto L17;
        com.yy.hiyo.channel.plugins.micup.bean.a r10 = o().g().get(this.h.a);
        if (r10 == null) goto L8;
        r10.a(r6);
    L8:
        if (com.yy.base.g.f == false) goto L18;
        this.e++;
        if ((System.currentTimeMillis() - this.d) < 1000) goto L19;
        this.d = System.currentTimeMillis();
        Object[] r0 = new Object[5];
        if (r6 == null) goto L14;
        int r11 = r6.length;
    L15:
        r0[0] = Integer.valueOf(r11);
        r0[1] = Integer.valueOf(r8);
        r0[2] = Integer.valueOf(r9);
        r0[3] = Long.valueOf(this.e);
        r0[4] = r10;
        com.yy.base.logger.m.l("FTMicUpAudioManager", "onAudioCapturePcmData data size:%d, sample:%d, channel:%d, logsum:%d, info:%s", r0);
        return;
    L14:
        r11 = 0;
        goto L15
    L19:
        return;
    L18:
        return;
    }

    private void r(int r2) {
        com.yy.hiyo.channel.plugins.micup.interfaces.m r3 = this.j;
        if (r3 == null) goto L8;
        com.yy.hiyo.channel.plugins.micup.bean.f r0 = this.i;
        if (r0 == null) goto L8;
        r3.c(r0);
    L8:
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        if (this.i == null) goto L14;
        u.W(new e(this));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void a(int r2) {
        if (r2 != 1) goto L5;
        return;
    L5:
        com.yy.mediaservice.room.a r3 = p();
        if (r3 == null) goto L8;
        r3.H();
        r3.T(this.c);
    L8:
        this.g = null;
        this.h = null;
        o().e().clear();
        o().g().clear();
        this.f.h();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public com.yy.hiyo.channel.plugins.micup.interfaces.h b() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void c(com.yy.hiyo.channel.plugins.micup.bean.f r7, com.yy.hiyo.channel.plugins.micup.interfaces.m r8) {
        this.g = null;
        if (r7 != null) goto L5;
    L22:
        com.yy.base.logger.m.d("FTMicUpAudioManager", "play song error,song:%s", new Object[]{r7});
        return;
    L5:
        if (p1.E(r7.e) == true) goto L22;
        com.yy.hiyo.channel.plugins.micup.bean.g r3 = o().e().get(r7.a);
        if (r3 != null) goto L12;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "play song err, song not in the list", new Object[0]);
        return;
    L12:
        if (r3.b != 2) goto L18;
        com.yy.base.logger.m.l("FTMicUpAudioManager", "start play song:%s", new Object[]{r7});
        com.yy.mediaservice.room.a r9 = p();
        if (r9 == null) goto L24;
        com.yy.mediaservice.rtc.api.d r10 = r9.A();
        if (r10 == null) goto L25;
        this.i = r7;
        r10.e(this.m);
        r10.b(r3.c);
        r10.c();
        r10.publish(false);
        return;
    L25:
        return;
    L24:
        return;
    L18:
        com.yy.base.logger.m.l("FTMicUpAudioManager", "cache play song:%s", new Object[]{r7});
        this.g = new i(r7, r8);
        if (r8 == null) goto L27;
        r8.d(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public com.yy.hiyo.channel.plugins.micup.bean.a d(com.yy.hiyo.channel.plugins.micup.bean.f r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        com.yy.hiyo.channel.plugins.micup.bean.a r0 = o().g().get(r3.a);
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new com.yy.hiyo.channel.plugins.micup.bean.a(r3);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void e(com.yy.hiyo.channel.plugins.micup.bean.f r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "startSelfSinging input null song info error!!!", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.plugins.micup.bean.f r2 = this.h;
        if (r2 == null) goto L10;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "startSelfSinging should stop the previous record!!!previous song is %s", new Object[]{r2});
        return;
    L10:
        com.yy.base.logger.m.l("FTMicUpAudioManager", "startSelfSinging song:%s", new Object[]{r5});
        this.h = r5;
        o().g().put(r5.a, new com.yy.hiyo.channel.plugins.micup.bean.a(r5));
        com.yy.mediaservice.room.a r6 = p();
        if (r6 == null) goto L14;
        r6.D(JosStatusCodes.RTN_CODE_COMMON_ERROR, 1);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void f(com.yy.hiyo.channel.plugins.micup.bean.f r8) {
        int r1 = 0;
        if (r8 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "stopSelfSinging input null song info error!!!", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.plugins.micup.bean.f r2 = this.h;
        if (r2 != null) goto L11;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "stopSelfSinging can not invoke before startSelfSinging!!!", new Object[0]);
        return;
    L11:
        if (r2.a.equals(r8.a) == true) goto L14;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "stopSelfSinging with different song, cur:%s, wanted stop:%s", new Object[]{this.h, r8});
        return;
    L14:
        com.yy.base.logger.m.l("FTMicUpAudioManager", "stopSelfSinging song:%s", new Object[]{r8});
        this.h = null;
        com.yy.mediaservice.room.a r3 = p();
        if (r3 == null) goto L17;
        r3.H();
    L17:
        com.yy.hiyo.channel.plugins.micup.bean.a r4 = o().g().get(r8.a);
        if (r4 != null) goto L21;
        com.yy.base.logger.m.d("FTMicUpAudioManager", "stopSelfSinging no save in cache!!!", new Object[0]);
        return;
    L21:
        byte[] r5 = r4.c;
        if (r5 != null) goto L24;
        return;
    L24:
        if (r5.length <= 0) goto L40;
        byte[] r6 = l0.g(r5, JosStatusCodes.RTN_CODE_COMMON_ERROR, 1);
        if (r6 == null) goto L28;
        r4.d = r6;
    L28:
        Object[] r7 = new Object[2];
        r7[0] = Integer.valueOf(r4.c.length);
        byte[] r9 = r4.d;
        if (r9 == null) goto L31;
        r1 = r9.length;
    L31:
        r7[1] = Integer.valueOf(r1);
        com.yy.base.logger.m.l("FTMicUpAudioManager", "stopSelfSinging pcmSize:%d, transform acc data size:%d", r7);
        byte[] r0 = r4.d;
        if (r0 != null) goto L34;
        return;
    L34:
        if (r0.length > 0) goto L36;
        return;
    L36:
        if (com.yy.base.g.f == false) goto L43;
        u.q(new f(this, r8, r4));
        return;
    L43:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void g(com.yy.hiyo.mvp.base.h r2) {
        this.a = r2.getContext();
        if (this.f != null) goto L6;
        this.f = new h(null);
        h.f(n());
        s(o().i());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.a
    public void h(com.yy.hiyo.channel.plugins.micup.bean.f r2) {
        com.yy.mediaservice.room.a r3 = p();
        if (r3 == null) goto L7;
        com.yy.mediaservice.rtc.api.d r4 = r3.A();
        if (r4 == null) goto L7;
        r4.a(this.m);
        r4.stop();
        r4.close();
    L7:
        this.i = null;
    }

    public Context n() {
        return this.a;
    }

    public void s(List<com.yy.hiyo.channel.plugins.micup.bean.f> r5) {
        if (r5 != null) goto L4;
    L18:
        com.yy.base.logger.m.d("FTMicUpAudioManager", "input song list empty!!!", new Object[0]);
        return;
    L4:
        if (r5.isEmpty() == true) goto L18;
        Iterator r6 = new ArrayList(r5).iterator();
    L8:
        if (r6.hasNext() == false) goto L17;
        com.yy.hiyo.channel.plugins.micup.bean.f r0 = (com.yy.hiyo.channel.plugins.micup.bean.f) r6.next();
        com.yy.hiyo.channel.plugins.micup.bean.g r1 = o().e().get(r0.a);
        if (r1 != null) goto L13;
        Map<String, com.yy.hiyo.channel.plugins.micup.bean.g> r2 = o().e();
        String r3 = r0.a;
        com.yy.hiyo.channel.plugins.micup.bean.g r4 = new com.yy.hiyo.channel.plugins.micup.bean.g(r0);
        r2.put(r3, r4);
        r1 = r4;
    L13:
        if (r1.b == 2) goto L8;
        h r7 = this.f;
        if (r7 == null) goto L8;
        r1.b = 1;
        h.g(r7, r1, this.k);
        goto L8
    }
}
