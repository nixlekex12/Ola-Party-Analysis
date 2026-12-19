package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.f3;
import com.bumptech.glide.load.DataSource;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.module.recommend.base.widget.FollowFloatTabType;
import com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.proto.r;
import ikxd.through.KxdThrough;
import ikxd.through.Uri;
import ikxd.through.WebMessageNotify;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OldFollowFloatView extends IFollowFloatView implements t {

    @NotNull
    private final View c;

    @NotNull
    private final TextView d;

    @NotNull
    private final View f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> h;
    private int i;

    @Nullable
    private Runnable j;
    private long k;

    @Nullable
    private Animation l;
    private boolean m;
    private boolean n;

    @NotNull
    private final q o;
    private boolean p;
    private boolean q;

    @Nullable
    private com.yy.hiyo.proto.callback.f<KxdThrough> r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final Runnable t;

    @NotNull
    private FollowFloatTabType u;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FollowFloatTabType.values().length];
            r0[FollowFloatTabType.TODAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FollowFloatTabType.PARTY_LIVE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FollowFloatTabType.OTHERS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<KxdThrough> {
        final /* synthetic */ Ref$ObjectRef<WeakReference<OldFollowFloatView>> a;

        b(Ref$ObjectRef<WeakReference<OldFollowFloatView>> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull KxdThrough r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            if (r5.uri != Uri.kUriWebMessageNotify) goto L17;
            WebMessageNotify r6 = r5.web_message_notify;
            if (Intrinsics.c("kUriRecalledRedPointer", r6.name) == false) goto L18;
            int r7 = com.yy.base.utils.json.a.f(r6.data.utf8()).optInt("gift_num");     // Catch: JSONException -> L12
            boolean r2 = false;
            com.yy.base.logger.m.l("cpt", "notify gifynum " + r7, new Object[0]);     // Catch: JSONException -> L12
            OldFollowFloatView r0 = this.a.element.get();     // Catch: JSONException -> L12
            if (r0 == null) goto L19;
            if (r7 <= 0) goto L10;
            r2 = true;
        L10:
            OldFollowFloatView.xc(r0, r2);     // Catch: JSONException -> L12
            return;
        L19:
            return;
        L12:
            e = move-exception;
            e.printStackTrace();
            return;
        L18:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "ikxd_through_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((KxdThrough) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ OldFollowFloatView a;

        c(OldFollowFloatView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r7) {
            com.yy.base.logger.m.l("OldFollowFloatView", "runnable followAvatar startTransition", new Object[0]);
            if (r7 != null) goto L5;
            return;
        L5:
            if (OldFollowFloatView.qc(this.a) == false) goto L7;
            return;
        L7:
            if (OldFollowFloatView.uc(this.a).getDrawable() != null) goto L11;
            OldFollowFloatView.uc(this.a).setImageBitmap(r7);
            return;
        L11:
            if ((OldFollowFloatView.uc(this.a).getDrawable() instanceof TransitionDrawable) == false) goto L15;
            Drawable r1 = OldFollowFloatView.uc(this.a).getDrawable();
            Intrinsics.f(r1, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
            TransitionDrawable r2 = (TransitionDrawable) r1;
            if (r2.getNumberOfLayers() < 2) goto L16;
            r2.setDrawableByLayerId(0, r2.getDrawable(1));
            r2.setDrawableByLayerId(1, new BitmapDrawable(OldFollowFloatView.uc(this.a).getResources(), r7));
        L16:
            r2.setCrossFadeEnabled(true);
            r2.startTransition(300);
            return;
        L15:
            r2 = new TransitionDrawable(new Drawable[]{OldFollowFloatView.uc(this.a).getDrawable(), new BitmapDrawable(OldFollowFloatView.uc(this.a).getResources(), r7)});
            r2.setId(0, 0);
            r2.setId(1, 1);
            OldFollowFloatView.uc(this.a).setImageDrawable(r2);
            goto L16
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

    public static final class d implements f3 {
        final /* synthetic */ boolean a;
        final /* synthetic */ OldFollowFloatView b;

        d(boolean r1, OldFollowFloatView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.core.view.f3
        public void a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // androidx.core.view.f3
        public void b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // androidx.core.view.f3
        public void c(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            if (this.a == false) goto L8;
            com.yy.base.logger.m.l("OldFollowFloatView", "startLightAnim abValue:%s", new Object[]{com.yy.appbase.abtest.newab.d.H.getTest()});
            if (OldFollowFloatView.Ac(this.b) == false) goto L9;
            OldFollowFloatView.Bc(this.b, r4);
            return;
        L9:
            return;
        }
    }

    public OldFollowFloatView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public OldFollowFloatView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public OldFollowFloatView(@NotNull Context r8, @Nullable AttributeSet r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10);
        this.h = new ArrayList();
        this.k = 2500;
        this.m = true;
        this.n = true;
        this.o = new q(false, false, false, false, 15, null);
        this.s = kotlin.k.b(OldFollowFloatView$autoCollapseMillionSeconds$2.INSTANCE);
        this.t = new n(this);
        this.u = FollowFloatTabType.PARTY_LIVE;
        setTranslationX(CommonExtensionsKt.d(Float.valueOf(168.0f)).floatValue() - CommonExtensionsKt.d(Float.valueOf(40.0f)).floatValue());
        com.yy.weight.extensions.k.J(this);
        View.inflate(r8, R.layout.view_follow_float, this);
        View r11 = findViewById(R.id.followLayout);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.followLayout)");
        this.c = r11;
        View r12 = findViewById(R.id.followTitle);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.followTitle)");
        this.d = (TextView) r12;
        View r13 = findViewById(R.id.float_follow_light);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.float_follow_light)");
        this.f = r13;
        View r14 = findViewById(R.id.followAvatar);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.followAvatar)");
        this.g = (RecycleImageView) r14;
        z.i().p(v2.j, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        ViewGroup.MarginLayoutParams r15 = new ViewGroup.MarginLayoutParams(-1, -1);
        float r16 = 8;
        r15.setMarginStart(w0.d(r16));
        r15.topMargin = w0.d(r16);
        r15.bottomMargin = w0.d(r16);
        setLayoutParams(r15);
        View r0 = findViewById(R.id.followLayoutShadow);
        MaterialShapeDrawable r17 = new MaterialShapeDrawable();
        if (e0.f() == false) goto L5;
        float r2 = 20;
        ShapeAppearanceModel.Builder r18 = ShapeAppearanceModel.builder().setTopLeftCorner(0, w0.d(r2)).setBottomLeftCorner(0, w0.d(r2));
    L6:
        r17.setShapeAppearanceModel(r18.build());
        r17.setTint(0);
        r0.setBackground(r17);
        float r3 = w0.d(20);
        float r4 = w0.d(2);
        Intrinsics.checkNotNullExpressionValue(r0, "shadowLayout");
        com.yy.weight.extensions.k.A(r0, 0.0f, r4, r3, 1, null);
        Kc();
        return;
    L5:
        float r5 = 20;
        r18 = ShapeAppearanceModel.builder().setTopRightCorner(0, w0.d(r5)).setBottomRightCorner(0, w0.d(r5));
        goto L6
    }

    public static final /* synthetic */ boolean Ac(OldFollowFloatView r0) {
        return r0.Nc();
    }

    public static final /* synthetic */ void Bc(OldFollowFloatView r0, View r1) {
        r0.Uc(r1);
    }

    private static final void Cc(OldFollowFloatView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("OldFollowFloatView", "autoCollapseRunnable isCollapseEnable " + r4.Mc(), new Object[0]);
        if (r4.Mc() == false) goto L6;
        r4.ad(false);
        return;
    }

    private final void Ec(q r4) {
        com.yy.base.logger.m.l("OldFollowFloatView", "checkVisible " + r4, new Object[0]);
        if (r4.c() == false) goto L5;
        com.yy.weight.extensions.k.Y(this);
        return;
    L5:
        com.yy.weight.extensions.k.E(this);
    }

    private final void Fc(boolean r6) {
        com.yy.base.logger.m.l("OldFollowFloatView", "handleDisplayContent " + r6, new Object[0]);
        if (r6 == false) goto L15;
        com.yy.weight.extensions.k.Y(this.d);
        this.c.setBackgroundResource(R.drawable.shape_follow_float);
        TextView r7 = this.d;
        if (this.h.size() <= 1) goto L7;
        String r0 = x0.l(R.string.short_tips_channel_follow_float_tips_multi_user, new Object[]{Integer.valueOf(this.h.size())});
    L8:
        r7.setText(r0);
        com.yy.base.imageloader.g.S(this.g, this.h.get(0).a() + x1.s(75), R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
        if (this.h.size() <= 1) goto L11;
        this.i = 0;
        u.Y(this.j);
        u.X(this.j, this.k);
    L11:
        ad(true);
        if (Mc() == false) goto L21;
    L18:
        removeCallbacks(this.t);
        postDelayed(this.t, getAutoCollapseMillionSeconds());
        return;
    L21:
        return;
    L7:
        r0 = x0.k(R.string.short_tips_channel_follow_float_tips_one_user);
        goto L8
    L15:
        if (this.o.a() == true) goto L17;
        removeCallbacks(this.t);
        Tc();
        ad(false);
        return;
    L17:
        if (Mc() == true) goto L18;
    }

    private final void Ic(boolean r4) {
        View r0 = findViewById(R.id.redPointView);
        Intrinsics.checkNotNullExpressionValue(r0, "redPointView");
        if (r4 == false) goto L5;
        com.yy.weight.extensions.k.Y(r0);
        MaterialShapeDrawable r5 = new MaterialShapeDrawable();
        r5.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        r5.setTint(Color.parseColor("#FF4A6D"));
        r5.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r5.setStrokeWidth(w0.d(1));
        r5.setStrokeColor(ContextCompat.getColorStateList(com.yy.base.g.b, R.color.white));
        r0.setBackground(r5);
        return;
    L5:
        com.yy.weight.extensions.k.E(r0);
    }

    private final void Jc(int r4) {
        if (this.l != null) goto L22;
        if (r4 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r4 = -r4;
    L9:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r4, 0.0f, 0.0f);
        this.l = r0;
        r0.setDuration(700);
        Animation r5 = this.l;
        if (r5 == null) goto L13;
        r5.setFillAfter(false);
    L13:
        Animation r6 = this.l;
        if (r6 == null) goto L17;
        r6.setRepeatCount(-1);
    L17:
        Animation r7 = this.l;
        if (r7 == null) goto L23;
        r7.setStartOffset(1400);
        return;
    L23:
        return;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.ref.WeakReference] */
    private final void Kc() {
        if (this.q == false) goto L5;
        return;
    L5:
        h0 r0 = (h0) UnifyConfig.INSTANCE.getConfigDataBySpecifiedType(BssCode.BACKFLOW_ENTRANCE_CONFIG);
        boolean r1 = false;
        if (r0 != null) goto L8;
    L10:
        if (r1 == false) goto L13;
        return;
    L13:
        if (this.r == null) goto L15;
        r.o().S(this.r);
    L15:
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = new WeakReference(this);
        this.r = new b(r2);
        r.o().B(this.r);
        return;
    L8:
        if (r0.a() == true) goto L10;
        r1 = true;
        goto L10
    }

    private final boolean Mc() {
        if (getFollowFloatTabType() != FollowFloatTabType.TODAY) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean Nc() {
        return Intrinsics.c(com.yy.appbase.abtest.newab.d.H.getTest(), com.yy.appbase.abtest.newab.a.f);
    }

    private final void Oc(boolean r1, String r2) {
    }

    private final boolean Sc() {
        if (this.m == true) goto L5;
    L7:
        return false;
    L5:
        if (this.n == false) goto L7;
        return true;
    }

    private final void Tc() {
        com.yy.base.logger.m.l("OldFollowFloatView", "showRecordIcon", new Object[0]);
        com.yy.weight.extensions.k.Y(this.c);
        this.c.setBackgroundResource(R.drawable.shape_follow_float_white);
        com.yy.weight.extensions.k.J(this.d);
        com.yy.weight.extensions.k.r(this.g, R.drawable.home_icon_room_history);
    }

    private final void Uc(final View r2) {
        u.W(new o(r2, this));
    }

    private static final void Vc(View r4, OldFollowFloatView r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 == null) goto L13;
        View r0 = r5.f;
        if (r0 == null) goto L16;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        r2.setMarginEnd((r4.getMeasuredWidth() - (w0.d(30.0f) * 2)) - w0.d(10.0f));
        r5.f.setLayoutParams(r2);
        com.yy.weight.extensions.k.Y(r5.f);
        r5.Jc(r4.getMeasuredWidth() + r5.f.getMeasuredWidth());
        if (r5.l == null) goto L14;
        View r6 = r5.f;
        if (r6 == null) goto L15;
        r6.setVisibility(0);
        AnimationSet r7 = new AnimationSet(true);
        r7.addAnimation(r5.l);
        AlphaAnimation r3 = new AlphaAnimation(0.0f, 1.0f);
        r3.setDuration(700);
        r3.setFillAfter(false);
        r3.setRepeatCount(-1);
        r3.setStartOffset(1400);
        r7.addAnimation(r3);
        r5.f.setAnimation(r7);
        r7.start();
        return;
    L15:
        return;
    L14:
        return;
    L16:
        return;
    }

    private final void Yc() {
        com.yy.base.logger.m.l("OldFollowFloatView", "stopLightAnim", new Object[0]);
        Animation r0 = this.l;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.f.clearAnimation();
        com.yy.weight.extensions.k.E(this.f);
    }

    private static final void bd(boolean r4, OldFollowFloatView r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 != r5.p) goto L6;
        return;
    L6:
        if (r5.getFollowFloatTabType() != FollowFloatTabType.TODAY) goto L8;
        r5.o.g(r4);
    L8:
        r5.p = r4;
        if (r4 == false) goto L11;
        int r1 = 0;
    L13:
        if (e0.i() == false) goto L15;
        r1 = -r1;
    L15:
        com.yy.base.logger.m.l("OldFollowFloatView", "updateWithAnim isExpandAnim " + r4 + ", followFloatTabType " + r5.getFollowFloatTabType() + ", translateX " + r1, new Object[0]);
        ViewCompat.e(r5).i(200).p((float) r1).k(new d(r4, r5)).o();
        if (r4 == true) goto L18;
        r5.Yc();
    L18:
        r5.Oc(r4, "follow_supernatant_show");
        return;
    L11:
        r1 = w0.d(TJ.FLAG_FORCESSE3);
        goto L13
    }

    private final long getAutoCollapseMillionSeconds() {
        return ((Number) this.s.getValue()).longValue();
    }

    public static /* synthetic */ void hc(View r0, OldFollowFloatView r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void jc(boolean r0, OldFollowFloatView r1) {
        bd(r0, r1);
    }

    public static /* synthetic */ void lc(OldFollowFloatView r0) {
        setData$lambda$10(r0);
    }

    public static /* synthetic */ void mc(OldFollowFloatView r0) {
        Cc(r0);
    }

    public static final /* synthetic */ void pc(OldFollowFloatView r0, q r1) {
        r0.Ec(r1);
    }

    public static final /* synthetic */ boolean qc(OldFollowFloatView r0) {
        return r0.q;
    }

    private static final void setData$lambda$10(OldFollowFloatView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.q == false) goto L5;
        return;
    L5:
        u.Y(r4.j);
        if (r4.h.isEmpty() == false) goto L8;
        return;
    L8:
        int r0 = r4.i + 1;
        r4.i = r0;
        if (r0 < r4.h.size()) goto L11;
        r4.i = 0;
    L11:
        com.yy.base.imageloader.g.H(r4.getContext(), r4.h.get(r4.i).a() + x1.s(75), new c(r4));
        if (r4.Sc() == false) goto L15;
        u.X(r4.j, r4.k);
        return;
    }

    public static final /* synthetic */ RecycleImageView uc(OldFollowFloatView r0) {
        return r0.g;
    }

    public static final /* synthetic */ q wc(OldFollowFloatView r0) {
        return r0.o;
    }

    public static final /* synthetic */ void xc(OldFollowFloatView r0, boolean r1) {
        r0.Ic(r1);
    }

    public void ad(final boolean r2) {
        post(new m(r2, this));
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    public void gc(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    @NotNull
    public FollowFloatTabType getFollowFloatTabType() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        int r3 = r2.a;
        if (r3 != com.yy.appbase.notify.a.H) goto L7;
        this.o.d(true);
    L5:
        Ec(this.o);
        return;
    L7:
        if (r3 != v2.j) goto L10;
        this.o.d(false);
        this.o.e(false);
        goto L5
    }

    public final void setData(@Nullable List<com.yy.hiyo.channel.module.recommend.base.bean.i> r7) {
        if (this.q == false) goto L5;
        return;
    L5:
        Object[] r1 = new Object[1];
        if (r7 == null) goto L8;
        Integer r4 = Integer.valueOf(r7.size());
    L9:
        r1[0] = r4;
        com.yy.base.logger.m.l("OldFollowFloatView", "updateData: size %s", r1);
        if (r7 != null) goto L12;
        List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2 = kotlin.collections.r.m();
    L13:
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r5 = r2.iterator();
    L15:
        if (r5.hasNext() == false) goto L17;
        r3.add(((com.yy.hiyo.channel.module.recommend.base.bean.i) r5.next()).b());
        goto L15
    L17:
        List r6 = kotlin.collections.r.X0(r3);
        ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> r8 = this.h;
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L19:
        if (r10.hasNext() == false) goto L21;
        r9.add(((com.yy.hiyo.channel.module.recommend.base.bean.i) r10.next()).b());
        goto L19
    L21:
        r6.removeAll(r9);
        this.h.clear();
        ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> r11 = this.h;
        if (r7 != null) goto L25;
        r7 = kotlin.collections.r.m();
    L25:
        r11.addAll(r7);
        Fc(!r6.isEmpty());
        u.Y(this.j);
        if (this.h.size() <= 1) goto L28;
        this.j = new l(this);
    L29:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "follow_supernatant_show").p("list_source", "2").p("act_uid", String.valueOf(com.yy.appbase.account.b.n())));
        return;
    L28:
        this.j = null;
        goto L29
    L12:
        r2 = r7;
        goto L13
    L8:
        r4 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    public void setFollowFloatTabType(@NotNull FollowFloatTabType r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        this.u = r5;
        com.yy.base.logger.m.l("OldFollowFloatView", "followFloatTabType " + r5, new Object[0]);
        int r6 = a.a[r5.ordinal()];
        if (r6 == 1) goto L9;
        if (r6 != 2) goto L18;
        ad(this.o.a());
        return;
    L18:
        return;
    L9:
        if (this.o.b() == false) goto L13;
        Fc(this.o.a());
        if (Mc() == false) goto L16;
        removeCallbacks(this.t);
        postDelayed(this.t, getAutoCollapseMillionSeconds());
        return;
    L16:
        return;
    L13:
        ad(false);
    }
}
