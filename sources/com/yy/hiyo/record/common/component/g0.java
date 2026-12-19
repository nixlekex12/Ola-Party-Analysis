package com.yy.hiyo.record.common.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.common.music.MusicPanelPresenter;
import com.yy.hiyo.record.common.music.MusicPreloadPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.hiyo.record.view.MusicDownloadCircleProgress;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g0 extends com.yy.hiyo.record.common.component.a {

    @NotNull
    public static final a q = null;

    @Nullable
    private YYImageView k;

    @Nullable
    private YYTextView l;

    @Nullable
    private YYTextView m;

    @Nullable
    private FrameLayout n;

    @Nullable
    private MusicDownloadCircleProgress o;

    @Nullable
    private YYTextView p;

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

    public g0() {
    }

    public static /* synthetic */ void A(g0 r0, View r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void B(g0 r0) {
        R(r0);
    }

    public static /* synthetic */ void C(g0 r0, Integer r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void D(g0 r0, MtvMusiclPresenter.b r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void E(g0 r0, MusicInfo r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void F(g0 r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void G(g0 r0, MusicInfo r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void H(g0 r0, Ref$FloatRef r1, float r2) {
        J(r0, r1, r2);
    }

    private final void I(MtvMusiclPresenter.b r10) {
        MusicDownloadCircleProgress r0 = this.o;
        Intrinsics.e(r0);
        if (r0.getVisibility() == 0) goto L7;
        com.yy.base.logger.m.l("MusicEntryComponent", "music download is invisisable", new Object[0]);
        return;
    L7:
        if (com.yy.base.utils.r.e(r10.d()) == false) goto L9;
        long r5 = 0;
        long r7 = 0;
    L18:
        if (r10.c() == false) goto L20;
    L26:
        com.yy.base.logger.m.l("MusicEntryComponent", "onBgmLoading downfile is finish or error", new Object[0]);
        com.yy.hiyo.mvp.base.h r11 = i();
        Intrinsics.e(r11);
        ((RecordPagePresenter) r11.getPresenter(RecordPagePresenter.class)).gf();
        return;
    L20:
        if (r10.e() == true) goto L26;
        if (r5 <= 0) goto L28;
        final Ref$FloatRef r12 = new Ref$FloatRef();
        float r1 = r7;
        float r3 = r5;
        float r2 = (r1 * 360.0f) / r3;
        r12.element = r2;
        final float r4 = (r1 * 100.0f) / r3;
        r12.element = Math.max(Math.min(360.0f, r2), 1.0f);
        com.yy.base.taskexecutor.u.W(new e0(this, r12, r4));
        return;
    L28:
        return;
    L9:
        if (r10.f() <= 0) goto L11;
        r5 = r10.f() + 0;
    L13:
        if (r10.b() <= 0) goto L15;
        r7 = r10.b() + 0;
        goto L18
    L15:
        r7 = 0;
        goto L18
    L11:
        r5 = 0;
        goto L13
    }

    private static final void J(g0 r2, Ref$FloatRef r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$newProgress");
        MusicDownloadCircleProgress r0 = r2.o;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        MusicDownloadCircleProgress r1 = r2.o;
        Intrinsics.e(r1);
        r1.setSweepAngle(r3.element);
        YYTextView r5 = r2.p;
        Intrinsics.e(r5);
        r5.setVisibility(0);
        YYTextView r6 = r2.p;
        Intrinsics.e(r6);
        r6.setText(x0.l(R.string.short_tips_ktv_download, new Object[]{String.valueOf((int) r4)}));
    }

    private static final void K(g0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.mvp.base.h r6 = r4.i();
        Intrinsics.e(r6);
        DefaultWindow r7 = ((FrameMainPresenter) r6.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r7 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.mvp.base.h r0 = r4.i();
        Intrinsics.e(r0);
        MusicPanelPresenter r1 = (MusicPanelPresenter) r0.getPresenter(MusicPanelPresenter.class);
        com.yy.hiyo.mvp.base.h r2 = r4.i();
        Intrinsics.e(r2);
        new com.yy.hiyo.record.common.music.t(r2.getContext(), r1).x(r7);
        if (Intrinsics.c(r4.g(), "6") == false) goto L9;
        com.yy.hiyo.videorecord.utils.b.a.b("group_music_pg_show", kotlin.collections.r.r(new Pair[]{new Pair("cur_page", "1")}));
        return;
    }

    private static final void L(g0 r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.mvp.base.h r6 = r4.i();
        Intrinsics.e(r6);
        DefaultWindow r7 = ((FrameMainPresenter) r6.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r7 != null) goto L5;
        return;
    L5:
        l r0 = r4.k();
        if (r0 == null) goto L14;
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        if (r1 == null) goto L15;
        MusicInfo r2 = r1.f();
        if (r2 == null) goto L16;
        com.yy.hiyo.mvp.base.h r3 = r4.i();
        Intrinsics.e(r3);
        Context r8 = r3.getContext();
        l r9 = r4.k();
        Intrinsics.e(r9);
        new com.yy.hiyo.record.common.music.clip.e(r8, r2, r9).K3(60.0f).L3(true).J3(r4.g()).x(r7);
        return;
    L16:
        return;
    L15:
        return;
    }

    private static final void M(g0 r1, MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.S(r2);
    }

    private static final void N(g0 r4, MusicInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        l r0 = r4.k();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r0.setSelectMusicEntry(r5);
    L6:
        if (r5.isGetFromOutside() == true) goto L12;
        com.yy.hiyo.mvp.base.h r1 = r4.i();
        Intrinsics.e(r1);
        DefaultWindow r2 = ((FrameMainPresenter) r1.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r2 != null) goto L10;
        return;
    L10:
        com.yy.hiyo.mvp.base.h r3 = r4.i();
        Intrinsics.e(r3);
        Context r6 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        l r7 = r4.k();
        Intrinsics.e(r7);
        new com.yy.hiyo.record.common.music.clip.e(r6, r5, r7).K3(60.0f).L3(true).J3(r4.g()).x(r2);
        return;
    }

    private static final void O(g0 r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.intValue() != 1) goto L9;
        r1.Q();
        return;
    }

    private static final void P(g0 r1, MtvMusiclPresenter.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.I(r2);
        return;
    }

    private final void Q() {
        FrameLayout r0 = this.n;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L9;
        View r1 = View.inflate(d(), R.layout.layout_bubble_text, null);
        BubbleTextView r2 = (BubbleTextView) r1.findViewById(R.id.bubble_tv);
        r2.setText(x0.k(R.string.record_music_pop_tips));
        r2.setFillColor(com.yy.base.utils.i.e("#FFB717"));
        r2.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r3 = new com.yy.weight.bubble.g(r1, r2);
        r3.r(this.n, BubbleStyle.ArrowDirection.Up, w0.d(5.0f));
        r3.k(4000);
        r3.setOnDismissListener(new f0(this));
        return;
    L9:
        return;
    }

    private static final void R(g0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r2 = r1.k();
        Intrinsics.e(r2);
        r2.l4();
    }

    private final void S(MusicInfo r6) {
        if (e() == 4) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        YYImageView r7 = this.k;
        Intrinsics.e(r7);
        r7.setImageResource(R.drawable.icon_music_entry);
        YYTextView r8 = this.l;
        Intrinsics.e(r8);
        r8.setText(x0.k(R.string.record_add_music));
        YYTextView r9 = this.m;
        Intrinsics.e(r9);
        int r0 = 4;
    L8:
        r9.setVisibility(r0);
        return;
    L7:
        YYImageView r1 = this.k;
        Intrinsics.e(r1);
        r1.setImageResource(R.drawable.icon_music_slected);
        YYTextView r2 = this.l;
        Intrinsics.e(r2);
        r2.setText(r6.getSongName() + '(' + r6.getArtistName() + ')');
        r9 = this.m;
        Intrinsics.e(r9);
        r0 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        if (e() != 8) goto L14;
        FrameLayout r0 = this.n;
        if (r0 == null) goto L8;
        r0.setVisibility(8);
    L8:
        YYTextView r1 = this.m;
        if (r1 == null) goto L22;
        r1.setVisibility(4);
        return;
    L22:
        return;
    L14:
        if (com.yy.hiyo.record.common.music.b0.a.p() == false) goto L18;
        FrameLayout r2 = this.n;
        if (r2 == null) goto L20;
    L19:
        r2.setVisibility(8);
    L20:
        l r3 = k();
        Intrinsics.e(r3);
        S(r3.getSelectMusicLiveData().f());
        return;
    L18:
        r2 = this.n;
        Intrinsics.e(r2);
        goto L19
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r5) {
        super.b(r5);
        if (r5 != 2) goto L9;
        FrameLayout r6 = this.n;
        if (r6 == null) goto L40;
        r6.setVisibility(8);
        return;
    L40:
        return;
    L9:
        if (r5 != 4) goto L27;
        if (com.yy.hiyo.record.common.music.b0.a.p() == false) goto L15;
        FrameLayout r7 = this.n;
        if (r7 == null) goto L19;
    L18:
        r7.setVisibility(8);
    L19:
        l r8 = k();
        if (r8 == null) goto L24;
        com.yy.appbase.safelivedata.a<MusicInfo> r9 = r8.getSelectMusicLiveData();
        if (r9 == null) goto L24;
        MusicInfo r10 = r9.f();
    L25:
        S(r10);
        return;
    L24:
        r10 = null;
        goto L25
    L15:
        r7 = this.n;
        if (r7 != null) goto L18;
    L27:
        if (r5 != 8) goto L39;
        FrameLayout r11 = this.n;
        if (r11 == null) goto L32;
        r11.setVisibility(8);
    L32:
        YYTextView r12 = this.m;
        if (r12 == null) goto L41;
        r12.setVisibility(4);
        return;
    L41:
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "MusicEntryComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.k = (YYImageView) r0.findViewById(R.id.bg_music_btn);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.l = (YYTextView) r1.findViewById(R.id.music_title);
        ViewGroup r2 = h();
        Intrinsics.e(r2);
        this.m = (YYTextView) r2.findViewById(R.id.mRecordMusicclip);
        ViewGroup r3 = h();
        Intrinsics.e(r3);
        this.n = (FrameLayout) r3.findViewById(R.id.music_entrylayout);
        ViewGroup r4 = h();
        Intrinsics.e(r4);
        this.o = (MusicDownloadCircleProgress) r4.findViewById(R.id.cyDownloadProgress);
        ViewGroup r5 = h();
        Intrinsics.e(r5);
        this.p = (YYTextView) r5.findViewById(R.id.mDownloadProTxt);
        MusicDownloadCircleProgress r6 = this.o;
        Intrinsics.e(r6);
        r6.setVisibility(4);
        YYTextView r7 = this.p;
        Intrinsics.e(r7);
        r7.setVisibility(4);
        FrameLayout r8 = this.n;
        if (r8 == null) goto L5;
        r8.setOnClickListener(new y(this));
    L5:
        YYTextView r9 = this.m;
        if (r9 == null) goto L8;
        r9.setOnClickListener(new z(this));
    L8:
        com.yy.hiyo.record.common.music.b0.a.p();
        FrameLayout r10 = this.n;
        Intrinsics.e(r10);
        r10.setVisibility(8);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        l r0 = k();
        Intrinsics.e(r0);
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        com.yy.hiyo.mvp.base.h r2 = i();
        Intrinsics.e(r2);
        r1.j(r2, new a0(this));
        l r3 = k();
        Intrinsics.e(r3);
        S(r3.getSelectMusicLiveData().f());
        com.yy.hiyo.mvp.base.h r4 = i();
        Intrinsics.e(r4);
        com.yy.appbase.safelivedata.a<MusicInfo> r5 = ((MusicPanelPresenter) r4.getPresenter(MusicPanelPresenter.class)).Ye();
        com.yy.hiyo.mvp.base.h r6 = i();
        Intrinsics.e(r6);
        r5.j(r6, new b0(this));
        l r7 = k();
        Intrinsics.e(r7);
        com.yy.appbase.safelivedata.a<Integer> r8 = r7.X1();
        com.yy.hiyo.mvp.base.h r9 = i();
        Intrinsics.e(r9);
        r8.j(r9, new c0(this));
        com.yy.base.logger.m.l("MusicEntryComponent", "mpvContext ===== " + i(), new Object[0]);
        com.yy.hiyo.mvp.base.h r10 = i();
        Intrinsics.e(r10);
        com.yy.appbase.safelivedata.a<MtvMusiclPresenter.b> r11 = ((MusicPreloadPresenter) r10.getPresenter(MusicPreloadPresenter.class)).Ze();
        com.yy.hiyo.mvp.base.h r12 = i();
        Intrinsics.e(r12);
        r11.j(r12, new d0(this));
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void r() {
        if (com.yy.hiyo.record.common.music.b0.a.p() == false) goto L19;
        FrameLayout r0 = this.n;
        if (r0 == null) goto L8;
        r0.setVisibility(8);
    L8:
        l r1 = k();
        if (r1 == null) goto L13;
        com.yy.appbase.safelivedata.a<MusicInfo> r2 = r1.getSelectMusicLiveData();
        if (r2 == null) goto L13;
        MusicInfo r3 = r2.f();
    L14:
        if (r3 == null) goto L19;
        YYTextView r4 = this.m;
        if (r4 == null) goto L19;
        r4.setVisibility(0);
    L13:
        r3 = null;
    L19:
        MusicDownloadCircleProgress r5 = this.o;
        Intrinsics.e(r5);
        r5.setSweepAngle(0.0f);
        MusicDownloadCircleProgress r6 = this.o;
        Intrinsics.e(r6);
        r6.setVisibility(4);
        YYTextView r7 = this.p;
        Intrinsics.e(r7);
        r7.setVisibility(4);
        YYTextView r8 = this.p;
        Intrinsics.e(r8);
        r8.setText("0%");
        com.yy.base.logger.m.l("MusicEntryComponent", "onBgmLoadEnd hide bgmloading", new Object[0]);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void s() {
        com.yy.base.logger.m.l("MusicEntryComponent", "onBgmLoading", new Object[0]);
        FrameLayout r1 = this.n;
        if (r1 == null) goto L6;
        r1.setVisibility(8);
    L6:
        YYTextView r2 = this.m;
        if (r2 == null) goto L10;
        r2.setVisibility(4);
    L10:
        MusicDownloadCircleProgress r3 = this.o;
        Intrinsics.e(r3);
        r3.setSweepAngle(0.0f);
        MusicDownloadCircleProgress r4 = this.o;
        Intrinsics.e(r4);
        r4.setVisibility(0);
        YYTextView r5 = this.p;
        Intrinsics.e(r5);
        r5.setVisibility(0);
        YYTextView r0 = this.p;
        Intrinsics.e(r0);
        r0.setText("0%");
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void u() {
        FrameLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYTextView r1 = this.m;
        if (r1 == null) goto L11;
        r1.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        FrameLayout r0 = this.n;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYTextView r1 = this.m;
        if (r1 == null) goto L11;
        r1.setVisibility(4);
        return;
    }
}
