package com.yy.hiyo.bbs.bussiness.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ShareRoomPostConfigBean;
import com.yy.appbase.unifyconfig.config.db;
import com.yy.appbase.unifyconfig.config.x0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.base.bean.j0;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RoomCardView extends YYConstraintLayout {
    static final /* synthetic */ kotlin.reflect.l<Object>[] t = null;

    @NotNull
    private final com.yy.appbase.util.w d;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final Group k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final View m;

    @NotNull
    private final YYFrameLayout n;

    @NotNull
    private final View o;

    @NotNull
    private final Queue<CircleImageView> p;

    @NotNull
    private final YYTextView q;

    @NotNull
    private final List<View> r;

    @NotNull
    private final List<View> s;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ CircleImageView a;
        final /* synthetic */ long b;

        a(CircleImageView r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            UserInfoKS r5 = (UserInfoKS) kotlin.collections.r.j0(r4);
            if (r5 == null) goto L5;
            String r6 = r5.avatar;
        L6:
            if (r6 != null) goto L9;
            return;
        L9:
            if (Intrinsics.c(this.a.getTag(R.id.vh_req_user_info), Long.valueOf(this.b)) == false) goto L12;
            com.yy.base.imageloader.g.R(this.a, r6, R.drawable.icon_avatar_default_female);
            return;
        L12:
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    static {
        t = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(RoomCardView.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    @JvmOverloads
    public RoomCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RoomCardView(@NotNull Context r12, @Nullable AttributeSet r13, int r14) {
        Intrinsics.checkNotNullParameter(r12, "context");
        super(r12, r13, r14);
        View.inflate(r12, R.layout.item_channel_share_normal_room, this);
        this.d = new com.yy.appbase.util.w(com.yy.appbase.service.g0.class);
        View r15 = findViewById(R.id.channel_share_normal_bg);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.channel_share_normal_bg)");
        RecycleImageView r16 = (RecycleImageView) r15;
        this.f = r16;
        View r17 = findViewById(R.id.channel_share_normal_icon);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.channel_share_normal_icon)");
        RecycleImageView r18 = (RecycleImageView) r17;
        this.g = r18;
        View r0 = findViewById(R.id.channel_share_normal_tag_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.channel_share_normal_tag_bg)");
        RecycleImageView r1 = (RecycleImageView) r0;
        this.h = r1;
        View r2 = findViewById(R.id.channel_share_normal_tag_icon);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.channel_share_normal_tag_icon)");
        RecycleImageView r3 = (RecycleImageView) r2;
        this.i = r3;
        View r4 = findViewById(R.id.channel_share_normal_tag_text);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.channel_share_normal_tag_text)");
        YYTextView r5 = (YYTextView) r4;
        this.j = r5;
        View r6 = findViewById(R.id.channel_share_normal_tag_group);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.channel_share_normal_tag_group)");
        Group r7 = (Group) r6;
        this.k = r7;
        View r8 = findViewById(R.id.channel_share_normal_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.channel_share_normal_title)");
        YYTextView r9 = (YYTextView) r8;
        this.l = r9;
        View r10 = findViewById(R.id.channel_share_invalid);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.channel_share_invalid)");
        this.m = r10;
        View r11 = findViewById(R.id.channel_share_normal_member_container);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(\n        R.…al_member_container\n    )");
        YYFrameLayout r19 = (YYFrameLayout) r11;
        this.n = r19;
        View r20 = findViewById(R.id.channel_share_normal_bottom_space);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.channe…hare_normal_bottom_space)");
        this.o = r20;
        this.p = new LinkedList();
        YYTextView r21 = new YYTextView(r12);
        r21.setGravity(17);
        r21.setTextSize(13.0f);
        float r22 = 30;
        r21.setLayoutParams(new FrameLayout.LayoutParams(w0.d(r22), w0.d(r22)));
        this.q = r21;
        this.r = kotlin.collections.r.p(new View[]{r16, r18, r1, r3, r5, r7, r9, r19, r20});
        this.s = kotlin.collections.r.e(r10);
    }

    public /* synthetic */ RoomCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final com.yy.appbase.service.g0 getUserInfoService() {
        return (com.yy.appbase.service.g0) this.d.a(this, t[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void set(@NotNull j0 r26) {
        Intrinsics.checkNotNullParameter(r26, "roomPostBean");
        int r3 = 8;
        if (r26.f() == false) goto L13;
        Iterator<T> r0 = this.s.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((View) r0.next()).setVisibility(0);
        goto L6
    L8:
        Iterator<T> r1 = this.r.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        ((View) r1.next()).setVisibility(8);
        goto L10
    L12:
        return;
    L13:
        Iterator<T> r2 = this.s.iterator();
    L15:
        if (r2.hasNext() == false) goto L17;
        ((View) r2.next()).setVisibility(8);
        goto L15
    L17:
        Iterator<T> r4 = this.r.iterator();
    L19:
        if (r4.hasNext() == false) goto L21;
        ((View) r4.next()).setVisibility(0);
        goto L19
    L21:
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHARE_ROOM_TO_POST);
        if ((r5 instanceof db) == false) goto L24;
        db r6 = (db) r5;
    L25:
        if (r6 == null) goto L29;
        ShareRoomPostConfigBean r7 = r6.b(r26.c());
        if (r7 == null) goto L29;
    L30:
        ShareRoomPostConfigBean r8 = r7;
        this.l.setText(r26.a());
        com.yy.base.imageloader.g.Q(this.g, CommonExtensionsKt.C(r8.getIcon(), 140, 0, false, 6, null));
        RecycleImageView r9 = this.f;
        GradientDrawable r10 = new GradientDrawable();
        r10.setShape(0);
        r10.setGradientType(0);
        r10.setCornerRadius(CommonExtensionsKt.d(6).floatValue());
        r10.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        List<String> r11 = r8.getBackgroundColor();
        ArrayList r12 = new ArrayList();
        Iterator<T> r13 = r11.iterator();
    L32:
        if (r13.hasNext() == false) goto L44;
        String r14 = (String) r13.next();
        Result.a r15 = Result.Companion;     // Catch: Throwable -> L36
        Object r16 = Result.m826constructorimpl(Integer.valueOf(Color.parseColor(r14)));     // Catch: Throwable -> L36
    L39:
        if (Result.m832isFailureimpl(r16) == false) goto L41;
        r16 = null;
    L41:
        Integer r17 = (Integer) r16;
        if (r17 == null) goto L32;
        r12.add(r17);
    L36:
        th = move-exception;
        Result.a r18 = Result.Companion;
        r16 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L39
    L44:
        r10.setColors(kotlin.collections.r.T0(r12));
        r10.setStroke(w0.d((float) 0.5d), Color.parseColor("#E2E5EB"));
        r9.setBackground(r10);
        ShareRoomPostConfigBean.b r19 = r8.getTag();
        if (r19 == null) goto L61;
        this.k.setVisibility(0);
        this.j.setText(x0.b.a(kotlin.text.h.J(r19.c(), "id/", "", false, 4, null)));
        com.yy.base.imageloader.g.Q(this.i, CommonExtensionsKt.C(r19.b(), 30, 0, false, 6, null));
        RecycleImageView r110 = this.h;
        GradientDrawable r111 = new GradientDrawable();
        r111.setShape(0);
        r111.setGradientType(0);
        r111.setCornerRadii(new float[]{CommonExtensionsKt.d(6).floatValue(), CommonExtensionsKt.d(6).floatValue(), 0.0f, 0.0f, CommonExtensionsKt.d(6).floatValue(), CommonExtensionsKt.d(6).floatValue(), 0.0f, 0.0f});
        r111.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        List<String> r20 = r19.a();
        ArrayList r21 = new ArrayList();
        Iterator<T> r112 = r20.iterator();
    L48:
        if (r112.hasNext() == false) goto L60;
        String r22 = (String) r112.next();
        Result.a r113 = Result.Companion;     // Catch: Throwable -> L52
        Object r23 = Result.m826constructorimpl(Integer.valueOf(Color.parseColor(r22)));     // Catch: Throwable -> L52
    L55:
        if (Result.m832isFailureimpl(r23) == false) goto L57;
        r23 = null;
    L57:
        Integer r24 = (Integer) r23;
        if (r24 == null) goto L48;
        r21.add(r24);
    L52:
        th = move-exception;
        Result.a r114 = Result.Companion;
        r23 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L55
    L60:
        r111.setColors(kotlin.collections.r.T0(r21));
        r110.setBackground(r111);
    L62:
        YYFrameLayout r25 = this.n;
        int r27 = r25.getChildCount();
        int r115 = 0;
    L64:
        if (r115 >= r27) goto L69;
        View r116 = r25.getChildAt(r115);
        if ((r116 instanceof CircleImageView) == false) goto L68;
        r116.setTag(R.id.vh_req_user_info, null);
        this.p.add(r116);
    L68:
        r115 = r115 + 1;
        goto L64
    L69:
        r25.removeAllViews();
        Iterator<Long> r28 = r26.d().iterator();
        int r29 = 0;
        int r117 = 0;
    L71:
        if (r28.hasNext() == false) goto L96;
        int r118 = r29 + 1;
        ShareRoomPostConfigBean r119 = r8;
        long r30 = r28.next().longValue();
        if (r29 >= r3) goto L97;
        r117 = r117 + 1;
        CircleImageView r31 = this.p.poll();
        if (r31 != null) goto L77;
        r31 = new CircleImageView(r25.getContext());
        float r120 = 30;
        r31.setLayoutParams(new FrameLayout.LayoutParams(w0.d(r120), w0.d(r120)));
        r31.setBorderWidth(w0.d(2));
        r31.setBorderColor(-1);
        r31.setScaleType(ImageView.ScaleType.CENTER_CROP);
    L77:
        ViewGroup.LayoutParams r32 = r31.getLayoutParams();
        Intrinsics.f(r32, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r32).setMarginStart(r29 * w0.d(25));
        com.yy.appbase.service.g0 r33 = getUserInfoService();
        if (r33 == null) goto L85;
        UserInfoKS r34 = r33.u3(r30);
        if (r34 == null) goto L85;
        String r35 = r34.avatar;
        if (r35 == null) goto L85;
        String r36 = CommonExtensionsKt.C(r35, 30, 0, false, 6, null);
        if (r36 == null) goto L85;
    L86:
        com.yy.base.imageloader.g.R(r31, r36, R.drawable.icon_avatar_default_female);
        if (r36.length() != 0) goto L89;
        boolean r37 = true;
    L90:
        if (r37 == false) goto L95;
        r31.setTag(R.id.vh_req_user_info, Long.valueOf(r30));
        com.yy.appbase.service.g0 r38 = getUserInfoService();
        if (r38 == null) goto L95;
        r38.EB(r30, new a(r31, r30));
    L95:
        r25.addView(r31);
        r29 = r118;
        r8 = r119;
        r3 = 8;
        goto L71
    L89:
        r37 = false;
    L85:
        r36 = "";
    L97:
        YYTextView r39 = this.q;
        ViewGroup.LayoutParams r40 = r39.getLayoutParams();
        Intrinsics.f(r40, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r40).setMarginStart(r117 * w0.d(25));
        r39.setText(String.valueOf(r26.e()));
        ShareRoomPostConfigBean.a r41 = r119.getMemberContainer();
        if (r41 == null) goto L101;
        String r42 = r41.b();
        if (r42 == null) goto L101;
    L102:
        r39.setTextColor(com.yy.base.utils.i.e(r42));
        GradientDrawable r43 = new GradientDrawable();
        r43.setShape(1);
        r43.setStroke(w0.d(2), -1);
        ShareRoomPostConfigBean.a r44 = r119.getMemberContainer();
        if (r44 == null) goto L106;
        String r45 = r44.a();
        if (r45 == null) goto L106;
    L107:
        r43.setColor(com.yy.base.utils.i.e(r45));
        r39.setBackground(r43);
        r25.addView(r39);
        return;
    L106:
        r45 = "#E6F1F4";
    L101:
        r42 = "#5E8FA7";
        goto L102
    L96:
        r119 = r8;
        goto L97
    L61:
        this.k.setVisibility(8);
    L29:
        r7 = db.b.a();
        goto L30
    L24:
        r6 = null;
        goto L25
    }
}
