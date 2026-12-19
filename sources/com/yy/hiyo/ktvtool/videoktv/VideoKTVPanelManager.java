package com.yy.hiyo.ktvtool.videoktv;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.panel.d0;
import com.yy.hiyo.ktvtool.videoktv.ui.e;
import com.yy.hiyo.ktvtool.videoktv.ui.g;
import com.yy.hiyo.ktvtool.videoktv.ui.h;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import java.io.File;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class VideoKTVPanelManager implements com.yy.appbase.basecontract.b, View.OnClickListener {

    @NotNull
    private static final a m = null;
    private static final int n = 0;
    private static final int o = 0;

    @NotNull
    private final FrameLayout a;

    @NotNull
    private final e0 b;

    @Nullable
    private d0 c;
    private boolean d;
    private boolean f;

    @NotNull
    private final com.yy.hiyo.ktvtool.videoktv.a g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;
    private boolean j;

    @NotNull
    private final j k;
    private int l;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return VideoKTVPanelManager.d();
        }
    }

    public interface b {
        void r2(int r1);
    }

    static {
        m = new a(null);
        n = w0.f() / 3;
        o = w0.d(120);
    }

    public VideoKTVPanelManager(@NotNull FrameLayout r2, @NotNull e0 r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "panelLayer");
        this.a = r2;
        this.b = r3;
        this.g = new com.yy.hiyo.ktvtool.videoktv.a(n);
        this.h = k.b(new VideoKTVPanelManager$panelView$2(this));
        this.i = k.b(new VideoKTVPanelManager$mMiniView$2(this));
        this.k = k.b(new VideoKTVPanelManager$settingPanel$2(this));
    }

    private final void A(int r4) {
        r().setType(r4);
        p().setType(r4);
        g r5 = r();
        d0 r0 = this.c;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        r5.R3(r1);
        return;
    L5:
        if (r0.d0() != true) goto L7;
        goto L7
    }

    private final void J() {
        d0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.a6();
        return;
    }

    private final void M() {
        this.b.xc(s(), true);
        f.a.u0();
    }

    private final void O(final com.yy.hiyo.ktvtool.videoktv.ui.c r6, final int r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("switchPanelView ");
        r0.append(r6.getClass().getSimpleName());
        r0.append(", viewTop ");
        r0.append(r7);
        r0.append(", ");
        r0.append(this.g);
        r0.append(", screenHeight ");
        r0.append(w0.f());
        r0.append(", container ");
        boolean r3 = true;
        if (this.a.getVisibility() != 0) goto L5;
        boolean r2 = true;
    L6:
        r0.append(r2);
        r0.append(", ");
        r0.append(r6);
        r0.append(' ');
        if (r6.getVisibility() == 0) goto L10;
        r3 = false;
    L10:
        r0.append(r3);
        m.b("VideoKTVPanelManager", r0.toString(), new Object[0]);
        r6.setVisibility(4);
        if (Intrinsics.c(r6.getParent(), this.a) == false) goto L13;
    L24:
        r6.postDelayed(new com.yy.hiyo.ktvtool.videoktv.b(r6, r7, this), 50);
        return;
    L13:
        if (r6.getParent() != null) goto L15;
    L23:
        this.a.addView(r6);
        goto L24
    L15:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r1 = r6.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r1).removeView(r6);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L23;
        throw e;
    L5:
        r2 = false;
        goto L6
    }

    private static final void P(com.yy.hiyo.ktvtool.videoktv.ui.c r0, int r1, VideoKTVPanelManager r2) {
        Intrinsics.checkNotNullParameter(r0, "$view");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.g.b() == false) goto L5;
        r0.z3(r2.g);
    L6:
        r0.setVisibility(0);
        return;
    L5:
        r0.r2(n);
        goto L6
    }

    private final void S(int r2) {
        this.g.c(r2);
    }

    public static /* synthetic */ void a(com.yy.hiyo.ktvtool.videoktv.ui.c r0, int r1, VideoKTVPanelManager r2) {
        P(r0, r1, r2);
    }

    public static final /* synthetic */ a b() {
        return m;
    }

    public static final /* synthetic */ FrameLayout c(VideoKTVPanelManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ int d() {
        return o;
    }

    public static final /* synthetic */ d0 e(VideoKTVPanelManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(VideoKTVPanelManager r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void g(VideoKTVPanelManager r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void h(VideoKTVPanelManager r0) {
        r0.J();
    }

    public static final /* synthetic */ void i(VideoKTVPanelManager r0) {
        r0.M();
    }

    public static final /* synthetic */ void j(VideoKTVPanelManager r0, int r1) {
        r0.S(r1);
    }

    private final e p() {
        return (e) this.i.getValue();
    }

    private final g r() {
        return (g) this.h.getValue();
    }

    private final h s() {
        return (h) this.k.getValue();
    }

    private final void w() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
        r0.topMargin = n;
        r().setLayoutParams(r0);
    }

    private final void x() {
        d0 r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        d0 r2 = this.c;
        if (r2 != null) goto L13;
    L15:
        boolean r3 = false;
    L16:
        String r4 = null;
        if (r3 == false) goto L24;
        e r5 = p();
        d0 r6 = this.c;
        if (r6 == null) goto L23;
        KTVRoomSongInfo r7 = r6.Kb();
        if (r7 == null) goto L23;
        r4 = r7.getCoverImageUrl();
    L23:
        r5.P3(true, r4);
        return;
    L24:
        p().P3(false, null);
        return;
    L13:
        if (r2.o3() != true) goto L15;
        r3 = true;
        goto L16
    L5:
        if (r0.k8() != true) goto L7;
        r1 = true;
        goto L8
    }

    private final void y(int r2) {
        r().setType(r2);
        p().setType(r2);
        r().R3(true);
        r().getBinding().r.w();
        ((KTVLyricView) p().findViewById(R.id.miniLyricView)).w();
        r().getBinding().u.setVisibility(8);
        r().getBinding().s.setVisibility(8);
    }

    private final void z(int r2) {
        r().setType(r2);
        p().setType(r2);
        r().getBinding().u.setText("00:00");
        r().getBinding().s.setText("00:00");
        r().R3(true);
    }

    public void B(@Nullable d0 r1) {
        this.c = r1;
    }

    public void C(int r1, boolean r2) {
    }

    public void D(boolean r2, @Nullable KTVRoomSongInfo r3) {
        m.l("VideoKTVPanelManager", "showEndingPanel, isSinger=%b", new Object[]{Boolean.valueOf(r2)});
    }

    public void E(boolean r4, boolean r5, boolean r6, @Nullable KTVRoomSongInfo r7) {
        boolean r0 = true;
        m.l("VideoKTVPanelManager", "showGetReadyPanel, isSinger=%b, isDownloading=%b", new Object[]{Boolean.valueOf(r4), Boolean.valueOf(r6)});
        d0 r8 = this.c;
        if (r8 != null) goto L5;
    L7:
        boolean r9 = false;
    L8:
        if (r9 == false) goto L25;
        d0 r10 = this.c;
        if (r10 != null) goto L12;
    L14:
        boolean r11 = false;
    L15:
        if (r11 == true) goto L23;
        d0 r12 = this.c;
        if (r12 != null) goto L19;
    L21:
        boolean r13 = false;
    L22:
        if (r13 == false) goto L25;
    L19:
        if (r12.e0() != true) goto L21;
        r13 = true;
    L23:
        int r14 = 13;
    L24:
        z(r14);
    L67:
        r().getBinding().r.w();
        ((KTVLyricView) p().findViewById(R.id.miniLyricView)).w();
        r().getBinding().q.B();
        d0 r15 = this.c;
        if (r15 != null) goto L70;
    L72:
        r0 = false;
    L74:
        if (r0 == false) goto L79;
        if (r7 != null) goto L77;
        r().getBinding().l.setVisibility(8);
    L78:
        p().setSongInfo(r7);
    L80:
        if (r7 != null) goto L82;
        r().getBinding().t.setText("");
        r().getBinding().w.setText("");
        return;
    L82:
        r().getBinding().w.setText(r7.getSongName() + " - " + r7.getOriginalSinger());
        return;
    L77:
        r().getBinding().l.setVisibility(0);
        com.yy.base.imageloader.g.Q(r().getBinding().l, r7.getAvatar() + x1.s(75));
        r().getBinding().t.setText(String.valueOf(r7.getNick()));
        r().getBinding().w.setText(r7.getSongName() + " - " + r7.getOriginalSinger());
        goto L78
    L79:
        r().getBinding().l.setVisibility(8);
        r().getBinding().t.setVisibility(8);
        goto L80
    L70:
        if (r15.k8() != true) goto L72;
    L12:
        if (r10.d7() != true) goto L14;
        r11 = true;
    L25:
        d0 r16 = this.c;
        if (r16 != null) goto L28;
    L30:
        boolean r17 = false;
    L31:
        if (r17 == false) goto L41;
        d0 r18 = this.c;
        if (r18 != null) goto L35;
    L37:
        boolean r19 = false;
    L38:
        if (r19 == false) goto L41;
        if (r4 == false) goto L41;
        r14 = 11;
        goto L24
    L35:
        if (r18.O8() != true) goto L37;
        r19 = true;
    L41:
        d0 r20 = this.c;
        if (r20 != null) goto L44;
    L46:
        boolean r21 = false;
    L47:
        if (r21 == false) goto L56;
        d0 r22 = this.c;
        if (r22 != null) goto L51;
    L53:
        boolean r23 = false;
    L54:
        if (r23 == false) goto L56;
        r14 = 9;
        goto L24
    L51:
        if (r22.O8() != true) goto L53;
        r23 = true;
    L56:
        d0 r24 = this.c;
        if (r24 != null) goto L59;
    L61:
        boolean r25 = false;
    L62:
        if (r25 == false) goto L64;
        r14 = 7;
        goto L24
    L64:
        if (r4 == false) goto L66;
        r().setType(3);
        r().getBinding().u.setText("00:00");
        r().R3(true);
        goto L67
    L66:
        r().setType(1);
        goto L67
    L59:
        if (r24.k8() != true) goto L61;
        r25 = true;
        goto L62
    L44:
        if (r20.k8() != true) goto L46;
        r21 = true;
        goto L47
    L28:
        if (r16.k8() != true) goto L30;
        r17 = true;
        goto L31
    L5:
        if (r8.k8() != true) goto L7;
        r9 = true;
        goto L8
    }

    public void F(long r1, long r3) {
    }

    public void G(boolean r1) {
    }

    public final void H(int r2) {
        com.yy.weight.extensions.k.J(r());
        O(p(), r2);
        x();
    }

    public void K(boolean r3, boolean r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append("showNoSongPanel isMultiVideo:");
        d0 r6 = this.c;
        if (r6 == null) goto L5;
        Boolean r7 = Boolean.valueOf(r6.k8());
    L6:
        r5.append(r7);
        int r8 = 0;
        m.l("VideoKTVPanelManager", r5.toString(), new Object[0]);
        d0 r9 = this.c;
        boolean r0 = true;
        if (r9 != null) goto L9;
    L11:
        boolean r10 = false;
    L12:
        if (r10 == false) goto L29;
        d0 r11 = this.c;
        if (r11 != null) goto L16;
    L18:
        boolean r12 = false;
    L19:
        if (r12 == true) goto L27;
        d0 r13 = this.c;
        if (r13 != null) goto L23;
    L25:
        boolean r14 = false;
    L26:
        if (r14 == false) goto L29;
    L23:
        if (r13.e0() != true) goto L25;
        r14 = true;
    L27:
        int r15 = 12;
    L28:
        y(r15);
        return;
    L16:
        if (r11.d7() != true) goto L18;
        r12 = true;
    L29:
        d0 r16 = this.c;
        if (r16 != null) goto L32;
    L34:
        boolean r17 = false;
    L35:
        if (r17 == false) goto L44;
        d0 r18 = this.c;
        if (r18 != null) goto L39;
    L41:
        boolean r19 = false;
    L42:
        if (r19 == false) goto L44;
        r15 = 8;
        goto L28
    L39:
        if (r18.O8() != true) goto L41;
        r19 = true;
    L44:
        d0 r20 = this.c;
        if (r20 != null) goto L47;
    L49:
        boolean r21 = false;
    L50:
        if (r21 == false) goto L52;
        y(6);
        r().R3(true);
        return;
    L52:
        d0 r22 = this.c;
        if (r22 != null) goto L55;
    L57:
        r0 = false;
    L58:
        g r23 = r();
        if (r0 == false) goto L61;
        r8 = 5;
    L61:
        r23.setType(r8);
        return;
    L55:
        if (r22.d7() != true) goto L57;
    L47:
        if (r20.k8() != true) goto L49;
        r21 = true;
        goto L50
    L32:
        if (r16.k8() != true) goto L34;
        r17 = true;
        goto L35
    L9:
        if (r9.k8() != true) goto L11;
        r10 = true;
        goto L12
    L5:
        r7 = null;
        goto L6
    }

    public final void L(int r2) {
        com.yy.weight.extensions.k.J(p());
        O(r(), r2);
        r().N3();
    }

    public void N(boolean r4, boolean r5, @Nullable KTVRoomSongInfo r6) {
        StringBuilder r7 = new StringBuilder();
        r7.append("showSingingPanel,  isMultiVideo:");
        d0 r8 = this.c;
        if (r8 == null) goto L5;
        Boolean r9 = Boolean.valueOf(r8.k8());
    L6:
        r7.append(r9);
        r7.append(" isSinger=%b");
        boolean r10 = true;
        m.l("VideoKTVPanelManager", r7.toString(), new Object[]{Boolean.valueOf(r4)});
        d0 r11 = this.c;
        if (r11 != null) goto L9;
    L11:
        boolean r12 = false;
    L12:
        if (r12 == false) goto L29;
        d0 r13 = this.c;
        if (r13 != null) goto L16;
    L18:
        boolean r14 = false;
    L19:
        if (r14 == true) goto L27;
        d0 r15 = this.c;
        if (r15 != null) goto L23;
    L25:
        boolean r16 = false;
    L26:
        if (r16 == false) goto L29;
    L23:
        if (r15.e0() != true) goto L25;
        r16 = true;
    L27:
        int r17 = 12;
    L28:
        A(r17);
    L71:
        r().getBinding().q.C();
        this.l = 0;
        return;
    L16:
        if (r13.d7() != true) goto L18;
        r14 = true;
    L29:
        d0 r18 = this.c;
        if (r18 != null) goto L32;
    L34:
        boolean r19 = false;
    L35:
        if (r19 == false) goto L45;
        d0 r20 = this.c;
        if (r20 != null) goto L39;
    L41:
        boolean r21 = false;
    L42:
        if (r21 == false) goto L45;
        if (r4 == false) goto L45;
        r17 = 10;
        goto L28
    L39:
        if (r20.O8() != true) goto L41;
        r21 = true;
    L45:
        d0 r22 = this.c;
        if (r22 != null) goto L48;
    L50:
        boolean r23 = false;
    L51:
        if (r23 == false) goto L60;
        d0 r24 = this.c;
        if (r24 != null) goto L55;
    L57:
        boolean r25 = false;
    L58:
        if (r25 == false) goto L60;
        r17 = 8;
        goto L28
    L55:
        if (r24.O8() != true) goto L57;
        r25 = true;
    L60:
        d0 r26 = this.c;
        if (r26 != null) goto L63;
    L65:
        r10 = false;
    L66:
        if (r10 == false) goto L68;
        r17 = 6;
        goto L28
    L68:
        if (r4 == false) goto L70;
        r().setType(4);
        r().R3(false);
        goto L71
    L70:
        r().setType(2);
        goto L71
    L63:
        if (r26.k8() != true) goto L65;
    L48:
        if (r22.k8() != true) goto L50;
        r23 = true;
        goto L51
    L32:
        if (r18.k8() != true) goto L34;
        r19 = true;
        goto L35
    L9:
        if (r11.k8() != true) goto L11;
        r12 = true;
        goto L12
    L5:
        r9 = null;
        goto L6
    }

    public final void Q(@NotNull com.yy.hiyo.channel.cbase.module.ktv.base.k r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        r().setCanMini(r3.b());
        r().setCanCancel(r3.a());
        r().setCanSetting(r3.d());
        r().setCanMute(r3.c());
    }

    public void R(int r8, int r9) {
        m.l("VideoKTVPanelManager", "updateLyricTime, time=%d, total=%d", new Object[]{Integer.valueOf(r8), Integer.valueOf(r9)});
        if (r8 < 1000) goto L5;
    L7:
        this.l = r8;
        long r5 = r8;
        r().getBinding().r.F(r5);
        ((KTVLyricView) p().findViewById(R.id.miniLyricView)).F(r5);
        int r10 = r8 / 1000;
        int r2 = r10 / 60;
        int r11 = r10 % 60;
        r().getBinding().u.setText(p1.o("%02d:%02d", new Object[]{Integer.valueOf(r2), Integer.valueOf(r11)}));
        r().getBinding().s.setText(p1.o("%02d:%02d", new Object[]{Integer.valueOf(r2), Integer.valueOf(r11)}));
        return;
    L5:
        if ((r9 - this.l) >= 1000) goto L7;
    }

    public final void k(boolean r4) {
        if (this.d != r4) goto L5;
        return;
    L5:
        d0 r0 = this.c;
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L13;
        return;
    L13:
        w();
        d0 r2 = this.c;
        if (r2 != null) goto L16;
    L18:
        boolean r3 = false;
    L19:
        if (r3 == false) goto L22;
        if (r4 == true) goto L22;
        r().setLyricCenter(true);
    L23:
        g r5 = r();
        if (r4 == false) goto L26;
        int r6 = R.drawable.shape_ktv_control_btn_bg_dark;
    L27:
        r5.setBtnBgColor(r6);
        this.d = r4;
        return;
    L26:
        r6 = R.drawable.shape_ktv_control_btn_bg;
    L22:
        r().setLyricCenter(false);
        goto L23
    L16:
        if (r2.d7() == true) goto L18;
        r3 = true;
        goto L19
    L8:
        if (r0.k8() != true) goto L10;
        r1 = true;
        goto L11
    }

    public final void l() {
        m.l("VideoKTVPanelManager", "closePanel", new Object[0]);
        this.a.removeAllViews();
    }

    public final void m(@Nullable KTVRoomSongInfo r1) {
        x();
    }

    public final void n(int r1) {
        x();
    }

    public void o() {
        if (this.f == false) goto L5;
        ((SVGAImageView) p().findViewById(R.id.miniSvga)).I();
        ((SVGAImageView) p().findViewById(R.id.miniSvga)).setOnClickListener(null);
    L5:
        this.f = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L15;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L15;
        return;
    L11:
        if (r5.getId() != R.id.ktvImage) goto L13;
    L15:
        this.j = false;
        L(-1);
        f.a.x0();
        return;
    L5:
        if (r5.getId() != R.id.miniSvga) goto L7;
        r2 = true;
        goto L8
    }

    @NotNull
    public final e0 q() {
        return this.b;
    }

    public boolean t() {
        return r().getBinding().r.n();
    }

    public void u(@Nullable String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        r().getBinding().r.u(new File(r4));
        ((KTVLyricView) p().findViewById(R.id.miniLyricView)).u(new File(r4));
        return;
    L11:
        r().getBinding().r.w();
        ((KTVLyricView) p().findViewById(R.id.miniLyricView)).w();
        return;
    L4:
        if (kotlin.text.h.C(r4) == true) goto L7;
        r0 = false;
        goto L9
    }

    public void v(boolean r2) {
        r().R3(r2);
    }
}
