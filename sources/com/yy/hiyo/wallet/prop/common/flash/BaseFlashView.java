package com.yy.hiyo.wallet.prop.common.flash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.bean.e0;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.StepSvgaImageView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BaseFlashView extends YYLinearLayout implements g {

    @NotNull
    public static final a x = null;
    private final boolean a;
    private final int b;

    @NotNull
    private final kotlin.j c;
    private final int d;

    @NotNull
    private final i f;
    private boolean g;
    private boolean h;
    private boolean i;

    @Nullable
    private final YYTextView j;

    @Nullable
    private final YYLinearLayout k;

    @Nullable
    private final RecycleImageView l;

    @Nullable
    private final YYRelativeLayout m;

    @Nullable
    private final YYTextView n;

    @Nullable
    private final YYTextView o;

    @Nullable
    private final RecycleImageView p;

    @Nullable
    private final YYSvgaImageView q;

    @Nullable
    private final YYFrameLayout r;

    @Nullable
    private final HeadFrameImageView s;

    @Nullable
    private final RecycleImageView t;

    @Nullable
    private final RecycleImageView u;

    @Nullable
    private final YYFrameLayout v;

    @Nullable
    private final YYTextView w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements j0 {
        final /* synthetic */ BaseFlashView a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d b;

        b(BaseFlashView r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            if (this.a.isAttachToWindow() == true) goto L11;
            HeadFrameImageView r4 = this.a.getAvatarImg();
            if (r4 == null) goto L27;
            StepSvgaImageView r5 = r4.getFrameSvga();
            if (r5 == null) goto L28;
            r5.J(true);
            return;
        L28:
            return;
        L27:
            return;
        L11:
            if (r.f(r3) == true) goto L23;
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L17;
            t r1 = (t) r0.U(t.class);
            if (r1 == null) goto L17;
            String r6 = r1.JD(r3.get(0).intValue());
        L19:
            if (r.e(r6) == true) goto L29;
            HeadFrameImageView r2 = this.a.getAvatarImg();
            if (r2 == null) goto L30;
            r2.setHeadFrame(r6);
            return;
        L30:
            return;
        L29:
            return;
        L17:
            r6 = null;
            goto L19
        L23:
            HeadFrameImageView r7 = this.a.getAvatarImg();
            if (r7 == null) goto L32;
            r7.setHeadFrame("");
            return;
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BaseFlashView a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ SVGADynamicEntity a;

            a(SVGADynamicEntity r1) {
                this.a = r1;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@NotNull Bitmap r3) {
                Intrinsics.checkNotNullParameter(r3, "bitmap");
                this.a.n(r3, "gift");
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

        c(BaseFlashView r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            com.yy.base.logger.m.e("loadGiftIcon", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "entity");
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            com.yy.base.imageloader.g.H(this.a.getContext(), this.b, new a(r0));
            com.opensource.svgaplayer.h r1 = new com.opensource.svgaplayer.h(r5, r0);
            YYSvgaImageView r6 = BaseFlashView.A(this.a);
            if (r6 == null) goto L8;
            r6.setImageDrawable(r1);
        L8:
            RecycleImageView r7 = this.a.getGiftImg();
            if (r7 == null) goto L12;
            r7.setVisibility(4);
        L12:
            YYSvgaImageView r8 = BaseFlashView.A(this.a);
            if (r8 == null) goto L16;
            r8.A();
            return;
        }
    }

    public static final class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a;
        final /* synthetic */ BaseFlashView b;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.a c;

        d(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, BaseFlashView r2, com.yy.hiyo.wallet.base.revenue.prop.bean.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r17, double r18) {
            if (this.a.A(8) == false) goto L5;
            BaseFlashView.z(this.b, r18, this.a, 0.8d, this.c);
            return;
        L5:
            BaseFlashView.z(this.b, r18, this.a, 0.5d, this.c);
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            if (this.b.D() == false) goto L10;
            YYSvgaImageView r0 = BaseFlashView.A(this.b);
            if (r0 == null) goto L8;
            r0.setCallback(null);
        L8:
            this.b.J();
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ BaseFlashView a;
        final /* synthetic */ RecycleImageView b;

        e(BaseFlashView r1, RecycleImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 == null) goto L5;
            int r0 = (int) (((r4.getWidth() * 1.0f) / r4.getHeight()) * this.a.getMFlashHeight());
            ViewGroup.LayoutParams r1 = this.b.getLayoutParams();
            r1.width = r0;
            this.b.setLayoutParams(r1);
            this.b.setImageDrawable(new BitmapDrawable(r4));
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

    static {
        x = new a(null);
    }

    public BaseFlashView(@NotNull i r2, @NotNull final Context r3, int r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "mUiCallBack");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = r6;
        this.b = com.yy.appbase.f.f;
        this.c = kotlin.k.b(new BaseFlashView$translationWidth$2(r3));
        this.d = com.yy.appbase.f.e;
        this.f = r2;
        LayoutInflater r7 = LayoutInflater.from(r3);
        if (r6 == false) goto L5;
        int r8 = R.layout.layout_presented_gift_anim_3d;
    L6:
        View r9 = r7.inflate(r8, this);
        this.m = (YYRelativeLayout) r9.findViewById(R.id.ll_gift_container);
        this.j = (YYTextView) r9.findViewById(R.id.familyNameTv);
        this.k = (YYLinearLayout) r9.findViewById(R.id.familyLayout);
        this.l = (RecycleImageView) r9.findViewById(R.id.familyLvIv);
        this.n = (YYTextView) r9.findViewById(R.id.gift_send_name_tv);
        this.o = (YYTextView) r9.findViewById(R.id.avatar_receive_name_tv);
        this.p = (RecycleImageView) r9.findViewById(R.id.gift_img);
        this.q = (YYSvgaImageView) r9.findViewById(R.id.gift_svga);
        this.r = (YYFrameLayout) r9.findViewById(R.id.ll_combo_container);
        this.s = (HeadFrameImageView) r9.findViewById(R.id.avatar_img);
        this.t = (RecycleImageView) r9.findViewById(R.id.bg_banner_img);
        this.u = (RecycleImageView) r9.findViewById(R.id.avatar_border_img);
        this.v = (YYFrameLayout) r9.findViewById(R.id.ll_gift_sweep_container);
        this.w = (YYTextView) r9.findViewById(R.id.sent);
        setTag(R.id.yy_not_auto_remove_all_views, Boolean.FALSE);
        c(r4, r5);
        setVisibility(8);
        return;
    L5:
        r8 = R.layout.layout_presented_gift_anim;
        goto L6
    }

    public static final /* synthetic */ YYSvgaImageView A(BaseFlashView r0) {
        return r0.q;
    }

    private final void B(double r2, com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, double r5, com.yy.hiyo.wallet.base.revenue.prop.bean.a r7) {
        if (r2 >= r5) goto L5;
        return;
    L5:
        if (this.g == true) goto L9;
        this.g = true;
        this.f.d(r4, r7);
        com.yy.base.logger.m.l("BaseFlashView", "startOpenAnim llContent", new Object[0]);
        return;
    }

    private final void C(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4) {
        if (r4 == null) goto L21;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r5 = r4.e();
        if (r5 != null) goto L6;
        return;
    L6:
        if (r.e(r5.u) == false) goto L8;
        return;
    L8:
        if (r.e(r5.v) == true) goto L24;
        YYLinearLayout r0 = this.k;
        if (r0 == null) goto L13;
        r0.setVisibility(0);
    L13:
        YYTextView r1 = this.j;
        if (r1 == null) goto L17;
        r1.setText(x.b(r5.u, 6));
    L17:
        RecycleImageView r2 = this.l;
        if (r2 == null) goto L25;
        com.yy.base.imageloader.g.Q(r2, r5.v + x1.s(75));
        return;
    L25:
        return;
    L24:
        return;
    }

    private final void E(com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        HeadFrameImageView r0 = this.s;
        if (r0 == null) goto L6;
        CircleImageView r1 = r0.getCircleImageView();
        StringBuilder r2 = new StringBuilder();
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r3 = r5.e();
        Intrinsics.e(r3);
        r2.append(r3.a);
        r2.append(x1.s(75));
        com.yy.base.imageloader.g.s0(r1, r2.toString()).h(R.drawable.icon_avatar_default_male).m();
    L6:
        if (this.a == false) goto L11;
        HeadFrameImageView r6 = this.s;
        if (r6 == null) goto L13;
        r6.setHeadFrame("");
        return;
    L13:
        return;
    L11:
        c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        ((t) r4.U(t.class)).at(r5.h().j(), new b(this, r5));
    }

    private final void F(GiftItemInfo r11, String r12, com.yy.hiyo.wallet.base.revenue.gift.bean.d r13, com.yy.hiyo.wallet.base.revenue.prop.bean.a r14) {
        if (r11 == null) goto L14;
        if (TextUtils.isEmpty(r11.getBoxSvga()) == true) goto L14;
        this.g = false;
        this.h = true;
        String r2 = r11.getBoxSvga();
        Intrinsics.checkNotNullExpressionValue(r2, "info.boxSvga");
        com.yy.appbase.resource.file.e r0 = new com.yy.appbase.resource.file.e(r2, "", null, -1, null, 16, null);
        YYSvgaImageView r15 = this.q;
        if (r15 == null) goto L9;
        com.yy.weight.extensions.k.Y(r15);
    L9:
        ResPersistUtils.l(this.q, ResPersistUtils.Dir.GIFT_SVGA, r0, new c(this, r12));
        YYSvgaImageView r16 = this.q;
        if (r16 == null) goto L22;
        r16.setCallback(new d(r13, this, r14));
        return;
    L22:
        return;
    L14:
        if (TextUtils.isEmpty(r12) == true) goto L21;
        RecycleImageView r17 = this.p;
        if (r17 == null) goto L18;
        r17.setVisibility(0);
        com.yy.base.imageloader.g.R(r17, CommonExtensionsKt.C(r12, 0, 0, false, 7, null), R.drawable.icon_gift_box);
    L18:
        this.h = false;
        return;
    }

    private final void H(GiftItemInfo.Effect r8, RecycleImageView r9, com.yy.hiyo.wallet.prop.common.flash.combo.d r10, e0 r11) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.getEffectUrl() == null) goto L28;
        String r0 = r8.getEffectUrl().getWipeUrl();
        if (r11 == null) goto L9;
        String r1 = r11.a();
    L11:
        if (TextUtils.isEmpty(r1) == true) goto L13;
        Intrinsics.e(r11);
        String r12 = r11.a();
    L14:
        String r2 = r12;
        if (TextUtils.isEmpty(r2) == true) goto L20;
        if (this.a == true) goto L20;
        com.yy.base.imageloader.g.R(this.t, CommonExtensionsKt.C(r2, 225, 60, false, 4, null), R.drawable.bg_gift_banner);
    L20:
        if (TextUtils.isEmpty(r8.getEffectUrl().getSendUserBgUrl()) == true) goto L23;
        String r13 = r8.getEffectUrl().getComboEffectBgUrl();
        Intrinsics.checkNotNullExpressionValue(r13, "effectInfo.effectUrl.comboEffectBgUrl");
        r10.setRippleUrl(r13);
    L23:
        if (this.a == true) goto L27;
        Intrinsics.checkNotNullExpressionValue(r0, "wipeUrl");
        K(r0, r9);
        return;
    L27:
        return;
    L13:
        r12 = r8.getEffectUrl().getBannerBgUrl();
        goto L14
    L9:
        r1 = null;
        goto L11
    }

    private final void K(final String r2, final RecycleImageView r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        u.W(new com.yy.hiyo.wallet.prop.common.flash.a(r3, r2, this));
        return;
    L5:
        u.W(new com.yy.hiyo.wallet.prop.common.flash.b(r3));
    }

    private static final void L(RecycleImageView r7, String r8, BaseFlashView r9) {
        Intrinsics.checkNotNullParameter(r7, "$giftSweepImg");
        Intrinsics.checkNotNullParameter(r8, "$wipeUrl");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        r7.setVisibility(0);
        com.yy.base.imageloader.g.H(r7.getContext(), CommonExtensionsKt.C(r8, 0, 0, false, 7, null), new e(r9, r7));
    }

    private static final void M(RecycleImageView r1) {
        Intrinsics.checkNotNullParameter(r1, "$giftSweepImg");
        r1.setImageDrawable(null);
        r1.setVisibility(8);
    }

    private static final void O(BaseFlashView r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        HeadFrameImageView r0 = r2.s;
        if (r0 == null) goto L7;
        StepSvgaImageView r1 = r0.getFrameSvga();
        if (r1 == null) goto L7;
        r1.setImageDrawable(null);
    L7:
        HeadFrameImageView r4 = r2.s;
        if (r4 == null) goto L12;
        StepSvgaImageView r5 = r4.getFrameSvga();
        if (r5 == null) goto L12;
        r5.J(true);
    L12:
        r2.f.g(r3);
    }

    private final void T(boolean r4, View r5, int r6) {
        if (this.a == false) goto L6;
        return;
    L6:
        if (r4 == false) goto L10;
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        com.yy.weight.e.c((ViewGroup.MarginLayoutParams) r7, w0.d(50) * r6, 0, 0, 0);
        RecycleImageView r8 = this.p;
        if (r8 == null) goto L15;
        ViewGroup.LayoutParams r9 = r8.getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r10 = (ViewGroup.MarginLayoutParams) r9;
        int r11 = 8;
    L13:
        com.yy.weight.e.c(r10, w0.d(r11), w0.d(5), 0, 0);
        return;
    L15:
        return;
    L10:
        ViewGroup.LayoutParams r12 = r5.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        com.yy.weight.e.c((ViewGroup.MarginLayoutParams) r12, w0.d(24), 0, 0, 0);
        RecycleImageView r13 = this.p;
        if (r13 == null) goto L16;
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        r10 = (ViewGroup.MarginLayoutParams) r14;
        r11 = 40;
        goto L13
    }

    private final void U(String r15, long r16) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        UserTagsLayout r8 = (UserTagsLayout) findViewById(R.id.userTagLayout);
        r8.setClickSource(UserTagSource.GIFT_FLASH);
        View r9 = findViewById(R.id.ll_combo_container);
        if (r15 != null) goto L8;
    L11:
        boolean r0 = true;
    L13:
        if (r0 == false) goto L37;
        Intrinsics.checkNotNullExpressionValue(r8, "tagsLayout");
        com.yy.weight.extensions.k.E(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "comboContainer");
        T(false, r9, 0);
        return;
    L37:
        Intrinsics.checkNotNullExpressionValue(r8, "tagsLayout");     // Catch: Exception -> L34
        com.yy.weight.extensions.k.Y(r8);     // Catch: Exception -> L34
        if (r15 != null) goto L19;
        String r2 = "";
    L20:
        JSONObject r1 = new JSONObject(r2);     // Catch: Exception -> L34
        List<u1> r3 = kotlin.collections.r.m();     // Catch: Exception -> L34
        JSONArray r4 = r1.optJSONArray("cards");     // Catch: Exception -> L34
        if (r4 != null) goto L23;
    L31:
        List<u1> r5 = r3;
    L32:
        r8.t(((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).OE(r5), UserTagLocation.LOCATION_NONE.getLocation(), r16, w0.d(18));     // Catch: Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r9, "comboContainer");     // Catch: Exception -> L34
        T(true, r9, r5.size());     // Catch: Exception -> L34
        return;
    L23:
        if (r4.length() <= 0) goto L31;
        IntRange r6 = kotlin.ranges.l.o(0, r4.length());     // Catch: Exception -> L34
        ArrayList r7 = new ArrayList();     // Catch: Exception -> L34
        Iterator<Integer> r10 = r6.iterator();     // Catch: Exception -> L34
    L26:
        if (r10.hasNext() == false) goto L30;
        int r11 = ((g0) r10).nextInt();     // Catch: Exception -> L34
        u1.a r12 = u1.f;     // Catch: Exception -> L34
        String r13 = r4.getString(r11);     // Catch: Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r13, "cards.getString(it)");     // Catch: Exception -> L34
        u1 r14 = r12.b(r13);     // Catch: Exception -> L34
        if (r14 == null) goto L26;
        r7.add(r14);     // Catch: Exception -> L34
        goto L26
    L30:
        r5 = r7;
        goto L32
    L19:
        r2 = r15;
    L34:
        e = move-exception;
        com.yy.base.logger.m.c("BaseFlashView", "updateVipCard json %s", e, new Object[]{r15});
        Intrinsics.checkNotNullExpressionValue(r8, "tagsLayout");
        com.yy.weight.extensions.k.E(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "comboContainer");
        T(false, r9, 0);
        return;
    L8:
        if (r15.length() == 0) goto L11;
        r0 = false;
        goto L13
    }

    public static /* synthetic */ void r(BaseFlashView r0, boolean r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void s(RecycleImageView r0) {
        M(r0);
    }

    @SuppressLint({"SetTextI18n"})
    private final void setGiftSendNameText(String r5) {
        if (this.a == true) goto L5;
    L10:
        YYTextView r0 = this.n;
        if (r0 == null) goto L16;
    L13:
        r0.setText(r5);
        return;
    L16:
        return;
    L5:
        if (r5.length() <= 6) goto L10;
        r0 = this.n;
        if (r0 == null) goto L15;
        StringBuilder r2 = new StringBuilder();
        String r6 = r5.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r2.append(r6);
        r2.append("...");
        r5 = r2.toString();
        goto L13
    }

    @SuppressLint({"SetTextI18n"})
    private final void setReceiveNameText(String r5) {
        if (this.a == true) goto L5;
    L10:
        YYTextView r0 = this.o;
        if (r0 == null) goto L16;
    L13:
        r0.setText(r5);
        return;
    L16:
        return;
    L5:
        if (r5.length() <= 6) goto L10;
        r0 = this.o;
        if (r0 == null) goto L15;
        StringBuilder r2 = new StringBuilder();
        String r6 = r5.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r2.append(r6);
        r2.append("...");
        r5 = r2.toString();
        goto L13
    }

    public static /* synthetic */ void u(RecycleImageView r0, String r1, BaseFlashView r2) {
        L(r0, r1, r2);
    }

    public static final /* synthetic */ void z(BaseFlashView r0, double r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, double r4, com.yy.hiyo.wallet.base.revenue.prop.bean.a r6) {
        r0.B(r1, r3, r4, r6);
    }

    protected final boolean D() {
        return this.i;
    }

    public void J() {
    }

    protected final void N(final boolean r4) {
        if (this.a == false) goto L7;
        YYFrameLayout r0 = this.r;
        if (r0 == null) goto L10;
        com.yy.weight.extensions.k.J(r0);
    L10:
        u.X(new com.yy.hiyo.wallet.prop.common.flash.c(this, r4), 300);
        return;
    L7:
        YYFrameLayout r1 = this.r;
        if (r1 == null) goto L10;
        r1.removeAllViews();
        goto L10
    }

    protected final void P(@NotNull com.yy.hiyo.wallet.prop.common.flash.combo.d r2) {
        Intrinsics.checkNotNullParameter(r2, "flashComboView");
        YYFrameLayout r0 = this.r;
        if (r0 == null) goto L6;
        r2.Y1(r0);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.g
    public void c(int r5, int r6) {
        int r7 = r6 + this.b;
        YYRelativeLayout r0 = this.m;
        if (r0 == null) goto L14;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) r1;
        boolean r3 = false;
        boolean r4 = true;
        if (r2.topMargin == r7) goto L8;
        r2.topMargin = r7;
        r3 = true;
    L8:
        if (r2.getMarginStart() == r5) goto L10;
        r2.setMarginStart(r5);
    L11:
        if (r4 == false) goto L15;
        this.m.setLayoutParams(r2);
        return;
    L15:
        return;
    L10:
        r4 = r3;
        goto L11
    }

    @Nullable
    protected final RecycleImageView getAvatarBorderImg() {
        return this.u;
    }

    @Nullable
    protected final HeadFrameImageView getAvatarImg() {
        return this.s;
    }

    @Nullable
    protected final YYTextView getAvatarReceiveNameTv() {
        return this.o;
    }

    @Nullable
    protected final RecycleImageView getGiftImg() {
        return this.p;
    }

    @Nullable
    protected final YYTextView getGiftSendNameTv() {
        return this.n;
    }

    @Nullable
    protected final YYFrameLayout getLlGiftSweepContainer() {
        return this.v;
    }

    protected final int getMFlashHeight() {
        return this.d;
    }

    protected final int getMMarginTopOffset() {
        return this.b;
    }

    @NotNull
    protected final i getMUiCallBack() {
        return this.f;
    }

    @Nullable
    protected final YYTextView getSent() {
        return this.w;
    }

    protected final boolean getSvgaBoxGift() {
        return this.h;
    }

    protected final int getTranslationWidth() {
        return ((Number) this.c.getValue()).intValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.g
    public void i(@Nullable SpannableStringBuilder r14, @Nullable SpannableStringBuilder r15, @Nullable SpannableStringBuilder r16, @Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r17, @Nullable GiftItemInfo r18, @NotNull RecycleImageView r19, @NotNull com.yy.hiyo.wallet.prop.common.flash.combo.d r20, @Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.a r21) {
        Intrinsics.checkNotNullParameter(r19, "flashSweepImg");
        Intrinsics.checkNotNullParameter(r20, "flashComboView");
        if (r17 != null) goto L5;
        return;
    L5:
        boolean r7 = r17.z();
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r3 = r17.o();
        if (r3 == null) goto L8;
        int r4 = r3.b();
    L10:
        if (r4 > 1) goto L12;
        boolean r8 = true;
    L13:
        r20.y2(r16, r15, r14, r7, r8);
        if (r17.e() == null) goto L18;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r5 = r17.e();
        Intrinsics.e(r5);
        if (r5.a == null) goto L18;
        E(r17);
    L19:
        String r6 = r17.h().m();
        Intrinsics.checkNotNullExpressionValue(r6, "info.giftBroInfo.userNickname");
        setGiftSendNameText(r6);
        if (r17.h().h() != null) goto L22;
    L24:
        String r9 = r17.h().f();
        String r10 = "info.giftBroInfo.recvNickname";
    L25:
        Intrinsics.checkNotNullExpressionValue(r9, r10);
        setReceiveNameText(r9);
        if (r21 == null) goto L29;
        GiftItemInfo r11 = r21.d;
        if (r11 == null) goto L29;
    L30:
        String r12 = "";
        if (r11 == null) goto L33;
        String r13 = r11.getStaticIcon();
    L35:
        if (r17.e() == null) goto L40;
        if (r11 == null) goto L40;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r22 = r17.e();
        Intrinsics.e(r22);
        String r23 = r11.getGradeIcon(String.valueOf(r22.j));
        if (TextUtils.isEmpty(r23) == true) goto L40;
        r13 = r23;
    L40:
        if (r13 == null) goto L42;
        F(r18, r13, r17, r21);
    L42:
        if (r11 == null) goto L47;
        long r24 = com.yy.hiyo.wallet.base.revenue.gift.c.l(r11, r17.h().c());
        GiftItemInfo.Effect r25 = com.yy.hiyo.wallet.base.revenue.gift.c.m(r11, r24);
        e0 r26 = this.f.e(r17.h().h(), r24);
        if (r25 == null) goto L47;
        H(r25, r19, r20, r26);
    L47:
        if (this.a == true) goto L49;
        r12 = r17.v();
    L49:
        U(r12, r17.t());
        return;
    L33:
        r13 = "";
    L29:
        r11 = r17.p();
        goto L30
    L22:
        if (r17.h().h().size() <= 1) goto L24;
        r9 = x0.k(R.string.tips_recv_all);
        r10 = "getString(R.string.tips_recv_all)";
    L18:
        com.yy.base.logger.m.l("BaseFlashView", "senderHeaderUrl is null", new Object[0]);
        goto L19
    L12:
        r8 = false;
        goto L13
    L8:
        r4 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.g
    public void n(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, @Nullable GiftItemInfo r2, @NotNull RecycleImageView r3, @NotNull com.yy.hiyo.wallet.prop.common.flash.combo.d r4) {
        Intrinsics.checkNotNullParameter(r3, "flashSweepImg");
        Intrinsics.checkNotNullParameter(r4, "flashComboView");
        YYLinearLayout r5 = this.k;
        if (r5 == null) goto L6;
        r5.setVisibility(8);
    L6:
        boolean r6 = false;
        if (r1 == null) goto L13;
        GiftItemInfo r7 = r1.p();
        if (r7 == null) goto L13;
        if (r7.getType() != 11) goto L13;
        r6 = true;
    L13:
        if (r6 == true) goto L15;
        return;
    L15:
        if (this.a == true) goto L19;
        C(r1);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.g
    public void p() {
    }

    protected final void setShow(boolean r1) {
        this.i = r1;
    }

    protected final void setSvgaBoxGift(boolean r1) {
        this.h = r1;
    }
}
