package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoView {

    @NotNull
    public static final a q = null;

    @NotNull
    private Context a;

    @Nullable
    private ViewGroup b;

    @NotNull
    private YYFrameLayout c;

    @NotNull
    private YYFrameLayout d;

    @NotNull
    private YYFrameLayout e;

    @NotNull
    private x f;

    @NotNull
    private YYRecyclerView g;

    @NotNull
    private c h;

    @Nullable
    private w i;

    @Nullable
    private List<com.yy.hiyo.voice.base.bean.i> j;

    @Nullable
    private YYRecyclerView k;

    @Nullable
    private a0 l;

    @NotNull
    private t m;

    @NotNull
    private r n;

    @NotNull
    private final List<com.yy.hiyo.voice.base.bean.d> o;
    private boolean p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public MultiVideoView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        this.a = r3;
        this.c = new YYFrameLayout(this.a);
        this.d = new YYFrameLayout(this.a);
        this.e = new YYFrameLayout(this.a);
        this.f = new x(this.a);
        this.g = new YYRecyclerView(this.a, "multivideo");
        this.h = new c();
        this.m = new t(this.a);
        this.n = new r(this.a);
        this.o = new ArrayList();
    }

    private final void C(final List<com.yy.hiyo.voice.base.bean.d> r2) {
        final Runnable r0 = new c0(this, r2);
        if (this.g.isComputingLayout() == false) goto L5;
        this.g.post(r0);
        return;
    L5:
        com.yy.weight.extensions.k.w(this, new MultiVideoView$setAudioAdapterData$1(r0));
    }

    private static final void D(MultiVideoView r10, List r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$audioSeats");
        c r12 = r10.h;
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        com.yy.hiyo.voice.base.bean.d r1 = (com.yy.hiyo.voice.base.bean.d) r13.next();
        r0.add(new com.yy.hiyo.channel.plugins.multivideo.d(r1.c(), r1.b(), false, 4, null));
        goto L4
    L6:
        r12.setData(r0);
    }

    private static final void I(MultiVideoView r10, List r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$audioSeats");
        if (r10.p == false) goto L11;
        a0 r12 = r10.l;
        if (r12 == null) goto L14;
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        com.yy.hiyo.voice.base.bean.d r1 = (com.yy.hiyo.voice.base.bean.d) r13.next();
        r0.add(new com.yy.hiyo.channel.plugins.multivideo.d(r1.c(), r1.b(), false, 4, null));
        goto L8
    L10:
        r12.setData(r0);
        return;
    L14:
        return;
    L11:
        r10.C(r11);
    }

    private static final void L(MultiVideoView r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$micStatus");
        r1.f.uc(r2);
        r1.h.x(r2);
    }

    private static final void O(MultiVideoView r1, Map r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$newVolumeDate");
        r1.f.wc(r2);
        r1.h.y(r2);
    }

    public static /* synthetic */ void a(MultiVideoView r0, Map r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void b(MultiVideoView r0, List r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void c(MultiVideoView r0, List r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void d(MultiVideoView r0, ArrayList r1) {
        L(r0, r1);
    }

    public static final /* synthetic */ FrameLayout.LayoutParams e(MultiVideoView r0) {
        return r0.r();
    }

    public static final /* synthetic */ c f(MultiVideoView r0) {
        return r0.h;
    }

    public static final /* synthetic */ YYRecyclerView g(MultiVideoView r0) {
        return r0.g;
    }

    public static final /* synthetic */ r h(MultiVideoView r0) {
        return r0.n;
    }

    public static final /* synthetic */ t i(MultiVideoView r0) {
        return r0.m;
    }

    public static final /* synthetic */ ViewGroup j(MultiVideoView r0) {
        return r0.b;
    }

    public static final /* synthetic */ YYFrameLayout k(MultiVideoView r0) {
        return r0.d;
    }

    public static final /* synthetic */ YYFrameLayout l(MultiVideoView r0) {
        return r0.e;
    }

    public static final /* synthetic */ YYFrameLayout m(MultiVideoView r0) {
        return r0.c;
    }

    public static final /* synthetic */ x n(MultiVideoView r0) {
        return r0.f;
    }

    public static final /* synthetic */ w o(MultiVideoView r0) {
        return r0.i;
    }

    private final FrameLayout.LayoutParams r() {
        ViewGroup.LayoutParams r0 = this.g.getLayoutParams();
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L5;
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
    L7:
        if (r1 == null) goto L9;
        r1.width = w0.d(34);
        r1.height = -2;
    L10:
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        if (r2.isTranslucent() == false) goto L13;
        int r3 = w0.d(61) + r2.getStatusBarHeight(com.yy.base.g.b);
    L14:
        r1.topMargin = r3;
        r1.rightMargin = w0.d(10);
        r1.gravity = 8388613;
        return r1;
    L13:
        r3 = w0.d(61);
        goto L14
    L9:
        r1 = new FrameLayout.LayoutParams(w0.d(34), -2);
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    public final void A(@NotNull FrameLayout r2, @Nullable final ViewGroup r3, @Nullable com.yy.hiyo.voice.base.channelvoice.b r4, @NotNull List<com.yy.hiyo.voice.base.bean.i> r5) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r5, "showingPositions");
        w r0 = new w(r4);
        this.i = r0;
        this.j = r5;
        this.b = r2;
        this.f.lc(r0);
        com.yy.weight.extensions.k.w(this, new MultiVideoView$init$1(this, r3));
    }

    public final void B(boolean r10, @NotNull List<com.yy.hiyo.voice.base.bean.d> r11, @NotNull List<com.yy.hiyo.voice.base.bean.d> r12) {
        Intrinsics.checkNotNullParameter(r11, "videoSeats");
        Intrinsics.checkNotNullParameter(r12, "audioSeats");
        com.yy.base.logger.m.l("MultiVideoView", "minimized " + r10 + ", audioSeats[" + r12.size() + ']', new Object[0]);
        this.p = r10;
        this.f.mc(r10);
        if (r10 == false) goto L12;
        a0 r13 = this.l;
        if (r13 == null) goto L46;
        ArrayList r14 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r15 = r12.iterator();
    L8:
        if (r15.hasNext() == false) goto L10;
        com.yy.hiyo.voice.base.bean.d r0 = (com.yy.hiyo.voice.base.bean.d) r15.next();
        r14.add(new com.yy.hiyo.channel.plugins.multivideo.d(r0.c(), r0.b(), false, 4, null));
        goto L8
    L10:
        r13.setData(r14);
        return;
    L46:
        return;
    L12:
        if (Intrinsics.c(this.c.getParent(), this.b) == true) goto L48;
        YYRecyclerView r16 = this.k;
        if (r16 != null) goto L16;
    L26:
        C(r12);
        YYFrameLayout r17 = this.c;
        if (r17.getParent() != null) goto L29;
    L37:
        ViewGroup r18 = this.b;
        if (r18 == null) goto L49;
        r18.addView(this.c, 0, new FrameLayout.LayoutParams(-1, -1));
        return;
    L49:
        return;
    L29:
        if ((r17.getParent() instanceof ViewGroup) == false) goto L37;
        ViewParent r19 = r17.getParent();     // Catch: Exception -> L32
        Intrinsics.f(r19, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L32
        ((ViewGroup) r19).removeView(r17);     // Catch: Exception -> L32
    L32:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L37;
        throw e;
    L16:
        if (r16.getParent() == null) goto L26;
        if ((r16.getParent() instanceof ViewGroup) == false) goto L26;
        ViewParent r2 = r16.getParent();     // Catch: Exception -> L21
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L21
        ((ViewGroup) r2).removeView(r16);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L26;
        throw e;
    }

    public final void E(@NotNull final x7 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.w(this, new MultiVideoView$showLightEffect$1(this, r2));
    }

    public final void F(final long r4, @NotNull final com.yy.hiyo.voice.base.bean.i r6) {
        Intrinsics.checkNotNullParameter(r6, "video");
        com.yy.base.logger.m.l("MultiVideoView", "showLoading " + r4, new Object[0]);
        com.yy.weight.extensions.k.w(this, new MultiVideoView$showLoading$1(this, r4, r6));
    }

    public final void G() {
        com.yy.weight.extensions.k.w(this, new MultiVideoView$showUserInfoOnMic$1(this));
    }

    public final void H(@NotNull final List<com.yy.hiyo.voice.base.bean.d> r4) {
        Intrinsics.checkNotNullParameter(r4, "audioSeats");
        com.yy.base.logger.m.l("MultiVideoView", "updateAudioSeatStatus " + r4, new Object[0]);
        this.o.clear();
        this.o.addAll(r4);
        this.g.post(new b0(this, r4));
    }

    public final void J(@NotNull final ArrayList<com.yy.hiyo.voice.base.bean.i> r2) {
        Intrinsics.checkNotNullParameter(r2, "videoLayoutParams");
        com.yy.weight.extensions.k.w(this, new MultiVideoView$updateLoadingViewSize$1(this, r2));
    }

    public final void K(@NotNull final ArrayList<MicStatusBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "micStatus");
        final Runnable r0 = new e0(this, r2);
        if (this.g.isComputingLayout() == false) goto L5;
        this.g.post(r0);
        return;
    L5:
        com.yy.weight.extensions.k.w(this, new MultiVideoView$updateMultiMicStatus$1(r0));
    }

    public final void M(@NotNull final com.yy.hiyo.voice.base.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, "micInfo");
        com.yy.weight.extensions.k.w(this, new MultiVideoView$updatePreviewViewStatus$1(r2, this));
    }

    public final void N(@NotNull final Map<Long, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "newVolumeDate");
        final Runnable r0 = new d0(this, r2);
        if (this.g.isComputingLayout() == false) goto L5;
        this.g.post(r0);
        return;
    L5:
        com.yy.weight.extensions.k.w(this, new MultiVideoView$updateUserSpeaking$1(r0));
    }

    public final void P(@NotNull final ArrayList<com.yy.hiyo.voice.base.bean.i> r2) {
        Intrinsics.checkNotNullParameter(r2, "videoLayoutParams");
        com.yy.weight.extensions.k.w(this, new MultiVideoView$updateVideoSeatStatus$1(this, r2));
    }

    public final void p() {
        com.yy.weight.extensions.k.w(this, new MultiVideoView$closeLightEffect$1(this));
    }

    public final void q() {
        this.e.removeAllViews();
        this.d.removeAllViews();
        this.k = null;
        this.l = null;
        this.i = null;
    }

    @NotNull
    public final Context s() {
        return this.a;
    }

    @NotNull
    public final View t() {
        if (this.k != null) goto L5;
        this.k = new YYRecyclerView(this.a, "multivideo_mini");
        a0 r0 = new a0();
        this.l = r0;
        r0.setData(this.h.getData());
        YYRecyclerView r1 = this.k;
        Intrinsics.e(r1);
        r1.setLayoutManager(new LinearLayoutManager(this.a));
        YYRecyclerView r2 = this.k;
        Intrinsics.e(r2);
        r2.setAdapter(this.l);
    L5:
        YYRecyclerView r3 = this.k;
        Intrinsics.e(r3);
        return r3;
    }

    @Nullable
    public final ViewGroup u() {
        return this.b;
    }

    @NotNull
    public final ViewGroup v() {
        return this.d;
    }

    @NotNull
    public final ViewGroup w() {
        return this.e;
    }

    @NotNull
    public final ViewGroup x() {
        return this.c;
    }

    public final void y() {
        com.yy.weight.extensions.k.w(this, new MultiVideoView$hideAllLoading$1(this));
    }

    public final void z(final long r2) {
        com.yy.weight.extensions.k.w(this, new MultiVideoView$hideLoading$1(this, r2));
    }
}
