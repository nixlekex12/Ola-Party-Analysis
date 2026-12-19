package com.yy.hiyo.ktvtool.model;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements com.yy.hiyo.user.base.service.b {

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.b a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public d(@NotNull com.yy.hiyo.ktvtool.base.common.b r2) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        this.a = r2;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r0;
        r0.d(r2.b().a().getCurrentKTVRoomData().getCurrentSongInfo());
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.service.c.class)).K7(this);
    }

    @Override // com.yy.hiyo.user.base.service.b
    public boolean a() {
        if (this.a.b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final void b() {
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.service.c.class)).GG(this);
        this.b.a();
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.service.c.class)).fn();
    }

    public final void c() {
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.service.c.class)).fn();
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class)
    public final void onSongStatusChanged(@Nullable com.yy.base.event.kvo.b r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Integer r5 = (Integer) r4.o();
        m.l("KTVUserUpgradePresenter", "onSongStatusChanged status:" + r5, new Object[0]);
        if (r5 != null) goto L8;
    L9:
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.user.base.service.c.class)).fn();
        return;
    L8:
        if (r5.intValue() != 1) goto L9;
    }
}
