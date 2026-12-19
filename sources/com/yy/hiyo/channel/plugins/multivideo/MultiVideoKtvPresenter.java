package com.yy.hiyo.channel.plugins.multivideo;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoKtvPresenter extends AbsPluginPresenter implements com.yy.hiyo.channel.plugins.multivideo.c, z0 {

    @NotNull
    public static final a w = null;
    private g l;
    private boolean m;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.ktv.base.h n;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.bottombar.b o;
    private long p;
    private boolean q;

    @NotNull
    private final Map<Long, SeatItem> r;

    @NotNull
    private final List<Long> s;

    @NotNull
    private final List<Long> t;

    @Nullable
    private SceneAudioConfig u;

    @NotNull
    private final b v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ MultiVideoKtvPresenter a;

        b(MultiVideoKtvPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@Nullable String r4, @Nullable ChannelPluginData r5) {
            if (r5 == null) goto L4;
            Boolean r6 = (Boolean) r5.getExt("is_ktv_open", Boolean.FALSE);
        L6:
            if (r6 != null) goto L8;
            boolean r7 = false;
        L9:
            com.yy.base.logger.m.l("MultiVideoKtvPresenter", "onPluginInfoChanged isKTVOpen=" + r7, new Object[0]);
            if (r7 == false) goto L12;
            com.yy.base.logger.m.l("MultiVideoKtvPresenter", "startKTV()", new Object[0]);
            this.a.Df();
            return;
        L12:
            this.a.wf();
            return;
        L8:
            r7 = r6.booleanValue();
            goto L9
        L4:
            r6 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.module.ktv.base.g {
        final /* synthetic */ MultiVideoKtvPresenter a;

        c(MultiVideoKtvPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public int B() {
            return 15;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void C() {
            this.a.Af();
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void D(long r2) {
            this.a.Cf(r2);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void E() {
            this.a.Ef(false);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void F(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.ktv.base.k> r4) {
            if (r4 == null) goto L5;
            r4.O1(new com.yy.hiyo.channel.cbase.module.ktv.base.k(true, true, false, true), new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        @NotNull
        public YYFrameLayout G() {
            com.yy.hiyo.channel.cbase.c r0 = MultiVideoKtvPresenter.tf(this.a);
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.MultiVideoPage");
            return ((com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.a) r0).M();
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void H(long r2) {
            this.a.Gf(r2);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        @NotNull
        public e0 a() {
            e0 r0 = MultiVideoKtvPresenter.tf(this.a).r().getPanelLayer();
            Intrinsics.checkNotNullExpressionValue(r0, "page.getWindow().panelLayer");
            return r0;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void q(boolean r3) {
            ((MultiVideoPresenter) ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getPresenter(MultiVideoPresenter.class)).q(r3);
        }
    }

    public static final class d implements z0 {
        final /* synthetic */ MultiVideoKtvPresenter a;

        d(MultiVideoKtvPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r1) {
            MultiVideoKtvPresenter.uf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            ToastUtils.l(com.yy.base.g.b, R.string.tip_multivideo_ktv_cancel_mute);
            MultiVideoKtvPresenter.uf(this.a);
        }
    }

    public static final class e implements z0 {
        final /* synthetic */ MultiVideoKtvPresenter a;

        e(MultiVideoKtvPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r1) {
            MultiVideoKtvPresenter.uf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            ToastUtils.l(com.yy.base.g.b, R.string.btn_disabled);
            MultiVideoKtvPresenter.uf(this.a);
        }
    }

    static {
        w = new a(null);
    }

    public MultiVideoKtvPresenter() {
        this.r = new LinkedHashMap();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.v = new b(this);
    }

    private final void Bf() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "removeVideoEvent", new Object[0]);
        this.m = false;
        getChannel().R2().k1(this.v);
    }

    private final void Ff() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "updatePanelMic", new Object[0]);
        LiveData<List<SeatItem>> r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.plugins.multivideo.bottombar.b r1 = this.o;
        if (r1 == null) goto L15;
        List<SeatItem> r2 = r0.f();
        Intrinsics.e(r2);
        List<? extends SeatItem> r3 = r.U0(r2);
        long r4 = this.p;
        com.yy.hiyo.channel.base.service.e0 r5 = getChannel();
        if (r5 == null) goto L11;
        d1 r6 = r5.t3();
        if (r6 == null) goto L11;
        long r7 = r6.K();
    L12:
        r1.u3(r3, r4, r7);
        return;
    L11:
        r7 = 0;
        goto L12
    L15:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.c tf(MultiVideoKtvPresenter r0) {
        return r0.bf();
    }

    public static final /* synthetic */ void uf(MultiVideoKtvPresenter r0) {
        r0.Ff();
    }

    private final void vf() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "addVideoEvent", new Object[0]);
        this.m = true;
        getChannel().R2().Y2(this.v);
        com.yy.hiyo.channel.base.service.plugin.a r1 = getChannel().R2();
        if (r1 == null) goto L7;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L7;
        Boolean r3 = (Boolean) r2.getExt("is_ktv_open", Boolean.FALSE);
    L8:
        if (r3 != null) goto L10;
        boolean r4 = false;
    L11:
        if (r4 == false) goto L14;
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "startKTV()", new Object[0]);
        Df();
        return;
    L14:
        return;
    L10:
        r4 = r3.booleanValue();
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.c
    public void Ac() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "startOneKeyMuteMic", new Object[0]);
        this.q = true;
        this.s.clear();
        LiveData<List<SeatItem>> r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r0 == null) goto L8;
        List<SeatItem> r1 = r0.f();
        if (r1 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r1, "this");
        xf(r1);
        return;
    L9:
        return;
    }

    public final void Af() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "nextSongPlay", new Object[0]);
        Ff();
        if (this.q == true) goto L5;
        return;
    L5:
        LiveData<List<SeatItem>> r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r0 == null) goto L18;
        List<SeatItem> r1 = r0.f();
        if (r1 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue(r1, "value");
        Iterator<T> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L28;
        SeatItem r3 = (SeatItem) r2.next();
        long r4 = r3.uid;
        if (r4 == this.p) goto L14;
        if (this.t.contains(Long.valueOf(r4)) == true) goto L11;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        zf(r3);
        goto L11
    L14:
        getChannel().D3().f4(r3.uid, true, null);
        goto L11
    L28:
        return;
    L27:
        return;
    }

    public final void Cf(long r10) {
        LiveData<List<SeatItem>> r11 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r11 != null) goto L5;
        return;
    L5:
        if (r11.f() == null) goto L15;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        List<SeatItem> r12 = r11.f();
        Intrinsics.e(r12);
        List r2 = r.U0(r12);
        long r3 = this.p;
        com.yy.hiyo.channel.base.service.e0 r13 = getChannel();
        if (r13 == null) goto L11;
        d1 r14 = r13.t3();
        if (r14 == null) goto L11;
        long r5 = r14.K();
    L12:
        com.yy.hiyo.channel.plugins.multivideo.bottombar.b r15 = new com.yy.hiyo.channel.plugins.multivideo.bottombar.b(r1, r2, r3, r5, this.q, e());
        this.o = r15;
        Intrinsics.e(r15);
        r15.setOnMicListener(this);
        com.yy.hiyo.channel.plugins.multivideo.bottombar.b r16 = this.o;
        Intrinsics.e(r16);
        r16.a0(ef());
        return;
    L11:
        r5 = 0;
        goto L12
    }

    public final void Df() {
        if (this.n == null) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.c();
        if (r0 == null) goto L10;
        com.yy.hiyo.ktvtool.base.service.d r1 = (com.yy.hiyo.ktvtool.base.service.d) r0.U(com.yy.hiyo.ktvtool.base.service.d.class);
        if (r1 == null) goto L10;
        T r2 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        com.yy.hiyo.channel.cbase.module.ktv.base.h r3 = r1.As((com.yy.hiyo.channel.cbase.context.c) r2, new c(this));
    L11:
        this.n = r3;
        if (r3 == null) goto L14;
        r3.c();
    L14:
        com.yy.hiyo.channel.cbase.module.ktv.base.h r4 = this.n;
        if (r4 == null) goto L17;
        r4.e(false);
    L17:
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
        t0 r5 = getChannel().D3();
        if (r5 == null) goto L20;
        SceneAudioConfig r6 = r5.pc();
    L21:
        this.u = r6;
        t0 r7 = getChannel().D3();
        if (r7 == null) goto L25;
        t0.a.c(r7, SceneAudioConfig.Companion.e(), false, 2, null);
        return;
    L25:
        return;
    L20:
        r6 = null;
    L10:
        r3 = null;
        goto L11
    }

    public void Ef(boolean r3) {
        g r0 = this.l;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.g(e(), r3);
        if (r3 == true) goto L9;
        m7();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (this.m == true) goto L6;
        vf();
        return;
    }

    public final void Gf(long r4) {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "singerUid:" + r4, new Object[0]);
        this.p = r4;
    }

    @Override // com.yy.hiyo.channel.base.service.z0
    public void R(long r1) {
        Ff();
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.c
    public void a2(@NotNull SeatItem r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "info");
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "switchMicFromPanel uid:" + r5.uid + " isMicForbidden:" + r6, new Object[0]);
        if (r6 == false) goto L5;
        this.t.add(Long.valueOf(r5.uid));
        getChannel().D3().f4(r5.uid, true, new d(this));
        return;
    L5:
        this.t.remove(Long.valueOf(r5.uid));
        getChannel().D3().f4(r5.uid, false, new e(this));
        com.yy.hiyo.channel.cbase.channelhiido.c.a.O(e(), r5.uid);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        this.l = new g(e());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        if (this.m == false) goto L6;
        Bf();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.c
    public void m7() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "closeOneKeyMuteMic", new Object[0]);
        this.q = false;
        LiveData<List<SeatItem>> r1 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r1 == null) goto L24;
        List<SeatItem> r2 = r1.f();
        if (r2 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r2, "value");
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L24;
        SeatItem r4 = (SeatItem) r3.next();
        if (this.r.get(Long.valueOf(r4.uid)) == null) goto L16;
        StringBuilder r5 = new StringBuilder();
        r5.append("micStatusMap uid:");
        r5.append(r4.uid);
        r5.append(" isMicForbidden:");
        SeatItem r6 = this.r.get(Long.valueOf(r4.uid));
        if (r6 == null) goto L14;
        Boolean r7 = Boolean.valueOf(r6.isMicForbidden());
    L15:
        r5.append(r7);
        com.yy.base.logger.m.b("MultiVideoKtvPresenter", r5.toString(), new Object[0]);
        goto L16
    L14:
        r7 = null;
    L16:
        SeatItem r8 = this.r.get(Long.valueOf(r4.uid));
        if (r8 != null) goto L19;
    L21:
        boolean r9 = false;
    L22:
        if (r9 == false) goto L8;
        getChannel().D3().f4(r4.uid, true, this);
        goto L8
    L19:
        if (r8.isMicForbidden() == true) goto L21;
        r9 = true;
    L24:
        this.s.clear();
        this.t.clear();
        this.r.clear();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        wf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.z0
    public void onSuccess() {
        Ff();
    }

    public final void wf() {
        com.yy.base.logger.m.l("MultiVideoKtvPresenter", "closeKTV", new Object[0]);
        com.yy.hiyo.channel.cbase.module.ktv.base.h r1 = this.n;
        if (r1 == null) goto L12;
        if (r1 == null) goto L6;
        r1.a();
    L6:
        this.n = null;
        SceneAudioConfig r2 = this.u;
        if (r2 == null) goto L13;
        t0 r3 = getChannel().D3();
        if (r3 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r3, "mediaService");
        t0.a.c(r3, r2, false, 2, null);
        return;
    L14:
        return;
    L13:
        return;
    }

    public final void xf(@NotNull List<? extends SeatItem> r10) {
        Intrinsics.checkNotNullParameter(r10, "datas");
        Ff();
        if (this.q == true) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.s.iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        long r2 = ((Number) r1.next()).longValue();
        boolean r4 = false;
        Iterator<T> r5 = r10.iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        if (((SeatItem) r5.next()).uid != r2) goto L10;
        r4 = true;
        goto L10
    L14:
        if (r4 == true) goto L7;
        r0.add(Long.valueOf(r2));
        goto L7
    L16:
        this.s.removeAll(r0);
        Iterator<T> r11 = r10.iterator();
    L18:
        if (r11.hasNext() == false) goto L25;
        SeatItem r3 = (SeatItem) r11.next();
        if (this.s.contains(Long.valueOf(r3.uid)) == true) goto L18;
        this.r.put(Long.valueOf(r3.uid), r3);
        if (this.t.contains(Long.valueOf(r3.uid)) == false) goto L24;
        this.t.remove(Long.valueOf(r3.uid));
    L24:
        zf(r3);
        this.s.add(Long.valueOf(r3.uid));
        goto L18
    }

    public void yf(@Nullable com.yy.appbase.callback.b<y> r2) {
        g r0 = this.l;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.c(r2);
    }

    public final void zf(@NotNull SeatItem r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        if (r6.isMe() == false) goto L5;
        return;
    L5:
        if (r6.uid == this.p) goto L28;
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        boolean r1 = true;
        if (r0 == null) goto L13;
        d1 r2 = r0.t3();
        if (r2 == null) goto L13;
        if (r2.I8(r6.uid) != true) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == true) goto L29;
        com.yy.hiyo.channel.base.service.e0 r4 = getChannel();
        if (r4 == null) goto L22;
        d1 r5 = r4.t3();
        if (r5 == null) goto L22;
        if (r5.ig(r6.uid) != true) goto L22;
    L23:
        if (r1 == true) goto L30;
        getChannel().D3().f4(r6.uid, false, this);
        return;
    L30:
        return;
    L22:
        r1 = false;
        goto L23
    L29:
        return;
    L13:
        r3 = false;
        goto L14
    }
}
