package com.yy.hiyo.ktvtool;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.service.r0;
import com.yy.hiyo.ktvtool.audioeffect.KtvAudioEffectService;
import com.yy.hiyo.ktvtool.service.KTVService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class KTVToolModuleLoader extends com.yy.appbase.core.e {
    public KTVToolModuleLoader() {
    }

    private static final com.yy.hiyo.ktvtool.base.service.d afterStartupThreeSecond$lambda$0(m r0, c0 r1) {
        return new KTVService();
    }

    private static final r0 afterStartupThreeSecond$lambda$1(m r0, c0 r1) {
        return new KtvAudioEffectService();
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.ktvworks.controller.a g(m r0) {
        return registerKtvWorksController$lambda$6(r0);
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.base.service.d h(m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    public static /* synthetic */ r0 i(m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.ktvplayer.c j(m r0) {
        return registerKtvPlayerController$lambda$5(r0);
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.upload.scan.b k(m r0) {
        return registerChannelKTVScanLocalMusicController$lambda$3(r0);
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.list.searchsong.e l(m r0) {
        return registerChannelKTVSearchController$lambda$4(r0);
    }

    public static /* synthetic */ com.yy.hiyo.ktvtool.upload.a m(m r0) {
        return registerChannelKTVUploadController$lambda$2(r0);
    }

    private final void registerChannelKTVScanLocalMusicController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_KTV_SCAN_LOCAL_MUSIC_WINDOW}, null, com.yy.hiyo.ktvtool.upload.scan.b.class, new i());
    }

    private static final com.yy.hiyo.ktvtool.upload.scan.b registerChannelKTVScanLocalMusicController$lambda$3(m r1) {
        return new com.yy.hiyo.ktvtool.upload.scan.b(r1);
    }

    private final void registerChannelKTVSearchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_SEARCH_SONG_WINDOW, com.yy.framework.core.d.CLOSE_SEARCH_SONG_WINDOW}, null, com.yy.hiyo.ktvtool.list.searchsong.e.class, new h());
    }

    private static final com.yy.hiyo.ktvtool.list.searchsong.e registerChannelKTVSearchController$lambda$4(m r1) {
        return new com.yy.hiyo.ktvtool.list.searchsong.e(r1);
    }

    private final void registerChannelKTVUploadController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.KTV_SEL_UPLOAD_SONG, com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW}, null, com.yy.hiyo.ktvtool.upload.a.class, new f());
    }

    private static final com.yy.hiyo.ktvtool.upload.a registerChannelKTVUploadController$lambda$2(m r1) {
        return new com.yy.hiyo.ktvtool.upload.a(r1);
    }

    private final void registerKtvPlayerController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.b.d}, null, com.yy.hiyo.ktvtool.ktvplayer.c.class, new g());
    }

    private static final com.yy.hiyo.ktvtool.ktvplayer.c registerKtvPlayerController$lambda$5(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.ktvtool.ktvplayer.c(r1);
    }

    private final void registerKtvWorksController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.s0, com.yy.appbase.a.d.t0}, null, com.yy.hiyo.ktvtool.ktvworks.controller.a.class, new c());
    }

    private static final com.yy.hiyo.ktvtool.ktvworks.controller.a registerKtvWorksController$lambda$6(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.ktvtool.ktvworks.controller.a(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerChannelKTVSearchController();
        registerKtvPlayerController();
        registerKtvWorksController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        super.afterStartupTenSecond();
        registerChannelKTVUploadController();
        registerChannelKTVScanLocalMusicController();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.ktvtool.base.service.d.class, new d());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        r1.a(r0.class, new e());
        return;
    }
}
