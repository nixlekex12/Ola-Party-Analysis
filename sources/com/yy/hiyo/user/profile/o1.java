package com.yy.hiyo.user.profile;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.user.profile.bean.ChannelExtInfo;
import com.yy.weight.FlowLayout;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o1 extends RecyclerView.a0 {

    @NotNull
    private final q0 b;

    @Nullable
    private RecycleImageView c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private RecycleImageView g;

    @Nullable
    private FlowLayout h;

    @Nullable
    private com.yy.hiyo.user.profile.bean.b i;

    public o1(@NotNull q0 r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3);
        this.b = r2;
        this.c = (RecycleImageView) r3.findViewById(R.id.iv_channel);
        this.d = (RecycleImageView) r3.findViewById(R.id.iv_family);
        this.h = (FlowLayout) r3.findViewById(R.id.fl_model);
        this.f = (YYTextView) r3.findViewById(R.id.tv_name);
        View.OnClickListener r4 = new n1(this);
        this.g = (RecycleImageView) r3.findViewById(R.id.icon_name);
        YYTextView r5 = this.f;
        if (r5 == null) goto L5;
        r5.setOnClickListener(r4);
    L5:
        RecycleImageView r6 = this.c;
        if (r6 == null) goto L9;
        r6.setOnClickListener(r4);
        return;
    }

    public static /* synthetic */ void s(o1 r0, View r1) {
        t(r0, r1);
    }

    private static final void t(o1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.user.profile.bean.b r2 = r0.i;
        if (r2 == null) goto L6;
        q0 r3 = r0.b;
        Intrinsics.e(r2);
        r3.a(r2);
        return;
    }

    private final View u(String r7, Drawable r8, int r9, String r10, int r11) {
        Drawable r0 = androidx.core.graphics.drawable.a.r(com.yy.base.utils.x0.e(R.drawable.shape_profile_bg_label)).mutate();
        Intrinsics.checkNotNullExpressionValue(r0, "wrap(\n            Resour…label)\n        ).mutate()");
        YYTextView r1 = new YYTextView(this.itemView.getContext());
        r1.setTextSize(10.0f);
        r1.setGravity(17);
        r1.setTextAlignment(4);
        if (r9 <= 0) goto L5;
        androidx.core.graphics.drawable.a.n(r0, r9);
    L5:
        r1.setTextColor(r11);
        FontUtils.d(r1, FontUtils.b(FontUtils.FontType.HagoNumber));
        if (r8 == null) goto L9;
        YYLinearLayout r12 = new YYLinearLayout(this.itemView.getContext());
        r12.setOrientation(0);
        r12.setGravity(17);
        RecycleImageView r2 = new RecycleImageView(this.itemView.getContext());
        r2.setBackground(r8);
        r1.setText(r10);
        r1.setPadding(0, CommonExtensionsKt.d(1).intValue(), 0, 0);
        int r13 = CommonExtensionsKt.d(9).intValue();
        r12.addView(r2, new LinearLayout.LayoutParams(r13, r13));
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r14.setMarginStart(CommonExtensionsKt.d(1).intValue());
        r12.addView(r1, r14);
        r12.setPadding(CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue());
        r12.setTag(r7);
        r12.setBackgroundDrawable(r0);
        return r12;
    L9:
        r1.setText(r10);
        r1.setPadding(CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue());
        r1.setBackgroundDrawable(r0);
        r1.setTag(r7);
        return r1;
    }

    @KvoMethodAnnotation(name = "category", sourceClass = ChannelExtInfo.class)
    public final void onCategory(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "intent.source<ChannelExtInfo>()");
        GroupChatClassificationData r10 = ((ChannelExtInfo) r9).getCategory();
        if (r10 == null) goto L11;
        FlowLayout r0 = this.h;
        if (r0 == null) goto L12;
        String r11 = r10.getName();
        if (r11 != null) goto L9;
        r11 = "";
    L9:
        r0.addView(u("category", null, 0, r11, com.yy.base.utils.x0.b(R.color.color_999999)));
        return;
    L12:
        return;
    }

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
    @KvoMethodAnnotation(name = "rawChannels", sourceClass = ChannelExtInfo.class)
    public final void onNick(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        com.yy.base.event.kvo.e r11 = r10.t();
        Intrinsics.checkNotNullExpressionValue(r11, "intent.source<ChannelExtInfo>()");
        com.yy.hiyo.channel.base.bean.z r12 = ((ChannelExtInfo) r11).getFamilyInfo();
        View r0 = null;
        Long r1 = null;
        if (r12 == null) goto L9;
        androidx.lifecycle.t<FamilyLvConf> r2 = r12.b();
        if (r2 == null) goto L9;
        FamilyLvConf r3 = r2.f();
        if (r3 == null) goto L9;
        String r4 = r3.icon;
    L10:
        if (r4 != null) goto L13;
        r4 = "";
    L13:
        if (com.yy.base.utils.p1.G(r4) == false) goto L18;
        RecycleImageView r5 = this.g;
        if (r5 == null) goto L17;
        com.yy.weight.extensions.k.Z(r5);
    L17:
        com.yy.base.imageloader.g.Q(this.g, r4);
    L22:
        if (r12 == null) goto L24;
        long r6 = r12.c();
    L26:
        if (r6 <= 0) goto L33;
        FlowLayout r7 = this.h;
        if (r7 == null) goto L41;
        Drawable r8 = com.yy.base.utils.x0.e(R.drawable.icon_family_lev);
        if (r12 == null) goto L32;
        r1 = Long.valueOf(r12.c());
    L32:
        r7.addView(u("family", r8, 0, String.valueOf(r1), com.yy.base.utils.x0.b(R.color.color_999999)));
        return;
    L41:
        return;
    L33:
        FlowLayout r13 = this.h;
        if (r13 == null) goto L36;
        r0 = r13.findViewWithTag("family");
    L36:
        if (r0 == null) goto L43;
        FlowLayout r14 = this.h;
        if (r14 == null) goto L44;
        r14.removeView(r0);
        return;
    L44:
        return;
    L43:
        return;
    L24:
        r6 = 0;
        goto L26
    L18:
        RecycleImageView r9 = this.g;
        if (r9 == null) goto L22;
        com.yy.weight.extensions.k.F(r9);
    L9:
        r4 = null;
        goto L10
    }

    public final void v(@NotNull com.yy.hiyo.user.profile.bean.b r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "p1");
        com.yy.hiyo.user.profile.bean.b r10 = this.i;
        if (r10 != null) goto L5;
    L7:
        this.i = r8;
        com.yy.base.imageloader.g.R(this.c, r8.c().channelAvatar, R.drawable.ico_default_channel_cover);
        YYTextView r11 = this.f;
        if (r11 == null) goto L11;
        r11.setText(r8.c().name);
    L11:
        RecycleImageView r12 = this.d;
        if (r12 != null) goto L15;
    L19:
        FlowLayout r13 = this.h;
        if (r13 == null) goto L22;
        r13.removeAllViews();
    L22:
        FlowLayout r14 = this.h;
        if (r14 == null) goto L25;
        Drawable r3 = com.yy.base.utils.x0.e(R.drawable.icon_profile_channel);
        StringBuilder r0 = new StringBuilder();
        r0.append(r8.c().roleCount);
        r0.append('/');
        r0.append(r8.c().roleLimit);
        r14.addView(u("num", r3, 0, r0.toString(), com.yy.base.utils.x0.b(R.color.color_999999)));
    L25:
        com.yy.hiyo.user.profile.bean.b r15 = this.i;
        Intrinsics.e(r15);
        com.yy.base.event.kvo.a.c(r15.b(), this);
        return;
    L15:
        if (Intrinsics.c(r8.c().source, "hago.family") == false) goto L17;
        int r1 = 0;
    L18:
        r12.setVisibility(r1);
        goto L19
    L17:
        r1 = 8;
        goto L18
    L5:
        if (Intrinsics.c(r8, r10) == true) goto L7;
        com.yy.hiyo.user.profile.bean.b r16 = this.i;
        Intrinsics.e(r16);
        com.yy.base.event.kvo.a.e(r16.b(), this);
        goto L7
    }
}
