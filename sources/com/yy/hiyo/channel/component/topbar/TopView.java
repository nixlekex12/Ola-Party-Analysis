package com.yy.hiyo.channel.component.topbar;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.familygroup.FamilyMoreView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class TopView extends YYConstraintLayout implements g, View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @Nullable
    private RoundConerImageView A;

    @Nullable
    private RecycleImageView B;

    @Nullable
    private YYSvgaImageView C;

    @Nullable
    private com.yy.hiyo.channel.component.topbar.a D;
    private int E;
    private int F;
    private boolean G;
    private long H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Drawable f943J;
    private final Drawable K;
    private final Drawable L;

    @Nullable
    private Context d;

    @Nullable
    private YYTextView f;

    @Nullable
    private TextSwitcher g;

    @Nullable
    private ImageListView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private RecycleImageView l;

    @Nullable
    private RecycleImageView m;

    @Nullable
    private RecycleImageView n;

    @Nullable
    private FamilyMoreView o;

    @Nullable
    private RecycleImageView p;

    @Nullable
    private YYImageView q;

    @Nullable
    private e r;

    @Nullable
    private com.yy.weight.bubble.g s;

    @Nullable
    private YYImageView t;

    @Nullable
    private YYTextView u;

    @Nullable
    private YYTextView v;

    @Nullable
    private View w;

    @Nullable
    private View x;

    @Nullable
    private ViewStub y;

    @Nullable
    private View z;

    public static final class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ TopView a;

        a(TopView r1) {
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
            YYSvgaImageView r0 = TopView.z3(this.a);
            if (r0 == null) goto L5;
            com.yy.weight.extensions.k.E(r0);
        L5:
            FamilyMoreView r1 = this.a.getMoreIv();
            if (r1 == null) goto L9;
            com.yy.weight.extensions.k.Y(r1);
        L9:
            if (TopView.B3(this.a) == true) goto L14;
            e r2 = TopView.y3(this.a);
            if (r2 == null) goto L15;
            r2.d3(false);
            return;
        L15:
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class b implements ViewSwitcher.ViewFactory {
        final /* synthetic */ TopView a;

        b(TopView r1) {
            this.a = r1;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        @NotNull
        public View makeView() {
            YYTextView r0 = new YYTextView(TopView.w3(this.a));
            r0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            r0.setGravity(16);
            r0.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
            TopView.C3(this.a, r0);
            r0.setCompoundDrawablePadding(com.yy.appbase.f.B);
            r0.setTextColor(x0.b(R.color.color_ffffff));
            return r0;
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TopView a;
        final /* synthetic */ int b;

        c(TopView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            YYSvgaImageView r0 = TopView.z3(this.a);
            if (r0 == null) goto L5;
            com.yy.weight.extensions.k.Y(r0);
        L5:
            FamilyMoreView r1 = this.a.getMoreIv();
            if (r1 == null) goto L8;
            com.yy.weight.extensions.k.E(r1);
        L8:
            YYSvgaImageView r2 = TopView.z3(this.a);
            if (r2 == null) goto L12;
            r2.setLoops(TopView.v3(this.a, r4, this.b));
        L12:
            YYSvgaImageView r5 = TopView.z3(this.a);
            if (r5 == null) goto L15;
            r5.A();
        L15:
            e r6 = TopView.y3(this.a);
            if (r6 == null) goto L19;
            r6.d3(true);
            return;
        }
    }

    public TopView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.F = R.drawable.ico_top_setting;
        this.I = true;
        this.f943J = x0.e(R.drawable.ico_top_online_auto_rtl);
        this.K = x0.e(R.drawable.ico_top_online_reddot_auto_rtl);
        this.L = x0.e(R.drawable.ico_top_invite_auto_rtl);
        this.d = r2;
        D3();
    }

    public TopView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.F = R.drawable.ico_top_setting;
        this.I = true;
        this.f943J = x0.e(R.drawable.ico_top_online_auto_rtl);
        this.K = x0.e(R.drawable.ico_top_online_reddot_auto_rtl);
        this.L = x0.e(R.drawable.ico_top_invite_auto_rtl);
        this.d = r2;
        D3();
    }

    public TopView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.F = R.drawable.ico_top_setting;
        this.I = true;
        this.f943J = x0.e(R.drawable.ico_top_online_auto_rtl);
        this.K = x0.e(R.drawable.ico_top_online_reddot_auto_rtl);
        this.L = x0.e(R.drawable.ico_top_invite_auto_rtl);
        this.d = r2;
        D3();
    }

    public static final /* synthetic */ boolean B3(TopView r0) {
        return r0.G;
    }

    public static final /* synthetic */ void C3(TopView r0, YYTextView r1) {
        r0.setTvSwitchBg(r1);
    }

    private final int H3(z r3, int r4) {
        if (r3 == null) goto L6;
        if (r4 > 0) goto L5;
        return 8;
    L5:
        return kotlin.math.a.b(r4 / ((1.0f / r3.s()) * r3.w()));
    L6:
        return 8;
    }

    private final void J3() {
        e r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        View r2 = this.x;
        if (r1 == false) goto L13;
        if (r2 == null) goto L18;
        Drawable r3 = x0.e(R.drawable.bg_0_38_000000);
    L16:
        r2.setBackground(r3);
        return;
    L18:
        return;
    L13:
        if (r2 == null) goto L19;
        r3 = null;
        goto L16
    L19:
        return;
    L5:
        if (r0.Jd() != true) goto L7;
        goto L7
    }

    private final void K3() {
        e r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L13;
        View r2 = this.w;
        if (r2 == null) goto L14;
        r2.setOnClickListener(this);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r0.Jd() != true) goto L7;
        goto L7
    }

    private final void M3() {
        View r0 = LayoutInflater.from(this.d).inflate(R.layout.layout_speed_up_tip, null);
        BubbleFrameLayout r1 = (BubbleFrameLayout) r0.findViewById(R.id.lsu_root);
        r1.setFillColor(x0.b(R.color.color_24BDF9));
        r1.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r1);
        this.s = r2;
        Intrinsics.e(r2);
        r2.m(true);
        com.yy.weight.bubble.g r3 = this.s;
        Intrinsics.e(r3);
        r3.l(true);
        com.yy.weight.bubble.g r4 = this.s;
        Intrinsics.e(r4);
        r4.k(5000);
        com.yy.weight.bubble.g r5 = this.s;
        Intrinsics.e(r5);
        r5.setOnDismissListener(new m());
    }

    private static final void N3() {
    }

    private static final void O3() {
        d1.u("key_channel_new_background_guide", false);
    }

    private static final void P3(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$bubbleWindow");
        r1.dismiss();
    }

    private final void Q3() {
        if ((this.E & 15) <= 0) goto L8;
        RecycleImageView r0 = this.p;
        if (r0 == null) goto L14;
        int r1 = 0;
    L12:
        r0.setVisibility(r1);
        return;
    L14:
        return;
    L8:
        r0 = this.p;
        if (r0 == null) goto L15;
        r1 = 8;
        goto L12
    }

    private final void R3() {
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r0.i();
        r0.C5();
        r0.t5();
        r0.W3();
    }

    private final void S3() {
        e r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L13;
        RecycleImageView r2 = this.l;
        if (r2 == null) goto L14;
        r2.setImageResource(R.drawable.ico_top_new_share);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r0.g8() != true) goto L7;
        goto L7
    }

    private final void T3() {
        TextSwitcher r0 = this.g;
        View r1 = null;
        if (r0 == null) goto L5;
        View r2 = r0.getCurrentView();
    L6:
        YYTextView r3 = (YYTextView) r2;
        if (r3 == null) goto L9;
        setTvSwitchBg(r3);
    L9:
        TextSwitcher r4 = this.g;
        if (r4 == null) goto L12;
        r1 = r4.getNextView();
    L12:
        YYTextView r5 = (YYTextView) r1;
        if (r5 == null) goto L16;
        setTvSwitchBg(r5);
        return;
    L16:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void r3() {
        N3();
    }

    public static /* synthetic */ void s3(View r0) {
        setFamilyPartyShow$lambda$13$lambda$12(r0);
    }

    private static final void setFamilyPartyShow$lambda$13$lambda$12(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        r1.requestFocus();
    }

    private final void setOnlinePeopleDisplayNum(long r2) {
        TextSwitcher r0 = this.g;
        if (r0 == null) goto L5;
        View r1 = r0.getNextView();
    L7:
        if (((YYTextView) r1) == null) goto L10;
        setOnLineTvSwitchText(String.valueOf(r2));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void setTvSwitchBg(YYTextView r6) {
        e r0 = this.r;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        r6.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, this.f943J, null);
        r6.setPadding(0, 0, 0, 0);
        r6.setBackground(x0.e(R.color.transparent));
        float r2 = 12.0f;
    L12:
        r6.setTextSize(2, r2);
        return;
    L11:
        r6.setPadding(w0.d(7.0f), w0.d(1.5f), w0.d(7.0f), w0.d(1.0f));
        r6.setBackground(x0.e(R.drawable.bg_33000000_9));
        r2 = 10.0f;
        goto L12
    L5:
        if (r0.Jd() == true) goto L7;
        r1 = true;
        goto L9
    }

    public static /* synthetic */ void t3(com.yy.weight.bubble.g r0) {
        P3(r0);
    }

    public static /* synthetic */ void u3() {
        O3();
    }

    public static final /* synthetic */ int v3(TopView r0, z r1, int r2) {
        return r0.H3(r1, r2);
    }

    public static final /* synthetic */ Context w3(TopView r0) {
        return r0.d;
    }

    public static final /* synthetic */ e y3(TopView r0) {
        return r0.r;
    }

    public static final /* synthetic */ YYSvgaImageView z3(TopView r0) {
        return r0.C;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A1() {
        TextSwitcher r0 = this.g;
        if (r0 == null) goto L6;
        r0.setInAnimation(AnimationUtils.loadAnimation(this.d, R.anim.online_in_animation));
    L6:
        TextSwitcher r1 = this.g;
        if (r1 == null) goto L11;
        r1.setOutAnimation(AnimationUtils.loadAnimation(this.d, R.anim.online_out_animation));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void A6() {
        g.a.g(this);
    }

    public void D3() {
        View.inflate(this.d, getLayoutId(), this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f = (YYTextView) findViewById(R.id.tv_room_name);
        this.g = (TextSwitcher) findViewById(R.id.tv_online);
        this.h = (ImageListView) findViewById(R.id.avatarListView);
        this.i = (YYTextView) findViewById(R.id.tv_join);
        this.j = (RecycleImageView) findViewById(R.id.iv_lock);
        this.k = (RecycleImageView) findViewById(R.id.iv_private);
        this.l = (RecycleImageView) findViewById(R.id.iv_share);
        this.m = (RecycleImageView) findViewById(R.id.iv_notice);
        this.n = (RecycleImageView) findViewById(R.id.iv_setting);
        this.o = (FamilyMoreView) findViewById(R.id.iv_more);
        this.p = (RecycleImageView) findViewById(R.id.iv_new_bg_point);
        this.q = (YYImageView) findViewById(R.id.iv_back);
        this.w = findViewById(R.id.ll_bottom);
        this.x = findViewById(R.id.avatarListBg);
        this.u = (YYTextView) findViewById(R.id.single_online_tv);
        this.v = (YYTextView) findViewById(R.id.audience_online_tv);
        this.y = (ViewStub) findViewById(R.id.vs_family_party);
        this.B = (RecycleImageView) findViewById(R.id.changeRoomTv);
        this.C = (YYSvgaImageView) findViewById(R.id.svga_activity_guide);
        com.yy.weight.press.c.e(new View[]{this.l, this.n, this.m});
        L3();
        YYTextView r0 = this.f;
        if (r0 == null) goto L5;
        r0.setOnClickListener(this);
    L5:
        TextSwitcher r1 = this.g;
        if (r1 == null) goto L8;
        r1.setOnClickListener(this);
    L8:
        ImageListView r2 = this.h;
        if (r2 == null) goto L11;
        r2.setOnClickListener(this);
    L11:
        YYTextView r3 = this.i;
        if (r3 == null) goto L14;
        r3.setOnClickListener(this);
    L14:
        RecycleImageView r4 = this.l;
        if (r4 == null) goto L17;
        r4.setOnClickListener(this);
    L17:
        RecycleImageView r5 = this.m;
        if (r5 == null) goto L20;
        r5.setOnClickListener(this);
    L20:
        RecycleImageView r6 = this.n;
        if (r6 == null) goto L23;
        r6.setOnClickListener(this);
    L23:
        FamilyMoreView r7 = this.o;
        if (r7 == null) goto L26;
        r7.setOnClickListener(this);
    L26:
        YYImageView r8 = this.q;
        if (r8 == null) goto L29;
        r8.setOnClickListener(this);
    L29:
        YYTextView r9 = this.u;
        if (r9 == null) goto L32;
        r9.setOnClickListener(this);
    L32:
        YYTextView r10 = this.v;
        if (r10 == null) goto L35;
        r10.setOnClickListener(this);
    L35:
        YYSvgaImageView r11 = this.C;
        if (r11 == null) goto L38;
        r11.setOnClickListener(this);
    L38:
        RecycleImageView r12 = this.B;
        if (r12 == null) goto L41;
        r12.setOnClickListener(this);
    L41:
        YYImageView r13 = (YYImageView) findViewById(R.id.iv_speed_up_view);
        this.t = r13;
        if (r13 == null) goto L44;
        r13.setOnClickListener(this);
    L44:
        M3();
        YYSvgaImageView r14 = this.C;
        if (r14 == null) goto L48;
        r14.setCallback(new a(this));
    L48:
        R3();
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void D4(long r1) {
        g.a.F(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void E2(@Nullable String r1, int r2, long r3) {
        g.a.t(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void I5() {
        this.I = true;
        TextSwitcher r1 = this.g;
        if (r1 == null) goto L5;
        View r2 = r1.getNextView();
    L6:
        YYTextView r3 = (YYTextView) r2;
        if (r3 == null) goto L10;
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, this.f943J, null);
        String r0 = x0.l(R.string.title_top_online, new Object[]{Long.valueOf(this.H)});
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_top_online, onLineCount)");
        setOnLineTvSwitchText(r0);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void J4(boolean r2) {
        RecycleImageView r0 = this.m;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public final void L3() {
        TextSwitcher r0 = this.g;
        if (r0 == null) goto L6;
        r0.setFactory(new b(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void N1(int r2) {
        FamilyMoreView r0 = this.o;
        if (r0 == null) goto L6;
        r0.N1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Oa(boolean r2) {
        FamilyMoreView r0 = this.o;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Qb(int r2) {
        FamilyMoreView r0 = this.o;
        if (r0 == null) goto L6;
        r0.t3(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void T7() {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void V4(boolean r5, @Nullable String r6) {
        if (this.y == null) goto L38;
        YYTextView r0 = this.f;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        boolean r2 = false;
    L10:
        if (r2 == false) goto L41;
        ViewStub r3 = this.y;
        Intrinsics.e(r3);
        if (r3.getParent() == null) goto L20;
        if (r5 == false) goto L29;
        ViewStub r7 = this.y;
        Intrinsics.e(r7);
        r7.setLayoutResource(getFamilyPartyId());
        ViewStub r8 = this.y;
        Intrinsics.e(r8);
        View r9 = r8.inflate();
        this.z = r9;
        if (r9 == null) goto L18;
        RoundConerImageView r10 = (RoundConerImageView) r9.findViewById(R.id.riv_avatar);
    L19:
        this.A = r10;
    L25:
        com.yy.base.imageloader.g.R(r10, r6, R.drawable.icon_default_photo);
        goto L29
    L18:
        r10 = null;
    L29:
        final View r11 = this.z;
        if (r11 != null) goto L32;
        return;
    L32:
        if (r11.getVisibility() == 0) goto L35;
        r1 = false;
    L35:
        if (r1 == false) goto L40;
        u.X(new l(r11), 300);
        return;
    L40:
        return;
    L20:
        if (r5 == false) goto L26;
        View r12 = this.z;
        if (r12 == null) goto L24;
        com.yy.weight.extensions.k.Y(r12);
    L24:
        r10 = this.A;
        goto L25
    L26:
        View r13 = this.z;
        if (r13 == null) goto L29;
        com.yy.weight.extensions.k.E(r13);
        goto L29
    L41:
        return;
    L7:
        if (r0.getVisibility() != 0) goto L9;
        r2 = true;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void Y9(boolean r4) {
        g.a.E(this, r4);
        FamilyMoreView r1 = this.o;
        if (r1 == null) goto L5;
        r1.Y9(r4);
    L5:
        if (r4 == false) goto L29;
        e r5 = this.r;
        if (r5 == null) goto L30;
        String r6 = r5.getRoomId();
        if (r6 == null) goto L31;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6);
        String r3 = null;
        if (r2 == null) goto L19;
        y r7 = r2.x();
        if (r7 == null) goto L19;
        ChannelDetailInfo r8 = r7.a1();
        if (r8 == null) goto L19;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L19;
        Boolean r10 = Boolean.valueOf(r9.isFamily());
    L20:
        boolean r11 = com.yy.appbase.extension.a.a(r10);
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6);
        if (r0 == null) goto L27;
        com.yy.hiyo.channel.base.service.plugin.a r12 = r0.R2();
        if (r12 == null) goto L27;
        ChannelPluginData r13 = r12.yf();
        if (r13 == null) goto L27;
        r3 = r13.getPluginId();
    L27:
        com.yy.hiyo.channel.plugins.family.base.g.a.p(r11, r6, r3);
        return;
    L19:
        r10 = null;
        goto L20
    L31:
        return;
    L30:
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void b2() {
        g.a.i(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.r = null;
        setViewVisible(false);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getFamilyOfficialHolder() {
        return g.a.a(this);
    }

    protected int getFamilyPartyId() {
        return R.layout.layout_family_party_top_notice;
    }

    @Nullable
    protected final YYImageView getImgBack() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getJoinView() {
        return g.a.b(this);
    }

    protected int getLayoutId() {
        return R.layout.layout_channel_top_channel;
    }

    protected final Drawable getLeftDrawable() {
        return this.L;
    }

    @Nullable
    protected final FamilyMoreView getMoreIv() {
        return this.o;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getNoticeHolder() {
        return com.yy.weight.extensions.k.m(this, R.id.topNoticeHolder);
    }

    @Nullable
    protected final RecycleImageView getNoticeIv() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getNoticeView() {
        return this.m;
    }

    protected final long getOnLineCount() {
        return this.H;
    }

    @Nullable
    protected final TextSwitcher getOnlineTvSwitch() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public YYPlaceHolderView getPartyHolder() {
        return g.a.e(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @NotNull
    public Point getRoomNumberPoint() {
        TextSwitcher r0 = this.g;
        if (r0 == null) goto L10;
        int[] r2 = new int[2];
        if (r0 == null) goto L7;
        r0.getLocationInWindow(r2);
    L7:
        r2[1] = r2[1] - SystemUtils.m(this.d);
        int r4 = r2[0];
        TextSwitcher r5 = this.g;
        Intrinsics.e(r5);
        int r6 = r4 + (r5.getWidth() / 2);
        int r1 = r2[1];
        TextSwitcher r3 = this.g;
        Intrinsics.e(r3);
        return new Point(r6, r1 + (r3.getHeight() / 2));
    L10:
        return new Point(-1, -1);
    }

    @Nullable
    protected final RecycleImageView getSettingIv() {
        return this.n;
    }

    @Nullable
    protected final RecycleImageView getShareIv() {
        return this.l;
    }

    protected final boolean getShowOnlineText() {
        return this.I;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    @Nullable
    public View getTopContentView() {
        return g.a.f(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void hideBackBtn() {
        YYImageView r0 = this.q;
        if (r0 == null) goto L7;
        r0.setVisibility(4);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void j1(boolean r4) {
        if (r4 == false) goto L7;
        YYTextView r5 = this.i;
        if (r5 == null) goto L6;
        r5.setTextColor(x0.b(R.color.color_FFC102));
    L6:
        Drawable r6 = x0.e(R.drawable.ico_top_join);
        String r0 = "{\n            joinTv?.se…e.ico_top_join)\n        }";
    L11:
        Intrinsics.checkNotNullExpressionValue(r6, r0);
        r6.setBounds(0, 0, r6.getMinimumWidth(), r6.getMinimumHeight());
        YYTextView r1 = this.i;
        if (r1 == null) goto L15;
        r1.setCompoundDrawables(r6, null, null, null);
        return;
    L15:
        return;
    L7:
        YYTextView r7 = this.i;
        if (r7 == null) goto L10;
        r7.setTextColor(x0.b(R.color.color_7fFFFFFF));
    L10:
        r6 = x0.e(R.drawable.ico_top_join_dis);
        r0 = "{\n            joinTv?.se…o_top_join_dis)\n        }";
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void jb(@NotNull String r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "svgaUrl");
        this.G = false;
        if (TextUtils.isEmpty(r11) == true) goto L6;
        com.yy.appbase.resource.file.e r0 = new com.yy.appbase.resource.file.e(r11, "", null, -1, null, 16, null);
        ResPersistUtils.l(this.C, ResPersistUtils.Dir.GIFT_SVGA, r0, new c(this, r12));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void k9(boolean r5) {
        if (r5 == false) goto L4;
        int r6 = R.drawable.ico_top_online_reddot_auto_rtl;
    L5:
        this.f943J = x0.e(r6);
        TextSwitcher r7 = this.g;
        if (r7 == null) goto L8;
        View r8 = r7.getNextView();
    L9:
        YYTextView r9 = (YYTextView) r8;
        if (r9 == null) goto L13;
        r9.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, this.f943J, null);
        String r10 = x0.l(R.string.title_top_online, new Object[]{Long.valueOf(this.H)});
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_top_online, onLineCount)");
        setOnLineTvSwitchText(r10);
        return;
    L13:
        return;
    L8:
        r8 = null;
        goto L9
    L4:
        r6 = R.drawable.ico_top_online_auto_rtl;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void n9(boolean r2) {
        RecycleImageView r0 = this.l;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "v");
        int r7 = r6.getId();
        if (r7 != R.id.iv_back) goto L8;
        com.yy.hiyo.channel.component.topbar.a r8 = this.D;
        if (r8 == null) goto L130;
        r8.clickBack();
        return;
    L130:
        return;
    L8:
        if (r7 != R.id.tv_online) goto L13;
        com.yy.hiyo.channel.component.topbar.a r9 = this.D;
        if (r9 == null) goto L132;
    L11:
        r9.a();
        return;
    L132:
        return;
    L13:
        if (r7 != R.id.tv_room_name) goto L18;
        r9 = this.D;
        if (r9 != null) goto L11;
        return;
    L18:
        if (r7 != R.id.avatarListView) goto L23;
        r9 = this.D;
        if (r9 != null) goto L11;
        return;
    L23:
        if (r7 != R.id.ll_bottom) goto L28;
        r9 = this.D;
        if (r9 != null) goto L11;
        return;
    L28:
        if (r7 != R.id.tv_join) goto L33;
        com.yy.hiyo.channel.component.topbar.a r10 = this.D;
        if (r10 == null) goto L137;
        r10.d();
        return;
    L137:
        return;
    L33:
        if (r7 != R.id.iv_share) goto L38;
        com.yy.hiyo.channel.component.topbar.a r11 = this.D;
        if (r11 == null) goto L139;
        r11.c();
        return;
    L139:
        return;
    L38:
        if (r7 != R.id.iv_notice) goto L43;
        com.yy.hiyo.channel.component.topbar.a r12 = this.D;
        if (r12 == null) goto L141;
        r12.k();
        return;
    L141:
        return;
    L43:
        if (r7 != R.id.iv_setting) goto L48;
        com.yy.hiyo.channel.component.topbar.a r13 = this.D;
        if (r13 == null) goto L143;
        r13.e();
        return;
    L143:
        return;
    L48:
        if (r7 != R.id.svga_activity_guide) goto L65;
        this.G = true;
        YYSvgaImageView r14 = this.C;
        if (r14 == null) goto L52;
        r14.I();
    L52:
        com.yy.hiyo.channel.component.topbar.a r15 = this.D;
        if (r15 == null) goto L62;
        FamilyMoreView r0 = this.o;
        if (r0 == null) goto L60;
        Object r1 = r0.getTag(R.id.yy_common_data);
        if (r1 == null) goto L60;
        String r2 = r1.toString();
        if (r2 == null) goto L60;
    L61:
        r15.g(r2);
    L60:
        r2 = "";
    L62:
        FamilyMoreView r16 = this.o;
        if (r16 == null) goto L145;
        r16.setTag(R.id.yy_common_data, "");
        return;
    L145:
        return;
    L65:
        String r4 = null;
        if (r7 != R.id.iv_more) goto L109;
        com.yy.hiyo.channel.component.topbar.a r17 = this.D;
        if (r17 == null) goto L77;
        FamilyMoreView r3 = this.o;
        if (r3 == null) goto L75;
        Object r5 = r3.getTag(R.id.yy_common_data);
        if (r5 == null) goto L75;
        String r18 = r5.toString();
        if (r18 == null) goto L75;
    L76:
        r17.g(r18);
    L75:
        r18 = "";
    L77:
        FamilyMoreView r19 = this.o;
        if (r19 == null) goto L80;
        r19.setTag(R.id.yy_common_data, "");
    L80:
        FamilyMoreView r20 = this.o;
        if (r20 == null) goto L83;
        Boolean r21 = Boolean.valueOf(r20.s3());
    L85:
        if (com.yy.appbase.extension.a.a(r21) == false) goto L147;
        e r22 = this.r;
        if (r22 == null) goto L148;
        String r23 = r22.getRoomId();
        if (r23 == null) goto L149;
        com.yy.hiyo.channel.base.service.j r24 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r23);
        if (r24 == null) goto L99;
        y r25 = r24.x();
        if (r25 == null) goto L99;
        ChannelDetailInfo r26 = r25.a1();
        if (r26 == null) goto L99;
        ChannelInfo r27 = r26.baseInfo;
        if (r27 == null) goto L99;
        Boolean r28 = Boolean.valueOf(r27.isFamily());
    L100:
        boolean r29 = com.yy.appbase.extension.a.a(r28);
        com.yy.hiyo.channel.base.service.j r30 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r23);
        if (r30 == null) goto L107;
        com.yy.hiyo.channel.base.service.plugin.a r31 = r30.R2();
        if (r31 == null) goto L107;
        ChannelPluginData r32 = r31.yf();
        if (r32 == null) goto L107;
        r4 = r32.getPluginId();
    L107:
        com.yy.hiyo.channel.plugins.family.base.g.a.o(r29, r23, r4);
        return;
    L99:
        r28 = null;
        goto L100
    L149:
        return;
    L148:
        return;
    L147:
        return;
    L83:
        r21 = null;
        goto L85
    L109:
        if (r7 != R.id.iv_speed_up_view) goto L111;
        return;
    L111:
        if (r7 != R.id.single_online_tv) goto L116;
        r9 = this.D;
        if (r9 != null) goto L11;
        return;
    L116:
        if (r7 != R.id.audience_online_tv) goto L125;
        com.yy.hiyo.channel.component.topbar.a r33 = this.D;
        if (r33 == null) goto L120;
        r33.a();
    L120:
        RoomTrack r34 = RoomTrack.INSTANCE;
        e r35 = this.r;
        if (r35 == null) goto L123;
        r4 = r35.getRoomId();
    L123:
        r34.onMultiVideoRoomAudienceClickPeoloeNum(r4);
        return;
    L125:
        if (r7 != R.id.changeRoomTv) goto L154;
        com.yy.hiyo.channel.component.topbar.a r36 = this.D;
        if (r36 == null) goto L155;
        r36.f();
        return;
    L155:
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void r4() {
        g.a.r(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineText(long r5) {
        YYTextView r0 = this.v;
        if (r0 == null) goto L7;
        r0.setText(x0.l(R.string.multi_video_on_air_num, new Object[]{Long.valueOf(r5)}));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setAudienceOnlineVisibly(boolean r1) {
        if (r1 == false) goto L6;
        YYTextView r2 = this.v;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L10:
        return;
    L6:
        YYTextView r3 = this.v;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.E(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setBg(@Nullable String r1) {
        g.a.n(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChangeRoomVisibly(boolean r1) {
        if (r1 == false) goto L6;
        RecycleImageView r2 = this.B;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L10:
        return;
    L6:
        RecycleImageView r3 = this.B;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.E(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setChannelMemberNum(long r1) {
        g.a.p(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setContentLayoutStatus(boolean r2) {
        if (r2 == false) goto L9;
        YYTextView r3 = this.f;
        if (r3 == null) goto L6;
        com.yy.weight.extensions.k.Y(r3);
    L6:
        View r4 = this.w;
        if (r4 == null) goto L25;
        com.yy.weight.extensions.k.Y(r4);
        return;
    L25:
        return;
    L9:
        YYTextView r5 = this.f;
        if (r5 == null) goto L12;
        com.yy.weight.extensions.k.J(r5);
    L12:
        View r6 = this.w;
        if (r6 == null) goto L15;
        com.yy.weight.extensions.k.J(r6);
    L15:
        View r7 = this.z;
        boolean r0 = false;
        if (r7 != null) goto L18;
    L20:
        if (r0 == false) goto L27;
        View r8 = this.z;
        if (r8 == null) goto L28;
        com.yy.weight.extensions.k.E(r8);
        return;
    L28:
        return;
    L27:
        return;
    L18:
        if (r7.getVisibility() != 0) goto L20;
        r0 = true;
        goto L20
    }

    protected final void setImgBack(@Nullable YYImageView r1) {
        this.q = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setJoinView(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setLockView(int r2) {
        if (r2 != 0) goto L4;
        RecycleImageView r3 = this.j;
        if (r3 == null) goto L18;
        int r0 = 8;
    L14:
        r3.setVisibility(r0);
        return;
    L18:
        return;
    L4:
        if (r2 != 1) goto L16;
        r3 = this.j;
        if (r3 == null) goto L17;
        r0 = 0;
        goto L14
    L17:
        return;
    }

    protected final void setMoreIv(@Nullable FamilyMoreView r1) {
        this.o = r1;
    }

    protected final void setNoticeIv(@Nullable RecycleImageView r1) {
        this.m = r1;
    }

    protected final void setOnLineCount(long r1) {
        this.H = r1;
    }

    public final void setOnLineTvSwitchText(@NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r3, "text");
        TextSwitcher r0 = this.g;     // Catch: NullPointerException -> L7
        if (r0 == null) goto L12;
        r0.setText(r3);     // Catch: NullPointerException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("TopView", "setOnLineTvSwitchText: e:" + e, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnViewClickListener(@Nullable com.yy.hiyo.channel.component.topbar.a r1) {
        this.D = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeople(long r4) {
        this.H = r4;
        e r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        setOnlinePeopleDisplayNum(r4);
        return;
    L10:
        I5();
        return;
    L5:
        if (r0.Jd() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setOnlinePeopleDisplay(@Nullable List<UserInfo> r10) {
        ImageListView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        if (r10 == null) goto L8;
        int r1 = r10.size();
    L9:
        List r2 = null;
        if (r1 <= 5) goto L14;
        if (r10 == null) goto L13;
        r10 = r10.subList(0, 5);
        goto L14
    L13:
        r10 = null;
    L14:
        ImageListView r3 = this.h;
        if (r3 == null) goto L27;
        if (r10 == null) goto L24;
        ArrayList r4 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L19:
        if (r11.hasNext() == false) goto L21;
        r4.add(((UserInfo) r11.next()).avatar);
        goto L19
    L21:
        List r12 = r.X0(r4);
        if (r12 == null) goto L24;
        r2 = r.Q(r12);
    L24:
        ImageListView.i(r3, r2, null, 0, 6, null);
        return;
    L27:
        return;
    L8:
        r1 = 0;
        goto L9
    }

    protected final void setOnlineTvSwitch(@Nullable TextSwitcher r1) {
        this.g = r1;
    }

    public void setPresenter(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.r = r2;
        K3();
        J3();
        T3();
        S3();
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((e) r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setPrivateView(int r2) {
        if (r2 != 0) goto L4;
        RecycleImageView r3 = this.k;
        if (r3 == null) goto L18;
        int r0 = 8;
    L14:
        r3.setVisibility(r0);
        return;
    L18:
        return;
    L4:
        if (r2 != 1) goto L16;
        r3 = this.k;
        if (r3 == null) goto L17;
        r0 = 0;
        goto L14
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setRoomName(@Nullable String r2) {
        YYTextView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingHighlight(boolean r1) {
    }

    protected final void setSettingIv(@Nullable RecycleImageView r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSettingPageRedPoint(boolean r1) {
        g.a.v(this, r1);
    }

    protected final void setShareIv(@Nullable RecycleImageView r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowLBSPoint(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.E | 2;
    L5:
        this.E = r2;
        Q3();
        return;
    L4:
        r2 = this.E & 13;
        goto L5
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setShowNewBgPoint(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.E | 1;
    L5:
        this.E = r2;
        Q3();
        return;
    L4:
        r2 = this.E & 14;
        goto L5
    }

    protected final void setShowOnlineText(boolean r1) {
        this.I = r1;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineText(long r5) {
        YYTextView r0 = this.u;
        if (r0 == null) goto L7;
        r0.setText(x0.l(R.string.title_top_online, new Object[]{Long.valueOf(r5)}));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setSingleOnlineVisibly(boolean r1) {
        if (r1 == false) goto L6;
        YYTextView r2 = this.u;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L10:
        return;
    L6:
        YYTextView r3 = this.u;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.E(r3);
        return;
    }

    public void setTopSetting(int r1) {
        this.F = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void setViewVisible(boolean r1) {
        if (r1 == false) goto L4;
        com.yy.weight.extensions.k.Y(this);
        return;
    L4:
        com.yy.weight.extensions.k.E(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void wb(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "bannerIds");
        FamilyMoreView r0 = this.o;
        if (r0 == null) goto L5;
        r0.t3(R.drawable.ic_channel_family_fire2);
    L5:
        FamilyMoreView r1 = this.o;
        if (r1 == null) goto L8;
        r1.N1(R.drawable.ic_channel_family_fire);
    L8:
        FamilyMoreView r2 = this.o;
        if (r2 == null) goto L12;
        r2.setTag(R.id.yy_common_data, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y7(@NotNull t<FamilyLvConf> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.channel.component.topbar.g
    public void y9() {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r1.setText(x0.k(R.string.tips_channel_have_new_background));
        r1.setFillColor(com.yy.base.utils.i.e("#59cb31"));
        r1.setCornerRadius(w0.d(3.0f));
        final com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r1);
        r2.setOnDismissListener(new n());
        r2.r(this.n, BubbleStyle.ArrowDirection.Up, w0.d(5.0f));
        u.X(new o(r2), 5000);
    }
}
