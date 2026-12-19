package com.yy.hiyo.record.common.component;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import com.yy.hiyo.record.view.CaptureButton;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends com.yy.hiyo.record.common.component.a {

    @NotNull
    public static final a r = null;

    @Nullable
    private YYImageView k;

    @Nullable
    private YYImageView l;

    @Nullable
    private CaptureButton m;

    @Nullable
    private SVGAImageView n;

    @Nullable
    private YYLinearLayout o;
    private boolean p;

    @NotNull
    private final b q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements CaptureButton.c {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.record.view.CaptureButton.c
        public void a(int r7, boolean r8) {
            if (r7 != 5) goto L6;
            CaptureButton r3 = this.a.I();
            Intrinsics.e(r3);
            r3.h();
            CaptureButton r4 = this.a.I();
            Intrinsics.e(r4);
            r4.setLoops(Integer.MAX_VALUE);
            CaptureButton r5 = this.a.I();
            Intrinsics.e(r5);
            r5.e(new CaptureButton.b(6, 24), false);
        L6:
            if (r7 != 47) goto L10;
            if (r8 == true) goto L11;
            CaptureButton r9 = this.a.I();
            Intrinsics.e(r9);
            r9.h();
            CaptureButton r10 = this.a.I();
            Intrinsics.e(r10);
            r10.setLoops(Integer.MAX_VALUE);
            CaptureButton r11 = this.a.I();
            Intrinsics.e(r11);
            r11.e(new CaptureButton.b(48, 24), false);
            return;
        L11:
            return;
        }
    }

    public static final class c implements com.opensource.svgaplayer.e {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            YYImageView r0 = this.a.K();
            Intrinsics.e(r0);
            r0.setEnabled(true);
            com.yy.hiyo.record.record.viewmodel.b r1 = this.a.j();
            Intrinsics.e(r1);
            if (r1.D0() != 4) goto L6;
            com.yy.hiyo.videorecord.utils.a.a.f("MTV_recording_page_show");
            i.H(this.a);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            YYImageView r3 = this.a.K();
            Intrinsics.e(r3);
            r3.setEnabled(true);
            i.H(this.a);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull com.opensource.svgaplayer.z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            com.yy.hiyo.videorecord.utils.a.a.f("MTV_reciprocal_show");
            SVGAImageView r3 = this.a.J();
            Intrinsics.e(r3);
            r3.A();
        }
    }

    static {
        r = new a(null);
    }

    public i() {
        this.q = new b(this);
    }

    public static /* synthetic */ void A(i r0) {
        Q(r0);
    }

    public static /* synthetic */ void B(i r0, View r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void C(i r0) {
        R(r0);
    }

    public static /* synthetic */ void D(i r0, View r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void E(i r0, Boolean r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void F(i r0, View r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void G(i r0, View r1) {
        N(r0, r1);
    }

    public static final /* synthetic */ void H(i r0) {
        r0.U();
    }

    private static final void L(i r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L6;
        return;
    L6:
        if (r4.e() != 2) goto L12;
        l r6 = r4.k();
        if (r6 == null) goto L10;
        r6.je();
    L10:
        com.yy.hiyo.videorecord.utils.a.a.f("photo_record_click");
        return;
    }

    private static final void M(i r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L6;
        return;
    L6:
        if (r4.e() != 8) goto L11;
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_record_again_btn_click");
        com.yy.hiyo.record.record.viewmodel.b r6 = r4.j();
        Intrinsics.e(r6);
        if (r6.D0() != 1) goto L12;
        r4.S();
        return;
    L12:
        return;
    }

    private static final void N(i r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        long r0 = r5.e();
        if (r0 != 4) goto L8;
    L9:
        com.yy.hiyo.record.record.viewmodel.b r1 = r5.j();
        Intrinsics.e(r1);
        if (r1.D0() != 1) goto L12;
        return;
    L12:
        if (r0 != 4) goto L23;
        if (Intrinsics.c(r5.g(), "6") == false) goto L16;
        com.yy.hiyo.videorecord.utils.b.a.a("group_video_record_click");
    L18:
        if (r5.c() == true) goto L21;
        r5.z();
        return;
    L21:
        r5.U();
        return;
    L16:
        com.yy.hiyo.videorecord.utils.a.a.f("video_record_click");
        goto L18
    L23:
        if (Intrinsics.c(r5.g(), "6") == false) goto L25;
        com.yy.hiyo.videorecord.utils.b.a.a("group_caraoke_songs_record");
    L27:
        if (r5.c() == true) goto L30;
        r5.z();
        return;
    L30:
        r5.T();
        return;
    L25:
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_record_btn_click");
        goto L27
    L8:
        if (r0 == 8) goto L9;
    }

    private static final void O(i r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        long r0 = r7.e();
        if (r0 != 4) goto L8;
    L9:
        com.yy.hiyo.record.record.viewmodel.b r2 = r7.j();
        Intrinsics.e(r2);
        if (r2.D0() != 1) goto L26;
        com.yy.hiyo.record.record.viewmodel.b r3 = r7.j();
        Intrinsics.e(r3);
        int r4 = r3.fb();
        if (r4 >= 3) goto L14;
        ToastUtils.l(com.yy.base.g.b, R.string.publish_bbs_video_duration_limit);
    L16:
        if (Intrinsics.c(r7.g(), "6") == false) goto L23;
        if (r0 != 4) goto L21;
        com.yy.hiyo.videorecord.utils.b r9 = com.yy.hiyo.videorecord.utils.b.a;
        String r10 = "group_video_done_click";
    L19:
        r9.a(r10);
        return;
    L21:
        if (r0 != 8) goto L28;
        r9 = com.yy.hiyo.videorecord.utils.b.a;
        r10 = "group_caraoke_songs_record_end";
        goto L19
    L28:
        return;
    L23:
        ArrayList r11 = new ArrayList();
        r11.add(new Pair("function_id", "video_done_click"));
        r11.add(new Pair("shoot_duration", String.valueOf(r4)));
        com.yy.hiyo.videorecord.utils.a.a.b(r11);
        return;
    L14:
        r7.V();
        goto L16
    L26:
        return;
    L8:
        if (r0 == 8) goto L9;
    }

    private static final void P(i r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        YYImageView r0 = r2.k;
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.booleanValue() == false) goto L8;
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r1;
        float r5 = 50.0f;
    L10:
        r4.bottomMargin = w0.d(r5);
    L11:
        YYImageView r6 = r2.k;
        Intrinsics.e(r6);
        r6.setLayoutParams(r1);
        return;
    L8:
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        r4 = (ViewGroup.MarginLayoutParams) r1;
        r5 = 75.0f;
        goto L10
    }

    private static final void Q(i r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        YYImageView r0 = r7.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = r7.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        CaptureButton r2 = r7.m;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        long r3 = r7.e();
        YYLinearLayout r8 = r7.o;
        if (r3 != 8) goto L19;
        if (r8 == null) goto L24;
        r8.setVisibility(0);
        return;
    L24:
        return;
    L19:
        if (r8 == null) goto L25;
        r8.setVisibility(4);
        return;
    }

    private static final void R(i r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.Y();
        YYImageView r0 = r3.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = r3.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        CaptureButton r2 = r3.m;
        if (r2 == null) goto L14;
        r2.setVisibility(4);
    L14:
        YYLinearLayout r4 = r3.o;
        if (r4 == null) goto L18;
        r4.setVisibility(4);
    L18:
        YYImageView r5 = r3.l;
        Intrinsics.e(r5);
        r5.setEnabled(true);
    }

    private final void S() {
        Y();
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L14;
        r2.setVisibility(4);
    L14:
        l r3 = k();
        Intrinsics.e(r3);
        r3.te();
        com.yy.hiyo.record.record.viewmodel.b r4 = j();
        Intrinsics.e(r4);
        r4.B1();
    }

    private final void T() {
        YYImageView r0 = this.l;
        Intrinsics.e(r0);
        r0.setEnabled(false);
        l r1 = k();
        Intrinsics.e(r1);
        r1.M3();
        W();
        com.yy.hiyo.record.record.viewmodel.b r2 = j();
        Intrinsics.e(r2);
        r2.B9();
    }

    private final void U() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        X();
        l r3 = k();
        Intrinsics.e(r3);
        r3.Ia();
        com.yy.hiyo.record.record.viewmodel.b r4 = j();
        Intrinsics.e(r4);
        r4.K2();
        l r5 = k();
        MusicInfo r6 = null;
        if (r5 == null) goto L19;
        com.yy.appbase.safelivedata.a<MusicInfo> r7 = r5.getSelectMusicLiveData();
        if (r7 == null) goto L19;
        MusicInfo r8 = r7.f();
    L20:
        if (r8 == null) goto L40;
        l r9 = k();
        if (r9 == null) goto L26;
        com.yy.appbase.safelivedata.a<MusicInfo> r10 = r9.getSelectMusicLiveData();
        if (r10 == null) goto L26;
        r6 = r10.f();
    L26:
        Intrinsics.e(r6);
        if (com.yy.base.utils.r.e(r6.getLocalPath()) == false) goto L29;
    L39:
        com.yy.hiyo.record.record.viewmodel.b r11 = j();
        Intrinsics.e(r11);
        r11.H7(true);
        goto L40
    L29:
        if (w1.j0(r6.getLocalPath()) == false) goto L39;
        com.yy.base.logger.m.l("CameraEntryComponent", "beginMs: " + r6.getClipInfo().startTime, new Object[0]);
        com.yy.hiyo.record.record.viewmodel.b r12 = j();
        Intrinsics.e(r12);
        String r13 = r6.getLocalPath();
        Intrinsics.e(r13);
        int r14 = r12.H2(r13, r6.getClipInfo().startTime, -1, false, 0);
        if (e() == 8) goto L33;
        com.yy.hiyo.record.record.viewmodel.b r15 = j();
        Intrinsics.e(r15);
        r15.H7(true);
        com.yy.base.logger.m.l("CameraEntryComponent", "video setAudioEnable(true)", new Object[0]);
        goto L40
    L33:
        if (r6.getMCanRecordAudio() == false) goto L37;
        if (r14 < 0) goto L36;
        com.yy.hiyo.record.record.viewmodel.b r16 = j();
        Intrinsics.e(r16);
        r16.x1(r14, 0.1f);
    L36:
        com.yy.hiyo.record.record.viewmodel.b r17 = j();
        Intrinsics.e(r17);
        r17.H7(true);
        com.yy.base.logger.m.l("CameraEntryComponent", "mtv setAudioEnable(true)", new Object[0]);
        goto L40
    L37:
        com.yy.hiyo.record.record.viewmodel.b r18 = j();
        Intrinsics.e(r18);
        r18.H7(false);
        com.yy.base.logger.m.l("CameraEntryComponent", "mtv setAudioEnable(false)", new Object[0]);
    L40:
        l r19 = k();
        Intrinsics.e(r19);
        r19.startRecord();
        return;
    L19:
        r8 = null;
        goto L20
    }

    private final void V() {
        Y();
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L14;
        r2.setVisibility(4);
    L14:
        l r3 = k();
        Intrinsics.e(r3);
        r3.te();
        com.yy.hiyo.record.record.viewmodel.b r4 = j();
        Intrinsics.e(r4);
        r4.stopRecord();
    }

    private final void W() {
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.n;
        Intrinsics.e(r1);
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.videorecord.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "record_count_down");
        r0.k(r1, r2, new d(this));
    }

    @Nullable
    public final CaptureButton I() {
        return this.m;
    }

    @Nullable
    public final SVGAImageView J() {
        return this.n;
    }

    @Nullable
    public final YYImageView K() {
        return this.l;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
        com.yy.base.taskexecutor.u.W(new f(this));
    }

    public final void X() {
        com.yy.base.logger.m.l("CameraEntryComponent", "[captureButton] startRecordBtnPress!", new Object[0]);
        this.p = true;
        CaptureButton r2 = this.m;
        Intrinsics.e(r2);
        r2.h();
        CaptureButton r3 = this.m;
        Intrinsics.e(r3);
        r3.setLoops(1);
        CaptureButton r1 = this.m;
        Intrinsics.e(r1);
        r1.setDrawListener(this.q);
        CaptureButton r4 = this.m;
        Intrinsics.e(r4);
        r4.setFillAfter(false);
        CaptureButton r5 = this.m;
        Intrinsics.e(r5);
        r5.e(new CaptureButton.b(0, 6), false);
    }

    public final void Y() {
        com.yy.base.logger.m.l("CameraEntryComponent", "[captureButton] stopRecordBtnPress!", new Object[0]);
        if (this.p == false) goto L8;
        CaptureButton r1 = this.m;
        Intrinsics.e(r1);
        if (r1.getVisibility() != 0) goto L9;
        this.p = false;
        CaptureButton r2 = this.m;
        Intrinsics.e(r2);
        r2.h();
        CaptureButton r3 = this.m;
        Intrinsics.e(r3);
        r3.setDrawListener(null);
        CaptureButton r4 = this.m;
        Intrinsics.e(r4);
        r4.setLoops(1);
        CaptureButton r5 = this.m;
        Intrinsics.e(r5);
        r5.setFillAfter(true);
        CaptureButton r6 = this.m;
        Intrinsics.e(r6);
        r6.e(new CaptureButton.b(0, 6), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r6) {
        if (r6 != 2) goto L21;
        YYImageView r7 = this.k;
        if (r7 == null) goto L8;
        r7.setVisibility(0);
    L8:
        YYImageView r8 = this.l;
        if (r8 == null) goto L12;
        r8.setVisibility(4);
    L12:
        CaptureButton r9 = this.m;
        if (r9 == null) goto L16;
        r9.setVisibility(4);
    L16:
        YYLinearLayout r10 = this.o;
        if (r10 == null) goto L54;
    L19:
        r10.setVisibility(4);
        return;
    L54:
        return;
    L21:
        if (r6 != 4) goto L38;
        YYImageView r11 = this.k;
        if (r11 == null) goto L26;
        r11.setVisibility(4);
    L26:
        YYImageView r12 = this.l;
        if (r12 == null) goto L30;
        r12.setVisibility(0);
    L30:
        CaptureButton r13 = this.m;
        if (r13 == null) goto L34;
        r13.setVisibility(4);
    L34:
        r10 = this.o;
        if (r10 != null) goto L19;
        return;
    L38:
        if (r6 != 8) goto L53;
        YYImageView r14 = this.k;
        if (r14 == null) goto L43;
        r14.setVisibility(4);
    L43:
        YYImageView r15 = this.l;
        if (r15 == null) goto L47;
        r15.setVisibility(0);
    L47:
        CaptureButton r16 = this.m;
        if (r16 == null) goto L56;
        r16.setVisibility(4);
        return;
    L56:
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "CameraEntryComponent";
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        Intrinsics.e(r0);
        this.k = (YYImageView) r0.findViewById(R.id.mRecordPhotoBut);
        ViewGroup r1 = h();
        Intrinsics.e(r1);
        this.l = (YYImageView) r1.findViewById(R.id.mRecordVideoBut);
        ViewGroup r2 = h();
        Intrinsics.e(r2);
        this.m = (CaptureButton) r2.findViewById(R.id.button_capture_video);
        ViewGroup r3 = h();
        Intrinsics.e(r3);
        this.n = (SVGAImageView) r3.findViewById(R.id.svga_countdown);
        ViewGroup r4 = h();
        Intrinsics.e(r4);
        this.o = (YYLinearLayout) r4.findViewById(R.id.layout_mtvRetry);
        SVGAImageView r5 = this.n;
        if (r5 == null) goto L6;
        r5.setCallback(new c(this));
    L6:
        YYImageView r6 = this.k;
        if (r6 == null) goto L9;
        r6.setOnClickListener(new com.yy.hiyo.record.common.component.b(this));
    L9:
        YYLinearLayout r7 = this.o;
        if (r7 == null) goto L12;
        r7.setOnClickListener(new com.yy.hiyo.record.common.component.c(this));
    L12:
        YYImageView r8 = this.l;
        if (r8 == null) goto L15;
        r8.setOnClickListener(new com.yy.hiyo.record.common.component.d(this));
    L15:
        CaptureButton r9 = this.m;
        if (r9 == null) goto L19;
        r9.setOnClickListener(new e(this));
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        com.yy.hiyo.mvp.base.h r0 = i();
        if (r0 == null) goto L10;
        FrameMainPresenter r1 = (FrameMainPresenter) r0.getPresenter(FrameMainPresenter.class);
        if (r1 == null) goto L11;
        com.yy.appbase.safelivedata.a<Boolean> r2 = r1.D0();
        if (r2 == null) goto L12;
        com.yy.hiyo.mvp.base.h r3 = i();
        Intrinsics.e(r3);
        r2.j(r3, new g(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void r() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void s() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void u() {
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        YYImageView r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        YYImageView r1 = this.l;
        if (r1 == null) goto L10;
        r1.setVisibility(4);
    L10:
        CaptureButton r2 = this.m;
        if (r2 == null) goto L15;
        r2.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void w() {
        com.yy.hiyo.record.record.viewmodel.b r0 = j();
        Intrinsics.e(r0);
        int r1 = r0.D0();
        if (r1 == 1) goto L6;
        if (r1 == 4) goto L6;
    L7:
        SVGAImageView r2 = this.n;
        Intrinsics.e(r2);
        r2.I();
        Y();
        CaptureButton r3 = this.m;
        Intrinsics.e(r3);
        r3.setVisibility(4);
        return;
    L6:
        com.yy.hiyo.record.record.viewmodel.b r4 = j();
        Intrinsics.e(r4);
        r4.B1();
        goto L7
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
        com.yy.base.taskexecutor.u.W(new h(this));
    }
}
