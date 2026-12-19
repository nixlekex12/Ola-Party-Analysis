package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.callback.o;
import com.yy.weight.FlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.usercard.ECardType;
import net.ihago.money.api.usercard.ETagStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class UserTagsLayout extends FlowLayout {
    private int t;
    private int u;
    private boolean v;
    private int w;
    private long x;

    @Nullable
    private o y;

    @NotNull
    private UserTagSource z;

    public UserTagsLayout(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.t = w0.n(10.0f);
        this.u = x0.b(R.color.white);
        this.z = UserTagSource.NONE;
        this.t = r3;
    }

    public UserTagsLayout(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.t = w0.n(10.0f);
        this.u = x0.b(R.color.white);
        this.z = UserTagSource.NONE;
        TypedArray r6 = getResources().obtainAttributes(r5, new int[]{R.attr.content_text_bold, R.attr.content_text_color, R.attr.content_text_size, R.attr.default_bg});
        if (r6.hasValue(1) == false) goto L6;
        this.u = r6.getColor(1, x0.b(R.color.white));
    L6:
        if (r6.hasValue(2) == false) goto L8;
        this.t = r6.getDimensionPixelSize(2, w0.n(10.0f));
    L8:
        this.v = r6.getBoolean(0, false);
    }

    public static /* synthetic */ void e(UserTagsLayout r0, e2 r1, View r2) {
        r(r0, r1, r2);
    }

    public static /* synthetic */ void f(UserTagsLayout r0, e2 r1, View r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void g(UserTagsLayout r0, e2 r1, View r2) {
        m(r0, r1, r2);
    }

    private final String h(e2 r4) {
        String r0 = r4.b().c();
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return "";
    L7:
        return t1.a(t1.a(r0, "uid", String.valueOf(this.x)), "gid", r4.c());
    }

    private final List<View> j(List<e2> r6, int r7) {
        ArrayList r0 = new ArrayList();
        if (r6 == null) goto L24;
        Iterator<T> r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L24;
        e2 r2 = (e2) r8.next();
        if (r2.e() == true) goto L9;
        int r3 = r2.b().g();
        if (r3 == ETagStyle.TAG_TYPE_FULL_ICON.getValue()) goto L14;
        if (r3 == ETagStyle.TAG_TYPE_ICON_LANG_NAME.getValue()) goto L17;
        if (r3 == ETagStyle.TAG_TYPE_ICON_NAME.getValue()) goto L20;
        if (r3 != ETagStyle.TAG_TYPE_LEVEL_NAME.getValue()) goto L6;
        com.yy.base.memoryrecycle.style.a r4 = n(r2, r7);
    L11:
        r0.add(r4);
        goto L6
    L20:
        r4 = q(r2, r7, false);
        goto L11
    L17:
        r4 = q(r2, r7, true);
        goto L11
    L14:
        r4 = l(r2, r7);
        goto L11
    L9:
        r4 = p(r7);
        if (r4 == null) goto L6;
    L24:
        View r9 = (View) r.v0(r0);
        if (r9 == null) goto L33;
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if ((r10 instanceof LinearLayout.LayoutParams) == false) goto L29;
        LinearLayout.LayoutParams r11 = (LinearLayout.LayoutParams) r10;
    L30:
        if (r11 == null) goto L33;
        r11.rightMargin = 0;
        goto L33
    L29:
        r11 = null;
    L33:
        return r0;
    }

    private final String k(int r2) {
        if (r2 != ECardType.CARD_TYPE_PAY_LEVEL.getValue()) goto L6;
        return "1";
    L6:
        if (r2 != ECardType.CARD_TYPE_FAMILY_MEDAL.getValue()) goto L9;
        return "3";
    L9:
        if (r2 != ECardType.CARD_TYPE_RECHARGE_AGENCY.getValue()) goto L12;
        return "6";
    L12:
        if (r2 != ECardType.CARD_TYPE_NOBLE.getValue()) goto L15;
        return "4";
    L15:
        if (r2 != ECardType.CARD_TYPE_VIP.getValue()) goto L18;
        return "5";
    L18:
        if (r2 != ECardType.CARD_TYPE_USER_GROWTH.getValue()) goto L20;
        return "2";
    L20:
        return "0";
    }

    private final RecycleImageView l(final e2 r5, int r6) {
        RecycleImageView r0 = new RecycleImageView(getContext());
        com.yy.base.imageloader.g.Q(r0, r5.b().b());
        r0.setOnClickListener(new l(this, r5));
        double r7 = r6;
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams((int) (2.65d * r7), (int) (r7 * 0.8d));
        r8.rightMargin = com.yy.appbase.f.B;
        r0.setLayoutParams(r8);
        return r0;
    }

    private static final void m(UserTagsLayout r0, e2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$info");
        r0.s(r1);
    }

    private final a n(final e2 r4, int r5) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        a r0 = new a(r1);
        r0.T(r5);
        r0.setTextBold(this.v);
        r0.setTextSize(this.t);
        r0.S(r4.b().a(), r4.b().b(), r4.b().e());
        r0.setOnClickListener(new j(this, r4));
        return r0;
    }

    private static final void o(UserTagsLayout r0, e2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$info");
        r0.s(r1);
    }

    private final b p(int r4) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        b r0 = new b(r1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, r4);
        r2.gravity = 16;
        r0.setLayoutParams(r2);
        r0.setTextSize(this.t);
        return r0;
    }

    private final NinePatchBgTagView q(final e2 r5, int r6, boolean r7) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        NinePatchBgTagView r0 = new NinePatchBgTagView(r1);
        if (CommonExtensionsKt.k(r5.b().h()) == false) goto L5;
        r0.setTextColor(r5.b().h());
    L6:
        r0.setTextSizeOfPx(this.t);
        if (this.v == false) goto L9;
        r0.setTextFont(Typeface.DEFAULT_BOLD);
    L9:
        String r2 = r5.b().a();
        if (r7 == false) goto L12;
        String r8 = r5.b().e();
    L13:
        r0.r3(r2, r8, r5.b().b(), r5.b().c());
        r0.setOnClickListener(new k(this, r5));
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, r6);
        if (r5.a() != ECardType.CARD_TYPE_USER_GROWTH.getValue()) goto L17;
        r9.leftMargin = -((int) (((double) r6) * 0.3d));
    L19:
        r9.rightMargin = com.yy.appbase.f.B;
        r0.setLayoutParams(r9);
        return r0;
    L17:
        if (r5.a() != ECardType.CARD_TYPE_VIP.getValue()) goto L19;
        r0.setTextFont(FontUtils.b(FontUtils.FontType.HagoNumber));
        goto L19
    L12:
        r8 = r5.d();
        goto L13
    L5:
        r0.setTextColor(this.u);
        goto L6
    }

    private static final void r(UserTagsLayout r0, e2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$userTagInfo");
        r0.s(r1);
    }

    private final void s(e2 r5) {
        o r0 = this.y;
        if (r0 == null) goto L5;
        r0.a(this.w);
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L10;
        i0 r2 = (i0) r1.U(i0.class);
        if (r2 == null) goto L10;
        r2.nO(h(r5));
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60070400").p("funtion_id", "nameplate_click").p("medal_type", k(r5.a())).p("source", String.valueOf(this.w)));
        if (this.z == UserTagSource.NONE) goto L14;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("60070400").p("funtion_id", "vip_nameplate_click").p("click_source", String.valueOf(this.z.getSource()));
        Intrinsics.checkNotNullExpressionValue(r6, "obtain()\n               … \"${clickSource.source}\")");
        com.yy.appbase.extensions.e.b(r6);
        return;
    }

    @NotNull
    public final UserTagSource getClickSource() {
        return this.z;
    }

    @NotNull
    public final List<View> i(@Nullable List<e2> r4, int r5, long r6, int r8) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        m.l("UserTagsLayout", "createItemViewList location " + r5 + ", uid" + this.x + ",height" + r8, new Object[0]);
    L5:
        this.w = r5;
        this.x = r6;
        removeAllViews();
        return j(r4, r8);
    }

    public final void setClickSource(@NotNull UserTagSource r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.z = r2;
    }

    public final void setOnItemClickListener(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.y = r2;
    }

    public final void t(@Nullable List<e2> r4, int r5, long r6, int r8) {
        m.l("UserTagsLayout", "setData location " + r5 + ", uid" + r6 + ",height" + r8, new Object[0]);
        this.w = r5;
        this.x = r6;
        removeAllViews();
        Iterator<T> r7 = j(r4, r8).iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        addView((View) r7.next());
        goto L4
    }
}
