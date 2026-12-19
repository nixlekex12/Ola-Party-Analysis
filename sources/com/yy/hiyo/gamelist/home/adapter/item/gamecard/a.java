package com.yy.hiyo.gamelist.home.adapter.item.gamecard;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.growth.l;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.nativead.f;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.UserTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends BaseGameHolder<CommonGameCardItemData> implements e {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private static final C1888a f968J = null;

    @NotNull
    private final SVGAImageView A;

    @NotNull
    private final SVGAImageView B;

    @NotNull
    private final RoundImageView C;
    private final View D;
    private final YYPlaceHolderView E;
    private boolean F;

    @Nullable
    private Function0<Unit> G;
    private boolean H;

    @Nullable
    private b I;

    @NotNull
    private final View q;

    @NotNull
    private final YYTextView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final CustomViewFlipper t;

    @NotNull
    private final TextView u;

    @NotNull
    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a v;

    @NotNull
    private final RecycleImageView w;

    @NotNull
    private final FlagIconWrapper x;

    @NotNull
    private final RoundImageView y;

    @NotNull
    private final RecycleImageView z;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.gamecard.a$a, reason: collision with other inner class name */
    private static final class C1888a {
        private C1888a() {
        }

        public /* synthetic */ C1888a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b implements Runnable {
        private final int a;
        final /* synthetic */ a b;

        public b(a r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.o0(null);
            a.Y(this.b).e(this.a);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.gamecard.a$c$a, reason: collision with other inner class name */
        public static final class C1889a extends g {
            final /* synthetic */ a a;

            C1889a(a r1) {
                this.a = r1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
            public void onFinished() {
                m.l("CommonGameCardItemHolder", "mSvgaCardWipe finish " + ((CommonGameCardItemData) this.a.w()).getId(), new Object[0]);
                k.E(a.Z(this.a));
            }
        }

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("CommonGameCardItemHolder", "mSvgaCardWipe loadSvga onFailed", new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            m.l("CommonGameCardItemHolder", "mSvgaCardWipe loadSvga onFinished  " + ((CommonGameCardItemData) this.a.w()).getId(), new Object[0]);
            a.Z(this.a).setLoops(1);
            a.Z(this.a).setVideoItem(r4);
            a.Z(this.a).setCallback(new C1889a(this.a));
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;
        final /* synthetic */ CommonGameCardItemData b;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.gamecard.a$d$a, reason: collision with other inner class name */
        public static final class C1890a extends g {
            final /* synthetic */ a a;

            C1890a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
                super.b(r1, r2);
                if (r1 != 0) goto L5;
                k.E(a.X(this.a));
                ToastUtils.l(this.a.itemView.getContext(), R.string.home_list_user_tag_guide_finish_tips);
                return;
            L5:
                if (r1 != 15) goto L14;
                k.Y(a.X(this.a));
                k.E(a.a0(this.a));
                Function0 r3 = a.b0(this.a);
                if (r3 == null) goto L10;
                r3.invoke();
            L10:
                a.d0(this.a, null);
                d1.u("key_has_shown_interest_label_guide", true);
                a.c0(this.a, true);
                return;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
            public void onFinished() {
                m.l("CommonGameCardItemHolder", "userTagAnim play finish " + ((CommonGameCardItemData) this.a.w()).getId(), new Object[0]);
            }
        }

        d(a r1, CommonGameCardItemData r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.l("CommonGameCardItemHolder", "load userTagAnim failed " + ((CommonGameCardItemData) this.a.w()).getId(), new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            m.l("CommonGameCardItemHolder", "load userTagAnim finish " + ((CommonGameCardItemData) this.a.w()).getId(), new Object[0]);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            String r2 = this.b.getUserTagIconUrl();
            Intrinsics.e(r2);
            r0.o(r2, "img_24");
            a.a0(this.a).setLoops(1);
            a.a0(this.a).setClearsAfterStop(false);
            a.a0(this.a).setFillMode(SVGAImageView.FillMode.Forward);
            a.a0(this.a).x(r5, r0);
            a.a0(this.a).setCallback(new C1890a(this.a));
        }
    }

    static {
        f968J = new C1888a(null);
    }

    public a(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6, w0.d(80.0f));
        View r0 = r6.findViewById(R.id.icon_card_fl);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.icon_card_fl)");
        this.q = r0;
        View r1 = r6.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.r = (YYTextView) r1;
        View r2 = r6.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_desc)");
        this.s = (YYTextView) r2;
        View r3 = r6.findViewById(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.play_num_flipper)");
        CustomViewFlipper r4 = (CustomViewFlipper) r3;
        this.t = r4;
        View r5 = r6.findViewById(R.id.tv_play);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_play)");
        this.u = (TextView) r5;
        com.yy.hiyo.gamelist.home.ui.widget.flipper.a r7 = new com.yy.hiyo.gamelist.home.ui.widget.flipper.a();
        this.v = r7;
        View r8 = r6.findViewById(R.id.iv_coin_logo);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.iv_coin_logo)");
        this.w = (RecycleImageView) r8;
        View r9 = r6.findViewById(R.id.flagIconHolder);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.flagIconHolder)");
        this.x = new FlagIconWrapper((YYPlaceHolderView) r9);
        View r10 = r6.findViewById(R.id.mIvUserTagBg);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.mIvUserTagBg)");
        RoundImageView r11 = (RoundImageView) r10;
        this.y = r11;
        View r12 = r6.findViewById(R.id.mIvUserTagIcon);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.mIvUserTagIcon)");
        this.z = (RecycleImageView) r12;
        View r13 = r6.findViewById(R.id.mSvgaCardWipe);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.mSvgaCardWipe)");
        this.A = (SVGAImageView) r13;
        View r14 = r6.findViewById(R.id.mSvgaUserTag);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.mSvgaUserTag)");
        this.B = (SVGAImageView) r14;
        View r15 = r6.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.icon_card_bg)");
        this.C = (RoundImageView) r15;
        this.D = r6.findViewById(R.id.normalLayout);
        this.E = (YYPlaceHolderView) r6.findViewById(R.id.adHolder);
        this.F = d1.g("key_has_shown_interest_label_guide", false);
        r7.d(x0.d(R.dimen.new_home_desc));
        r7.c(x0.b(R.color.color_bbbbbb));
        r4.setAdapter(r7);
        r4.setFlipInterval(4000);
        r4.setRandOffset(1000);
        com.yy.weight.press.d.c(r6);
        if (e0.i() == false) goto L5;
        r11.r(false, true, false, false);
        return;
    L5:
        r11.r(true, false, false, false);
    }

    public static final /* synthetic */ RecycleImageView X(a r0) {
        return r0.z;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.ui.widget.flipper.a Y(a r0) {
        return r0.v;
    }

    public static final /* synthetic */ SVGAImageView Z(a r0) {
        return r0.A;
    }

    public static final /* synthetic */ SVGAImageView a0(a r0) {
        return r0.B;
    }

    public static final /* synthetic */ Function0 b0(a r0) {
        return r0.G;
    }

    public static final /* synthetic */ void c0(a r0, boolean r1) {
        r0.F = r1;
    }

    public static final /* synthetic */ void d0(a r0, Function0 r1) {
        r0.G = r1;
    }

    private final void e0(int r2) {
        b r0 = this.I;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        b r1 = new b(this, r2);
        this.I = r1;
        u.U(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean f0() {
        if (((CommonGameCardItemData) w()).getAd() == null) goto L14;
        ItemAdvertising r0 = ((CommonGameCardItemData) w()).getAd();
        if (r0 == null) goto L7;
        Integer r1 = r0.ad_loc_id;
    L8:
        if (r1 != null) goto L10;
        int r2 = 0;
    L11:
        if (r2 <= 0) goto L15;
        return true;
    L15:
        return false;
    L10:
        r2 = r1.intValue();
        goto L11
    L7:
        r1 = null;
        goto L8
    L14:
        return false;
    }

    private final void g0(View r1, int r2) {
        r1.getLayoutParams().height = r2;
    }

    private final void h0(View r4, com.yy.hiyo.gamelist.home.adapter.item.gamecard.d r5) {
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        int r1 = 0;
        if (r5 == null) goto L5;
        int r2 = r5.c();
    L6:
        r0.width = r2;
        ViewGroup.LayoutParams r6 = r4.getLayoutParams();
        if (r5 == null) goto L9;
        int r3 = r5.b();
    L10:
        r6.height = r3;
        ViewGroup.LayoutParams r7 = this.q.getLayoutParams();
        if (r5 == null) goto L13;
        int r8 = r5.a();
    L14:
        r7.height = r8;
        ViewGroup.LayoutParams r9 = this.B.getLayoutParams();
        if (r5 == null) goto L17;
        int r10 = r5.c();
    L18:
        r9.width = r10;
        ViewGroup.LayoutParams r11 = this.B.getLayoutParams();
        if (r5 == null) goto L21;
        int r12 = r5.a();
    L22:
        r11.height = r12;
        ViewGroup.LayoutParams r13 = this.A.getLayoutParams();
        if (r5 == null) goto L25;
        int r14 = r5.c();
    L26:
        r13.width = r14;
        ViewGroup.LayoutParams r15 = this.A.getLayoutParams();
        if (r5 == null) goto L29;
        int r16 = r5.a();
    L30:
        r15.height = r16;
        ViewGroup.LayoutParams r17 = this.C.getLayoutParams();
        if (r5 == null) goto L33;
        int r18 = r5.a();
    L34:
        r17.height = r18;
        ViewGroup.LayoutParams r19 = this.C.getLayoutParams();
        if (r5 == null) goto L37;
        r1 = r5.c();
    L37:
        r19.width = r1;
        return;
    L33:
        r18 = 0;
        goto L34
    L29:
        r16 = 0;
        goto L30
    L25:
        r14 = 0;
        goto L26
    L21:
        r12 = 0;
        goto L22
    L17:
        r10 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r3 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    private final void i0(CommonGameCardItemData r1, View r2) {
        h0(r2, r1.getLayoutParamInfo());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j0(CommonGameCardItemData r6) {
        String r0 = r6.getUserTagIconUrl();
        if (r0 != null) goto L5;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == true) goto L14;
        k.E(this.y);
        k.E(this.z);
        k.E(this.A);
        k.E(this.B);
        return;
    L14:
        k.Y(this.y);
        k.Y(this.z);
        k.E(this.A);
        k.E(this.B);
        k.q(this.z, r6.getUserTagIconUrl(), 20, 20);
        StringBuilder r2 = new StringBuilder();
        r2.append("find user tag ");
        AModuleData r3 = r6.moduleData;
        if (r3 == null) goto L17;
        String r4 = r3.title;
    L18:
        r2.append(r4);
        m.b("CommonGameCardItemHolder", r2.toString(), new Object[0]);
        if (this.F == false) goto L21;
        return;
    L21:
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.gamelist.a.g;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.gamelist.a.i;
        int r8 = ((CommonGameCardItemData) w()).getUiType();
        if (r8 == 0) goto L29;
        if (r8 == 1) goto L29;
        if (r8 != 2) goto L27;
    L30:
        DyResLoader r9 = DyResLoader.a;
        SVGAImageView r10 = this.A;
        Intrinsics.checkNotNullExpressionValue(r5, "wipeDyRes");
        r9.k(r10, r5, new c(this));
        SVGAImageView r11 = this.B;
        Intrinsics.checkNotNullExpressionValue(r7, "userTagAnimDyRes");
        r9.k(r11, r7, new d(this, r6));
        return;
    L27:
        if (r8 == 3) goto L30;
    L29:
        r5 = com.yy.hiyo.gamelist.a.h;
        r7 = com.yy.hiyo.gamelist.a.j;
        goto L30
    L17:
        r4 = null;
        goto L18
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r12 = true;
    L8:
        if (r12 != true) goto L10;
        r1 = true;
        goto L11
    L7:
        r12 = false;
        goto L8
    }

    private final boolean k0() {
        return d1.g("game_guide_", true);
    }

    private final void n0(CommonGameCardItemData r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        UserTag r0 = r7.getUserTag();
        int r2 = 0;
        if (r0 == null) goto L14;
        String r1 = r0.id;
        if (r1 == null) goto L14;
        if (r1.length() <= 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 != true) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L21;
        d0 r5 = d0.a;
        String r6 = x0.k(R.string.tips_interest_label_game);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_interest_label_game)");
        Object[] r8 = new Object[1];
        UserTag r9 = r7.getUserTag();
        if (r9 == null) goto L19;
        String r10 = r9.name;
    L20:
        r8[0] = r10;
        String r11 = String.format(r6, Arrays.copyOf(r8, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
    L23:
        if (TextUtils.isEmpty(r11) == true) goto L29;
        this.s.setVisibility(0);
        this.t.setVisibility(8);
        this.u.setVisibility(8);
        this.s.setText(r11);
        if (r7.keyNoteDesc == false) goto L27;
        this.s.setRadius(CommonExtensionsKt.d(2).floatValue());
        this.s.setPadding(CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue());
        this.s.setBackgroundColor(-3902);
        this.s.setTextColor(-20478);
        r2 = CommonExtensionsKt.d(4).intValue();
    L32:
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.d r12 = r7.getLayoutParamInfo();
        if (r12 == null) goto L36;
        View r13 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r13, "itemView");
        g0(r13, r12.b() + r2);
        return;
    L36:
        return;
    L27:
        this.s.setRadius(0.0f);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setBackgroundColor(0);
        this.s.setTextColor(x0.b(R.color.color_bbbbbb));
        goto L32
    L29:
        if (r7.player <= 0) goto L31;
        this.s.setVisibility(8);
        this.t.setVisibility(0);
        this.u.setVisibility(0);
        e0(r7.player);
        goto L32
    L31:
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.u.setVisibility(8);
        goto L32
    L19:
        r10 = null;
        goto L20
    L21:
        r11 = r7.desc;
        goto L23
    L11:
        r3 = false;
    L14:
        r4 = false;
        goto L15
    }

    private final void r0() {
        if (this.t.getVisibility() != 0) goto L6;
        this.t.s();
        return;
    }

    private final void s0() {
        if (this.t.getVisibility() != 0) goto L6;
        this.t.l();
        return;
    }

    private final void t0(CommonGameCardItemData r15) {
        ItemAdvertising r0 = r15.getAd();
        if (r0 == null) goto L18;
        Integer r3 = r0.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r3, "ad.ad_loc_id");
        if (r3.intValue() <= 0) goto L18;
        ViewGroup.LayoutParams r4 = this.E.getLayoutParams();
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.d r5 = r15.getLayoutParamInfo();
        int r6 = -1;
        if (r5 == null) goto L9;
        int r7 = r5.b();
    L10:
        r4.height = r7;
        ViewGroup.LayoutParams r8 = this.E.getLayoutParams();
        com.yy.hiyo.gamelist.home.adapter.item.gamecard.d r9 = r15.getLayoutParamInfo();
        if (r9 == null) goto L13;
        r6 = r9.c();
    L13:
        r8.width = r6;
        YYPlaceHolderView r10 = this.E;
        Intrinsics.checkNotNullExpressionValue(r10, "adHolder");
        String r11 = "CommonGameCardItemHolder@" + hashCode();
        AModuleData r16 = r15.moduleData;
        if (r16 == null) goto L16;
        Long r17 = Long.valueOf(r16.tabId);
    L17:
        long r12 = CommonExtensionsKt.p(r17);
        Integer r18 = r0.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r18, "ad.ad_loc_id");
        int r13 = r18.intValue();
        View r14 = this.D;
        Intrinsics.checkNotNullExpressionValue(r14, "normalLayout");
        f.b(r10, r11, r12, r13, "GAME_CARD", r14);
        return;
    L16:
        r17 = null;
        goto L17
    L9:
        r7 = -1;
    L18:
        YYPlaceHolderView r19 = this.E;
        Intrinsics.checkNotNullExpressionValue(r19, "adHolder");
        f.a(r19);
        View r110 = this.D;
        Intrinsics.checkNotNullExpressionValue(r110, "normalLayout");
        k.Y(r110);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        m0((CommonGameCardItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.c, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        r0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        s0();
        q();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        l0(r1, (CommonGameCardItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        m0((CommonGameCardItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
        this.H = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.gamecard.e
    public boolean g(@Nullable Function0<Unit> r6, boolean r7) {
        if (k0() == false) goto L6;
        m.l("CommonGameCardItemHolder", "FingerGuideShowing", new Object[0]);
        return false;
    L6:
        String r8 = ((CommonGameCardItemData) w()).getUserTagIconUrl();
        if (r8 != null) goto L9;
    L14:
        boolean r9 = false;
    L15:
        if (r9 == true) goto L19;
        m.l("CommonGameCardItemHolder", "has not user tag data", new Object[0]);
        return false;
    L19:
        if (this.F == false) goto L23;
        m.l("CommonGameCardItemHolder", "HadUserTagSvgaPlay", new Object[0]);
        return false;
    L23:
        if (this.B.getVisibility() != 0) goto L25;
        boolean r10 = true;
    L26:
        if (r10 == false) goto L28;
    L43:
        m.l("CommonGameCardItemHolder", "curr is playing user tag anim", new Object[0]);
        return false;
    L28:
        if (this.B.m() == true) goto L43;
        Rect r11 = new Rect();
        if (this.itemView.getGlobalVisibleRect(r11) == true) goto L33;
    L37:
        boolean r12 = false;
    L38:
        if (r12 == true) goto L41;
        m.l("CommonGameCardItemHolder", "item not complete visible", new Object[0]);
        return false;
    L41:
        m.l("CommonGameCardItemHolder", "startUserTagAnim  " + ((CommonGameCardItemData) w()).getId(), new Object[0]);
        this.G = r6;
        k.Y(this.B);
        this.B.A();
        return true;
    L33:
        if (r11.height() < ((this.itemView.getMeasuredHeight() * 3) / 4)) goto L37;
        if (r11.width() < ((this.itemView.getMeasuredWidth() * 1) / 2)) goto L37;
        r12 = true;
        goto L38
    L25:
        r10 = false;
        goto L26
    L9:
        if (r8.length() <= 0) goto L11;
        boolean r13 = true;
    L12:
        if (r13 != true) goto L14;
        r9 = true;
        goto L15
    L11:
        r13 = false;
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        if (this.H == true) goto L5;
    L7:
        this.H = false;
        return;
    L5:
        if (f0() == false) goto L7;
        m.l("CommonGameCardItemHolder", "onItemShow adHolder " + w(), new Object[0]);
        T r0 = w();
        Intrinsics.checkNotNullExpressionValue(r0, "itemData");
        t0((CommonGameCardItemData) r0);
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.gamecard.e
    public void i() {
        String r0 = ((CommonGameCardItemData) w()).getUserTagIconUrl();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == true) goto L13;
        return;
    L13:
        m.l("CommonGameCardItemHolder", "playUserTagWipeAnim  " + ((CommonGameCardItemData) w()).getId(), new Object[0]);
        k.Y(this.A);
        this.A.A();
        return;
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    protected void l0(@NotNull RoundImageView r6, @NotNull CommonGameCardItemData r7) {
        Intrinsics.checkNotNullParameter(r6, "bgImageView");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        int r1 = r7.getUiType();
        String r3 = "";
        if (r1 == 0) goto L17;
        if (r1 == 1) goto L17;
        if (r1 != 2) goto L8;
    L14:
        String r2 = r7.squareCover;
        String r4 = r7.rectangleCover;
        if (r4 == null) goto L21;
    L20:
        r3 = r4;
    L21:
        r0.append(com.yy.hiyo.gamelist.home.adapter.item.gamecard.b.a(r2, r3));
        r0.append(r7.getSizePostfix());
        com.yy.base.imageloader.g.s0(r6, r0.toString()).t(r7.getUseCrossFade()).m();
        if (r7.isGold == false) goto L25;
        v.r().e(l.p, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(1, this.q), M()));
        return;
    L25:
        return;
    L8:
        if (r1 == 3) goto L14;
        if (r1 == 4) goto L14;
        r2 = r7.squareCover;
        r4 = r7.rectangleCover;
        if (r4 != null) goto L20;
    L17:
        r2 = r7.rectangleCover;
        r4 = r7.squareCover;
        if (r4 != null) goto L20;
        goto L20
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void m0(@NotNull CommonGameCardItemData r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        i0(r11, r0);
        super.Q(r11);
        this.r.setText(r11.title);
        n0((CommonGameCardItemData) w());
        if (r11.isGold == false) goto L5;
        k.Y(this.w);
    L6:
        FlagIconWrapper r1 = this.x;
        com.yy.hiyo.gamelist.home.data.c r2 = r11.getFlagIcon();
        if (this.w.getVisibility() != 0) goto L9;
        boolean r3 = true;
    L10:
        FlagIconWrapper.e(r1, r2, true ^ r3, CommonExtensionsKt.d(10).floatValue(), 0.0f, 0.0f, CommonExtensionsKt.d(10).floatValue(), 24, null);
        j0(r11);
        t0(r11);
        return;
    L9:
        r3 = false;
        goto L10
    L5:
        k.E(this.w);
        goto L6
    }

    public final void o0(@Nullable b r1) {
        this.I = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.gamecard.e
    public void q() {
        boolean r1 = true;
        if (this.B.getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.B.I();
        k.E(this.B);
    L9:
        if (this.A.getVisibility() == 0) goto L12;
        r1 = false;
    L12:
        if (r1 == false) goto L15;
        this.A.I();
        k.E(this.A);
        return;
    L15:
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.gamecard.e
    public boolean r() {
        String r0 = ((CommonGameCardItemData) w()).getUserTagIconUrl();
        if (r0 != null) goto L5;
    L10:
        return false;
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 != true) goto L10;
        return true;
    L7:
        r1 = false;
        goto L8
    }
}
