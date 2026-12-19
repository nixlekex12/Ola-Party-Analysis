package com.yy.hiyo.teamup.list.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.google.android.flexbox.FlexboxLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class n extends PopupWindow {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Context a;

    @Nullable
    private b b;
    private FilterItemBean c;

    @NotNull
    private final ViewGroup d;

    @NotNull
    private final ViewGroup e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull FilterContentBean r1);

        void b();
    }

    static {
        f = new a(null);
    }

    public n(@NotNull Context r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r3, r4);
        this.a = r2;
        View r5 = LayoutInflater.from(r2).inflate(R.layout.teamup_filter_pop_root_view, null);
        View r6 = r5.findViewById(R.id.filter_container);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.filter_container)");
        this.d = (ViewGroup) r6;
        View r7 = r5.findViewById(R.id.confirm_layout);
        Intrinsics.checkNotNullExpressionValue(r7, "rootView.findViewById(R.id.confirm_layout)");
        ViewGroup r8 = (ViewGroup) r7;
        this.e = r8;
        r8.findViewById(R.id.tv_reset).setOnClickListener(new j(this));
        r8.findViewById(R.id.tv_confirm).setOnClickListener(new k(this));
        setContentView(r5);
        r5.setOnClickListener(new l(this));
        setOutsideTouchable(true);
        setFocusable(true);
    }

    public static /* synthetic */ void a(n r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(n r0, FlexboxLayout r1, FilterCategoryBean r2, View r3) {
        i(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(n r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void d(n r0, View r1) {
        g(r0, r1);
    }

    private static final void e(n r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        FilterItemBean r7 = r5.c;
        FilterItemBean r0 = null;
        if (r7 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r7 = null;
    L5:
        Iterator<FilterCategoryBean> r8 = r7.getCategoryList().iterator();
    L7:
        if (r8.hasNext() == false) goto L12;
        Iterator<FilterContentBean> r2 = r8.next().getContentList().iterator();
    L10:
        if (r2.hasNext() == false) goto L7;
        r2.next().select(false);
        goto L10
    L12:
        b r9 = r5.b;
        if (r9 == null) goto L15;
        r9.b();
    L15:
        com.yy.hiyo.teamup.list.o r10 = com.yy.hiyo.teamup.list.o.a;
        FilterItemBean r11 = r5.c;
        if (r11 != null) goto L18;
        Intrinsics.x(RemoteMessageConst.DATA);
    L19:
        r10.o(r0.getGid());
        return;
    L18:
        r0 = r11;
        goto L19
    }

    private static final void f(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
        com.yy.hiyo.teamup.list.o r2 = com.yy.hiyo.teamup.list.o.a;
        FilterItemBean r3 = r0.c;
        if (r3 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r3 = null;
    L5:
        r2.k(r3.getGid());
    }

    private static final void g(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    private final void h(final FilterCategoryBean r13) {
        int r3 = 0;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.teamup_list_filter_item_container, this.d, false);
        this.d.addView(r0);
        final FlexboxLayout r1 = (FlexboxLayout) r0.findViewById(R.id.flexbox_layout);
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_title);
        if (r13.getText().length() != 0) goto L5;
        boolean r4 = true;
    L7:
        if (r4 == false) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "titleView");
        com.yy.weight.extensions.k.E(r2);
    L10:
        Iterator<FilterContentBean> r5 = r13.getContentList().iterator();
    L12:
        if (r5.hasNext() == false) goto L17;
        FilterContentBean r6 = r5.next();
        int r7 = r3 + 1;
        if (r3 >= 0) goto L16;
        r.v();
    L16:
        FilterContentBean r8 = r6;
        e r9 = new e(this.a, 0, null, 0, 14, null);
        ViewGroup.MarginLayoutParams r10 = new ViewGroup.MarginLayoutParams(-2, CommonExtensionsKt.d(34).intValue());
        r10.setMarginEnd(CommonExtensionsKt.d(8).intValue());
        r10.bottomMargin = CommonExtensionsKt.d(15).intValue();
        r9.setLayoutParams(r10);
        Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.Notification.CONTENT);
        r9.setData(r8);
        r9.setOnClickListener(new m(this, r1, r13));
        r1.addView(r9);
        r3 = r7;
        goto L12
    L17:
        return;
    L9:
        r2.setText(r13.getText());
        Intrinsics.checkNotNullExpressionValue(r2, "titleView");
        com.yy.weight.extensions.k.Y(r2);
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    private static final void i(n r1, FlexboxLayout r2, FilterCategoryBean r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$bean");
        Intrinsics.checkNotNullExpressionValue(r2, "flexboxLayout");
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.teamup.list.view.FilterItemView");
        r1.j(r2, (e) r4, Intrinsics.c(r3.getFieldType(), "selector"));
    }

    private final void j(FlexboxLayout r8, e r9, boolean r10) {
        FilterCategoryBean r1 = null;
        if (r10 == false) goto L15;
        int r11 = r8.getChildCount();
        int r4 = 0;
    L5:
        if (r4 >= r11) goto L49;
        View r5 = r8.getChildAt(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "getChildAt(index)");
        if ((r5 instanceof e) == false) goto L14;
        boolean r6 = Intrinsics.c(r5, r9);
        FilterContentBean r7 = ((e) r5).getData();
        if (r6 == false) goto L12;
        if (r7 == null) goto L14;
        r7.select(true);
        goto L14
    L12:
        if (r7 == null) goto L14;
        r7.select(false);
    L14:
        r4 = r4 + 1;
    L49:
        b r12 = this.b;
        if (r12 == null) goto L52;
        FilterContentBean r13 = r9.getData();
        Intrinsics.e(r13);
        r12.a(r13);
    L52:
        FilterItemBean r14 = this.c;
        if (r14 != null) goto L56;
        Intrinsics.x(RemoteMessageConst.DATA);
        r14 = null;
    L56:
        if (r14.getCategoryList().size() > 1) goto L89;
        FilterItemBean r15 = this.c;
        if (r15 != null) goto L60;
        Intrinsics.x(RemoteMessageConst.DATA);
        r15 = null;
    L60:
        Iterator<FilterCategoryBean> r16 = r15.getCategoryList().iterator();
    L62:
        if (r16.hasNext() == false) goto L66;
        FilterCategoryBean r17 = r16.next();
        if (Intrinsics.c(r17.getFieldType(), "multi_selector") == false) goto L62;
        r1 = r17;
    L66:
        if (r1 != null) goto L90;
        dismiss();
        return;
    L90:
        return;
    L89:
        return;
    L15:
        FilterContentBean r18 = r9.getData();
        if (r18 == null) goto L18;
        Boolean r19 = Boolean.valueOf(r18.getLimitless());
    L20:
        if (com.yy.appbase.extension.a.a(r19) == false) goto L32;
        int r110 = r8.getChildCount();
        int r20 = 0;
    L22:
        if (r20 >= r110) goto L49;
        View r21 = r8.getChildAt(r20);
        Intrinsics.checkNotNullExpressionValue(r21, "getChildAt(index)");
        if ((r21 instanceof e) == false) goto L31;
        boolean r22 = Intrinsics.c(r21, r9);
        FilterContentBean r23 = ((e) r21).getData();
        if (r22 == false) goto L29;
        if (r23 == null) goto L31;
        r23.select(true);
        goto L31
    L29:
        if (r23 == null) goto L31;
        r23.select(false);
    L31:
        r20 = r20 + 1;
        goto L22
    L32:
        FilterContentBean r111 = r9.getData();
        if (r111 == null) goto L35;
        r111.select(!r111.isSelect());
    L35:
        int r112 = r8.getChildCount();
        int r24 = 0;
    L36:
        if (r24 >= r112) goto L49;
        View r25 = r8.getChildAt(r24);
        Intrinsics.checkNotNullExpressionValue(r25, "getChildAt(index)");
        if ((r25 instanceof e) == false) goto L48;
        e r26 = (e) r25;
        FilterContentBean r27 = r26.getData();
        if (r27 == null) goto L42;
        Boolean r28 = Boolean.valueOf(r27.getLimitless());
    L44:
        if (com.yy.appbase.extension.a.a(r28) == false) goto L48;
        FilterContentBean r29 = r26.getData();
        if (r29 == null) goto L48;
        r29.select(false);
        goto L48
    L42:
        r28 = null;
    L48:
        r24 = r24 + 1;
        goto L36
    L18:
        r19 = null;
        goto L20
    }

    public final void k(@Nullable b r1) {
        this.b = r1;
    }

    public final void l(@NotNull FilterItemBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.c = r4;
        Iterator<FilterCategoryBean> r0 = r4.getCategoryList().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        FilterCategoryBean r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        h(r1);
        goto L4
    L7:
        if (r4.getType() != FilterItemBean.Type.MATCH) goto L11;
        com.yy.weight.extensions.k.Y(this.e);
        return;
    }
}
