package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.common.InteractiveGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.RoomState;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.mvp.base.h;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InteractiveGameGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final b h;

    @NotNull
    private final j1 i;

    @Nullable
    private RoomAudienceGuideView j;

    @Nullable
    private RoomOwnerGuideView k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ InteractiveGameGuidePresenter a;

        b(InteractiveGameGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@Nullable j r1, int r2, @Nullable DefaultWindow r3) {
            super.onLoadGameFinish(r1, r2, r3);
            h1 r4 = this.a.getChannel().T2();
            if (r4 == null) goto L5;
            r4.o2(InteractiveGameGuidePresenter.mf(this.a));
        L5:
            com.yy.base.event.fw.b.b(this);
            InteractiveGameGuidePresenter.kf(this.a);
        }
    }

    static {
        l = new a(null);
    }

    public InteractiveGameGuidePresenter() {
        this.h = new b(this);
        this.i = new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.guide.a(this);
    }

    public static /* synthetic */ void jf(InteractiveGameGuidePresenter r0, List r1) {
        tf(r0, r1);
    }

    public static final /* synthetic */ void kf(InteractiveGameGuidePresenter r0) {
        r0.pf();
    }

    public static final /* synthetic */ void lf(InteractiveGameGuidePresenter r0) {
        r0.sf();
    }

    public static final /* synthetic */ j1 mf(InteractiveGameGuidePresenter r0) {
        return r0.i;
    }

    private final void nf() {
        m.l("InteractiveGameGuidePresenter", "checkShowAudienceGuide pluginId: " + cf(), new Object[0]);
        if (Intrinsics.c(cf(), "wangguojizhan_yuyinfang") == true) goto L6;
        rf();
        return;
    L6:
        h1 r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().T2();
        ViewParent r2 = null;
        if (r0 == null) goto L21;
        List<m1> r1 = r0.E();
        if (r1 == null) goto L21;
        Iterator<T> r3 = r1.iterator();
    L12:
        if (r3.hasNext() == false) goto L19;
        Object r4 = r3.next();
        if (((m1) r4).b <= 0) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L12;
    L20:
        m1 r6 = (m1) r4;
    L22:
        StringBuilder r7 = new StringBuilder();
        r7.append("checkShowAudienceGuide index: ");
        if (r6 == null) goto L25;
        long r8 = r6.b;
    L26:
        r7.append(r8);
        m.l("InteractiveGameGuidePresenter", r7.toString(), new Object[0]);
        if (r6 != null) goto L29;
    L32:
        int r9 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getPlayInfo().a().getValue();
        m.l("InteractiveGameGuidePresenter", "checkShowAudienceGuide state: " + r9, new Object[0]);
        if (r9 != RoomState.Playing.getValue()) goto L36;
        rf();
        return;
    L36:
        RoomAudienceGuideView r10 = this.j;
        if (r10 == null) goto L42;
        if (r10 == null) goto L40;
        r2 = r10.getParent();
    L40:
        if (r2 == null) goto L42;
        return;
    L42:
        this.j = new RoomAudienceGuideView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L45;
        ((InteractiveGameRoomPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(InteractiveGameRoomPresenter.class)).ag().getGamingContainer().addView(this.j, new FrameLayout.LayoutParams(-1, -1));
        return;
    L45:
        rf();
        return;
    L29:
        if (r6.b != com.yy.appbase.account.b.n()) goto L32;
        rf();
        return;
    L25:
        r8 = -123;
        goto L26
    L16:
        r5 = false;
        goto L17
    L19:
        r4 = null;
    L21:
        r6 = null;
        goto L22
    }

    private final void pf() {
        qf();
        nf();
    }

    private final void qf() {
        if (Intrinsics.c(cf(), "wangguojizhan_yuyinfang") == true) goto L6;
        sf();
        return;
    L6:
        h1 r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().T2();
        ViewParent r2 = null;
        if (r0 == null) goto L21;
        List<m1> r1 = r0.E();
        if (r1 == null) goto L21;
        Iterator<T> r3 = r1.iterator();
    L12:
        if (r3.hasNext() == false) goto L19;
        Object r4 = r3.next();
        if (((m1) r4).b <= 0) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L12;
    L20:
        m1 r6 = (m1) r4;
    L22:
        StringBuilder r7 = new StringBuilder();
        r7.append("checkShowRoomOwnerGuide index: ");
        if (r6 == null) goto L25;
        long r8 = r6.b;
    L26:
        r7.append(r8);
        m.l("InteractiveGameGuidePresenter", r7.toString(), new Object[0]);
        if (r6 != null) goto L29;
    L54:
        sf();
        return;
    L29:
        if (r6.b != com.yy.appbase.account.b.n()) goto L54;
        int r9 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getPlayInfo().a().getValue();
        m.l("InteractiveGameGuidePresenter", "checkShowRoomOwnerGuide state: " + r9, new Object[0]);
        if (r9 != RoomState.Playing.getValue()) goto L34;
    L52:
        sf();
        return;
    L34:
        if (r9 == RoomState.Ready.getValue()) goto L52;
        if (r9 == RoomState.Matching.getValue()) goto L52;
        String r10 = "has_show_wangguojizhan_owner_guide_" + com.yy.appbase.account.b.n();
        if (d1.g(r10, false) == false) goto L41;
        return;
    L41:
        d1.u(r10, true);
        RoomOwnerGuideView r11 = this.k;
        if (r11 == null) goto L47;
        if (r11 == null) goto L45;
        r2 = r11.getParent();
    L45:
        if (r2 == null) goto L47;
        return;
    L47:
        FragmentActivity r12 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "mvpContext.context");
        this.k = new RoomOwnerGuideView(r12, new InteractiveGameGuidePresenter$checkShowRoomOwnerGuide$1(this));
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L50;
        ((InteractiveGameRoomPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(InteractiveGameRoomPresenter.class)).ag().getGamingContainer().addView(this.k, new FrameLayout.LayoutParams(-1, -1));
        return;
    L50:
        sf();
        return;
    L25:
        r8 = -123;
        goto L26
    L16:
        r5 = false;
        goto L17
    L19:
        r4 = null;
    L21:
        r6 = null;
        goto L22
    }

    private final void rf() {
        RoomAudienceGuideView r0 = this.j;
        if (r0 == null) goto L20;
        if (r0 != null) goto L6;
    L16:
        this.j = null;
        return;
    L6:
        if (r0.getParent() == null) goto L16;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L16;
        throw e;
    }

    private final void sf() {
        RoomOwnerGuideView r0 = this.k;
        if (r0 == null) goto L20;
        if (r0 != null) goto L6;
    L16:
        this.k = null;
        return;
    L6:
        if (r0.getParent() == null) goto L16;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L16;
        throw e;
    }

    private static final void tf(InteractiveGameGuidePresenter r8, List r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r9 == null) goto L26;
        h1 r10 = ((com.yy.hiyo.channel.cbase.context.c) r8.getMvpContext()).getChannel().T2();
        if (r10 == null) goto L20;
        List<m1> r11 = r10.E();
        if (r11 == null) goto L20;
        Iterator<m1> r12 = r11.iterator();
        int r2 = 0;
    L10:
        if (r12.hasNext() == false) goto L18;
        if (r12.next().b != com.yy.appbase.account.b.n()) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == true) goto L19;
        r2 = r2 + 1;
    L19:
        Integer r13 = Integer.valueOf(r2);
    L21:
        StringBuilder r4 = new StringBuilder();
        r4.append("mSeatUpdateListener index: ");
        if (r13 == null) goto L24;
        int r14 = r13.intValue();
    L25:
        r4.append(r14);
        m.l("InteractiveGameGuidePresenter", r4.toString(), new Object[0]);
        r8.pf();
        return;
    L24:
        r14 = -123;
        goto L25
    L14:
        r3 = false;
        goto L15
    L18:
        r2 = -1;
    L20:
        r13 = null;
        goto L21
    L26:
        m.d("InteractiveGameGuidePresenter", "ISeatUpdateListener list is null", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((GamePlayPresenter) r2.getPresenter(GamePlayPresenter.class)).registerGameLifecycle(this.h);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((GamePlayPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(GamePlayPresenter.class)).unRegisterGameLifecycle(this.h);
        com.yy.base.event.fw.b.c(this);
        h1 r0 = getChannel().T2();
        if (r0 == null) goto L6;
        r0.Q6(this.i);
        return;
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_WorldFightingStateChange, thread = 1)
    public final void onGameStateChange(@NotNull com.yy.base.event.core.d r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        m.l("InteractiveGameGuidePresenter", "onGameStateChange state: " + r3.b(), new Object[0]);
        pf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
