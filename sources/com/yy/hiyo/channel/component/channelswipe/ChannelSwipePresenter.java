package com.yy.hiyo.channel.component.channelswipe;

import android.view.LayoutInflater;
import android.view.View;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.squareup.wire.AndroidMessage;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d0;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.callback.n;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.module.radio.IRadioLiveEndPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.view.BeautyFuzzyView;
import com.yy.hiyo.channel.cbase.view.VerticalSlidingLayout;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.IRadioPluginPresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetRoomTabItemsReq;
import net.ihago.room.api.rrec.GetRoomTabItemsRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelSwipePresenter implements j1 {

    @NotNull
    public static final a n = null;
    private static boolean o;

    @Nullable
    private com.yy.hiyo.channel.cbase.publicscreen.callback.k a;

    @NotNull
    private volatile int[] b;

    @Nullable
    private ChannelSwipeManager c;

    @Nullable
    private WeakReference<ChannelWindow> d;

    @Nullable
    private WeakReference<com.yy.hiyo.mvp.base.h> f;

    @Nullable
    private Runnable g;

    @Nullable
    private com.yy.hiyo.channel.base.callback.i.b h;

    @Nullable
    private Function0<Unit> i;
    private boolean j;
    private com.yy.hiyo.channel.base.service.j k;

    @NotNull
    private final kotlin.j l;

    @Nullable
    private Runnable m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRoomTabItemsRes> {
        final /* synthetic */ ChannelSwipePresenter g;
        final /* synthetic */ int h;

        b(ChannelSwipePresenter r1, int r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomTabItemsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("ChannelSwipePresenter", "checkChannelLiveStatus onError, reason=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomTabItemsRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomTabItemsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L7;
            List<RoomTabItem> r0 = r3.channels;
            Intrinsics.checkNotNullExpressionValue(r0, "res.channels");
            if ((!r0.isEmpty()) == false) goto L7;
            com.yy.hiyo.channel.base.callback.i r5 = ChannelSwipePresenter.f(this.g);
            int r7 = this.h;
            List<RoomTabItem> r8 = r3.channels;
            Intrinsics.checkNotNullExpressionValue(r8, "res.channels");
            r5.j(r7, r8);
            return;
        L7:
            com.yy.base.logger.m.d("ChannelSwipePresenter", "checkChannelLiveStatus onError, msg=" + r6 + ", code=" + r4, new Object[0]);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ View a;
        final /* synthetic */ SVGAImageView b;

        c(View r1, SVGAImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            View r3 = this.a;
            Intrinsics.checkNotNullExpressionValue(r3, "guideView");
            com.yy.weight.extensions.k.Y(r3);
            this.b.A();
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.callback.i.b {
        final /* synthetic */ ChannelSwipePresenter a;

        d(ChannelSwipePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.i.b
        public void a() {
            ChannelSwipeManager r0 = ChannelSwipePresenter.h(this.a);
            if (r0 == null) goto L6;
            r0.L();
            return;
        }
    }

    public static final class e implements com.yy.hiyo.channel.cbase.publicscreen.callback.k {
        final /* synthetic */ ChannelSwipePresenter a;
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        e(ChannelSwipePresenter r1, com.yy.hiyo.mvp.base.h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.k
        public void a(@NotNull int[] r7) {
            Intrinsics.checkNotNullParameter(r7, "location");
            boolean r2 = true;
            if (r7.length == 2) goto L5;
            ChannelSwipePresenter.j(this.a, new int[]{-1, -1});
        L14:
            if (r2 == false) goto L19;
            ChannelSwipePresenter.k(this.a, r7, this.b);
            return;
        L19:
            return;
        L5:
            int r0 = r7.length;
            int r3 = 0;
        L6:
            if (r3 >= r0) goto L11;
            if (r7[r3] != ChannelSwipePresenter.g(this.a)[r3]) goto L12;
            r3 = r3 + 1;
        L12:
            if (r2 == false) goto L14;
            ChannelSwipePresenter.j(this.a, r7);
            goto L14
        L11:
            r2 = false;
            goto L12
        }
    }

    public static final class f implements Runnable {
        final /* synthetic */ com.yy.hiyo.mvp.base.h a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        f(com.yy.hiyo.mvp.base.h r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isDestroy() == false) goto L7;
            this.b.invoke(Boolean.FALSE);
            return;
        L7:
            if (this.a.Eb(IPublicScreenModulePresenter.class) == false) goto L9;
            this.b.invoke(Boolean.TRUE);
            return;
        L9:
            u.X(this, 1000);
        }
    }

    static {
        n = new a(null);
    }

    public ChannelSwipePresenter() {
        this.b = new int[2];
        this.l = kotlin.k.b(ChannelSwipePresenter$channelSwipeModel$2.INSTANCE);
    }

    private final boolean B() {
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        com.yy.hiyo.channel.base.service.j r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("channel");
        r0 = null;
    L5:
        int r2 = r0.R2().yf().mode;
        com.yy.hiyo.channel.base.service.j r3 = this.k;
        if (r3 != null) goto L8;
        Intrinsics.x("channel");
    L9:
        EnterParam r4 = r1.v();
        if (r4 != null) goto L12;
        return false;
    L12:
        int r5 = r4.entry;
        String r6 = (String) r4.getExtra("key_swipe_room_type", "");
        if (r2 != PluginType.PT_RADIO.getValue()) goto L31;
        if (r5 == 24) goto L16;
    L20:
        boolean r7 = false;
    L21:
        Object r8 = r4.getExtra("from_radio_video", Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r8, "enterParam.getExtra(Ente….FROM_RADIO_VIDEO, false)");
        if (((Boolean) r8).booleanValue() == false) goto L24;
    L28:
        return true;
    L24:
        if (r5 == 186) goto L28;
        if (r5 == 61) goto L28;
        if (r7 == true) goto L28;
        return false;
    L16:
        if (Intrinsics.c(r6, "live") == false) goto L18;
    L19:
        r7 = true;
        goto L21
    L18:
        if (Intrinsics.c(r6, "chat") == false) goto L20;
    L31:
        if (r2 != PluginType.PT_MULTIVIDEO.getValue()) goto L48;
        if (r5 == 24) goto L34;
    L38:
        boolean r9 = false;
    L39:
        if (r9 == true) goto L45;
        Integer r10 = (Integer) r4.getExtra("pluginType", 0);
        if (r10 != null) goto L44;
        return false;
    L44:
        if (r10.intValue() == 15) goto L45;
        return false;
    L45:
        return true;
    L34:
        if (Intrinsics.c(r6, "multivideo") == false) goto L36;
    L37:
        r9 = true;
        goto L39
    L36:
        if (Intrinsics.c(r6, "chat") == false) goto L38;
    L48:
        return ChannelDefine.p(r2);
    L8:
        r1 = r3;
        goto L9
    }

    private final void E(ChannelWindow r3, final String r4, final boolean r5, final int r6) {
        VerticalSlidingLayout r1 = null;
        if ((r3 instanceof ChannelWindow) == true) goto L6;
        r3 = null;
    L6:
        if (r3 == null) goto L8;
        r1 = r3.getSlidingLayout();
    L8:
        d0.b(r3, r1, new ChannelSwipePresenter$onWindowAttach$1(this, r4, r5, r6));
    }

    private final void G(int[] r4, com.yy.hiyo.mvp.base.h r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length != 2) goto L22;
        if (r5 == null) goto L9;
        IPublicScreenModulePresenter r6 = (IPublicScreenModulePresenter) r5.getPresenter(IPublicScreenModulePresenter.class);
        if (r6 == null) goto L9;
        View r7 = r6.kf();
    L10:
        if (r7 == null) goto L23;
        ChannelSwipeManager r0 = this.c;
        if (r0 == null) goto L24;
        float r8 = r7.getMeasuredWidth();
        float r9 = r4[1];
        WeakReference<ChannelWindow> r1 = this.d;
        if (r1 == null) goto L18;
        ChannelWindow r2 = r1.get();
        if (r2 == null) goto L18;
        float r3 = r2.getMeasuredHeight();
    L19:
        r0.G(0.0f, r8, r9, r3);
        return;
    L18:
        r3 = 0.0f - w0.d(50.0f);
        goto L19
    L24:
        return;
    L23:
        return;
    L9:
        r7 = null;
        goto L10
    }

    private final void I(com.yy.hiyo.mvp.base.h r2, Function1<? super Boolean, Unit> r3) {
        u.X(new f(r2, r3), 1000);
    }

    public static /* synthetic */ void a(ChannelSwipePresenter r0) {
        y(r0);
    }

    public static /* synthetic */ void b(ChannelWindow r0, View r1, ChannelSwipePresenter r2, View r3) {
        o(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(ChannelWindow r0, View r1) {
        p(r0, r1);
    }

    public static final /* synthetic */ void d(ChannelSwipePresenter r0) {
        r0.n();
    }

    public static final /* synthetic */ void e(ChannelSwipePresenter r0) {
        r0.q();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.callback.i f(ChannelSwipePresenter r0) {
        return r0.v();
    }

    public static final /* synthetic */ int[] g(ChannelSwipePresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ ChannelSwipeManager h(ChannelSwipePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ void i(ChannelSwipePresenter r0, ChannelWindow r1, String r2, boolean r3, int r4) {
        r0.x(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void j(ChannelSwipePresenter r0, int[] r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void k(ChannelSwipePresenter r0, int[] r1, com.yy.hiyo.mvp.base.h r2) {
        r0.G(r1, r2);
    }

    private final void l(int r3) {
        List<String> r0 = v().g(r3);
        if (r0.isEmpty() == false) goto L6;
        com.yy.base.logger.m.l("ChannelSwipePresenter", "checkChannelLiveStatus curList isEmpty or size == 1", new Object[0]);
        return;
    L6:
        GetRoomTabItemsReq r1 = new GetRoomTabItemsReq.Builder().channel_ids(r0).build();
        b r2 = new b(this, r3);
        if (r.o().v() == false) goto L9;
        r.o().M(r1, r2);
    L10:
        u.X(this.g, 60000);
        return;
    L9:
        r.o().H(r1, r2);
        goto L10
    }

    private final void m() {
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        if (r0 != null) goto L6;
        Intrinsics.x("channel");
        r0 = null;
    L6:
        if (ChannelDefine.p(r0.R2().yf().mode) == false) goto L11;
        int r1 = d1.l("key_enter_swipe_chatroom_times", 0);
        if (r1 >= 3) goto L12;
        d1.w("key_enter_swipe_chatroom_times", r1 + 1);
        return;
    L12:
        return;
    }

    private final void n() {
        if ((v().s() instanceof g) == true) goto L5;
        return;
    L5:
        int r0 = d1.l("key_channel_swipe_guide_showed_times", 0);
        if (o == false) goto L8;
        return;
    L8:
        if (r0 < 2) goto L10;
        return;
    L10:
        if (w() == false) goto L34;
        WeakReference<ChannelWindow> r2 = this.d;
        if (r2 == null) goto L18;
        ChannelWindow r3 = r2.get();
        if (r3 == null) goto L18;
        VerticalSlidingLayout r4 = r3.getSlidingLayout();
        if (r4 == null) goto L18;
        Boolean r5 = Boolean.valueOf(r4.A());
    L20:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L35;
        com.yy.hiyo.channel.base.service.j r6 = this.k;
        if (r6 != null) goto L25;
        Intrinsics.x("channel");
        r6 = null;
    L25:
        if (r6.R2().yf().mode == 400) goto L36;
        WeakReference<ChannelWindow> r7 = this.d;
        if (r7 == null) goto L37;
        final ChannelWindow r8 = r7.get();
        if (r8 == null) goto L38;
        final View r9 = LayoutInflater.from(r8.getContext()).inflate(R.layout.layout_channel_swipe_guide, null);
        Intrinsics.checkNotNullExpressionValue(r9, "guideView");
        com.yy.weight.extensions.k.E(r9);
        r9.setOnClickListener(new com.yy.hiyo.channel.component.channelswipe.e(r8, r9, this));
        SVGAImageView r10 = (SVGAImageView) r9.findViewById(R.id.svga_view);
        DyResLoader r11 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.channel.base.h.k;
        Intrinsics.checkNotNullExpressionValue(r12, "slide_up_guide");
        r11.k(r10, r12, new c(r9, r10));
        r8.getBaseLayer().addView(r9);
        d1.w("key_channel_swipe_guide_showed_times", r0 + 1);
        o = true;
        Runnable r1 = new com.yy.hiyo.channel.component.channelswipe.f(r8, r9);
        this.m = r1;
        u.X(r1, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return;
    L38:
        return;
    L37:
        return;
    L36:
        return;
    L35:
        return;
    L18:
        r5 = null;
        goto L20
    }

    private static final void o(ChannelWindow r0, View r1, ChannelSwipePresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$window");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r0.getBaseLayer().removeView(r1);
        r2.u();
    }

    private static final void p(ChannelWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$window");
        r1.getBaseLayer().removeView(r2);
    }

    private final void q() {
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("channel");
        r0 = null;
    L5:
        boolean r1 = r0.T2().Fa(com.yy.appbase.account.b.n());
        if (w() == false) goto L9;
        if (r1 == true) goto L9;
        boolean r2 = true;
    L10:
        F(r2);
        return;
    L9:
        r2 = false;
        goto L10
    }

    private final void u() {
        Runnable r0 = this.m;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.m = null;
        return;
    }

    private final com.yy.hiyo.channel.base.callback.i v() {
        Object r0 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelSwipeModel>(...)");
        return (com.yy.hiyo.channel.base.callback.i) r0;
    }

    private final boolean w() {
        com.yy.appbase.recommend.bean.c r0 = v().q();
        com.yy.appbase.recommend.bean.c r1 = v().m();
        if (r0 != null) goto L7;
        if (r1 != null) goto L7;
        return false;
    L7:
        return true;
    }

    private final void x(ChannelWindow r12, final String r13, boolean r14, final int r15) {
        com.yy.hiyo.channel.base.service.j r3 = null;
        if (r14 == true) goto L5;
    L12:
        m();
        z();
        com.yy.base.logger.m.l("ChannelSwipePresenter", "initChannelSlidingLayout channelId = " + r13, new Object[0]);
        if (this.c != null) goto L64;
        ChannelSwipeManager r16 = new ChannelSwipeManager();
        this.c = r16;
        r16.A(r13, this);
        ChannelSwipeManager r17 = this.c;
        if (r17 == null) goto L21;
        WeakReference<com.yy.hiyo.mvp.base.h> r0 = this.f;
        if (r0 == null) goto L19;
        com.yy.hiyo.mvp.base.h r1 = r0.get();
    L20:
        r17.N(r1);
        goto L21
    L19:
        r1 = null;
    L21:
        com.yy.hiyo.channel.base.service.j r18 = this.k;
        if (r18 != null) goto L24;
        Intrinsics.x("channel");
        r18 = null;
    L24:
        EnterParam r19 = r18.v();
        if (r19 == null) goto L29;
        com.yy.hiyo.channel.base.c r110 = r19.gameInfo;
        if (r110 == null) goto L29;
        final String r111 = r110.a;
    L30:
        if (r111 != null) goto L32;
        r111 = "";
    L32:
        com.yy.hiyo.channel.base.callback.i.a.b(v(), r13, r15, r111, false, 8, null);
        ChannelSwipeManager r2 = this.c;
        if (r2 == null) goto L35;
        r2.H(r12);
    L35:
        ChannelSwipeManager r4 = this.c;
        if (r4 == null) goto L38;
        BeautyFuzzyView r5 = r12.getPreFuzzyView();
        Intrinsics.checkNotNullExpressionValue(r5, "channelWindow.preFuzzyView");
        BeautyFuzzyView r112 = r12.getNextFuzzyView();
        Intrinsics.checkNotNullExpressionValue(r112, "channelWindow.nextFuzzyView");
        r4.M(r5, r112);
    L38:
        q();
        if (v().s() != null) goto L42;
        return;
    L42:
        if ((v().s() instanceof h) == true) goto L46;
        if ((v().s() instanceof i) == true) goto L46;
    L56:
        if ((v().s() instanceof g) == false) goto L64;
        Function0<Unit> r113 = new ChannelSwipePresenter$initChannelSlidingLayout$3(this, r13, r15, r111);
        this.i = r113;
        v().c(r113);
        com.yy.hiyo.channel.base.service.j r114 = this.k;
        if (r114 != null) goto L60;
        Intrinsics.x("channel");
    L61:
        r3.T2().o2(this);
        if (r15 == 24) goto L64;
        g.a.d(0);
        goto L64
    L60:
        r3 = r114;
    L46:
        if (w() == false) goto L56;
        if (this.g != null) goto L51;
        this.g = new com.yy.hiyo.channel.component.channelswipe.d(this);
    L51:
        if (v().l(System.currentTimeMillis()) == false) goto L53;
        Runnable r115 = this.g;
        long r6 = 500;
    L54:
        u.X(r115, r6);
        this.h = new d(this);
        com.yy.hiyo.channel.base.callback.i r116 = v();
        com.yy.hiyo.channel.base.callback.i.b r7 = this.h;
        Intrinsics.e(r7);
        r116.d(r7);
        goto L56
    L53:
        r115 = this.g;
        r6 = 60000;
    L29:
        r111 = null;
    L64:
        n();
        return;
    L5:
        if (r() == true) goto L12;
        StringBuilder r117 = new StringBuilder();
        r117.append("initChannelSlidingLayout not support pluginType = ");
        com.yy.hiyo.channel.base.service.j r118 = this.k;
        if (r118 != null) goto L9;
        Intrinsics.x("channel");
    L10:
        r117.append(r3.R2().yf().mode);
        com.yy.base.logger.m.b("ChannelSwipePresenter", r117.toString(), new Object[0]);
        return;
    L9:
        r3 = r118;
        goto L10
    }

    private static final void y(ChannelSwipePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l(r1.v().f());
    }

    private final void z() {
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        com.yy.hiyo.channel.base.service.j r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("channel");
        r0 = null;
    L5:
        int r2 = r0.R2().yf().mode;
        com.yy.hiyo.channel.base.service.j r3 = this.k;
        if (r3 != null) goto L8;
        Intrinsics.x("channel");
    L9:
        EnterParam r4 = r1.v();
        if (r4 != null) goto L12;
        return;
    L12:
        int r5 = r4.entry;
        String r6 = (String) r4.getExtra("key_swipe_room_type", "");
        Object r7 = r4.getExtra("from_radio_video", Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r7, "enterParam.getExtra(Ente….FROM_RADIO_VIDEO, false)");
        boolean r8 = true;
        if (((Boolean) r7).booleanValue() == false) goto L15;
    L25:
        boolean r9 = true;
    L26:
        if (r5 != 24) goto L28;
        r8 = Intrinsics.c(r6, "multivideo");
    L35:
        if (r9 == false) goto L38;
        com.yy.hiyo.channel.base.callback.i r10 = v();
        n r11 = new h();
    L37:
        r10.a(r11);
        return;
    L38:
        r10 = v();
        if (r8 == false) goto L41;
        r11 = new i();
        goto L37
    L41:
        r11 = new g();
        goto L37
    L28:
        Integer r12 = (Integer) r4.getExtra("pluginType", 0);
        if (r12 != null) goto L32;
    L34:
        r8 = false;
        goto L35
    L32:
        if (r12.intValue() != 15) goto L34;
    L15:
        if (r5 == 186) goto L19;
        if (r5 == 61) goto L19;
    L20:
        if (r5 == 24) goto L22;
    L24:
        r9 = false;
        goto L26
    L22:
        if (Intrinsics.c(r6, "live") == false) goto L24;
    L19:
        if (r2 == 14) goto L25;
    L8:
        r1 = r3;
        goto L9
    }

    public final boolean A() {
        StringBuilder r3 = new StringBuilder();
        r3.append("isContentViewVisible: ");
        r3.append(!this.j);
        com.yy.base.logger.m.l("ChannelSwipePresenter", r3.toString(), new Object[0]);
        WeakReference<com.yy.hiyo.mvp.base.h> r4 = this.f;
        if (r4 == null) goto L46;
        com.yy.hiyo.mvp.base.h r5 = r4.get();
        if (r5 == null) goto L46;
        Boolean r6 = Boolean.valueOf(r5.Eb(IRadioPluginPresenter.class));
        if (r6.booleanValue() == true) goto L9;
    L11:
        boolean r8 = false;
    L12:
        IMultiVideoPresenter r9 = null;
        if (r8 == true) goto L16;
        r6 = null;
    L16:
        if (r6 == null) goto L18;
        r6.booleanValue();
        IRadioPluginPresenter r2 = (IRadioPluginPresenter) r5.getPresenter(IRadioPluginPresenter.class);
    L19:
        Boolean r7 = Boolean.valueOf(r5.Eb(IMultiVideoPresenter.class));
        if (r7.booleanValue() == true) goto L22;
    L24:
        boolean r10 = false;
    L25:
        if (r10 == true) goto L28;
        r7 = null;
    L28:
        if (r7 == null) goto L30;
        r7.booleanValue();
        r9 = (IMultiVideoPresenter) r5.getPresenter(IMultiVideoPresenter.class);
    L30:
        if (r2 != null) goto L35;
        if (r9 != null) goto L35;
        com.yy.base.logger.m.l("ChannelSwipePresenter", "no have RadioPresenter or MultiVideoPresenter", new Object[0]);
        if (this.j == false) goto L53;
    L48:
        return false;
    L53:
        return true;
    L35:
        if (r2 != null) goto L37;
        if (r9 != null) goto L52;
        return true;
    L52:
        return r9.yf();
    L37:
        if (r2.uf() == false) goto L39;
        return true;
    L39:
        if (r5.Eb(IRadioLiveEndPresenter.class) == false) goto L48;
        if (((IRadioLiveEndPresenter) r5.getPresenter(IRadioLiveEndPresenter.class)).jf() == false) goto L48;
        return true;
    L22:
        if (r5.isDestroy() == true) goto L24;
        r10 = true;
        goto L25
    L18:
        r2 = null;
        goto L19
    L9:
        if (r5.isDestroy() == true) goto L11;
        r8 = true;
    L46:
        if (this.j == true) goto L48;
        return true;
    }

    public final void C() {
        Runnable r0 = this.g;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        com.yy.hiyo.channel.base.service.j r1 = null;
        this.g = null;
        this.h = null;
        this.a = null;
        ChannelSwipeManager r2 = this.c;
        if (r2 == null) goto L8;
        r2.r();
    L8:
        this.c = null;
        this.i = null;
        u();
        com.yy.hiyo.channel.base.service.j r3 = this.k;
        if (r3 != null) goto L11;
        Intrinsics.x("channel");
    L12:
        r1.T2().Q6(this);
        return;
    L11:
        r1 = r3;
        goto L12
    }

    public final void D(@NotNull ChannelWindow r2, @NotNull String r3, boolean r4, int r5, boolean r6, @NotNull com.yy.hiyo.channel.base.service.j r7) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "channel");
        this.d = new WeakReference(r2);
        this.j = r6;
        this.k = r7;
        E(r2, r3, r4, r5);
    }

    public final void F(boolean r3) {
        ChannelSwipeManager r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (w() == false) goto L8;
        if (r3 == false) goto L8;
        boolean r4 = true;
    L9:
        r0.I(r4);
        return;
    L8:
        r4 = false;
        goto L9
    }

    public final void H(@NotNull final com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = new e(this, r3);
        ChannelSwipeManager r0 = this.c;
        if (r0 == null) goto L5;
        r0.N(r3);
    L5:
        this.f = new WeakReference(r3);
        final com.yy.hiyo.channel.cbase.publicscreen.callback.k r1 = this.a;
        if (r1 == null) goto L9;
        I(r3, new ChannelSwipePresenter$updateSwipeListener$2$1(r3, r1));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r1) {
        q();
    }

    public final boolean r() {
        VerticalSlidingLayout r1 = null;
        if (B() == false) goto L12;
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        if (r0 != null) goto L8;
        Intrinsics.x("channel");
        r0 = null;
    L8:
        if (Intrinsics.c(r0.R2().yf().getId(), "yangyangxiaochu") == true) goto L12;
        return true;
    L12:
        WeakReference<ChannelWindow> r2 = this.d;
        if (r2 == null) goto L18;
        ChannelWindow r3 = r2.get();
        if (r3 == null) goto L18;
        r1 = r3.getSlidingLayout();
    L18:
        if (r1 == null) goto L21;
        r1.setScrollable(false);
    L21:
        return false;
    }

    public final void s() {
        WeakReference<com.yy.hiyo.mvp.base.h> r1 = this.f;
        if (r1 == null) goto L21;
        com.yy.hiyo.mvp.base.h r2 = r1.get();
        if (r2 == null) goto L22;
        Boolean r3 = Boolean.valueOf(r2.Eb(IRadioPluginPresenter.class));
        if (r3.booleanValue() == true) goto L9;
    L11:
        boolean r4 = false;
    L12:
        IRadioPluginPresenter r5 = null;
        if (r4 == true) goto L16;
        r3 = null;
    L16:
        if (r3 == null) goto L18;
        r3.booleanValue();
        r5 = (IRadioPluginPresenter) r2.getPresenter(IRadioPluginPresenter.class);
    L18:
        if (r5 == null) goto L23;
        r5.tf();
        return;
    L23:
        return;
    L9:
        if (r2.isDestroy() == true) goto L11;
        r4 = true;
        goto L12
    L22:
        return;
    }

    public final void t(int r2) {
        ChannelSwipeManager r0 = this.c;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }
}
