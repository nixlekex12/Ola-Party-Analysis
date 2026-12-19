package com.yy.hiyo.channel.plugins.radio.lunmic;

import androidx.annotation.Keep;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.AnchorScheduleController;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.LoopMicService;
import com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.VideoAnchorService;
import com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class LoopMicModuleLoader extends com.yy.appbase.core.e {
    public LoopMicModuleLoader() {
    }

    private static final com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f afterStartupThreeSecond$lambda$0(m r0, c0 r1) {
        return new VideoAnchorService();
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.g g(m r0) {
        return registerSearchUserController$lambda$3(r0);
    }

    public static /* synthetic */ AnchorScheduleController h(m r0) {
        return registerAnchorScheduleController$lambda$4(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f i(m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    public static /* synthetic */ l j(m r0) {
        return registerVideoAnchorController$lambda$2(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.service.c k(m r0, c0 r1) {
        return registerLoopMicService$lambda$1(r0, r1);
    }

    private final void registerAnchorScheduleController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.B0, com.yy.appbase.a.d.C0}, null, AnchorScheduleController.class, new e());
    }

    private static final AnchorScheduleController registerAnchorScheduleController$lambda$4(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new AnchorScheduleController(r1);
    }

    private final void registerLoopMicService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class, new c());
        return;
    }

    private static final com.yy.hiyo.channel.plugins.radio.lunmic.service.c registerLoopMicService$lambda$1(m r0, c0 r1) {
        return new LoopMicService();
    }

    private final void registerSearchUserController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.A0}, null, com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.g.class, new f());
    }

    private static final com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.g registerSearchUserController$lambda$3(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.g(r1);
    }

    private final void registerVideoAnchorController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.z0}, null, l.class, new b());
    }

    private static final l registerVideoAnchorController$lambda$2(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new l(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.f.class, new d());
    L5:
        registerVideoAnchorController();
        registerSearchUserController();
        registerLoopMicService();
        registerAnchorScheduleController();
    }
}
