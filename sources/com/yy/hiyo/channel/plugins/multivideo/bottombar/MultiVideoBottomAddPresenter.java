package com.yy.hiyo.channel.plugins.multivideo.bottombar;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.s7;
import com.yy.appbase.unifyconfig.config.t7;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.radio.mask.ChannelMode;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.bottom.MultiVideoBottomPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.hiyo.channel.plugins.multivideo.light.LightPanelPresenter;
import com.yy.mediaservice.d0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.ExpressionClassify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoBottomAddPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements j1 {

    @NotNull
    private static final a l = null;

    @SuppressLint({"colorParseUsage"})
    private static final int m = 0;
    private boolean h;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.mask.a i;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.e j;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.light.d k;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ MultiVideoBottomAddPresenter a;

        b(MultiVideoBottomAddPresenter r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r2, boolean r3) {
            ChannelPageContext r4 = (ChannelPageContext) this.a.getMvpContext();
            if (r4 == null) goto L7;
            MultiVideoBottomPresenter r5 = (MultiVideoBottomPresenter) r4.getPresenter(MultiVideoBottomPresenter.class);
            if (r5 == null) goto L7;
            r5.Dj(false);
        L7:
            ChannelPageContext r6 = (ChannelPageContext) this.a.getMvpContext();
            if (r6 == null) goto L12;
            IPublicScreenModulePresenter r7 = (IPublicScreenModulePresenter) r6.getPresenter(IPublicScreenModulePresenter.class);
            if (r7 == null) goto L12;
            r7.zf(false);
        L12:
            ChannelPageContext r8 = (ChannelPageContext) this.a.getMvpContext();
            if (r8 == null) goto L18;
            PublicScreenDragBarPresenter r9 = (PublicScreenDragBarPresenter) r8.getPresenter(PublicScreenDragBarPresenter.class);
            if (r9 == null) goto L19;
            r9.setVisible(false);
            return;
        L19:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r3) {
            ChannelPageContext r4 = (ChannelPageContext) this.a.getMvpContext();
            if (r4 == null) goto L7;
            MultiVideoBottomPresenter r5 = (MultiVideoBottomPresenter) r4.getPresenter(MultiVideoBottomPresenter.class);
            if (r5 == null) goto L7;
            r5.Dj(true);
        L7:
            ChannelPageContext r6 = (ChannelPageContext) this.a.getMvpContext();
            if (r6 == null) goto L12;
            IPublicScreenModulePresenter r7 = (IPublicScreenModulePresenter) r6.getPresenter(IPublicScreenModulePresenter.class);
            if (r7 == null) goto L12;
            r7.zf(true);
        L12:
            ChannelPageContext r8 = (ChannelPageContext) this.a.getMvpContext();
            if (r8 == null) goto L18;
            PublicScreenDragBarPresenter r9 = (PublicScreenDragBarPresenter) r8.getPresenter(PublicScreenDragBarPresenter.class);
            if (r9 == null) goto L19;
            r9.setVisible(true);
            return;
        L19:
            return;
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ MultiVideoBottomAddPresenter a;

        c(MultiVideoBottomAddPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(MultiVideoBottomAddPresenter r0) {
            b(r0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final void b(MultiVideoBottomAddPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.isDestroyed() == true) goto L10;
            ChannelPageContext r2 = (ChannelPageContext) r1.getMvpContext();
            if (r2 == null) goto L11;
            MultiVideoBottomPresenter r3 = (MultiVideoBottomPresenter) r2.getPresenter(MultiVideoBottomPresenter.class);
            if (r3 == null) goto L12;
            r3.Fj();
            return;
        L12:
            return;
        L11:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r2, boolean r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ChannelPageContext r4 = (ChannelPageContext) this.a.getMvpContext();
            if (r4 == null) goto L10;
            MultiVideoBottomPresenter r5 = (MultiVideoBottomPresenter) r4.getPresenter(MultiVideoBottomPresenter.class);
            if (r5 == null) goto L10;
            r5.Dj(false);
        L10:
            ChannelPageContext r6 = (ChannelPageContext) this.a.getMvpContext();
            if (r6 == null) goto L15;
            IPublicScreenModulePresenter r7 = (IPublicScreenModulePresenter) r6.getPresenter(IPublicScreenModulePresenter.class);
            if (r7 == null) goto L15;
            r7.zf(false);
        L15:
            ChannelPageContext r8 = (ChannelPageContext) this.a.getMvpContext();
            if (r8 == null) goto L21;
            PublicScreenDragBarPresenter r9 = (PublicScreenDragBarPresenter) r8.getPresenter(PublicScreenDragBarPresenter.class);
            if (r9 == null) goto L22;
            r9.setVisible(false);
            return;
        L22:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r4) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ChannelPageContext r5 = (ChannelPageContext) this.a.getMvpContext();
            if (r5 == null) goto L10;
            MultiVideoBottomPresenter r6 = (MultiVideoBottomPresenter) r5.getPresenter(MultiVideoBottomPresenter.class);
            if (r6 == null) goto L10;
            r6.Dj(true);
        L10:
            ChannelPageContext r7 = (ChannelPageContext) this.a.getMvpContext();
            if (r7 == null) goto L15;
            IPublicScreenModulePresenter r8 = (IPublicScreenModulePresenter) r7.getPresenter(IPublicScreenModulePresenter.class);
            if (r8 == null) goto L15;
            r8.zf(true);
        L15:
            ChannelPageContext r9 = (ChannelPageContext) this.a.getMvpContext();
            if (r9 == null) goto L20;
            PublicScreenDragBarPresenter r10 = (PublicScreenDragBarPresenter) r9.getPresenter(PublicScreenDragBarPresenter.class);
            if (r10 == null) goto L20;
            r10.setVisible(true);
        L20:
            final MultiVideoBottomAddPresenter r11 = this.a;
            u.X(new e(r11), 200);
        }
    }

    static {
        l = new a(null);
        m = i.e("#80ffffff");
    }

    public MultiVideoBottomAddPresenter() {
    }

    public static /* synthetic */ void jf(MultiVideoBottomAddPresenter r0, Object r1) {
        sf(r0, r1);
    }

    public static /* synthetic */ void kf(MultiVideoBottomAddPresenter r0, com.yy.base.callback.a r1, Integer r2) {
        qf(r0, r1, r2);
    }

    private final SharedPreferences mf() {
        return com.yy.hiyo.voice.base.channelvoice.c.a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void pf(final com.yy.base.callback.a<Boolean> r3) {
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((ChannelPageContext) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new com.yy.hiyo.channel.plugins.multivideo.bottombar.c(this, r3));
    }

    private static final void qf(MultiVideoBottomAddPresenter r3, com.yy.base.callback.a r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("MultiVideoBottomAddPresenter", "getBeautyLevel level: " + r5 + ", isDestroy:" + r3.isDestroyed(), new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        if (r5.intValue() < 2) goto L5;
        return;
    L5:
        if (r3.isDestroyed() == true) goto L12;
        ((com.yy.hiyo.videoeffect.orangefilter.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class)).Vk(r5.intValue(), null);
        if (r4 == null) goto L9;
        r4.onResponse(Boolean.TRUE);
    L9:
        r3.h = true;
        return;
    }

    private final boolean rf() {
        return e0.i(getChannel().T2().H(com.yy.appbase.account.b.n()));
    }

    private static final void sf(MultiVideoBottomAddPresenter r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        com.yy.hiyo.channel.cbase.module.radio.mask.e r3 = r1.j;
        if (r3 == null) goto L6;
        r3.a((com.yy.hiyo.videoeffect.orangefilter.data.b) r2);
        return;
    }

    public final boolean lf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MULTIVIDEO_ENABLE_BUFFER_DEVICES_CONFIG);
        if ((r0 instanceof s7) == false) goto L28;
        s7 r1 = (s7) r0;
        t7 r2 = r1.b();
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == false) goto L12;
        return false;
    L12:
        t7 r4 = r1.b();
        if (r4 == null) goto L22;
        List<String> r5 = r4.a();
        if (r5 == null) goto L22;
        Iterator<T> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        String r7 = ((String) r6.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");
        String r8 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r8, "MODEL");
        String r9 = r8.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase()");
        if (r7.equals(r9) == false) goto L18;
        return true;
    L22:
        Iterator<T> r10 = s7.b.a().iterator();
    L24:
        if (r10.hasNext() == false) goto L28;
        String r11 = ((String) r10.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase()");
        String r12 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r12, "MODEL");
        String r13 = r12.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).toLowerCase()");
        if (r11.equals(r13) == false) goto L24;
        return true;
    L7:
        if (r2.b() == true) goto L9;
        r3 = true;
    L28:
        return false;
    }

    public final void nf() {
        ((LightPanelPresenter) getPresenter(LightPanelPresenter.class)).nf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().T2().Q6(this);
        ((d0) ServiceManagerProxy.getService(d0.class)).ld();
        this.h = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r5) {
        if (getChannel().T2().W8() == true) goto L5;
    L39:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r6 = this.j;
        if (r6 == null) goto L52;
        r6.k(-1);
        return;
    L52:
        return;
    L5:
        if (rf() == false) goto L39;
        ChannelPageContext r7 = (ChannelPageContext) getMvpContext();
        boolean r1 = true;
        if (r7 == null) goto L13;
        MultiVideoSeatPresenter r8 = (MultiVideoSeatPresenter) r7.getPresenter(MultiVideoSeatPresenter.class);
        if (r8 == null) goto L13;
        if (r8.mh() != true) goto L13;
        boolean r9 = true;
    L14:
        if (r9 == false) goto L16;
        return;
    L16:
        int r10 = mf().getInt("mask_id", -1);
        if (r10 == (-1)) goto L50;
        com.yy.hiyo.channel.cbase.module.radio.mask.e r0 = this.j;
        if (r0 == null) goto L23;
        List<Object> r2 = r0.h();
        if (r2 == null) goto L23;
        List r3 = r.U0(r2);
    L24:
        if (r3 != null) goto L26;
    L29:
        if (r1 == true) goto L51;
        Iterator r4 = r3.iterator();
    L32:
        if (r4.hasNext() == false) goto L53;
        final Object r11 = r4.next();
        if ((r11 instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L32;
        if (((com.yy.hiyo.videoeffect.orangefilter.data.b) r11).c() != r10) goto L32;
        u.X(new d(this, r11), 600);
        return;
    L53:
        return;
    L51:
        return;
    L26:
        if (r3.isEmpty() == true) goto L29;
        r1 = false;
    L23:
        r3 = null;
        goto L24
    L50:
        return;
    L13:
        r9 = false;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tf() {
        if (this.k != null) goto L5;
        this.k = new com.yy.hiyo.channel.plugins.multivideo.light.d(((ChannelPageContext) getMvpContext()).getContext());
    L5:
        com.yy.hiyo.channel.plugins.multivideo.light.d r1 = this.k;
        if (r1 == null) goto L8;
        r1.lc(ef(), new b(this));
    L8:
        LightPanelPresenter r2 = (LightPanelPresenter) getPresenter(LightPanelPresenter.class);
        com.yy.hiyo.channel.plugins.multivideo.light.d r3 = this.k;
        Intrinsics.e(r3);
        r2.qf(r3);
        ((LightPanelPresenter) getPresenter(LightPanelPresenter.class)).rf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uf() {
        if (this.h == true) goto L6;
        pf(null);
    L6:
        if (this.i != null) goto L8;
        this.i = new com.yy.hiyo.channel.plugins.multivideo.mask.a(((ChannelPageContext) getMvpContext()).getContext());
    L8:
        com.yy.hiyo.channel.plugins.multivideo.mask.a r0 = this.i;
        if (r0 == null) goto L12;
        r0.lc(ef(), new c(this));
    L12:
        if (this.j != null) goto L14;
        this.j = new com.yy.hiyo.channel.cbase.module.radio.mask.e(ChannelMode.MULTIVIDEO_MODE);
    L14:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r1 = this.j;
        if (r1 == null) goto L17;
        com.yy.hiyo.channel.plugins.multivideo.mask.a r2 = this.i;
        Intrinsics.e(r2);
        r1.n(r2);
    L17:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r3 = this.j;
        if (r3 == null) goto L21;
        r3.o(ExpressionClassify.ClassifyMultiplayerVideo.getValue());
        return;
    }

    public final void vf() {
        m.l("MultiVideoBottomAddPresenter", "startLightEffect", new Object[0]);
        com.yy.hiyo.channel.base.service.e0 r1 = getChannel();
        if (r1 == null) goto L10;
        x r2 = r1.i3();
        if (r2 == null) goto L11;
        String r3 = r2.j;
        if (r3 == null) goto L12;
        m.l("MultiVideoBottomAddPresenter", "lightEffect:" + r3, new Object[0]);
        ((LightPanelPresenter) getPresenter(LightPanelPresenter.class)).mf(r3);
        return;
    L12:
        return;
    L11:
        return;
    }
}
