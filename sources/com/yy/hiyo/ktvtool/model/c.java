package com.yy.hiyo.ktvtool.model;

import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.g;
import com.yy.framework.core.a0;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.hiyo.ktvtool.base.common.f;
import com.yy.hiyo.ktvtool.model.downloader.KTVDownloader;
import com.yy.hiyo.ktvtool.model.extra.KTVExtHandler;
import com.yy.hiyo.ktvtool.model.player.KTVPlayer;
import com.yy.hiyo.ktvtool.model.record.KTVRecorder;
import com.yy.hiyo.ktvtool.model.room.KTV3dRoomService;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.ktv.api.search.ABTestBucket;

/* JADX INFO: loaded from: classes8.dex */
public class c implements com.yy.hiyo.ktvtool.base.common.d, t {
    private KTVDownloader a;
    private KTVPlayer b;
    private KTVRecorder c;
    private KTVMusicListProvider d;
    private KTVRoomServices f;
    private KTVExtHandler g;
    private List<KTVBaseModel> h;
    private f i;
    private int j;

    class a implements com.yy.hiyo.ktvtool.model.player.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.model.player.a
        public boolean a() {
            if (c.g(this.a) != null) goto L5;
            return false;
        L5:
            if (c.g(this.a).b() != null) goto L7;
            return false;
        L7:
            return c.g(this.a).b().getSeatData().isOnlyInOtherSeat(com.yy.appbase.account.b.n());
        }
    }

    public c() {
        this.h = new ArrayList();
        this.j = 0;
    }

    public c(int r2) {
        this.h = new ArrayList();
        this.j = r2;
    }

    public static /* synthetic */ Unit f(c r0, com.yy.mediaservice.room.a r1, ABTestBucket r2) {
        return r0.o(r1, r2);
    }

    static /* synthetic */ f g(c r0) {
        return r0.i;
    }

    private void h(final com.yy.mediaservice.room.a r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AI_DENOISE);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.b) == true) goto L5;
        return;
    L5:
        if (((com.yy.appbase.unifyconfig.config.b) r0).b() == false) goto L9;
        com.yy.hiyo.ktvtool.model.a.a.b(this.i.b().getRoomId(), "AIDENOISE", new b(this, r4));
        return;
    }

    private synchronized void i(f r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        KTVDownloader r3 = new KTVDownloader(this);     // Catch: Throwable -> L8
        this.a = r3;     // Catch: Throwable -> L8
        this.h.add(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void j() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.g != null) goto L6;
        KTVExtHandler r0 = new KTVExtHandler(this);     // Catch: Throwable -> L8
        this.g = r0;     // Catch: Throwable -> L8
        this.h.add(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void k(f r2) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.f != null) goto L18;
        if (r2 == null) goto L7;
    L11:
        if (r2 != null) goto L13;
    L16:
        KTVRoomServices r3 = new KTVRoomServices(this);     // Catch: Throwable -> L20
    L15:
        this.f = r3;     // Catch: Throwable -> L20
        this.h.add(this.f);     // Catch: Throwable -> L20
        goto L18
    L13:
        if (r2.a().getChannel().R2().yf().isKtv3D() == false) goto L16;
        r3 = new KTV3dRoomService(this);     // Catch: Throwable -> L20
        goto L15
    L7:
        if (g.e() == false) goto L11;
        throw new RuntimeException("context can not be null");     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
    }

    private synchronized void l(f r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.b != null) goto L6;
        KTVPlayer r3 = new KTVPlayer(this, new a(this));     // Catch: Throwable -> L8
        this.b = r3;     // Catch: Throwable -> L8
        this.h.add(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void m(f r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.c != null) goto L6;
        KTVRecorder r3 = new KTVRecorder(this);     // Catch: Throwable -> L8
        this.c = r3;     // Catch: Throwable -> L8
        this.h.add(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void n(f r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.d != null) goto L6;
        KTVMusicListProvider r3 = new KTVMusicListProvider(this);     // Catch: Throwable -> L8
        this.d = r3;     // Catch: Throwable -> L8
        this.h.add(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private /* synthetic */ Unit o(com.yy.mediaservice.room.a r2, ABTestBucket r3) {
        if (ABTestBucket.kABTestBucketA != r3) goto L5;
    L6:
        r2.b0(true);
        RoomTrack.INSTANCE.reportAIDenoise(getContext().b().getRoomId());
        return null;
    L5:
        if (ABTestBucket.kABTestBucketB == r3) goto L6;
        return null;
    }

    private void p() {
        if (a().getCurrentKTVRoomData() != null) goto L5;
        return;
    L5:
        if (a().getCurrentKTVRoomData().getCurrentSongInfo() != null) goto L7;
        return;
    L7:
        if (a().getCurrentKTVRoomData().getCurrentSongInfo().getUid() != com.yy.appbase.account.b.n()) goto L12;
        com.yy.hiyo.ktvtool.report.a.o("4");
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.b
    @NonNull
    public com.yy.hiyo.channel.cbase.module.ktv.room.b a() {
        if (this.f != null) goto L6;
        k(this.i);
    L6:
        return this.f;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    @NonNull
    public com.yy.hiyo.ktvtool.base.inter.record.a b() {
        if (this.c != null) goto L6;
        m(this.i);
    L6:
        return this.c;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    @NonNull
    public com.yy.hiyo.ktvtool.base.inter.download.a c() {
        if (this.a != null) goto L6;
        i(this.i);
    L6:
        return this.a;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    @NonNull
    public com.yy.hiyo.ktvtool.base.inter.list.a d() {
        if (this.d != null) goto L6;
        n(this.i);
    L6:
        return this.d;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    @NonNull
    public com.yy.hiyo.ktvtool.base.inter.player.a e() {
        if (this.b != null) goto L6;
        l(this.i);
    L6:
        return this.b;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    public f getContext() {
        return this.i;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.a;
        if (r4 != e.p) goto L17;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L12;
        Iterator<KTVBaseModel> r5 = this.h.iterator();
    L10:
        if (r5.hasNext() == false) goto L26;
        r5.next().onNetChanged(1);
        goto L10
    L26:
        return;
    L12:
        Iterator<KTVBaseModel> r6 = this.h.iterator();
    L14:
        if (r6.hasNext() == false) goto L27;
        r6.next().onNetChanged(2);
        goto L14
    L27:
        return;
    L17:
        if (r4 != a0.D) goto L22;
        Iterator<KTVBaseModel> r7 = this.h.iterator();
    L20:
        if (r7.hasNext() == false) goto L28;
        r7.next().onNetChanged(3);
        goto L20
    L28:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    public void onCreate(f r5) {
        this.i = r5;
        i(r5);
        k(r5);
        l(r5);
        m(r5);
        n(r5);
        j();
        z.i().p(e.p, this);
        z.i().p(a0.D, this);
        Iterator<KTVBaseModel> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onCreate(r5);
        goto L4
    L6:
        String r6 = this.i.b().getRoomId();
        boolean r1 = false;
        com.yy.mediaservice.room.a r2 = ((x) ServiceManagerProxy.d().U(x.class)).SE(r6, false);
        l r3 = (l) ServiceManagerProxy.d().U(l.class);
        if (r3 == null) goto L17;
        j r7 = r3.tm(r6);
        if (r7 == null) goto L17;
        if (r7.R2() == null) goto L17;
        if (r7.R2().yf() == null) goto L17;
        if (r7.R2().yf().isKtv3D() == false) goto L17;
        r1 = true;
    L17:
        if (r2 == null) goto L28;
        if (r1 == false) goto L22;
        long r4 = com.yy.hiyo.voice.base.c.r;
    L20:
        r2.setSceneId(r4);
        h(r2);
        return;
    L22:
        if (this.j != 1) goto L24;
        r4 = com.yy.hiyo.voice.base.c.g;
        goto L20
    L24:
        r4 = com.yy.hiyo.voice.base.c.e;
        goto L20
    }

    @Override // com.yy.hiyo.ktvtool.base.common.d
    public void onDestroy() {
        Iterator<KTVBaseModel> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onDestroy();
        goto L4
    L6:
        p();
        z.i().t(e.p, this);
        z.i().t(a0.D, this);
        RoomData r1 = this.i.b();
        String r2 = this.i.b().getRoomId();
        ChannelPluginData r3 = r1.getGameInfo();
        com.yy.mediaservice.room.a r4 = ((x) ServiceManagerProxy.d().U(x.class)).SE(r2, false);
        if (r4 == null) goto L17;
        if (r3 != null) goto L10;
    L14:
        r4.b0(false);
        return;
    L10:
        if (r3.getMode() == 14) goto L14;
        e0 r5 = this.i.a().getChannel();
        if (r5 == null) goto L14;
        r4.setSceneId(r5.q3(r5.R2().yf()));
        goto L14
    }
}
