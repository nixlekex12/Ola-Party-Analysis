package com.yy.hiyo.channel.component.channelswipe;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import biz.PluginType;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChannelSwipeAdConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.x1;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.cbase.AbsChannelDrawerWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.view.BeautyFuzzyView;
import com.yy.hiyo.channel.cbase.view.VerticalSlidingLayout;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.main.enter.p;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.mediaservice.c0;
import com.yy.mediaservice.x;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelSwipeManager {

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private WeakReference<VerticalSlidingLayout> a;

    @Nullable
    private String b;

    @Nullable
    private WeakReference<ChannelSwipePresenter> c;

    @Nullable
    private WeakReference<BeautyFuzzyView> d;

    @Nullable
    private WeakReference<BeautyFuzzyView> e;

    @Nullable
    private WeakReference<com.yy.hiyo.mvp.base.h> f;
    private int g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final t i;

    @NotNull
    private final AbsChannelDrawerWindow.c j;
    private boolean k;

    @NotNull
    private final m l;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ WeakReference<RecycleImageView> b;

        a(String r1, WeakReference<RecycleImageView> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.d("FTChannelChannelSwipeManager", "blurImage load error url: " + this.a, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r2) {
            if (r2 == null) goto L7;
            RecycleImageView r0 = this.b.get();
            if (r0 == null) goto L8;
            r0.setImageBitmap(r2);
            return;
        L8:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class b implements EnterParam.d {
        final /* synthetic */ ChannelSwipeManager a;

        b(ChannelSwipeManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r4, @Nullable String r5) {
            if (r4 == ECode.ONLY_ARROW_MEMBER_ENTER.getValue()) goto L13;
            if (r4 == ECode.LOCKED.getValue()) goto L13;
            if (r4 == ECode.PRIVATE.getValue()) goto L13;
            if (r4 == ECode.PASSWORD_ERROR.getValue()) goto L13;
            if (r4 == ECode.KICK_OFF_FROZE.getValue()) goto L13;
            return;
        L13:
            if (ChannelSwipeManager.d(this.a).r() == false) goto L15;
            int r6 = 2;
        L16:
            boolean r1 = true;
            if (ChannelSwipeManager.d(this.a).r() == false) goto L22;
            if (ChannelSwipeManager.d(this.a).q() != null) goto L25;
        L24:
            r1 = false;
        L25:
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "进房错误 canScroll = " + r1, new Object[0]);
            WeakReference r7 = ChannelSwipeManager.h(this.a);
            if (r7 == null) goto L38;
            VerticalSlidingLayout r8 = (VerticalSlidingLayout) r7.get();
            if (r8 == null) goto L39;
            PagerAdapter r9 = r8.getAdapter();
            if (r9 == null) goto L40;
            ChannelSwipeManager r0 = this.a;
            if (r1 == true) goto L34;
            return;
        L34:
            if (r9.getCount() <= r6) goto L42;
            ChannelSwipeManager.i(r0, r6);
            return;
        L42:
            return;
        L40:
            return;
        L39:
            return;
        L38:
            return;
        L22:
            if (ChannelSwipeManager.d(this.a).m() == null) goto L24;
        L15:
            r6 = 0;
            goto L16
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ChannelSwipeManager a;
        final /* synthetic */ ChannelWindow b;

        c(ChannelSwipeManager r1, ChannelWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append("onPageScrollStateChanged state:");
            r0.append(r6);
            r0.append(", item:");
            WeakReference r1 = ChannelSwipeManager.h(this.a);
            Integer r2 = null;
            if (r1 == null) goto L7;
            VerticalSlidingLayout r3 = (VerticalSlidingLayout) r1.get();
            if (r3 == null) goto L7;
            Integer r4 = Integer.valueOf(r3.getCurrentItem());
        L8:
            r0.append(r4);
            boolean r5 = false;
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", r0.toString(), new Object[0]);
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L12;
            com.yy.base.logger.m.d("FTChannelChannelSwipeManager", "onPageScrollStateChanged net error return!", new Object[0]);
            return;
        L12:
            boolean r7 = true;
            if (r6 == 0) goto L30;
            if (r6 != 1) goto L16;
            ChannelSwipeManager.k(this.a, true);
            return;
        L16:
            if (r6 != 2) goto L48;
            WeakReference r8 = ChannelSwipeManager.h(this.a);
            if (r8 == null) goto L25;
            VerticalSlidingLayout r9 = (VerticalSlidingLayout) r8.get();
            if (r9 == null) goto L25;
            if (r9.getCurrentItem() != 1) goto L25;
        L26:
            if (r7 == false) goto L28;
            ChannelSwipeManager.f(this.a).a();
        L28:
            ChannelSwipeManager.k(this.a, false);
            return;
        L25:
            r7 = false;
            goto L26
        L48:
            return;
        L30:
            ChannelSwipeManager.k(this.a, false);
            StringBuilder r10 = new StringBuilder();
            r10.append("SCROLL_STATE_IDLE curItem = ");
            WeakReference r11 = ChannelSwipeManager.h(this.a);
            if (r11 == null) goto L35;
            VerticalSlidingLayout r12 = (VerticalSlidingLayout) r11.get();
            if (r12 == null) goto L35;
            r2 = Integer.valueOf(r12.getCurrentItem());
        L35:
            r10.append(r2);
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", r10.toString(), new Object[0]);
            WeakReference r13 = ChannelSwipeManager.h(this.a);
            if (r13 == null) goto L42;
            VerticalSlidingLayout r14 = (VerticalSlidingLayout) r13.get();
            if (r14 == null) goto L42;
            if (r14.getCurrentItem() != 1) goto L42;
            r5 = true;
        L42:
            if (r5 == true) goto L47;
            this.b.Cc(ChannelSwipeManager.g(this.a));
            return;
        L47:
            return;
        L7:
            r4 = null;
            goto L8
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r4, float r5, int r6) {
            if (ChannelSwipeManager.e(this.a) == true) goto L5;
            return;
        L5:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L25;
            Context r7 = null;
            if (r4 != 0) goto L9;
            com.yy.appbase.recommend.bean.c r8 = ChannelSwipeManager.d(this.a).m();
            m r1 = ChannelSwipeManager.f(this.a);
            WeakReference r2 = ChannelSwipeManager.h(this.a);
            if (r2 == null) goto L22;
            VerticalSlidingLayout r3 = (VerticalSlidingLayout) r2.get();
            if (r3 == null) goto L22;
            r7 = r3.getContext();
        L22:
            r1.b(r8, r7);
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onscroll 0", new Object[0]);
            return;
        L9:
            if (r4 != 1) goto L27;
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onscroll 1", new Object[0]);
            com.yy.appbase.recommend.bean.c r9 = ChannelSwipeManager.d(this.a).q();
            m r10 = ChannelSwipeManager.f(this.a);
            WeakReference r0 = ChannelSwipeManager.h(this.a);
            if (r0 == null) goto L16;
            VerticalSlidingLayout r11 = (VerticalSlidingLayout) r0.get();
            if (r11 == null) goto L16;
            r7 = r11.getContext();
        L16:
            r10.b(r9, r7);
            return;
        L27:
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L5;
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onPageSelected position:" + r6, new Object[0]);
            ChannelSwipeManager.l(this.a, -1);
            ChannelSwipeManager.i(this.a, r6);
            return;
        L5:
            com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onPageSelected position:" + r6 + ", isNetworkAvailable:false", new Object[0]);
            ChannelSwipeManager r0 = this.a;
            if (r6 != 1) goto L9;
            r6 = -1;
        L9:
            ChannelSwipeManager.l(r0, r6);
            ToastUtils.l(com.yy.base.g.b, R.string.check_network_and_retry);
        }
    }

    public ChannelSwipeManager() {
        this.g = -1;
        this.h = kotlin.k.b(ChannelSwipeManager$channelSwipeModel$2.INSTANCE);
        this.i = new com.yy.hiyo.channel.component.channelswipe.a(this);
        this.j = new com.yy.hiyo.channel.component.channelswipe.b(this);
        this.l = new m();
    }

    private final void B(int r5) {
        if (r5 != 0) goto L5;
    L10:
        com.yy.base.logger.m.d("FTChannelChannelSwipeManager", "onNetworkStateChanged error: " + r5, new Object[0]);
        return;
    L5:
        if (r5 == 5) goto L10;
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onNetworkStateChanged: " + r5, new Object[0]);
        int r6 = this.g;
        if (r6 < 0) goto L12;
        this.g = -1;
        C(r6);
        return;
    }

    private final void C(int r2) {
        if (r2 != 0) goto L4;
        com.yy.appbase.recommend.bean.c r3 = w().m();
        boolean r0 = false;
    L8:
        D(r3, r0);
        return;
    L4:
        if (r2 != 2) goto L10;
        r3 = w().q();
        r0 = true;
        goto L8
    }

    private final void D(final com.yy.appbase.recommend.bean.c r5, final boolean r6) {
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onPageSelected is swipe to next = " + r6, new Object[0]);
        if (r5 != null) goto L10;
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "onPageSelected target channel isEmpty", new Object[0]);
        WeakReference<VerticalSlidingLayout> r7 = this.a;
        if (r7 == null) goto L16;
        VerticalSlidingLayout r8 = r7.get();
        if (r8 == null) goto L17;
        r8.setCanSetLimitArea(false);
        return;
    L17:
        return;
    L16:
        return;
    L10:
        J();
        if (n(r5) == true) goto L14;
        E(r5, r6);
        return;
    L14:
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "try load ad", new Object[0]);
        com.yy.hiyo.channel.ad.a.f(com.yy.hiyo.channel.ad.a.d(), new ChannelSwipeManager$prepareSwipeChannel$1(this, r5, r6), new ChannelSwipeManager$prepareSwipeChannel$2(this, r5, r6));
    }

    private final void E(com.yy.appbase.recommend.bean.c r17, boolean r18) {
        c0 r0 = ((x) ServiceManagerProxy.getService(x.class)).Y8(r17.getId(), false);
        if (r0 == null) goto L5;
        r0.a();
    L5:
        WeakReference<ChannelSwipePresenter> r1 = this.c;
        if (r1 == null) goto L12;
        ChannelSwipePresenter r2 = r1.get();
        if (r2 == null) goto L12;
        if (r2.A() == true) goto L12;
        boolean r3 = true;
    L14:
        if ((r17 instanceof y0) == false) goto L29;
        WeakReference<ChannelSwipePresenter> r4 = this.c;
        if (r4 == null) goto L20;
        ChannelSwipePresenter r5 = r4.get();
        if (r5 == null) goto L20;
        r5.s();
    L20:
        String r6 = r17.getId();
        String r7 = q(((y0) r17).f());
        String r8 = r17.getMiddlewareInfo();
        int r9 = r17.getRadioRtc();
        long r10 = r17.getOwnerUid();
        String r11 = r17.getOwnerNick();
        String r12 = r17.getOwnerAvatar();
        String r13 = r17.getToken();
        if (r13 != null) goto L23;
        String r14 = "";
    L24:
        String r15 = r14;
        s(r6, r7, r3, r8, r9, r10, r11, r12, r15, String.valueOf(r17.getTabCatId()), r18);
        com.yy.hiyo.channel.cbase.channelhiido.f r16 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        String r19 = this.b;
        String r20 = r17.getId();
        if (r18 == false) goto L27;
        r16.x(r19, r20);
    L43:
        w().n(r18);
        return;
    L27:
        r16.w(r19, r20);
        goto L43
    L23:
        r14 = r13;
        goto L24
    L29:
        if (r17.getPluginType() != PluginType.PT_MULTIVIDEO.getValue()) goto L38;
        if (r18 == false) goto L32;
        int r21 = 1;
    L33:
        String r22 = r17.getId();
        String r23 = r17.getToken();
        if (r23 != null) goto L36;
        String r24 = "";
    L37:
        int r25 = r21;
        String r26 = r24;
        t(r22, r25, r3, r26, String.valueOf(r17.getTabCatId()));
        goto L43
    L36:
        r24 = r23;
        goto L37
    L32:
        r21 = 2;
        goto L33
    L38:
        v(r17.getId(), q(r17.getChannelAvatar()), r17.getPluginType());
        com.yy.appbase.recommend.bean.c r27 = w().T0();
        if (r27 == null) goto L41;
        String r28 = r27.getId();
    L42:
        F(r18, r28, r17.getId());
        goto L43
    L41:
        r28 = null;
    L12:
        r3 = false;
        goto L14
    }

    private final void F(boolean r3, String r4, String r5) {
        g.a r0 = g.a;
        r0.d(r0.a() + 1);
        RoomTrack.INSTANCE.channelSwipe(r3, r4, r5, r0.a());
    }

    private final void J() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L10;
        x r1 = (x) ServiceManagerProxy.getService(x.class);
        String r2 = r0.e();
        Intrinsics.checkNotNullExpressionValue(r2, "it.channelId");
        com.yy.mediaservice.room.a r3 = x.a.a(r1, r2, false, 2, null);
        if (r3 == null) goto L11;
        com.yy.mediaservice.d r4 = r3.t();
        if (r4 == null) goto L12;
        r4.stop();
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void K(BeautyFuzzyView r4) {
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "updateCurrFuzzyView", new Object[0]);
        com.yy.appbase.recommend.bean.c r0 = w().T0();
        if ((r0 instanceof y0) == false) goto L5;
        y0 r1 = (y0) r0;
    L6:
        if (r1 == null) goto L10;
        String r2 = x(r1);
        if (r2 == null) goto L11;
        m(r4.getFuzzyView(), q(r2));
    L11:
        r4.c0();
        return;
    L10:
        r4.getFuzzyView().setImageResource(p.c());
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void a(ChannelSwipeManager r0, BeautyFuzzyView r1, BeautyFuzzyView r2, BeautyFuzzyView r3) {
        z(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(int r0, ChannelSwipeManager r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void c(ChannelSwipeManager r0, y r1) {
        y(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.callback.i d(ChannelSwipeManager r0) {
        return r0.w();
    }

    public static final /* synthetic */ boolean e(ChannelSwipeManager r0) {
        return r0.k;
    }

    public static final /* synthetic */ m f(ChannelSwipeManager r0) {
        return r0.l;
    }

    public static final /* synthetic */ AbsChannelDrawerWindow.c g(ChannelSwipeManager r0) {
        return r0.j;
    }

    public static final /* synthetic */ WeakReference h(ChannelSwipeManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ void i(ChannelSwipeManager r0, int r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void j(ChannelSwipeManager r0, com.yy.appbase.recommend.bean.c r1, boolean r2) {
        r0.E(r1, r2);
    }

    public static final /* synthetic */ void k(ChannelSwipeManager r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void l(ChannelSwipeManager r0, int r1) {
        r0.g = r1;
    }

    private final void m(RecycleImageView r6, String r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "blurImage start :" + r7, new Object[0]);
        int r0 = a1.f().m() / 2;
        com.yy.base.imageloader.g.t0(r6.getContext(), r7, new a(r7, new WeakReference(r6))).I(true).y(r0, r0).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.e(), new com.yy.base.imageloader.transform.a(20)}).m();
    }

    private final boolean n(com.yy.appbase.recommend.bean.c r6) {
        if (r6.getPluginType() == PluginType.PT_RADIO.getValue()) goto L6;
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "not plugin radio, do not show swipe room ad", new Object[0]);
        return false;
    L6:
        com.yy.hiyo.channel.ad.a r7 = com.yy.hiyo.channel.ad.a.a;
        r7.e();
        int r8 = r7.c();
        int r0 = ChannelSwipeAdConfig.Companion.b();
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "swipeCount = " + r8 + ", triggerLimit = " + r0, new Object[0]);
        if (r8 < r0) goto L10;
        return true;
    L10:
        return false;
    }

    private static final void p(int r1, ChannelSwipeManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != 1) goto L9;
        WeakReference<VerticalSlidingLayout> r3 = r2.a;
        if (r3 == null) goto L15;
        VerticalSlidingLayout r4 = r3.get();
        if (r4 == null) goto L16;
        r4.D();
        return;
    L16:
        return;
    L15:
        return;
    L9:
        WeakReference<VerticalSlidingLayout> r5 = r2.a;
        if (r5 == null) goto L18;
        VerticalSlidingLayout r6 = r5.get();
        if (r6 == null) goto L19;
        r6.F();
        return;
    L19:
        return;
    }

    private final String q(String r5) {
        if (kotlin.text.h.U(r5, "?x-oss-process=image", false, 2, null) == false) goto L5;
        return r5;
    L5:
        return r5 + x1.u();
    }

    private final void s(String r12, String r13, boolean r14, String r15, int r16, long r17, String r19, String r20, String r21, String r22, boolean r23) {
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        if ((w().s() instanceof g) == false) goto L5;
        String r2 = "chat";
    L6:
        EnterParam r4 = EnterParam.obtain(r12, 24);
        r4.setExtra("live_cover_url", r13);
        r4.setExtra("middle_ware_info", r15);
        r4.setExtra("pluginType", 14);
        r4.setExtra("key_radio_rtc", Integer.valueOf(r16));
        r4.setExtra("key_radio_owner_uid", Long.valueOf(r17));
        r4.setExtra("key_radio_owner_nick", r19);
        r4.setExtra("key_radio_owner_avatar", r20);
        r4.setExtra("key_swipe_room_type", r2);
        r4.setExtra("from_recommend_info", h1.b.a(r21));
        j1 r5 = new j1();
        r5.X(r22);
        Unit r6 = Unit.a;
        r4.setExtra("ROOM_LIST_EVENT", r5);
        r4.swipeEnd = r14;
        if (Intrinsics.c(r2, "chat") == false) goto L9;
        r4.callBack = u();
    L9:
        r4.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "1", null, 4, null);
        r1.obj = r4;
        v.r().v(r1);
        if (Intrinsics.c(r2, "chat") == false) goto L17;
        com.yy.appbase.recommend.bean.c r3 = w().T0();
        if (r3 == null) goto L14;
        String r7 = r3.getId();
    L15:
        F(r23, r7, r12);
        return;
    L14:
        r7 = null;
        goto L15
    L17:
        return;
    L5:
        r2 = "live";
        goto L6
    }

    private final void t(String r11, int r12, boolean r13, String r14, String r15) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        if ((w().s() instanceof g) == false) goto L5;
        String r1 = "chat";
    L6:
        EnterParam r3 = EnterParam.obtain(r11, 24);
        HashMap<String, Object> r4 = r3.extra;
        Intrinsics.checkNotNullExpressionValue(r4, "extra");
        r4.put("multivideo_swipe_type", Integer.valueOf(r12));
        HashMap<String, Object> r5 = r3.extra;
        Intrinsics.checkNotNullExpressionValue(r5, "extra");
        r5.put("pluginType", 15);
        HashMap<String, Object> r6 = r3.extra;
        Intrinsics.checkNotNullExpressionValue(r6, "extra");
        r6.put("key_swipe_room_type", r1);
        r3.setExtra("from_recommend_info", h1.b.a(r14));
        j1 r16 = new j1();
        r16.X(r15);
        Unit r17 = Unit.a;
        r3.setExtra("ROOM_LIST_EVENT", r16);
        r3.swipeEnd = r13;
        if (Intrinsics.c(r1, "chat") == false) goto L9;
        r3.callBack = u();
    L9:
        r3.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "1", null, 4, null);
        r0.obj = r3;
        v.r().v(r0);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.k(r11);
        if (Intrinsics.c(r1, "chat") == false) goto L21;
        boolean r18 = true;
        if (r12 == 1) goto L15;
        r18 = false;
    L15:
        com.yy.appbase.recommend.bean.c r19 = w().T0();
        if (r19 == null) goto L18;
        String r110 = r19.getId();
    L19:
        F(r18, r110, r11);
        return;
    L18:
        r110 = null;
        goto L19
    L21:
        return;
    L5:
        r1 = "multivideo";
        goto L6
    }

    private final EnterParam.d u() {
        return new b(this);
    }

    private final void v(String r8, String r9, int r10) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r11 = EnterParam.obtain(r8, 24);
        r11.setExtra("live_cover_url", r9);
        r11.setExtra("pluginType", Integer.valueOf(r10));
        r11.setExtra("key_swipe_room_type", "chat");
        r11.callBack = u();
        r11.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "1", null, 4, null);
        r0.obj = r11;
        v.r().v(r0);
    }

    private final com.yy.hiyo.channel.base.callback.i w() {
        Object r0 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelSwipeModel>(...)");
        return (com.yy.hiyo.channel.base.callback.i) r0;
    }

    private final String x(com.yy.appbase.recommend.bean.c r4) {
        if ((r4 instanceof y0) == false) goto L7;
        y0 r0 = (y0) r4;
        if (CommonExtensionsKt.k(r0.f()) == false) goto L7;
        return r0.f();
    L7:
        if (r4 == null) goto L9;
        String r1 = r4.getOwnerAvatar();
    L11:
        if (CommonExtensionsKt.k(r1) == false) goto L16;
        if (r4 != null) goto L14;
        return null;
    L14:
        return r4.getOwnerAvatar();
    L16:
        return null;
    L9:
        r1 = null;
        goto L11
    }

    private static final void y(ChannelSwipeManager r2, y r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.a != com.yy.framework.core.e.p) goto L8;
        Object r4 = r3.b;
        if ((r4 instanceof Integer) == false) goto L9;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        r2.B(((Integer) r4).intValue());
        return;
    L9:
        return;
    }

    private static final void z(ChannelSwipeManager r1, BeautyFuzzyView r2, BeautyFuzzyView r3, BeautyFuzzyView r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        if (r4 == null) goto L6;
        r1.M(r2, r4);
    L6:
        if (r3 == null) goto L9;
        r1.K(r3);
        return;
    }

    public final void A(@NotNull String r2, @NotNull ChannelSwipePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "presenter");
        this.b = r2;
        this.c = new WeakReference(r3);
        z.i().p(com.yy.framework.core.e.p, this.i);
    }

    public final void G(float r2, float r3, float r4, float r5) {
        WeakReference<VerticalSlidingLayout> r0 = this.a;
        if (r0 == null) goto L8;
        VerticalSlidingLayout r1 = r0.get();
        if (r1 == null) goto L9;
        r1.R(r2, r3, r4, r5);
        return;
    L9:
        return;
    }

    public final void H(@NotNull ChannelWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "channelWindow");
        if (r3.getSlidingLayout() == null) goto L5;
        this.a = new WeakReference(r3.getSlidingLayout());
    L5:
        WeakReference<VerticalSlidingLayout> r0 = this.a;
        if (r0 == null) goto L11;
        VerticalSlidingLayout r1 = r0.get();
        if (r1 == null) goto L12;
        r1.setOnPageChangeListener(new c(this, r3));
        return;
    L12:
        return;
    }

    public final void I(boolean r2) {
        WeakReference<VerticalSlidingLayout> r0 = this.a;
        if (r0 == null) goto L8;
        VerticalSlidingLayout r1 = r0.get();
        if (r1 == null) goto L9;
        r1.setScrollable(r2);
        return;
    L9:
        return;
    }

    public final void L() {
        WeakReference<BeautyFuzzyView> r0 = this.d;
        RecycleImageView r1 = null;
        if (r0 != null) goto L5;
    L13:
        WeakReference<BeautyFuzzyView> r2 = this.e;
        if (r2 != null) goto L16;
        return;
    L16:
        if (r2.get() == null) goto L25;
        String r3 = x(w().q());
        if (r3 == null) goto L26;
        BeautyFuzzyView r4 = r2.get();
        if (r4 == null) goto L22;
        r1 = r4.getFuzzyView();
    L22:
        m(r1, q(r3));
        return;
    L26:
        return;
    L25:
        return;
    L5:
        if (r0.get() == null) goto L13;
        String r5 = x(w().m());
        if (r5 == null) goto L13;
        BeautyFuzzyView r6 = r0.get();
        if (r6 == null) goto L11;
        RecycleImageView r7 = r6.getFuzzyView();
    L12:
        m(r7, q(r5));
        goto L13
    L11:
        r7 = null;
        goto L12
    }

    public final void M(@NotNull BeautyFuzzyView r6, @NotNull BeautyFuzzyView r7) {
        Intrinsics.checkNotNullParameter(r6, "preFuzzyView");
        Intrinsics.checkNotNullParameter(r7, "nextFuzzyView");
        this.d = new WeakReference(r6);
        this.e = new WeakReference(r7);
        com.yy.appbase.recommend.bean.c r0 = w().m();
        if (r0 == null) goto L8;
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "updateFuzzyView preChannel:" + r0.getId(), new Object[0]);
        String r1 = x(r0);
        RecycleImageView r8 = r6.getFuzzyView();
        if (r1 == null) goto L7;
        m(r8, q(r1));
        goto L8
    L7:
        com.yy.base.imageloader.g.P(r8, p.c());
    L8:
        com.yy.appbase.recommend.bean.c r9 = w().q();
        if (r9 == null) goto L15;
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "updateFuzzyView nextChannel:" + r9.getId(), new Object[0]);
        String r10 = x(r9);
        if (r10 == null) goto L13;
        m(r7.getFuzzyView(), q(r10));
        return;
    L13:
        com.yy.base.imageloader.g.P(r7.getFuzzyView(), p.c());
        return;
    }

    public final void N(@Nullable com.yy.hiyo.mvp.base.h r2) {
        if (r2 == null) goto L5;
        this.f = new WeakReference(r2);
        return;
    }

    public final void o(final int r4) {
        u.X(new com.yy.hiyo.channel.component.channelswipe.c(r4, this), 500);
    }

    public final void r() {
        String r0 = this.b;
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r1 == null) goto L5;
        String r2 = r1.e();
    L7:
        if (Intrinsics.c(r0, r2) == false) goto L9;
        com.yy.hiyo.channel.ad.a.a.h();
    L9:
        WeakReference<VerticalSlidingLayout> r3 = this.a;
        if (r3 == null) goto L14;
        VerticalSlidingLayout r4 = r3.get();
        if (r4 == null) goto L14;
        r4.setOnPageChangeListener(null);
    L14:
        z.i().t(com.yy.framework.core.e.p, this.i);
        return;
    L5:
        r2 = null;
        goto L7
    }
}
