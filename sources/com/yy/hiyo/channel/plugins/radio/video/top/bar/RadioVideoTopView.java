package com.yy.hiyo.channel.plugins.radio.video.top.bar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.video.live.CatonType;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.ViewerInfo;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioVideoTopView extends YYRelativeLayout implements f, View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.video.top.bar.d a;

    @Nullable
    private RadioTopBarPresenter b;

    @Nullable
    private com.yy.hiyo.channel.component.topbar.a c;
    private int d;
    private YYImageView f;
    private YYTextView g;
    private YYFrameLayout h;

    @NotNull
    private Map<Integer, com.yy.hiyo.channel.plugins.radio.video.top.bar.a> i;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.f j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final c m;

    @NotNull
    private final b n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final d q;

    public static final class a extends RecyclerView.q {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            com.yy.hiyo.channel.cbase.channelhiido.f.a.q();
            return;
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.radio.video.live.a {
        final /* synthetic */ RadioVideoTopView a;

        b(RadioVideoTopView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.live.a
        public void a() {
            RadioTopBarPresenter r1 = RadioVideoTopView.c0(this.a);
            if (r1 == null) goto L7;
            RadioTopBarPresenter r2 = (RadioTopBarPresenter) r1.getPresenter(RadioTopBarPresenter.class);
            if (r2 == null) goto L7;
            r2.Og();
        L7:
            RadioTopBarPresenter r3 = RadioVideoTopView.c0(this.a);
            if (r3 == null) goto L12;
            RadioTopBarPresenter r0 = (RadioTopBarPresenter) r3.getPresenter(RadioTopBarPresenter.class);
            if (r0 == null) goto L12;
            r0.bh();
        L12:
            RadioVideoTopView.X(this.a).c.setVisibility(8);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.live.a
        public void b() {
            RadioTopBarPresenter r1 = RadioVideoTopView.c0(this.a);
            if (r1 == null) goto L7;
            RadioTopBarPresenter r2 = (RadioTopBarPresenter) r1.getPresenter(RadioTopBarPresenter.class);
            if (r2 == null) goto L7;
            r2.Og();
        L7:
            RadioTopBarPresenter r3 = RadioVideoTopView.c0(this.a);
            if (r3 == null) goto L12;
            RadioTopBarPresenter r0 = (RadioTopBarPresenter) r3.getPresenter(RadioTopBarPresenter.class);
            if (r0 == null) goto L12;
            r0.ah();
        L12:
            RadioVideoTopView.X(this.a).c.setVisibility(8);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.live.a
        public void c() {
            RadioVideoTopView.X(this.a).b.setVisibility(8);
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.radio.video.live.e {
        final /* synthetic */ RadioVideoTopView a;

        c(RadioVideoTopView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.live.e
        public void a() {
            RadioTopBarPresenter r0 = RadioVideoTopView.c0(this.a);
            if (r0 == null) goto L7;
            RadioTopBarPresenter r1 = (RadioTopBarPresenter) r0.getPresenter(RadioTopBarPresenter.class);
            if (r1 == null) goto L7;
            r1.dh();
        L7:
            RadioVideoTopView.X(this.a).c.setVisibility(8);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.live.e
        public void c() {
            RadioVideoTopView.X(this.a).c.setVisibility(8);
        }
    }

    public static final class d implements e {
        final /* synthetic */ RadioVideoTopView a;

        d(RadioVideoTopView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.top.bar.d
        public void a(long r2) {
            com.yy.hiyo.channel.plugins.radio.video.top.bar.d r0 = this.a.getListener();
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.video.top.bar.e
        public void b(@NotNull com.yy.hiyo.channel.plugins.radio.video.top.bar.a r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "cache");
            RadioVideoTopView.W(this.a, r3, r2);
            Integer r4 = Integer.valueOf(r3);
            RadioVideoTopView.b0(this.a).put(r4, r2);
        }
    }

    public RadioVideoTopView(@NotNull final Context r4, @Nullable com.yy.hiyo.channel.plugins.radio.video.top.bar.d r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.a = r5;
        this.i = new LinkedHashMap();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.f r7 = com.yy.hiyo.channel.plugins.radio.databinding.f.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…dioVideoBinding::inflate)");
        this.j = r7;
        this.k = kotlin.k.b(RadioVideoTopView$mViewerAdapter$2.INSTANCE);
        this.l = kotlin.k.b(RadioVideoTopView$mViewerData$2.INSTANCE);
        this.m = new c(this);
        this.n = new b(this);
        this.o = kotlin.k.b(new RadioVideoTopView$mHdGuideTopTipView$2(r4, this));
        this.p = kotlin.k.b(new RadioVideoTopView$mCatonTipView$2(r4, this));
        d r8 = new d(this);
        this.q = r8;
        h0();
        CharmRecyclerView r9 = r7.o;
        getMViewerAdapter().w(ViewerInfo.class, com.yy.hiyo.channel.plugins.radio.video.top.bar.c.d.a(r8));
        getMViewerAdapter().y(getMViewerData());
        r9.setAdapter(getMViewerAdapter());
        r9.addOnScrollListener(new a());
        YYFrameLayout r0 = null;
        if (e0.i() == false) goto L17;
        RecyclerView.m r10 = r9.getLayoutManager();
        if ((r10 instanceof LinearLayoutManager) == false) goto L12;
        LinearLayoutManager r11 = (LinearLayoutManager) r10;
    L13:
        if (r11 == null) goto L17;
        r11.setReverseLayout(true);
        goto L17
    L12:
        r11 = null;
    L17:
        if (this.g != null) goto L19;
        Intrinsics.x("tvOnline");
    L19:
        YYTextView r12 = this.g;
        if (r12 != null) goto L22;
        Intrinsics.x("tvOnline");
        r12 = null;
    L22:
        com.yy.weight.press.c.b(r12);
        if (this.h != null) goto L25;
        Intrinsics.x("lySetting");
    L25:
        YYFrameLayout r13 = this.h;
        if (r13 != null) goto L28;
        Intrinsics.x("lySetting");
    L29:
        com.yy.weight.press.c.b(r0);
        return;
    L28:
        r0 = r13;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r14 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.radio.databinding.f.b(r14, this);
        goto L7
    }

    public static /* synthetic */ void S(RadioVideoTopView r0) {
        t0(r0);
    }

    public static /* synthetic */ void T(RadioVideoTopView r0, List r1) {
        q0(r0, r1);
    }

    public static /* synthetic */ void U() {
        u0();
    }

    public static /* synthetic */ void V(com.yy.weight.bubble.g r0) {
        v0(r0);
    }

    public static final /* synthetic */ void W(RadioVideoTopView r0, int r1, com.yy.hiyo.channel.plugins.radio.video.top.bar.a r2) {
        r0.f0(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.databinding.f X(RadioVideoTopView r0) {
        return r0.j;
    }

    public static final /* synthetic */ b Y(RadioVideoTopView r0) {
        return r0.n;
    }

    public static final /* synthetic */ c Z(RadioVideoTopView r0) {
        return r0.m;
    }

    public static final /* synthetic */ Map b0(RadioVideoTopView r0) {
        return r0.i;
    }

    public static final /* synthetic */ RadioTopBarPresenter c0(RadioVideoTopView r0) {
        return r0.b;
    }

    private final void f0(int r20, com.yy.hiyo.channel.plugins.radio.video.top.bar.a r21) {
        if (this.i.isEmpty() == false) goto L5;
        return;
    L5:
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<Integer, com.yy.hiyo.channel.plugins.radio.video.top.bar.a>> r2 = this.i.entrySet().iterator();
        boolean r4 = false;
    L7:
        if (r2.hasNext() == false) goto L40;
        Map.Entry<Integer, com.yy.hiyo.channel.plugins.radio.video.top.bar.a> r5 = r2.next();
        com.yy.hiyo.channel.plugins.radio.databinding.g r6 = r5.getValue().b().get();
        if (r6 == null) goto L7;
        if (Intrinsics.c(r21.b().get(), r6) == true) goto L7;
        ViewerInfo r7 = null;
        Iterator<ViewerInfo> r9 = getMViewerData().iterator();
        int r11 = 0;
        int r12 = -1;
    L14:
        if (r9.hasNext() == false) goto L27;
        ViewerInfo r13 = r9.next();
        if (r11 >= 4) goto L27;
        if (r12 != (-1)) goto L25;
        Long r14 = r13.uid;
        long r15 = r5.getValue().a();
        if (r14 == null) goto L25;
        if (r14.longValue() != r15) goto L25;
        r12 = r11;
        r7 = r13;
    L25:
        r11 = r11 + 1;
    L27:
        if (r5.getKey().intValue() != r12) goto L28;
        r1.put(r5.getKey(), r5.getValue());
        goto L7
    L28:
        if (r12 >= 0) goto L30;
    L32:
        boolean r8 = false;
    L34:
        if (r8 == false) goto L37;
        if (r7 == null) goto L37;
        r1.put(Integer.valueOf(r12), r5.getValue());
        com.yy.hiyo.channel.plugins.radio.video.top.bar.c.a r10 = com.yy.hiyo.channel.plugins.radio.video.top.bar.c.d;
        Intrinsics.checkNotNullExpressionValue(r6, "vb");
        r10.c(r6, r7, r12);
    L38:
        r4 = true;
    L37:
        com.yy.hiyo.channel.plugins.radio.video.top.bar.c.a r16 = com.yy.hiyo.channel.plugins.radio.video.top.bar.c.d;
        Intrinsics.checkNotNullExpressionValue(r6, "vb");
        r16.b(r6);
        goto L38
    L30:
        if (r12 >= 3) goto L32;
        r8 = true;
        goto L34
    L40:
        if (r4 == false) goto L59;
        this.i = r1;
        return;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void g0() {
    L6:
        m.d("RadioVideoTopView", "notifyItemChanged error clearViewerData", new Object[0]);
        return;
    L3:
        if (this.j.o.isComputingLayout() == true) goto L10;
        getMViewerData().clear();     // Catch: Exception -> L6
        getMViewerAdapter().notifyDataSetChanged();     // Catch: Exception -> L6
        return;
    }

    private final com.yy.hiyo.channel.plugins.radio.video.live.d getMCatonTipView() {
        return (com.yy.hiyo.channel.plugins.radio.video.live.d) this.p.getValue();
    }

    private final com.yy.hiyo.channel.plugins.radio.video.live.h getMHdGuideTopTipView() {
        return (com.yy.hiyo.channel.plugins.radio.video.live.h) this.o.getValue();
    }

    private final me.drakeet.multitype.f getMViewerAdapter() {
        return (me.drakeet.multitype.f) this.k.getValue();
    }

    private final List<ViewerInfo> getMViewerData() {
        return (List) this.l.getValue();
    }

    public static /* synthetic */ ViewGroup j0(RadioVideoTopView r0, CatonType r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = CatonType.NETWORK;
    L6:
        return r0.i0(r1);
    }

    private final int k0(ViewerInfo r6) {
        if ((!getMViewerData().isEmpty()) == false) goto L14;
        int r1 = 0;
        Iterator<T> r0 = getMViewerData().iterator();
    L6:
        if (r0.hasNext() == false) goto L18;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L11;
        r.v();
    L11:
        if (Intrinsics.c(((ViewerInfo) r2).uid, r6.uid) == true) goto L12;
        r1 = r3;
        goto L6
    L12:
        return r1;
    L18:
        return -1;
    L14:
        return -1;
    }

    private final int m0(ViewerInfo r7) {
        if ((!getMViewerData().isEmpty()) == false) goto L14;
        int r1 = 0;
        Iterator<T> r0 = getMViewerData().iterator();
    L6:
        if (r0.hasNext() == false) goto L18;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L10;
        r.v();
    L10:
        Integer r4 = r7.contribution;
        Intrinsics.checkNotNullExpressionValue(r4, "info.contribution");
        int r5 = r4.intValue();
        Integer r6 = ((ViewerInfo) r2).contribution;
        Intrinsics.checkNotNullExpressionValue(r6, "it.contribution");
        if (r5 > r6.intValue()) goto L12;
        r1 = r3;
        goto L6
    L12:
        return r1;
    L18:
        return -1;
    L14:
        return -1;
    }

    private final void n0(List<ViewerInfo> r3) {
        androidx.recyclerview.widget.h.e r0 = androidx.recyclerview.widget.h.b(new k(getMViewerData(), r3));     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r0, "calculateDiff(ViewerDiff…lback(mViewerData, data))");     // Catch: Exception -> L6
        r0.c(getMViewerAdapter());     // Catch: Exception -> L6
        getMViewerData().clear();     // Catch: Exception -> L6
        if ((!r3.isEmpty()) == false) goto L11;
        getMViewerData().addAll(r3);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        m.d("RadioVideoTopView", "notifyItemChanged error: " + e, new Object[0]);
    }

    private final void o0(int r4, int r5) {
        if (r5 != r4) goto L7;
        getMViewerAdapter().notifyItemChanged(r4);     // Catch: Exception -> L4
        return;
    L7:
        if (r5 <= (-1)) goto L9;
        getMViewerAdapter().notifyItemRemoved(r5);     // Catch: Exception -> L4
    L9:
        getMViewerAdapter().notifyItemInserted(r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.d("RadioVideoTopView", "notifyItemChanged error: " + r4 + ", " + r5 + ", " + e, new Object[0]);
    }

    private final void p0(final List<ViewerInfo> r5) {
        if (this.j.o.isComputingLayout() == true) goto L5;
        n0(r5);
        return;
    L5:
        this.j.o.postDelayed(new g(this, r5), 100);
    }

    private static final void q0(RadioVideoTopView r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        r1.n0(r2);
    }

    private final void setSpaceWidth(int r2) {
        ViewGroup.LayoutParams r0 = this.j.n.getLayoutParams();
        if (r0 == null) goto L7;
        r0.width = w0.d(r2);
        return;
    }

    private static final void t0(RadioVideoTopView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.getMViewerData().clear();     // Catch: Exception -> L5
        r2.getMViewerAdapter().notifyDataSetChanged();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.d("RadioVideoTopView", "removeContributionViewer error2: " + e, new Object[0]);
    }

    private static final void u0() {
        d1.u("key_channel_new_background_guide", false);
    }

    private static final void v0(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$bubbleWindow");
        r1.dismiss();
    }

    private final void w0() {
        if ((this.d & 15) <= 0) goto L5;
        RecycleImageView r0 = this.j.g;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r0 = this.j.g;
        r1 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A1() {
        f.a.i(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A6() {
        f.a.g(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void D4(long r1) {
        f.a.D(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void E2(@Nullable String r1, int r2, long r3) {
        f.a.s(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void I5() {
        f.a.B(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void J4(boolean r1) {
        f.a.E(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void N1(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Oa(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Qb(@DrawableRes int r1) {
        f.a.j(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void T7() {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void V4(boolean r1, @Nullable String r2) {
        f.a.r(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Y9(boolean r1) {
        f.a.C(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void b2() {
    }

    public synchronized void d0(int r6, @NotNull List<ViewerInfo> r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);     // Catch: Throwable -> L31
        if ((!r7.isEmpty()) == false) goto L29;
        Iterator<T> r8 = r7.iterator();     // Catch: Throwable -> L31
    L6:
        if (r8.hasNext() == false) goto L29;
        ViewerInfo r0 = (ViewerInfo) r8.next();     // Catch: Throwable -> L31
        int r1 = -1;
        int r2 = k0(r0);     // Catch: Throwable -> L31
        if (r2 < 0) goto L12;
        getMViewerData().remove(r2);     // Catch: Throwable -> L31
        r1 = r2;
    L19:
        int r3 = m0(r0);     // Catch: Throwable -> L31
        if (r3 >= 0) goto L21;
        getMViewerData().add(r0);     // Catch: Throwable -> L31
        int r4 = getMViewerData().size() - 1;     // Catch: Throwable -> L31
        o0(r4, r1);     // Catch: Throwable -> L31
        if (e0.i() == false) goto L6;
        if (r4 <= 0) goto L6;
        this.j.o.scrollToPosition(0);     // Catch: Throwable -> L31
        goto L6
    L21:
        getMViewerData().add(r3, r0);     // Catch: Throwable -> L31
        o0(r3, r1);     // Catch: Throwable -> L31
        if (e0.i() == false) goto L6;
        this.j.o.scrollToPosition(r3);     // Catch: Throwable -> L31
        goto L6
    L12:
        if (getMViewerData().size() != r6) goto L19;
        Integer r5 = r0.contribution;     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r5, "it.contribution");     // Catch: Throwable -> L31
        int r9 = r5.intValue();     // Catch: Throwable -> L31
        int r10 = r6 - 1;     // Catch: Throwable -> L31
        Integer r11 = getMViewerData().get(r10).contribution;     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r11, "mViewerData[maxSize - 1].contribution");     // Catch: Throwable -> L31
        if (r9 <= r11.intValue()) goto L17;
        getMViewerData().remove(r10);     // Catch: Throwable -> L31
        r1 = r10;
        goto L19
    L17:
        monitor-exit(this);
        return;
    L29:
        monitor-exit(this);
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        setOnlinePeople(0);
        this.i.clear();
        g0();
        this.d = 0;
        this.b = null;
        this.c = null;
        this.a = null;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getFamilyOfficialHolder() {
        return f.a.a(this);
    }

    @NotNull
    public final ViewGroup getHdTopTipView() {
        this.j.c.removeAllViews();
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
        this.j.c.addView(getMHdGuideTopTipView(), r0);
        YYFrameLayout r1 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.hdTopTipHolder");
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getJoinView() {
        return f.a.b(this);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.radio.video.top.bar.d getListener() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getNoticeHolder() {
        return f.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getNoticeView() {
        return f.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getPartyHolder() {
        return f.a.e(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @NotNull
    public Point getRoomNumberPoint() {
        if (this.g != null) goto L5;
        Intrinsics.x("tvOnline");
    L5:
        int[] r2 = new int[2];
        YYTextView r3 = this.g;
        YYTextView r4 = null;
        if (r3 != null) goto L8;
        Intrinsics.x("tvOnline");
        r3 = null;
    L8:
        r3.getLocationInWindow(r2);
        r2[1] = r2[1] - SystemUtils.m(getContext());
        int r6 = r2[0];
        YYTextView r7 = this.g;
        if (r7 != null) goto L11;
        Intrinsics.x("tvOnline");
        r7 = null;
    L11:
        int r8 = r6 + (r7.getWidth() / 2);
        int r5 = r2[1];
        YYTextView r9 = this.g;
        if (r9 != null) goto L14;
        Intrinsics.x("tvOnline");
    L16:
        return new Point(r8, r5 + (r4.getHeight() / 2));
    L14:
        r4 = r9;
        goto L16
    }

    @Nullable
    public View getSeatView() {
        return findViewById(R.id.seatViewHolder);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getTopContentView() {
        return f.a.f(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h0() {
        View r0 = this.j.getRoot().findViewById(R.id.ivBack);
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root.findViewById(R.id.ivBack)");
        this.f = (YYImageView) r0;
        View r1 = this.j.getRoot().findViewById(R.id.tvOnline);
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root.findViewById(R.id.tvOnline)");
        this.g = (YYTextView) r1;
        View r2 = this.j.getRoot().findViewById(R.id.lySetting);
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root.findViewById(R.id.lySetting)");
        this.h = (YYFrameLayout) r2;
        YYImageView r3 = this.f;
        YYFrameLayout r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("ivBack");
        r3 = null;
    L5:
        r3.setOnClickListener(this);
        YYTextView r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("tvOnline");
        r5 = null;
    L8:
        r5.setOnClickListener(this);
        YYFrameLayout r6 = this.h;
        if (r6 != null) goto L11;
        Intrinsics.x("lySetting");
    L12:
        r4.setOnClickListener(this);
        return;
    L11:
        r4 = r6;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void hideBackBtn() {
        f.a.h(this);
    }

    @NotNull
    public final ViewGroup i0(@NotNull CatonType r4) {
        Intrinsics.checkNotNullParameter(r4, "catonType");
        this.j.b.removeAllViews();
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
        getMCatonTipView().setCatonType(r4);
        this.j.b.addView(getMCatonTipView(), r0);
        YYFrameLayout r5 = this.j.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.catonTopTipHolder");
        return r5;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void j1(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void jb(@NotNull String r1, int r2) {
        f.a.A(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void k9(boolean r3) {
        RecycleImageView r0 = this.j.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.onlineRedDot");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void n9(boolean r1) {
        f.a.F(this, r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L14;
        if (r4.intValue() != R.id.ivBack) goto L14;
        com.yy.hiyo.channel.component.topbar.a r5 = this.c;
        if (r5 == null) goto L31;
        r5.clickBack();
        return;
    L31:
        return;
    L14:
        if (r4 == null) goto L23;
        if (r4.intValue() != R.id.tvOnline) goto L23;
        com.yy.hiyo.channel.component.topbar.a r6 = this.c;
        if (r6 == null) goto L21;
        r6.a();
    L21:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.V();
        return;
    L23:
        if (r4 != null) goto L26;
        return;
    L26:
        if (r4.intValue() != R.id.lySetting) goto L34;
        com.yy.hiyo.channel.component.topbar.a r7 = this.c;
        if (r7 == null) goto L35;
        r7.g("");
        return;
    L35:
        return;
    L34:
        return;
    L4:
        r4 = null;
        goto L6
    }

    public synchronized void r0(@NotNull List<ViewerInfo> r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);     // Catch: Throwable -> L21
        m.l("RadioVideoTopView", "removeContributionViewer: data.size " + r7.size() + ", mViewerData.size " + getMViewerData().size(), new Object[0]);     // Catch: Throwable -> L21
        if ((!r7.isEmpty()) == false) goto L19;
        Iterator<T> r8 = r7.iterator();     // Catch: Throwable -> L21
        int r0 = 0;
    L6:
        if (r8.hasNext() == false) goto L19;
        Object r1 = r8.next();     // Catch: Throwable -> L21
        int r3 = r0 + 1;     // Catch: Throwable -> L21
        if (r0 >= 0) goto L24;
        r.v();     // Catch: Throwable -> L21
    L24:
        int r2 = k0((ViewerInfo) r1);     // Catch: Exception -> L16 Throwable -> L21
        if (r2 < 0) goto L18;
        getMViewerData().remove(r2);     // Catch: Exception -> L16 Throwable -> L21
        getMViewerAdapter().notifyItemRemoved(r2);     // Catch: Exception -> L16 Throwable -> L21
    L18:
        r0 = r3;
    L16:
        e = move-exception;
        m.d("RadioVideoTopView", "removeContributionViewer error: " + e, new Object[0]);     // Catch: Throwable -> L21
        post(new j(this));     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void r4() {
        f.a.q(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineText(long r1) {
        f.a.k(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineVisibly(boolean r1) {
        f.a.l(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setBg(@Nullable String r1) {
        f.a.m(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChangeRoomVisibly(boolean r1) {
        f.a.n(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChannelMemberNum(long r1) {
        f.a.o(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setContentLayoutStatus(boolean r1) {
        f.a.p(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setJoinView(int r1) {
    }

    public final void setListener(@Nullable com.yy.hiyo.channel.plugins.radio.video.top.bar.d r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setLockView(int r2) {
        if (r2 != 0) goto L4;
        RecycleImageView r3 = this.j.f;
        int r0 = 8;
    L8:
        r3.setVisibility(r0);
        return;
    L4:
        if (r2 != 1) goto L10;
        r3 = this.j.f;
        r0 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnViewClickListener(@Nullable com.yy.hiyo.channel.component.topbar.a r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeople(long r3) {
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("tvOnline");
        r0 = null;
    L5:
        r0.setText(s0.a.d(r3));
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeopleDisplay(@Nullable List<UserInfo> r1) {
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.component.topbar.e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        if ((r2 instanceof RadioTopBarPresenter) == false) goto L6;
        RadioTopBarPresenter r3 = (RadioTopBarPresenter) r2;
        this.b = r3;
        z0(r3.getChannel().t().baseInfo.isLoopMicRoom());
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.topbar.e) r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setPrivateView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setRoomName(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingHighlight(boolean r1) {
        f.a.t(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingPageRedPoint(boolean r1) {
        f.a.u(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowLBSPoint(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.d | 2;
    L5:
        this.d = r2;
        w0();
        return;
    L4:
        r2 = this.d & 13;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowNewBgPoint(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.d | 1;
    L5:
        this.d = r2;
        w0();
        return;
    L4:
        r2 = this.d & 14;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineText(long r1) {
        f.a.v(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineVisibly(boolean r1) {
        f.a.w(this, r1);
    }

    public void setTopSetting(int r1) {
        f.a.x(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setViewVisible(boolean r1) {
        f.a.y(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void wb(@NotNull String r1) {
        f.a.z(this, r1);
    }

    public void x0(@NotNull List<ViewerInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        p0(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y7(@NotNull t<FamilyLvConf> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y9() {
        YYFrameLayout r2 = null;
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(x0.k(R.string.tips_channel_have_new_background));
        r1.setFillColor(com.yy.base.utils.i.e("#59cb31"));
        r1.setCornerRadius(w0.d(3.0f));
        final com.yy.weight.bubble.g r3 = new com.yy.weight.bubble.g(r0, r1);
        r3.setOnDismissListener(new h());
        YYFrameLayout r4 = this.h;
        if (r4 != null) goto L5;
        Intrinsics.x("lySetting");
    L6:
        r3.r(r2, BubbleStyle.ArrowDirection.Up, w0.d(5.0f));
        u.X(new i(r3), 5000);
        return;
    L5:
        r2 = r4;
        goto L6
    }

    public final void z0(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 110;
    L5:
        setSpaceWidth(r2);
        return;
    L4:
        r2 = 125;
        goto L5
    }
}
