package com.yy.hiyo.channel.component.profile.profilecard.base;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ProfileCpView extends YYConstraintLayout {

    @NotNull
    public static final a p = null;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public ProfileCpView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = kotlin.k.b(new ProfileCpView$bgImg$2(this));
        this.f = kotlin.k.b(new ProfileCpView$leftAvatar$2(this));
        this.g = kotlin.k.b(new ProfileCpView$rightAvatar$2(this));
        this.h = kotlin.k.b(new ProfileCpView$tvName$2(this));
        this.i = kotlin.k.b(new ProfileCpView$tvLevel$2(this));
        this.j = kotlin.k.b(new ProfileCpView$rightAvatar1$2(this));
        this.k = kotlin.k.b(new ProfileCpView$rightAvatar2$2(this));
        this.l = kotlin.k.b(new ProfileCpView$rightAvatar3$2(this));
        this.m = kotlin.k.b(new ProfileCpView$tvCpPrice$2(this));
        this.n = kotlin.k.b(new ProfileCpView$tvNoCpPrice$2(this));
        this.o = kotlin.k.b(new ProfileCpView$contentGroup$2(this));
        View.inflate(r3, R.layout.layout_channel_cp_group, this);
        getBgImg().setImageResource(R.drawable.icon_profile_cp_bg);
        FontUtils.d(getTvName(), FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        YYTextView r4 = getTvLevel();
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r4, FontUtils.b(r0));
        FontUtils.d(getTvCpPrice(), FontUtils.b(r0));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setVisibility(8);
    }

    private final RecycleImageView getBgImg() {
        return (RecycleImageView) this.d.getValue();
    }

    private final Group getContentGroup() {
        return (Group) this.o.getValue();
    }

    private final CircleImageView getLeftAvatar() {
        return (CircleImageView) this.f.getValue();
    }

    private final CircleImageView getRightAvatar() {
        return (CircleImageView) this.g.getValue();
    }

    private final CircleImageView getRightAvatar1() {
        return (CircleImageView) this.j.getValue();
    }

    private final CircleImageView getRightAvatar2() {
        return (CircleImageView) this.k.getValue();
    }

    private final CircleImageView getRightAvatar3() {
        return (CircleImageView) this.l.getValue();
    }

    private final YYTextView getTvCpPrice() {
        return (YYTextView) this.m.getValue();
    }

    private final YYTextView getTvLevel() {
        return (YYTextView) this.i.getValue();
    }

    private final YYTextView getTvName() {
        return (YYTextView) this.h.getValue();
    }

    private final YYTextView getTvNoCpPrice() {
        return (YYTextView) this.n.getValue();
    }

    private final boolean r3(com.yy.hiyo.cp.base.bean.g r5) {
        if (r5.f() == true) goto L5;
    L7:
        return false;
    L5:
        if (r5.e() <= 0) goto L7;
        return true;
    }

    private final void setCpPrice(com.yy.hiyo.cp.base.bean.g r7) {
        YYTextView r0 = getTvNoCpPrice();
        Intrinsics.checkNotNullExpressionValue(r0, "tvNoCpPrice");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r2 = "#FFC102";
    L9:
        SpannableStringBuilder r3 = new SpannableStringBuilder(x0.k(R.string.tip_cp_price));
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        Resources r5 = getTvNoCpPrice().getResources();
        Intrinsics.checkNotNullExpressionValue(r5, "tvNoCpPrice.resources");
        com.yy.weight.utils.f r6 = new com.yy.weight.utils.f(r4, r5);
        r6.u(com.yy.appbase.f.q);
        r6.r("[n]", String.valueOf(r7.c()), r2, r3);
        r6.l("[diamond]", r3, R.drawable.icon_diamond_cp_price);
        getTvNoCpPrice().setText(r3);
        getTvCpPrice().setText(r3);
        return;
    L8:
        r2 = "#FFEB8E";
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull com.yy.hiyo.cp.base.bean.g r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("ProfileCpView", "setData, data = " + r12, new Object[0]);
        if (r12.j() == true) goto L6;
        setVisibility(8);
        return;
    L6:
        setVisibility(0);
        if (r3(r12) == false) goto L12;
        if (r12.c() <= 0) goto L12;
        YYTextView r0 = getTvCpPrice();
        Intrinsics.checkNotNullExpressionValue(r0, "tvCpPrice");
        com.yy.weight.extensions.k.Y(r0);
        YYTextView r1 = getTvNoCpPrice();
        Intrinsics.checkNotNullExpressionValue(r1, "tvNoCpPrice");
        com.yy.weight.extensions.k.E(r1);
        Group r2 = getContentGroup();
        Intrinsics.checkNotNullExpressionValue(r2, "contentGroup");
        com.yy.weight.extensions.k.Y(r2);
        getBgImg().getLayoutParams().height = w0.d(78.0f);
        String r3 = r12.a().c();
    L22:
        setCpPrice(r12);
        getTvLevel().setBackgroundResource(R.drawable.bg_cp_fedced);
        getTvLevel().setTextColor(com.yy.base.utils.i.e("#8b572a"));
        com.yy.base.imageloader.g.Q(getBgImg(), r3 + x1.s(800));
        if (r3(r12) == false) goto L25;
        com.yy.base.imageloader.g.Q(getRightAvatar(), r12.d() + x1.s(40));
    L26:
        com.yy.base.imageloader.g.Q(getLeftAvatar(), r12.h() + x1.s(40));
        getRightAvatar1().setVisibility(8);
        getRightAvatar2().setVisibility(8);
        getRightAvatar3().setVisibility(8);
        Iterator<T> r4 = r12.i().iterator();
        int r5 = 0;
    L28:
        if (r4.hasNext() == false) goto L44;
        Object r6 = r4.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L32;
        kotlin.collections.r.v();
    L32:
        String r8 = (String) r6;
        if (r5 != 0) goto L35;
        getRightAvatar1().setVisibility(0);
        CircleImageView r9 = getRightAvatar1();
        StringBuilder r10 = new StringBuilder();
    L42:
        r10.append(r8);
        r10.append(x1.s(40));
        com.yy.base.imageloader.g.Q(r9, r10.toString());
    L43:
        r5 = r7;
        goto L28
    L35:
        if (r5 != 1) goto L37;
        getRightAvatar2().setVisibility(0);
        r9 = getRightAvatar2();
        r10 = new StringBuilder();
        goto L42
    L37:
        if (r5 != 2) goto L43;
        getRightAvatar3().setVisibility(0);
        r9 = getRightAvatar3();
        r10 = new StringBuilder();
        goto L42
    L44:
        getTvName().setText(r12.b());
        getTvLevel().setText(r12.a().b());
        return;
    L25:
        com.yy.base.imageloader.g.Z(R.drawable.icon_no_cp_bg, getRightAvatar(), com.yy.base.imageloader.d.a());
    L12:
        if (r3(r12) == false) goto L18;
        if (r12.c() > 0) goto L18;
        YYTextView r11 = getTvCpPrice();
        Intrinsics.checkNotNullExpressionValue(r11, "tvCpPrice");
        com.yy.weight.extensions.k.E(r11);
        YYTextView r13 = getTvNoCpPrice();
        Intrinsics.checkNotNullExpressionValue(r13, "tvNoCpPrice");
        com.yy.weight.extensions.k.E(r13);
        Group r14 = getContentGroup();
        Intrinsics.checkNotNullExpressionValue(r14, "contentGroup");
        com.yy.weight.extensions.k.Y(r14);
    L16:
        getBgImg().getLayoutParams().height = w0.d(60.0f);
        r3 = r12.a().a();
    L18:
        if (r3(r12) == false) goto L20;
    L46:
        setVisibility(8);
        return;
    L20:
        if (r12.c() <= 0) goto L46;
        YYTextView r15 = getTvCpPrice();
        Intrinsics.checkNotNullExpressionValue(r15, "tvCpPrice");
        com.yy.weight.extensions.k.E(r15);
        YYTextView r16 = getTvNoCpPrice();
        Intrinsics.checkNotNullExpressionValue(r16, "tvNoCpPrice");
        com.yy.weight.extensions.k.Y(r16);
        Group r17 = getContentGroup();
        Intrinsics.checkNotNullExpressionValue(r17, "contentGroup");
        com.yy.weight.extensions.k.E(r17);
        goto L16
    }
}
