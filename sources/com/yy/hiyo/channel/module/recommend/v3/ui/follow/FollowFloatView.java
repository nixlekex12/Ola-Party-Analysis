package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.f3;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h0;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.module.recommend.base.widget.FollowFloatTabType;
import com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView;
import com.yy.hiyo.channel.module.recommend.v;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.proto.r;
import ikxd.through.KxdThrough;
import ikxd.through.Uri;
import ikxd.through.WebMessageNotify;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.user.api.recall.GetRedPointDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@SourceDebugExtension
public final class FollowFloatView extends IFollowFloatView implements t, com.yy.framework.core.ui.utils.e.a {

    @NotNull
    private final View c;

    @NotNull
    private final View d;

    @NotNull
    private final TextView f;

    @NotNull
    private final View g;

    @NotNull
    private final FollowImageSwitchView h;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> i;
    private long j;

    @Nullable
    private Animation k;
    private boolean l;
    private boolean m;
    private com.yy.hiyo.channel.module.recommend.base.p n;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.backflow.a o;

    @NotNull
    private final q p;
    private boolean q;
    private boolean r;

    @Nullable
    private u<com.yy.hiyo.channel.module.recommend.base.bean.h> s;

    @Nullable
    private com.yy.hiyo.proto.callback.f<KxdThrough> t;

    @Nullable
    private YYSvgaImageView u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final Runnable w;

    @NotNull
    private FollowFloatTabType x;
    private boolean y;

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

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ FollowFloatView a;

