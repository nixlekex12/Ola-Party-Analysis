package com.yy.hiyo.ktvtool.space;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.toast.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoleInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.PanelState;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.base.callback.g;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import com.yy.mediaservice.x;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTV3dService implements com.yy.hiyo.ktvtool.base.service.b {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.b a;

    @NotNull
    private final KTV3dData b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final j d;

    @NotNull
    private final g e;

    @NotNull
    private final com.yy.hiyo.ktvtool.base.callback.b f;

    @NotNull
    private final com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> g;

    @Nullable
    private b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b extends BroadcastReceiver {

        @NotNull
        private final KTV3dData a;

        public b(@NotNull KTV3dData r2) {
            Intrinsics.checkNotNullParameter(r2, "ktV3dData");
            this.a = r2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r4, @NotNull Intent r5) {
            Intrinsics.checkNotNullParameter(r4, "context");
            Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (r5.hasExtra("state") == true) goto L5;
            return;
        L5:
            if (r5.getIntExtra("state", 0) != 0) goto L8;
            m.l("KTV3dService", "耳机拔出", new Object[0]);
            this.a.setHeadset(false);
            return;
        L8:
            if (r5.getIntExtra("state", 0) != 1) goto L13;
            m.l("KTV3dService", "耳机插入", new Object[0]);
            this.a.setHeadset(true);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> {
        final /* synthetic */ KTV3dService a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        c(KTV3dService r1, String r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(@Nullable KTVMusicInfo r4, boolean r5) {
            String r6 = this.a.l().b().c().getLocalLyricFilePath(r4);
            Intrinsics.checkNotNullExpressionValue(r6, "ktvHandler.ktvManager.kt…tLocalLyricFilePath(data)");
            m.l("KTV3dService", "resourceId: %s, loaded lyric path: %s", new Object[]{this.b, r6});
            KTV3dService.g(this.a).getCurSinging().setLyricPath(r6);
            if (this.c == false) goto L6;
            String r7 = this.a.l().b().c().getLocalRhythmFilePath(r4);
            SingingSong r8 = KTV3dService.g(this.a).getCurSinging();
            Intrinsics.checkNotNullExpressionValue(r7, "rhythmPath");
            r8.setRhythmPath(r7);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "errorMessage");
            m.d("KTV3dService", "load lyric failed: %s", new Object[]{r3});
        }
    }

    public static final class d implements g {
        final /* synthetic */ KTV3dService a;

        d(KTV3dService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void a(@NotNull KTVMusicInfo r4, @NotNull String r5, long r6, long r8) {
            Intrinsics.checkNotNullParameter(r4, "songInfo");
            Intrinsics.checkNotNullParameter(r5, "type");
            m.l("KTV3dService", "download progress:%s, total:%s currentSongId:%s, songId:%s, type:%s", new Object[]{Long.valueOf(r8), Long.valueOf(r6), KTV3dService.g(this.a).getCurSinging().getClickedSongResId(), r4.getSongId(), r5});
            if (Intrinsics.c(KTV3dService.g(this.a).getCurSinging().getClickedSongResId(), r4.getSongId()) == true) goto L5;
            return;
        L5:
            if (Intrinsics.c("Instrumental", r5) == false) goto L9;
            KTV3dService.g(this.a).getCurSinging().setDownloadProgressTotal(r6);
            KTV3dService.g(this.a).getCurSinging().setDownloadProgress(r8);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void b(@NotNull KTVMusicInfo r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "songInfo");
            Intrinsics.checkNotNullParameter(r4, "type");
            m.l("KTV3dService", "start download resource type: %s, id: %s", new Object[]{r4, r3.getSongId()});
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void c(@NotNull KTVMusicInfo r11, @NotNull String r12, @NotNull String r13) {
            Intrinsics.checkNotNullParameter(r11, "songInfo");
            Intrinsics.checkNotNullParameter(r12, "type");
            Intrinsics.checkNotNullParameter(r13, "filePath");
            KTVRoomSongInfo r0 = this.a.a();
            if (Intrinsics.c(KTV3dService.g(this.a).getCurSinging().getClickedSongResId(), r11.getSongId()) == false) goto L13;
            if (Intrinsics.c(r12, "Instrumental") == false) goto L13;
            if (r0.getUid() != com.yy.appbase.account.b.n()) goto L13;
            m.l("KTV3dService", "download music success, start play uid: %s", new Object[]{Long.valueOf(r0.getUid())});
            if (this.a.l().b().c().checkInstrumentalVaild(r11) != 2) goto L11;
            KTV3dService r1 = this.a;
            String r6 = r11.getSongId();
            Intrinsics.checkNotNullExpressionValue(r6, "songInfo.songId");
            KTV3dService.i(r1, r6);
            goto L13
        L11:
            KTV3dService r2 = this.a;
            String r7 = r0.getSongId();
            Intrinsics.checkNotNullExpressionValue(r7, "currentSongInfo.songId");
            KTV3dService.h(r2, r7);
        L13:
            if (p1.G(r0.getResourceId()) == false) goto L24;
            if (Intrinsics.c(r0.getResourceId(), r11.getSongId()) == false) goto L24;
            if (Intrinsics.c(r12, "lyric") == false) goto L24;
            int r3 = r0.getStatus();
            if (r3 == 1) goto L22;
            if (r3 != 2) goto L24;
        L22:
            m.l("KTV3dService", "download mOriginSinger lyric success,start load lyric uid: %s", new Object[]{Long.valueOf(r0.getUid())});
            KTV3dService.g(this.a).getCurSinging().setLyricPath(r13);
        L24:
            if (p1.G(r0.getResourceId()) == true) goto L26;
            return;
        L26:
            if (Intrinsics.c(r0.getResourceId(), r11.getSongId()) == true) goto L28;
            return;
        L28:
            if (Intrinsics.c(r12, "rhythm") == false) goto L37;
            int r14 = r0.getStatus();
            if (r14 == 1) goto L33;
            if (r14 == 2) goto L33;
            return;
        L33:
            m.l("KTV3dService", "download mOriginSinger rhythm success,start load rhythm uid: %s", new Object[]{Long.valueOf(r0.getUid())});
            KTV3dService.g(this.a).getCurSinging().setRhythmPath(r13);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void d(@NotNull KTVMusicInfo r8, @NotNull String r9, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r8, "songInfo");
            Intrinsics.checkNotNullParameter(r9, "type");
            Intrinsics.checkNotNullParameter(r10, "errorMessage");
            if (Intrinsics.c("Instrumental", r9) == false) goto L6;
            m.d("KTV3dService", "download instrumental error song id: %s, reason: %s", new Object[]{r8.getSongId(), r10});
        L6:
            if (Intrinsics.c("Instrumental", r9) == false) goto L13;
            KTVRoomSongInfo r11 = this.a.a();
            if (Intrinsics.c(KTV3dService.g(this.a).getCurSinging().getClickedSongResId(), r8.getSongId()) == true) goto L10;
            return;
        L10:
            if (r11.getUid() != com.yy.appbase.account.b.n()) goto L15;
            String r12 = r11.getSongId();
            m.d("KTV3dService", "my song download failed,terminate songId: %s", new Object[]{r12});
            KTV3dService r13 = this.a;
            Intrinsics.checkNotNullExpressionValue(r12, "songId");
            KTV3dService.h(r13, r12);
            return;
        L15:
            return;
        }
    }

    public static final class e implements com.yy.hiyo.ktvtool.base.callback.b {
        final /* synthetic */ KTV3dService a;

        e(KTV3dService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.b
        public void i(int r2, int r3) {
            KTV3dService.g(this.a).getCurSinging().setSingProgressTotal(r3);
            KTV3dService.g(this.a).getCurSinging().setSingProgress(r2);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.b
        public void onAudioPlaySpectrumData(@Nullable byte[] r1) {
        }
    }

    public static final class f implements com.yy.hiyo.ktvtool.base.callback.c {
        final /* synthetic */ String a;

        f(String r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.c
        public void a() {
            m.l("KTV3dService", "onPlayEnd songResId = " + this.a, new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.c
        public void d() {
            m.l("KTV3dService", "onPlaySuccess songResId = " + this.a, new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.c
        public void f() {
            m.l("KTV3dService", "onPrePlay songResId = " + this.a, new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.c
        public void g() {
            m.l("KTV3dService", "onPlayFail songResId = " + this.a, new Object[0]);
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_can_not_play_song), 0);
        }
    }

    static {
        i = new a(null);
    }

    public KTV3dService(@NotNull com.yy.hiyo.ktvtool.base.common.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ktvHandler");
        this.a = r2;
        this.b = new KTV3dData();
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = k.b(new KTV3dService$popService$2(this));
        this.e = new d(this);
        this.f = new e(this);
        this.g = new com.yy.hiyo.ktvtool.space.f(this);
    }

    private final void A(KTVRoomSongInfo r4) {
        m.l("KTV3dService", "onStart", new Object[0]);
        this.b.setPanelState(PanelState.SINGING);
        if (r4.isSinger() == true) goto L5;
    L9:
        j(r4);
        return;
    L5:
        if (this.b.isInEarMode() == false) goto L9;
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L9;
        r0.u(true);
        goto L9
    }

    private final void C() {
        if (this.h == null) goto L5;
        return;
    L5:
        this.h = new b(this.b);
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.HEADSET_PLUG");
        k().getContext().registerReceiver(this.h, r0);
    }

    private final void D(String r3) {
        this.a.b().e().play(r3, new f(r3));
    }

    private static final void E(KTV3dService r3, com.yy.hiyo.channel.cbase.module.ktv.bean.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4.b() != 0) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("onSongEnd id: ");
        KTVRoomSongInfo r1 = r4.a();
        if (r1 == null) goto L7;
        String r2 = r1.getSongId();
    L8:
        r0.append(r2);
        m.l("KTV3dService", r0.toString(), new Object[0]);
        r3.b.setPanelState(PanelState.END);
        r3.b.setLastSong(r4.a());
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void F() {
        if (this.h == null) goto L6;
        k().getContext().unregisterReceiver(this.h);
        this.h = null;
        return;
    }

    public static /* synthetic */ void f(KTV3dService r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ KTV3dData g(KTV3dService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void h(KTV3dService r0, String r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ void i(KTV3dService r0, String r1) {
        r0.D(r1);
    }

    private final void j(KTVRoomSongInfo r5) {
        boolean r1 = true;
        if (this.b.getCurSinging().isSinger() == true) goto L5;
    L10:
        boolean r0 = false;
    L12:
        if (this.b.getCurSinging().getLyricPath().length() == 0) goto L15;
        r1 = false;
    L15:
        if (r1 == true) goto L17;
        if (r0 == true) goto L17;
        return;
    L17:
        String r6 = r5.getResourceId();
        if (p1.G(r6) == false) goto L22;
        this.a.b().d().getMusicInfo(r6, new c(this, r6, r0));
        return;
    L22:
        return;
    L5:
        if (this.b.getCurSinging().getRhythmPath().length() != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
        r0 = true;
        goto L12
    L7:
        r2 = false;
        goto L8
    }

    private final KTV3dPopularService m() {
        return (KTV3dPopularService) this.d.getValue();
    }

    private final void n(KTVRoomSongInfo r4) {
        m.l("KTV3dService", "onClear", new Object[0]);
        if (this.b.isInEarMode() == false) goto L8;
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L8;
        r0.u(false);
    L8:
        if (this.b.getPanelState() != PanelState.END) goto L10;
        m.l("KTV3dService", "isShowing end return onClear", new Object[0]);
        return;
    L10:
        this.b.setPanelState(PanelState.NO_SONG);
    }

    private final void w(KTVRoomSongInfo r4) {
        m.l("KTV3dService", "onPause", new Object[0]);
        this.b.setPanelState(PanelState.SINGING);
        this.a.b().e().pause();
        this.b.setPaused(true);
        j(r4);
    }

    private final void x(String r4) {
        if (p1.G(r4) == false) goto L6;
        this.a.b().a().terminateSong(r4, 1, null);
        return;
    }

    private final void y(KTVRoomSongInfo r5) {
        m.l("KTV3dService", "onReady", new Object[0]);
        if (this.b.isInEarMode() == false) goto L8;
        com.yy.mediaservice.room.a r1 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r1 == null) goto L8;
        r1.u(false);
    L8:
        if (this.b.getPanelState() != PanelState.END) goto L10;
        m.l("KTV3dService", "isShowing end return onReady", new Object[0]);
        return;
    L10:
        this.b.setPanelState(PanelState.READY);
        if (r5.isSinger() == false) goto L15;
        this.b.setExpand(true);
        return;
    }

    private final void z(KTVRoomSongInfo r5) {
        m.l("KTV3dService", "onResume", new Object[0]);
        this.b.setPanelState(PanelState.SINGING);
        this.a.b().e().resume();
        this.b.setPaused(false);
        j(r5);
    }

    public void B() {
        m.l("KTV3dService", "openSongList", new Object[0]);
        this.a.h().b().N();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    @NotNull
    public KTVRoomSongInfo a() {
        KTVRoomSongInfo r0 = this.a.b().a().getCurrentKTVRoomData().getCurrentSongInfo();
        Intrinsics.checkNotNullExpressionValue(r0, "ktvHandler.ktvManager.ge…VRoomData.currentSongInfo");
        return r0;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    public void b() {
        m.l("KTV3dService", "openChooseSong", new Object[0]);
        this.a.h().a().G();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    @NotNull
    public List<KTVRoomSongInfo> c() {
        List<KTVRoomSongInfo> r0 = this.a.b().a().getKTVRoomSongInfoList();
        Intrinsics.checkNotNullExpressionValue(r0, "ktvHandler.ktvManager.ge…ces().ktvRoomSongInfoList");
        return r0;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    public boolean d() {
        List<KTVRoomSongInfo> r0 = this.a.b().a().getMySongList();
        Intrinsics.checkNotNullExpressionValue(r0, "ktvHandler.ktvManager.ge…RoomServices().mySongList");
        return !r0.isEmpty();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    @NotNull
    public com.yy.hiyo.ktvtool.base.service.a e() {
        return m();
    }

    @Override // com.yy.hiyo.ktvtool.base.service.b
    @NotNull
    public KTV3dData getData() {
        return this.b;
    }

    @NotNull
    public com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> k() {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.a.b().getContext().a();
        Intrinsics.checkNotNullExpressionValue(r0, "ktvHandler.ktvManager.context.roomContext");
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.ktvtool.base.common.b l() {
        return this.a;
    }

    public void o() {
        boolean r1 = false;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        this.a.b().e().pause();
        String r0 = a().getSongId();
        Intrinsics.checkNotNullExpressionValue(r0, "getCurSongInfo().songId");
        if (r0.length() <= 0) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L12;
        this.a.b().a().pauseSong(a().getSongId(), null);
        return;
    }

    @KvoMethodAnnotation(name = "mPolicy", sourceClass = KTVRoomData.class)
    public final void onChoosePermit(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        boolean r0 = true;
        Object r5 = r4.n(1);
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(KTVDe…Y.KTV_UNABLE_CHOICE_SONG)");
        if (KTVRoomData.getSelectSongPolicy(((Number) r5).intValue()) == 2) goto L6;
        r0 = false;
    L6:
        m.l("KTV3dService", "onChoosePermit hasPermit = " + r0, new Object[0]);
        this.b.getPermission().setHasChoose(r0);
    }

    @KvoMethodAnnotation(name = "uid", sourceClass = KTVRoomSongInfo.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        Object r9 = r8.n(0L);
        Intrinsics.checkNotNullExpressionValue(r9, "event.caseNewValue(0L)");
        long r2 = ((Number) r9).longValue();
        m.l("KTV3dService", "onSingerChange uid = " + r2, new Object[0]);
        if (this.b.getCurSinging().isMuted() == true) goto L5;
    L10:
        this.b.getCurSinging().setCurSinger(r2);
        return;
    L5:
        if (this.b.getCurSinging().getCurSinger() <= 0) goto L10;
        com.yy.mediaservice.room.a r10 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r10 == null) goto L9;
        r10.f0(this.b.getCurSinging().getCurSinger(), 100);
    L9:
        this.b.getCurSinging().setMuted(false);
        goto L10
    }

    @KvoMethodAnnotation(name = "cutSongPolicy", sourceClass = KTVRoleInfo.class)
    public final void onSkipPermit(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Object r5 = r4.n(0);
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(0)");
        boolean r1 = true;
        if (((Number) r5).intValue() == 1) goto L6;
        r1 = false;
    L6:
        m.l("KTV3dService", "onSkipPermit hasPermit = " + r1, new Object[0]);
        this.b.getPermission().setHasSkip(r1);
    }

    @KvoMethodAnnotation(name = "songId", sourceClass = KTVRoomSongInfo.class)
    public final void onSongIdChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.i() == false) goto L5;
        return;
    L5:
        this.b.getCurSinging().reset();
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class)
    public final void onSongListChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        List<KTVRoomSongInfo> r3 = this.a.b().a().getKTVRoomSongInfoList();
        this.b.setSongSize(r3.size());
        if (d() == false) goto L5;
        d1.y("key_last_unfinished_ktv_3d_room", k().getChannel().e());
        return;
    L5:
        d1.t("key_last_unfinished_ktv_3d_room");
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class)
    public final void onSongStatusChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        Integer r0 = (Integer) r8.p();
        Integer r1 = (Integer) r8.o();
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source<KTVRoomSongInfo>()");
        KTVRoomSongInfo r10 = (KTVRoomSongInfo) r9;
        m.l("KTV3dService", "onSongStatusChanged old value: %s,new value: %s", new Object[]{r0, r1});
        if (r1 == null) goto L8;
        if (r1.intValue() != (-2)) goto L8;
    L61:
        n(r10);
        return;
    L8:
        if (r1 != null) goto L11;
    L13:
        if (r1 != null) goto L16;
    L18:
        if (r0 != null) goto L21;
    L22:
        if (r0 != null) goto L25;
    L26:
        if (r0 == null) goto L31;
        if (r0.intValue() != 0) goto L31;
    L35:
        if (r1 != null) goto L38;
    L40:
        if (r0 != null) goto L43;
    L49:
        if (r1 != null) goto L52;
        return;
    L52:
        if (r1.intValue() != 2) goto L66;
        if (r0 != null) goto L56;
    L57:
        if (r0 == null) goto L60;
        r0.intValue();
    L60:
        w(r10);
        return;
    L56:
        if (r0.intValue() == (-2)) goto L60;
    L66:
        return;
    L43:
        if (r0.intValue() != 2) goto L49;
        if (r1 == null) goto L49;
        if (r1.intValue() != 1) goto L49;
        z(r10);
        return;
    L38:
        if (r1.intValue() != 1) goto L40;
        A(r10);
        return;
    L31:
        if (r0 == null) goto L40;
        if (r0.intValue() != 3) goto L40;
    L25:
        if (r0.intValue() == (-1)) goto L35;
    L21:
        if (r0.intValue() == (-2)) goto L35;
    L16:
        if (r1.intValue() != 0) goto L18;
        y(r10);
        return;
    L11:
        if (r1.intValue() != (-1)) goto L13;
        goto L13
    }

    public void p() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        String r0 = a().getResourceId();
        if (p1.G(r0) == false) goto L9;
        SingingSong r1 = this.b.getCurSinging();
        Intrinsics.checkNotNullExpressionValue(r0, "songResId");
        r1.setClickedSongResId(r0);
    L9:
        Intrinsics.checkNotNullExpressionValue(r0, "songResId");
        D(r0);
    }

    public void q() {
        boolean r1 = false;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        this.a.b().e().resume();
        String r0 = a().getSongId();
        Intrinsics.checkNotNullExpressionValue(r0, "getCurSongInfo().songId");
        if (r0.length() <= 0) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L12;
        this.a.b().a().startSong(a().getSongId(), null);
        return;
    }

    public void r() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        String r0 = a().getSongId();
        this.a.b().a().terminateSong(r0, 1, null);
    }

    public void s() {
        m.l("KTV3dService", "onCreate", new Object[0]);
        com.yy.base.event.kvo.helper.a r0 = this.c;
        com.yy.hiyo.channel.cbase.module.ktv.room.b r1 = this.a.b().a();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.ktvtool.model.room.KTVRoomServices");
        r0.d((KTVRoomServices) r1);
        this.c.d(this.a.b().a().getCurrentKTVRoomData());
        this.c.d(this.a.b().a().getCurrentKTVRoomData().getCurrentSongInfo());
        this.c.d(this.a.b().a().getCurrentKTVRoomData().getRoleInfo());
        this.a.b().c().registerKTVDonwloadListener(this.e);
        this.a.b().e().registerKTVPanelUICallback(this.f);
        this.a.b().a().registerTerminateSongNotify(this.g);
        C();
    }

    public void t() {
        m.l("KTV3dService", "onDestroy", new Object[0]);
        this.c.a();
        this.a.b().c().unRegisterKTVDonwloadListener(this.e);
        this.a.b().e().registerKTVPanelUICallback(null);
        this.a.b().a().unRegisterTerminateSongNotify(this.g);
        F();
        m().h();
    }

    public void u() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        this.a.b().a().downStage();
    }

    public void v() {
        KTVRoomSongInfo r0 = a();
        int r1 = r0.getStatus();
        if (r1 != (-1)) goto L5;
        KTV3dData r2 = this.b;
        PanelState r3 = PanelState.NO_SONG;
    L13:
        r2.setPanelState(r3);
        return;
    L5:
        if (r1 == 0) goto L9;
        if (r1 != 1) goto L17;
        r2 = this.b;
        r3 = PanelState.SINGING;
        goto L13
    L17:
        return;
    L9:
        this.b.setPanelState(PanelState.READY);
        if (r0.isSinger() == false) goto L15;
        this.b.setExpand(true);
        return;
    }
}
