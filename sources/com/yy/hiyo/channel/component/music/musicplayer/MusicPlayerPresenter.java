package com.yy.hiyo.channel.component.music.musicplayer;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.v;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.proto.r;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import com.yy.mediaservice.x;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigReq;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigRes;
import net.ihago.channel.srv.mgr.PlayBgMusicReq;
import net.ihago.channel.srv.mgr.PlayBgMusicRes;
import net.ihago.room.api.rrec.ReportChannelSongReq;
import net.ihago.room.api.rrec.ReportChannelSongRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class MusicPlayerPresenter extends BaseChannelPresenter implements com.yy.hiyo.channel.component.music.musicplayer.b, com.yy.mediaservice.rtc.api.a, j1 {
    private com.yy.hiyo.channel.component.music.musicplayer.c h;
    private AtomicInteger i;
    private boolean j;
    private long k;
    private boolean l;
    private MusicPlaylistDBBean m;
    private boolean n;
    private long o;
    private boolean p;
    private long q;
    private com.yy.hiyo.mvp.base.j.a<q> r;
    private int s;

    class a extends l.f {
        final /* synthetic */ MusicPlayerPresenter a;

        a(MusicPlayerPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(l r2, boolean r3) {
            super.Yd(r2, r3);
            if (MusicPlayerPresenter.rf(this.a) == null) goto L10;
            MusicPlayerPresenter.rf(this.a).V1();
            com.yy.hiyo.channel.component.music.musicplayer.c r4 = MusicPlayerPresenter.rf(this.a);
            boolean r0 = true;
            if (MusicHelper.c() == 1) goto L8;
            r0 = false;
        L8:
            r4.setPlayView(r0);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r1) {
            super.o9(r1);
        }
    }

    class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Runnable a;
        final /* synthetic */ MusicPlayerPresenter b;

        b(MusicPlayerPresenter r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
            this.a.run();
        }
    }

    class c implements Runnable {
        final /* synthetic */ MusicPlaylistDBBean a;
        final /* synthetic */ MusicPlayerPresenter b;

        c(MusicPlayerPresenter r1, MusicPlaylistDBBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MusicPlayerPresenter.sf(this.b).get() != 2) goto L5;
            MusicPlayerPresenter.wf(this.b, this.a);
            MusicPlayerPresenter.xf(this.b, true);
            MusicPlayerPresenter.yf(this.b);
            return;
        L5:
            com.yy.base.featurelog.d.b("FTChannelBgm", "播放音乐", new Object[0]);
            if (this.a != null) goto L9;
            return;
        L9:
            if (MusicPlayerPresenter.zf(this.b) == true) goto L12;
            com.yy.base.featurelog.d.b("FTChannelBgm", "没有玩法管理权限，不能播放音乐", new Object[0]);
            return;
        L12:
            com.yy.base.featurelog.d.b("FTChannelBgm", "音乐信息: name：%s, suffix:%s", new Object[]{this.a.getMusicName(), MusicHelper.d(this.a.getMusicPath())});
            MusicPlayerPresenter.Af(this.b, true);
            MusicPlayerPresenter.sf(this.b).set(1);
            MusicHelper.m(this.a);
            com.yy.mediaservice.rtc.api.d r1 = MusicPlayerPresenter.Bf(this.b);
            if (r1 == null) goto L17;
            r1.e(this.b);
            r1.b(com.yy.base.utils.filestorage.b.l().q(this.a.getContentUri(), this.a.getMusicPath()));
            r1.c();
            r1.publish(true);
            MusicPlayerPresenter r2 = this.b;
            MusicPlayerPresenter.Cf(r2, r2.e(), this.a.getMusicName(), Long.valueOf(this.a.getDuration()));
            v.r().a(com.yy.hiyo.channel.cbase.d.e);
            MusicPlayerPresenter.Df(this.b, true, false, true);
            MusicPlayerPresenter.wf(this.b, null);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function", "music_click").p("room_id", this.b.e()).p("game_id", this.b.cf()));
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ MusicPlayerPresenter a;

        d(MusicPlayerPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object[] r0 = new Object[0];
            if ((SystemClock.elapsedRealtime() - MusicPlayerPresenter.tf(this.a)) <= 500) goto L5;
            com.yy.base.featurelog.d.b("FTChannelBgm", "判断播放音乐成功回调播放成功", r0);
            com.yy.base.featurelog.d.b("FTChannelBgm", "播放音乐结束", new Object[0]);
            MusicPlayerPresenter.uf(this.a);
            return;
        L5:
            com.yy.base.featurelog.d.b("FTChannelBgm", "判断播放音乐成功回调播放失败", r0);
            MusicPlayerPresenter.vf(this.a, -999999);
        }
    }

    class e implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ MusicPlayerPresenter d;

        class a extends com.yy.hiyo.proto.callback.k<PlayBgMusicRes> {
            final /* synthetic */ e g;

            a(e r1) {
                this.g = r1;
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
                x((PlayBgMusicRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(String r3, int r4) {
                super.u(r3, r4);
                m.l("MusicPlayerPresenter", "reportPlayState onError,reason:%s, code:%d", new Object[]{r3, Integer.valueOf(r4)});
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
                x((PlayBgMusicRes) r1, r2, r4);
            }

            public void x(@NonNull PlayBgMusicRes r1, long r2, String r4) {
                super.w(r1, r2, r4);
                m.l("MusicPlayerPresenter", "reportPlayState onResponse code:%d", new Object[]{Long.valueOf(r2)});
            }
        }

        e(MusicPlayerPresenter r1, boolean r2, boolean r3, boolean r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayBgMusicReq r0 = new PlayBgMusicReq.Builder().cid(this.d.e()).play(Boolean.valueOf(this.a)).manual(Boolean.valueOf(this.b)).build();
            m.l("MusicPlayerPresenter", "reportPlayState play:%b  isPauseOther:%b manual:%b", new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
            r.o().M(r0, new a(this));
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<ReportChannelSongRes> {
        final /* synthetic */ MusicPlayerPresenter d;

        f(MusicPlayerPresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.d("MusicPlayerPresenter", "reportChannelSong channelId;$channelId song:$songName error code $code", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("MusicPlayerPresenter", "reportChannelSong channelId;$channelId song:$songName error code $code", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull ReportChannelSongRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull ReportChannelSongRes r1, long r2, String r4) {
            if (r.u(r2) == false) goto L5;
            m.l("MusicPlayerPresenter", "reportChannelSong respond success", new Object[0]);
            return;
        L5:
            m.d("MusicPlayerPresenter", "reportChannelSong onResponse channelId;$channelId song:$songName error code $code", new Object[0]);
        }
    }

    class g extends com.yy.hiyo.proto.callback.k<GetPlayBgMusicConfigRes> {
        final /* synthetic */ androidx.core.util.a g;
        final /* synthetic */ MusicPlayerPresenter h;

        g(MusicPlayerPresenter r1, String r2, androidx.core.util.a r3) {
            this.h = r1;
            this.g = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetPlayBgMusicConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            androidx.core.util.a r3 = this.g;
            if (r3 == null) goto L6;
            r3.accept(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetPlayBgMusicConfigRes) r1, r2, r4);
        }

        public void x(@NonNull GetPlayBgMusicConfigRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            m.l("MusicPlayerPresenter", "requestBgmConfig onResponse,code:$code playMode:" + r3.has_setting, new Object[0]);
            if (r4 == 0) goto L5;
        L9:
            androidx.core.util.a r5 = this.g;
            if (r5 == null) goto L15;
            Boolean r7 = Boolean.FALSE;
        L12:
            r5.accept(r7);
            return;
        L15:
            return;
        L5:
            if (r3.has_setting.booleanValue() == false) goto L9;
            r5 = this.g;
            if (r5 == null) goto L14;
            r7 = Boolean.TRUE;
            goto L12
        }
    }

    static /* synthetic */ class h {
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

    public MusicPlayerPresenter() {
        this.i = new AtomicInteger(0);
        this.j = false;
        this.k = 0;
        this.l = false;
        this.n = false;
        this.o = 0;
        this.p = false;
        this.q = 0;
        this.r = new com.yy.hiyo.channel.component.music.musicplayer.e(this);
        this.s = 0;
    }

    static /* synthetic */ boolean Af(MusicPlayerPresenter r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ com.yy.mediaservice.rtc.api.d Bf(MusicPlayerPresenter r0) {
        return r0.Gf();
    }

    static /* synthetic */ void Cf(MusicPlayerPresenter r0, String r1, String r2, Long r3) {
        r0.ag(r1, r2, r3);
    }

    static /* synthetic */ void Df(MusicPlayerPresenter r0, boolean r1, boolean r2, boolean r3) {
        r0.bg(r1, r2, r3);
    }

    private void Ef() {
        if (b1.c() == true) goto L6;
        return;
    L6:
        if (d1.g("key_deleted_music_storage_cache", false) == true) goto L18;
        m.l("MusicPlayerPresenter", "checkDeleteCache, start delete~", new Object[0]);
        com.yy.appbase.data.j r2 = ((o) ServiceManagerProxy.d().U(o.class)).Pk(MusicPlaylistDBBean.class);     // Catch: Exception -> L13
        if (r2 == null) goto L11;
        r2.w();     // Catch: Exception -> L13
    L11:
        d1.u("key_deleted_music_storage_cache", true);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        m.d("MusicPlayerPresenter", "checkDeleteCache:" + e.toString(), new Object[0]);
        return;
    }

    private com.yy.mediaservice.rtc.api.d Gf() {
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.d().U(x.class)).SE(e(), false);
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.A();
    }

    private MusicPlaylistDBBean Hf() {
        List<MusicPlaylistDBBean> r0 = MusicHelper.e();
        if (com.yy.base.utils.r.f(r0) == false) goto L6;
        return null;
    L6:
        int r2 = 0;
        if (MusicHelper.f() != null) goto L9;
        MusicHelper.m(r0.get(0));
    L9:
        int r1 = 0;
        int r3 = 0;
    L11:
        if (r1 >= MusicHelper.g()) goto L17;
        if (p1.k(MusicHelper.f().getMusicPath(), r0.get(r1).getMusicPath()) == false) goto L15;
        r3 = r1;
    L15:
        r1 = r1 + 1;
        goto L11
    L17:
        if (r3 >= (MusicHelper.g() - 1)) goto L20;
        r2 = r3 + 1;
    L20:
        return r0.get(r2);
    }

    private MusicPlaylistDBBean If() {
        List<MusicPlaylistDBBean> r0 = MusicHelper.e();
        if (com.yy.base.utils.r.f(r0) == false) goto L6;
        return null;
    L6:
        int r2 = 0;
        if (MusicHelper.f() != null) goto L9;
        MusicHelper.m(r0.get(0));
    L9:
        int r1 = 0;
    L11:
        if (r2 >= MusicHelper.g()) goto L16;
        if (MusicHelper.f().getMusicPath().equals(r0.get(r2).getMusicPath()) == false) goto L15;
        r1 = r2;
    L15:
        r2 = r2 + 1;
        goto L11
    L16:
        if (r1 <= 0) goto L18;
        int r3 = r1 - 1;
    L20:
        return r0.get(r3);
    L18:
        r3 = MusicHelper.g() - 1;
        goto L20
    }

    private boolean Kf() {
        return ((com.yy.hiyo.channel.service.themeroom.e) getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).Bi();
    }

    private boolean Lf() {
        if (B() != 16) goto L5;
        return true;
    L5:
        return false;
    }

    private static /* synthetic */ void Mf(androidx.core.util.a r1) {
        if (r1 == null) goto L5;
        r1.accept(Boolean.FALSE);
        return;
    }

    private static /* synthetic */ void Nf(androidx.core.util.a r1) {
        if (r1 == null) goto L5;
        r1.accept(Boolean.TRUE);
        return;
    }

    private static /* synthetic */ void Of(androidx.core.util.a r1) {
        if (r1 == null) goto L5;
        r1.accept(Boolean.FALSE);
        return;
    }

    private /* synthetic */ void Pf(q r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (p1.k(r6.a, getChannel().e()) == false) goto L26;
        int r0 = r6.b;
        if (r0 != q.b.V) goto L18;
        if (p1.k(r6.c.C.d, getChannel().e()) == false) goto L15;
        this.o = this.k;
        NotifyDataDefine.a r7 = r6.c.C;
        this.p = !r7.c;
        long r1 = r7.a;
        this.k = r1;
        this.j = r7.b;
        m.l("MusicPlayerPresenter", "UriPlayBgmNotify uid:%d,play：%b mSendNotice:%b", new Object[]{Long.valueOf(r1), Boolean.valueOf(this.j), Boolean.valueOf(this.p)});
        if (this.j == false) goto L12;
        ChannelDynamicInfo r8 = getChannel().t().dynamicInfo;
        long r2 = this.k;
    L13:
        r8.mCurrentPlayBgUid = r2;
        getChannel().t().dynamicInfo.mBgmPlaying = this.j;
        kg();
        com.yy.base.env.l.f0(getChannel().e(), this.j);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).kf(this.j, this.k);
        return;
    L12:
        r8 = getChannel().t().dynamicInfo;
        r2 = 0;
        goto L13
    L15:
        if (B() != 16) goto L28;
        ((IAudioPkModulePresenter) getPresenter(IAudioPkModulePresenter.class)).pf(r6.c.C);
        return;
    L28:
        return;
    L18:
        if (r0 != q.b.W) goto L30;
        boolean r9 = r6.c.D.a;
        m.l("MusicPlayerPresenter", "UriUpdateBgmMode enable:%b", new Object[]{Boolean.valueOf(r9)});
        if (getChannel().x().a1() == null) goto L31;
        if (r9 == false) goto L23;
        getChannel().x().a1().baseInfo.mBgmMode = 0;
        return;
    L23:
        getChannel().x().a1().baseInfo.mBgmMode = 1;
        return;
    L31:
        return;
    L30:
        return;
    }

    private /* synthetic */ void Qf(MusicHelper.c r3, List r4) {
        r3.a(r4);
        int r5 = d1.l("key_user_show_wallet_bean_tab", 50);
        boolean r1 = false;
        if (MusicHelper.c() != 0) goto L12;
        com.yy.hiyo.channel.component.music.musicplayer.c r0 = this.h;
        if (r0 == null) goto L20;
        r0.setVolume(r5);
        this.h.setPlayView(false);
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.isEmpty() == true) goto L22;
        this.h.setMusicName(((MusicPlaylistDBBean) r4.get(0)).getMusicName());
        return;
    L22:
        return;
    L20:
        return;
    L12:
        if (MusicHelper.f() == null) goto L24;
        com.yy.hiyo.channel.component.music.musicplayer.c r6 = this.h;
        if (r6 == null) goto L25;
        r6.setVolume(r5);
        this.h.setMusicName(MusicHelper.f().getMusicName());
        com.yy.hiyo.channel.component.music.musicplayer.c r7 = this.h;
        if (MusicHelper.c() != 1) goto L18;
        r1 = true;
    L18:
        r7.setPlayView(r1);
        return;
    L25:
        return;
    }

    private static /* synthetic */ void Rf() {
        m.l("MusicPlayerPresenter", "clickBgm intercepted!", new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.yy.hiyo.mvp.base.h] */
    private /* synthetic */ void Sf() {
        boolean r1 = true;
        if (getChannel().t().baseInfo.mBgmMode == 1) goto L6;
        r1 = false;
    L6:
        if (r1 == false) goto L12;
        if (getChannel().t3().d4() != 10) goto L12;
        k0 r0 = new k0(x0.k(R.string.manager_forbid_play_bgm), x0.k(R.string.minor_dialog_ok), x0.b(R.color.black), true, null);
        r0.f(false);
        new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext()).x(r0);
        return;
    L12:
        if (getChannel().D3().M7() == null) goto L14;
        getChannel().D3().M7().b(false, getChannel(), new j(this), new k());
        return;
    L14:
        gg();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.yy.hiyo.mvp.base.h] */
    private void Tf() {
        com.yy.base.featurelog.d.b("FTChannelBgm", "播放音乐---下一曲", new Object[0]);
        if (MusicHelper.g() != 0) goto L5;
    L9:
        ToastUtils.q(getMvpContext().getContext(), x0.k(R.string.tips_music_unvailable), 0);
        return;
    L5:
        if (this.s >= MusicHelper.g()) goto L9;
        Xf(Hf());
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.yy.hiyo.mvp.base.h] */
    private void Uf(int r6) {
        com.yy.base.featurelog.d.a("FTChannelBgm", "播放音乐失败 error: %s", new Object[]{Integer.valueOf(r6)});
        this.s++;
        MusicPlaylistDBBean r0 = MusicHelper.f();
        if (r0 == null) goto L6;
        Zf(r0.getMusicName(), MusicHelper.d(r0.getMusicPath()), r6);
    L6:
        if (r6 != (-999999)) goto L8;
    L18:
        Context r7 = getMvpContext().getContext();
        int r1 = R.string.tips_bgm_unsupport_error;
    L19:
        ToastUtils.l(r7, r1);
    L21:
        if (this.s < MusicHelper.g()) goto L26;
        com.yy.base.featurelog.d.a("FTChannelBgm", "列表中全是无效音乐", new Object[0]);
        MusicHelper.m(null);
        MusicHelper.k(0);
        com.yy.hiyo.channel.component.music.musicplayer.c r8 = this.h;
        if (r8 == null) goto L28;
        r8.setPlayView(false);
        return;
    L28:
        return;
    L26:
        Tf();
        return;
    L8:
        if (r6 != (-4)) goto L10;
        r7 = getMvpContext().getContext();
        r1 = R.string.tips_bgm_unknown_path_error;
        goto L19
    L10:
        if (r6 == (-3)) goto L18;
        if (r6 != (-2)) goto L14;
    L16:
        r7 = getMvpContext().getContext();
        r1 = R.string.tips_bgm_parse_error;
        goto L19
    L14:
        if (r6 == (-1)) goto L16;
        goto L16
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.yy.hiyo.mvp.base.h] */
    private void Yf() {
        com.yy.base.featurelog.d.b("FTChannelBgm", "播放音乐---上一曲", new Object[0]);
        if (MusicHelper.g() != 0) goto L6;
        ToastUtils.q(getMvpContext().getContext(), x0.k(R.string.tips_music_unvailable), 0);
        return;
    L6:
        Xf(If());
    }

    private void Zf(String r4, String r5, int r6) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "channel_bgm_error");
        r0.f("ifield", r6);
        r0.h("sfield", r4 + r5);
        r0.h("sfieldtwo", r5);
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private void ag(String r2, String r3, Long r4) {
        ReportChannelSongReq.Builder r0 = new ReportChannelSongReq.Builder();
        r0.cid(r2).song(r3).duration(r4);
        r.o().M(r0.build(), new f(this));
    }

    private void bg(boolean r2, boolean r3, boolean r4) {
        new e(this, r2, r4, r3).run();
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.yy.hiyo.mvp.base.h] */
    private boolean dg() {
        int r1 = getChannel().R2().yf().mode;
        if (ChannelDefine.f(r1) == false) goto L10;
        if (r1 == 400) goto L10;
        if (r1 == 16) goto L10;
        return false;
    L10:
        if (r1 != 10) goto L15;
        if (((com.yy.hiyo.channel.service.themeroom.e) getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).Fi() == false) goto L15;
        return true;
    L15:
        if (r1 == 14) goto L17;
        if (r1 != 1) goto L42;
        if (getChannel().t3().J() == false) goto L38;
    L39:
        return true;
    L38:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L39;
        return false;
    L42:
        if (Lf() == false) goto L44;
    L47:
        boolean r0 = true;
    L49:
        if (getChannel().t3().J() == false) goto L51;
    L56:
        boolean r2 = true;
    L57:
        if (r0 == false) goto L65;
        if (r2 == false) goto L66;
        return true;
    L66:
        return false;
    L65:
        return false;
    L51:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L56;
        if (getChannel().t3().N() == true) goto L56;
        r2 = false;
        goto L57
    L44:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L47;
        r0 = false;
        goto L49
    L17:
        if (getMvpContext().Eb(ILunMicPresenter.class) == false) goto L27;
        ILunMicPresenter r3 = (ILunMicPresenter) getMvpContext().getPresenter(ILunMicPresenter.class);
        if (r3.lf() == false) goto L27;
        if (r3.kf() == true) goto L23;
        return false;
    L23:
        if (r3.jf() == true) goto L62;
        return true;
    L62:
        return false;
    L27:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L29;
    L32:
        return true;
    L29:
        if (getChannel().t3().S1() == true) goto L32;
        if (getChannel().t3().N() == true) goto L32;
        return false;
    }

    private boolean eg() {
        if (getChannel().R2().yf().mode == 1) goto L5;
        return true;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L10;
        return false;
    L10:
        return true;
    }

    private void hg() {
        if (this.k != 0) goto L6;
        m.d("MusicPlayerPresenter", "showPauseOtherDialog uid is 0!!", new Object[0]);
        return;
    L6:
        UserInfoKS r0 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(this.k);
        m.l("MusicPlayerPresenter", "showPauseOtherDialog", new Object[0]);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.ver <= 0) goto L15;
        com.yy.hiyo.channel.component.music.musicplayer.c r1 = this.h;
        if (r1 == null) goto L16;
        String r2 = r0.nick;
        r1.c8(ef(), r2);
        return;
    L16:
        return;
    }

    private void ig() {
        m.l("MusicPlayerPresenter", "stopByOther", new Object[0]);
        jg(false);
    }

    public static /* synthetic */ void jf() {
        Rf();
    }

    public static /* synthetic */ void kf(androidx.core.util.a r0) {
        Mf(r0);
    }

    private void kg() {
        int r0 = this.i.get();
        if (r0 == 0) goto L36;
        if (r0 == 1) goto L23;
        if (r0 == 2) goto L18;
        if (r0 == 3) goto L15;
        if (r0 != 4) goto L42;
        if (this.j == false) goto L40;
    L13:
        this.i.set(2);
    L40:
        this.i.set(0);
    L42:
        if (this.j == false) goto L44;
    L46:
        m.l("MusicPlayerPresenter", "pre state:%d current state:%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.i.get())});
        return;
    L44:
        if (this.p == false) goto L46;
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).vf(this.k);
        goto L46
    L15:
        if (this.m == null) goto L42;
        this.i.set(0);
        Xf(this.m);
        goto L42
    L18:
        if (this.j == true) goto L42;
        if (this.k != com.yy.appbase.account.b.n()) goto L40;
        this.i.set(3);
        goto L42
    L23:
        if (this.j == false) goto L28;
        if (this.k == com.yy.appbase.account.b.n()) goto L42;
    L28:
        if (this.n == false) goto L33;
        if (this.k == com.yy.appbase.account.b.n()) goto L33;
        this.i.set(4);
        ig();
    L33:
        if (this.k != com.yy.appbase.account.b.n()) goto L42;
    L36:
        if (this.j == false) goto L40;
        if (this.k == com.yy.appbase.account.b.n()) goto L42;
        goto L13
    }

    public static /* synthetic */ void lf(androidx.core.util.a r0) {
        Of(r0);
    }

    public static /* synthetic */ void mf(MusicPlayerPresenter r0, MusicHelper.c r1, List r2) {
        r0.Qf(r1, r2);
    }

    public static /* synthetic */ void nf(MusicPlayerPresenter r0) {
        r0.Sf();
    }

    public static /* synthetic */ void pf(MusicPlayerPresenter r0, q r1) {
        r0.Pf(r1);
    }

    public static /* synthetic */ void qf(androidx.core.util.a r0) {
        Nf(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.musicplayer.c rf(MusicPlayerPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ AtomicInteger sf(MusicPlayerPresenter r0) {
        return r0.i;
    }

    static /* synthetic */ long tf(MusicPlayerPresenter r2) {
        return r2.q;
    }

    static /* synthetic */ void uf(MusicPlayerPresenter r0) {
        r0.Tf();
    }

    static /* synthetic */ void vf(MusicPlayerPresenter r0, int r1) {
        r0.Uf(r1);
    }

    static /* synthetic */ MusicPlaylistDBBean wf(MusicPlayerPresenter r0, MusicPlaylistDBBean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean xf(MusicPlayerPresenter r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void yf(MusicPlayerPresenter r0) {
        r0.hg();
    }

    static /* synthetic */ boolean zf(MusicPlayerPresenter r0) {
        return r0.dg();
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void Ab() {
        bg(false, true, false);
    }

    public void Ff(MusicPlaylistDBBean r3) {
        if (this.i.get() != 2) goto L5;
        this.m = r3;
        this.l = true;
        Ab();
        return;
    L5:
        Xf(r3);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void H() {
        if (this.i.get() != 2) goto L8;
        if (MusicHelper.g() <= 0) goto L17;
        this.m = MusicHelper.e().get(0);
        hg();
        return;
    L17:
        return;
    L8:
        if (MusicHelper.c() != 0) goto L11;
        Wf();
        return;
    L11:
        if (MusicHelper.c() != 1) goto L14;
        Vf(false);
        return;
    L14:
        if (MusicHelper.c() != 2) goto L21;
        cg();
        return;
    }

    public void Jf(@Nullable final androidx.core.util.a<Boolean> r6) {
        m.l("MusicPlayerPresenter", "requestBgmPermission", new Object[0]);
        if (dg() == true) goto L11;
        m.l("MusicPlayerPresenter", "requestBgmPermission false role permission deny", new Object[0]);
        if (u.O() == false) goto L8;
        if (r6 == null) goto L35;
        r6.accept(Boolean.FALSE);
        return;
    L35:
        return;
    L8:
        u.W(new com.yy.hiyo.channel.component.music.musicplayer.g(r6));
        return;
    L11:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L13;
    L29:
        m.l("MusicPlayerPresenter", "requestBgmPermission true role is master or owner", new Object[0]);
        if (u.O() == false) goto L33;
        if (r6 == null) goto L39;
        r6.accept(Boolean.TRUE);
        return;
    L39:
        return;
    L33:
        u.W(new com.yy.hiyo.channel.component.music.musicplayer.h(r6));
        return;
    L13:
        if (getChannel().t3().G8(com.yy.appbase.account.b.n()) == true) goto L29;
        if (getChannel().R2().yf().mode == 15) goto L29;
        int r1 = getChannel().t().baseInfo.mBgmMode;
        if (r1 != 0) goto L20;
    L27:
        r.o().M(new GetPlayBgMusicConfigReq.Builder().cid(e()).owner(Long.valueOf(getChannel().t().baseInfo.ownerUid)).build(), new g(this, "MusicPlayerPresenter", r6));
        return;
    L20:
        if (r1 == 1) goto L27;
        m.l("MusicPlayerPresenter", "requestBgmPermission false cinfo permission deny", new Object[0]);
        if (u.O() == false) goto L25;
        if (r6 == null) goto L37;
        r6.accept(Boolean.FALSE);
        return;
    L37:
        return;
    L25:
        u.W(new i(r6));
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void M4(final MusicHelper.c r2) {
        MusicHelper.i(new com.yy.hiyo.channel.component.music.musicplayer.f(this, r2));
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void P0() {
        com.yy.base.featurelog.d.b("FTChannelBgm", "打开添加音乐", new Object[0]);
        v.r().a(com.yy.hiyo.channel.component.music.addmusic.d.a);
        com.yy.hiyo.channel.component.music.musicplayer.c r0 = this.h;
        if (r0 == null) goto L6;
        r0.n7(ef());
        return;
    }

    public void Vf(boolean r5) {
        com.yy.base.featurelog.d.b("FTChannelBgm", "暂停音乐", new Object[0]);
        if (MusicHelper.c() == 1) goto L5;
        return;
    L5:
        if (Gf() == null) goto L7;
        Gf().pause();
    L7:
        MusicHelper.k(2);
        com.yy.hiyo.channel.component.music.musicplayer.c r1 = this.h;
        if (r1 == null) goto L10;
        r1.setPlayView(false);
    L10:
        this.n = false;
        bg(false, false, !r5);
    }

    public void Wf() {
        if (MusicHelper.g() <= 0) goto L6;
        MusicHelper.m(MusicHelper.e().get(0));
        Xf(MusicHelper.f());
        this.s = 0;
        return;
    }

    public void Xf(MusicPlaylistDBBean r2) {
        u.q(new c(this, r2));
    }

    public void cg() {
        if (this.i.get() != 2) goto L5;
        hg();
        return;
    L5:
        com.yy.base.featurelog.d.b("FTChannelBgm", "重新播放音乐", new Object[0]);
        if (Gf() == null) goto L8;
        Gf().resume();
    L8:
        MusicHelper.k(1);
        this.n = true;
        com.yy.hiyo.channel.component.music.musicplayer.c r2 = this.h;
        if (r2 == null) goto L11;
        r2.setPlayView(true);
    L11:
        bg(true, false, true);
        if (MusicHelper.f() == null) goto L16;
        MusicHelper.f().getMusicName();
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void d6() {
        if (this.i.get() != 2) goto L5;
        this.m = If();
        hg();
        return;
    L5:
        Yf();
    }

    public void fg() {
        Runnable r0 = new com.yy.hiyo.channel.component.music.musicplayer.d(this);
        if (com.yy.appbase.permission.helper.e.z(getChannel().getContext()) == false) goto L5;
        r0.run();
        return;
    L5:
        com.yy.appbase.permission.helper.e.J(getChannel().getContext(), new b(this, r0));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.yy.hiyo.mvp.base.h] */
    public void gg() {
        if (this.h != null) goto L5;
        com.yy.hiyo.channel.component.music.musicplayer.a r0 = new com.yy.hiyo.channel.component.music.musicplayer.a(getMvpContext().getContext());
        this.h = r0;
        r0.setPresenter(this);
        this.h.setPanelListener(new a(this));
    L5:
        this.h.a0(ef());
        RoomTrack.INSTANCE.onVoiceRoomMusicEnterClick(getChannel().e(), getChannel().R2().yf().getPluginId());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nonnull com.yy.hiyo.channel.cbase.context.c r5) {
        super.mo751if(r5);
        L2().a(this.r);
        if (getChannel().t().dynamicInfo.mCurrentPlayBgUid == 0) goto L5;
        this.i.set(2);
        this.k = getChannel().t().dynamicInfo.mCurrentPlayBgUid;
        this.j = true;
    L6:
        getChannel().T2().o2(this);
        Ef();
        return;
    L5:
        this.i.set(0);
        goto L6
    }

    public void jg(boolean r5) {
        com.yy.base.featurelog.d.b("FTChannelBgm", "停止音乐", new Object[0]);
        if (MusicHelper.c() == 0) goto L14;
        com.yy.mediaservice.rtc.api.d r1 = Gf();
        if (r1 == null) goto L7;
        r1.stop();
        r1.close();
        r1.a(this);
    L7:
        MusicHelper.k(0);
        com.yy.hiyo.channel.component.music.musicplayer.c r2 = this.h;
        if (r2 == null) goto L11;
        r2.setPlayView(false);
        this.h.n7(ef());
    L11:
        if (this.n == false) goto L15;
        bg(false, false, !r5);
        return;
    L15:
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.a
    public void onAudioStateChange(@NotNull AudioPlayerEvent r5, int r6) {
        int r7 = h.a[r5.ordinal()];
        if (r7 != 1) goto L5;
        u.W(new d(this));
    L12:
        if (r6 != 0) goto L22;
        com.yy.base.featurelog.d.b("FTChannelBgm", "播放音乐成功", new Object[0]);
        this.q = SystemClock.elapsedRealtime();
        MusicHelper.k(1);
        int r1 = d1.l("key_user_show_wallet_bean_tab", 50);
        if (Gf() == null) goto L16;
        Gf().f(r1);
    L16:
        this.s = 0;
        if (this.h != null) goto L19;
    L23:
        if (r6 == 0) goto L26;
        Uf(r6);
        return;
    L26:
        return;
    L19:
        if (MusicHelper.f() == null) goto L21;
        this.h.setMusicName(MusicHelper.f().getMusicName());
    L21:
        this.h.setPlayView(true);
        goto L23
    L22:
        Uf(r6);
        goto L23
    L5:
        if (r7 == 2) goto L12;
        if (r7 == 3) goto L12;
        if (r7 == 4) goto L23;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTChannelBgm", "MusicPlayerPresenter onDestroy", new Object[0]);
        EnterParam r1 = getChannel().v();
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (this.n == false) goto L11;
    L12:
        if (r2 == true) goto L14;
        jg(false);
        MusicHelper.j();
        L2().b(this.r);
        getChannel().T2().Q6(this);
        getChannel().t().dynamicInfo.mCurrentPlayBgUid = 0;
    L14:
        com.yy.hiyo.channel.component.music.musicplayer.c r0 = this.h;
        if (r0 == null) goto L18;
        r0.n7(ef());
        this.h = null;
        return;
    L18:
        return;
    L11:
        if (MusicHelper.c() != 2) goto L14;
    L5:
        if (r1.savingStatesForTeamUp == false) goto L7;
        r2 = true;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r5, int r6) {
        super.onMyRoleChanged(r5, r6);
        if (Ze().dynamicInfo.mBgmPlaying == true) goto L5;
        return;
    L5:
        if (Ze().dynamicInfo.mCurrentPlayBgUid == com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (r6 >= 10) goto L12;
        jg(true);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r5) {
        if (Lf() == false) goto L6;
        return;
    L6:
        if (Ze().dynamicInfo.mBgmPlaying == true) goto L8;
        return;
    L8:
        if (Ze().dynamicInfo.mCurrentPlayBgUid == com.yy.appbase.account.b.n()) goto L10;
        return;
    L10:
        if (getChannel().T2().W8() == false) goto L12;
        return;
    L12:
        if (Kf() == false) goto L14;
        return;
    L14:
        if (eg() == false) goto L21;
        jg(true);
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.a
    public void onVolumeChanged(long r1, long r3, long r5) {
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void setVolume(int r4) {
        com.yy.base.featurelog.d.b("FTChannelBgm", "音乐音量： %s", new Object[]{Integer.valueOf(r4)});
        if (Gf() == null) goto L5;
        Gf().f(r4);
    L5:
        d1.w("key_user_show_wallet_bean_tab", r4);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void tc() {
        com.yy.base.featurelog.d.b("FTChannelBgm", "打开播放列表", new Object[0]);
        v.r().a(com.yy.hiyo.channel.cbase.d.b);
        com.yy.hiyo.channel.component.music.musicplayer.c r0 = this.h;
        if (r0 == null) goto L6;
        r0.n7(ef());
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.b
    public void w1() {
        if (this.i.get() != 2) goto L5;
        this.m = Hf();
        hg();
        return;
    L5:
        Tf();
    }
}