        b(FollowFloatView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            YYSvgaImageView r3 = FollowFloatView.wc(this.a);
            if (r3 == null) goto L6;
            r3.A();
            return;
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<KxdThrough> {
        final /* synthetic */ Ref$ObjectRef<WeakReference<FollowFloatView>> a;

        c(Ref$ObjectRef<WeakReference<FollowFloatView>> r1) {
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
            FollowFloatView r0 = this.a.element.get();     // Catch: JSONException -> L12
            if (r0 == null) goto L19;
            if (r7 <= 0) goto L10;
            r2 = true;
        L10:
            FollowFloatView.Ac(r0, r2);     // Catch: JSONException -> L12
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

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.channel.module.recommend.base.j.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class e implements f3 {
        final /* synthetic */ boolean a;
        final /* synthetic */ FollowFloatView b;

        e(boolean r1, FollowFloatView r2) {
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
            com.yy.base.logger.m.l("FollowFloatView", "startLightAnim abValue:%s", new Object[]{com.yy.appbase.abtest.newab.d.H.getTest()});
            if (FollowFloatView.Bc(this.b) == false) goto L9;
            FollowFloatView.Cc(this.b, r4);
            return;
        L9:
            return;
        }
    }

    public FollowFloatView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public FollowFloatView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public FollowFloatView(@NotNull Context r8, @Nullable AttributeSet r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10);
        this.i = new ArrayList();
        this.j = 2500;
        this.l = true;
        this.m = true;
        this.p = new q(false, false, false, false, 15, null);
        this.v = kotlin.k.b(FollowFloatView$autoCollapseMillionSeconds$2.INSTANCE);
        this.w = new com.yy.hiyo.channel.module.recommend.v3.ui.follow.d(this);
        this.x = FollowFloatTabType.PARTY_LIVE;
        com.yy.weight.extensions.k.J(this);
        View.inflate(r8, R.layout.view_follow_float_layout, this);
        View r11 = findViewById(R.id.followLayout);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.followLayout)");
        this.c = r11;
        View r12 = findViewById(R.id.layout_history_entrance);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.layout_history_entrance)");
        this.d = r12;
        View r13 = findViewById(R.id.followTitle);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.followTitle)");
        this.f = (TextView) r13;
        View r14 = findViewById(R.id.float_follow_light);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.float_follow_light)");
        this.g = r14;
        View r15 = findViewById(R.id.imageSwitchView);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.imageSwitchView)");
        this.h = (FollowImageSwitchView) r15;
        this.u = (YYSvgaImageView) findViewById(R.id.avatar_live_svga);
        com.yy.framework.core.z.i().p(v2.j, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this);
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        Drawable r16 = x0.e(R.drawable.follow_float_view_bg);
        Intrinsics.checkNotNullExpressionValue(r16, "background");
        r11.setBackground(new com.yy.weight.drawable.a(r16));
        Sc();
    }

    public static final /* synthetic */ void Ac(FollowFloatView r0, boolean r1) {
        r0.Nc(r1);
    }

    public static final /* synthetic */ boolean Bc(FollowFloatView r0) {
        return r0.Uc();
    }

    public static final /* synthetic */ void Cc(FollowFloatView r0, View r1) {
        r0.hd(r1);
    }

    private static final void Ec(FollowFloatView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("FollowFloatView", "autoCollapseRunnable isCollapseEnable " + r4.Tc(), new Object[0]);
        if (r4.Tc() == false) goto L6;
        r4.od(false);
        return;
    }

    private final void Fc(q r4) {
        com.yy.base.logger.m.l("FollowFloatView", "checkVisible " + r4, new Object[0]);
        if (r4.c() == false) goto L5;
        com.yy.weight.extensions.k.Y(this);
        DyResLoader r5 = DyResLoader.a;
        YYSvgaImageView r0 = this.u;
        com.yy.hiyo.dyres.inner.d r1 = v.b;
        Intrinsics.checkNotNullExpressionValue(r1, "avatar_live_sv");
        r5.k(r0, r1, new b(this));
        return;
    L5:
        com.yy.weight.extensions.k.E(this);
        YYSvgaImageView r6 = this.u;
        if (r6 == null) goto L10;
        r6.I();
        return;
    }

    private final void Ic(boolean r6) {
        com.yy.base.logger.m.l("FollowFloatView", "handleDisplayContent " + r6, new Object[0]);
        if (r6 == false) goto L12;
        com.yy.weight.extensions.k.Y(this.c);
        com.yy.weight.extensions.k.E(this.d);
        TextView r7 = this.f;
        if (this.i.size() <= 1) goto L7;
        String r0 = x0.l(R.string.follow_float_title, new Object[]{Integer.valueOf(this.i.size())});
    L8:
        r7.setText(r0);
        od(true);
        if (Tc() == false) goto L18;
    L15:
        removeCallbacks(this.w);
        postDelayed(this.w, getAutoCollapseMillionSeconds());
        return;
    L18:
        return;
    L7:
        r0 = x0.l(R.string.follow_float_title, new Object[]{1});
        goto L8
    L12:
        if (this.p.a() == true) goto L14;
        removeCallbacks(this.w);
        gd();
        od(false);
        return;
    L14:
        if (Tc() == true) goto L15;
    }

    private final void Jc(com.yy.hiyo.channel.module.recommend.base.bean.h r2) {
        setData(r2.a());
        this.p.f(!r2.a().isEmpty());
        Fc(this.p);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.ref.WeakReference] */
    private final void Kc(androidx.lifecycle.n r4, com.yy.hiyo.channel.module.recommend.base.backflow.a r5) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = new WeakReference(this);
        r5.b().j(r4, new f(r0));
        r5.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Mc(Ref$ObjectRef r6, GetRedPointDataRes r7) {
        Intrinsics.checkNotNullParameter(r6, "$followFloatViewWeakReference");
        boolean r1 = false;
        com.yy.base.logger.m.l("cpt", "flow req data gifynum " + r7.gift_num, new Object[0]);
        FollowFloatView r8 = (FollowFloatView) ((WeakReference) r6.element).get();
        if (r8 == null) goto L9;
        Long r9 = r7.gift_num;
        Intrinsics.checkNotNullExpressionValue(r9, "it.gift_num");
        if (r9.longValue() <= 0) goto L7;
        r1 = true;
    L7:
        r8.Nc(r1);
        return;
    }

    private final void Nc(boolean r4) {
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

    private final void Oc(int r6) {
        if (this.k != null) goto L22;
        if (r6 > 0) goto L7;
        return;
    L7:
        if (e0.i() == false) goto L9;
        r6 = -r6;
    L9:
        float r1 = (float) 140.0d;
        TranslateAnimation r0 = new TranslateAnimation(-w0.d(r1), (r6 + w0.d(r1)) - w0.d((float) 35.0d), 0.0f, 0.0f);
        this.k = r0;
        r0.setDuration(3000);
        Animation r7 = this.k;
        if (r7 == null) goto L13;
        r7.setFillAfter(false);
    L13:
        Animation r8 = this.k;
        if (r8 == null) goto L17;
        r8.setRepeatCount(-1);
    L17:
        Animation r9 = this.k;
        if (r9 == null) goto L23;
        r9.setStartOffset(1400);
        return;
    L23:
        return;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.ref.WeakReference] */
    private final void Sc() {
        if (this.r == false) goto L5;
        return;
    L5:
        h0 r0 = (h0) UnifyConfig.INSTANCE.getConfigDataBySpecifiedType(BssCode.BACKFLOW_ENTRANCE_CONFIG);
        boolean r1 = false;
        if (r0 != null) goto L8;
    L10:
        if (r1 == false) goto L13;
        return;
    L13:
        if (this.t == null) goto L15;
        r.o().S(this.t);
    L15:
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = new WeakReference(this);
        this.t = new c(r2);
        r.o().B(this.t);
        return;
    L8:
        if (r0.a() == true) goto L10;
        r1 = true;
        goto L10
    }

    private final boolean Tc() {
        if (getFollowFloatTabType() != FollowFloatTabType.TODAY) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean Uc() {
        return Intrinsics.c(com.yy.appbase.abtest.newab.d.H.getTest(), com.yy.appbase.abtest.newab.a.f);
    }

    private final void Vc() {
        com.yy.base.logger.m.l("FollowFloatView", "pauseAni", new Object[0]);
        kd();
    }

    private final void Yc(boolean r1, String r2) {
    }

    private final void ad() {
        com.yy.base.logger.m.l("FollowFloatView", "resumeAni isExpanded " + this.q + ", FOLLOW_SHOWY_HAGO abTest: " + com.yy.appbase.abtest.newab.d.H.getTest(), new Object[0]);
        if (ed() == true) goto L6;
        return;
    L6:
        if (getVisibility() == 0) goto L8;
        return;
    L8:
        if (this.q == true) goto L10;
        return;
    L10:
        if (Uc() == false) goto L15;
        hd(this);
        return;
    }

    private static final void cd(WeakReference r1, com.yy.hiyo.channel.module.recommend.base.bean.h r2) {
        Intrinsics.checkNotNullParameter(r1, "$followFloatViewWeakReference");
        FollowFloatView r3 = (FollowFloatView) r1.get();
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.Jc(r2);
        return;
    }

    private static final void dd(FollowFloatView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.i();
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.module.recommend.base.b.i);
        if (r1.getWidth() <= w0.d(80)) goto L5;
        boolean r3 = true;
    L6:
        r1.Yc(r3, "follow_supernatant_click");
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "friends_in_room_btn_click");
        Intrinsics.checkNotNullExpressionValue(r4, "buildHiidoEvent(\"2002882…iends_in_room_btn_click\")");
        com.yy.appbase.extensions.e.b(r4);
        return;
    L5:
        r3 = false;
        goto L6
    }

    private final boolean ed() {
        if (this.l == true) goto L5;
    L7:
        return false;
    L5:
        if (this.m == false) goto L7;
        return true;
    }

    private final void gd() {
        com.yy.base.logger.m.l("FollowFloatView", "showRecordIcon", new Object[0]);
        com.yy.weight.extensions.k.J(this.c);
        com.yy.weight.extensions.k.Y(this.d);
    }

    private final long getAutoCollapseMillionSeconds() {
        return ((Number) this.v.getValue()).longValue();
    }

    public static /* synthetic */ void hc(FollowFloatView r0, View r1) {
        dd(r0, r1);
    }

    private final void hd(final View r2) {
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.recommend.v3.ui.follow.c(r2, this));
    }

    private static final void id(View r2, FollowFloatView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 == null) goto L13;
        View r0 = r3.g;
        if (r0 == null) goto L16;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        View r4 = r3.g;
        r4.setLayoutParams((FrameLayout.LayoutParams) r1);
        com.yy.weight.extensions.k.Y(r3.g);
        r3.Oc(r2.getMeasuredWidth() + r3.g.getMeasuredWidth());
        if (r3.k == null) goto L14;
        View r5 = r3.g;
        if (r5 == null) goto L15;
        r5.setVisibility(0);
        AnimationSet r6 = new AnimationSet(true);
        r6.addAnimation(r3.k);
        r3.g.setAnimation(r3.k);
        r6.start();
        return;
    L15:
        return;
    L14:
        return;
    L16:
        return;
    }

    public static /* synthetic */ void jc(WeakReference r0, com.yy.hiyo.channel.module.recommend.base.bean.h r1) {
        cd(r0, r1);
    }

    private final void kd() {
        com.yy.base.logger.m.l("FollowFloatView", "stopLightAnim", new Object[0]);
        Animation r0 = this.k;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.g.clearAnimation();
        com.yy.weight.extensions.k.E(this.g);
    }

    public static /* synthetic */ void lc(FollowFloatView r0) {
        Ec(r0);
    }

    public static /* synthetic */ void mc(Ref$ObjectRef r0, GetRedPointDataRes r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void pc(View r0, FollowFloatView r1) {
        id(r0, r1);
    }

    private static final void pd(boolean r4, FollowFloatView r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 != r5.q) goto L6;
        return;
    L6:
        if (r5.getFollowFloatTabType() != FollowFloatTabType.TODAY) goto L8;
        r5.p.g(r4);
    L8:
        r5.q = r4;
        if (r4 == false) goto L11;
        int r1 = 0;
    L13:
        if (e0.i() == false) goto L15;
        r1 = -r1;
    L15:
        com.yy.base.logger.m.l("FollowFloatView", "updateWithAnim isExpandAnim " + r4 + ", followFloatTabType " + r5.getFollowFloatTabType() + ", measuredWidth = " + r5.getMeasuredWidth() + " , translateX " + r1, new Object[0]);
        ViewCompat.e(r5).i(200).p((float) r1).k(new e(r4, r5)).o();
        if (r4 == true) goto L18;
        r5.kd();
    L18:
        r5.Yc(r4, "follow_supernatant_show");
        return;
    L11:
        r1 = r5.getMeasuredWidth() - w0.d((float) 57.0d);
        goto L13
    }

    public static /* synthetic */ void qc(boolean r0, FollowFloatView r1) {
        pd(r0, r1);
    }

    public static final /* synthetic */ void uc(FollowFloatView r0, q r1) {
        r0.Fc(r1);
    }

    public static final /* synthetic */ YYSvgaImageView wc(FollowFloatView r0) {
        return r0.u;
    }

    public static final /* synthetic */ q xc(FollowFloatView r0) {
        return r0.p;
    }

    public void bd(@NotNull androidx.lifecycle.n r4, @NotNull com.yy.hiyo.channel.module.recommend.base.p r5, @NotNull com.yy.hiyo.channel.module.recommend.base.backflow.a r6) {
        Intrinsics.checkNotNullParameter(r4, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(r5, "repository");
        Intrinsics.checkNotNullParameter(r6, "redPointRepository");
        this.n = r5;
        this.o = r6;
        if (this.s == null) goto L5;
        LiveData<com.yy.hiyo.channel.module.recommend.base.bean.h> r0 = r5.a();
        u<com.yy.hiyo.channel.module.recommend.base.bean.h> r2 = this.s;
        Intrinsics.e(r2);
        r0.o(r2);
        this.s = null;
    L5:
        final WeakReference r1 = new WeakReference(this);
        this.s = new com.yy.hiyo.channel.module.recommend.v3.ui.follow.a(r1);
        LiveData<com.yy.hiyo.channel.module.recommend.base.bean.h> r3 = r5.a();
        u<com.yy.hiyo.channel.module.recommend.base.bean.h> r7 = this.s;
        Intrinsics.e(r7);
        r3.j(r4, r7);
        setOnClickListener(new com.yy.hiyo.channel.module.recommend.v3.ui.follow.b(this));
        ServiceManagerProxy.b(new d(new FollowFloatView$setRepository$3(this)));
        com.yy.hiyo.channel.module.recommend.base.p.a.a(r5, null, false, 2, null);
        Kc(r4, r6);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    public void gc(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    @NotNull
    public FollowFloatTabType getFollowFloatTabType() {
        return this.x;
    }

    @Override // com.yy.framework.core.ui.utils.e.a
    public boolean getLastVisibility() {
        return this.y;
    }

    @Override // com.yy.framework.core.ui.utils.e.a
    @NotNull
    public View getView() {
        return this;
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
        this.p.d(true);
    L5:
        Fc(this.p);
        return;
    L7:
        if (r3 != v2.j) goto L10;
        this.p.d(false);
        this.p.e(false);
        goto L5
    }

    public void od(final boolean r2) {
        post(new com.yy.hiyo.channel.module.recommend.v3.ui.follow.e(r2, this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.framework.core.ui.utils.e.a.e(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.ui.utils.e.a.m(this);
    }

    public void onPageHide() {
        this.l = false;
        Vc();
        com.yy.base.logger.m.l("FollowFloatView", "onPageHide!", new Object[0]);
    }

    public void onPageShown() {
        this.l = true;
        ad();
        com.yy.base.logger.m.l("FollowFloatView", "onPageShown!", new Object[0]);
    }

    public final void setData(@Nullable List<com.yy.hiyo.channel.module.recommend.base.bean.i> r6) {
        if (this.r == false) goto L5;
        return;
    L5:
        Object[] r1 = new Object[1];
        if (r6 == null) goto L8;
        Integer r3 = Integer.valueOf(r6.size());
    L9:
        r1[0] = r3;
        com.yy.base.logger.m.l("FollowFloatView", "updateData: size %s", r1);
        if (r6 != null) goto L12;
        List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2 = kotlin.collections.r.m();
    L13:
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r5 = r2.iterator();
    L15:
        if (r5.hasNext() == false) goto L17;
        r4.add(((com.yy.hiyo.channel.module.recommend.base.bean.i) r5.next()).b());
        goto L15
    L17:
        List r7 = kotlin.collections.r.X0(r4);
        ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> r8 = this.i;
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L19:
        if (r10.hasNext() == false) goto L21;
        r9.add(((com.yy.hiyo.channel.module.recommend.base.bean.i) r10.next()).b());
        goto L19
    L21:
        r7.removeAll(r9);
        this.i.clear();
        ArrayList<com.yy.hiyo.channel.module.recommend.base.bean.i> r11 = this.i;
        if (r6 != null) goto L25;
        r6 = kotlin.collections.r.m();
    L25:
        r11.addAll(r6);
        Ic(!r7.isEmpty());
        this.h.setData(this.i);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "follow_supernatant_show").p("list_source", "2").p("act_uid", String.valueOf(com.yy.appbase.account.b.n())));
        return;
    L12:
        r2 = r6;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView
    public void setFollowFloatTabType(@NotNull FollowFloatTabType r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        this.x = r5;
        com.yy.base.logger.m.l("FollowFloatView", "followFloatTabType " + r5, new Object[0]);
        int r6 = a.a[r5.ordinal()];
        if (r6 == 1) goto L9;
        if (r6 != 2) goto L18;
        od(this.p.a());
        return;
    L18:
        return;
    L9:
        if (this.p.b() == false) goto L13;
        Ic(this.p.a());
        if (Tc() == false) goto L16;
        removeCallbacks(this.w);
        postDelayed(this.w, getAutoCollapseMillionSeconds());
        return;
    L16:
        return;
    L13:
        od(false);
    }

    @Override // com.yy.framework.core.ui.utils.e.a
    public void setLastVisibility(boolean r1) {
        this.y = r1;
    }

    @Override // com.yy.framework.core.ui.utils.e.a
    public void u6(boolean r3) {
        if (r3 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "friends_in_room_btn_show");
        Intrinsics.checkNotNullExpressionValue(r4, "buildHiidoEvent(\"2002882…riends_in_room_btn_show\")");
        com.yy.appbase.extensions.e.b(r4);
        return;
    }
}
