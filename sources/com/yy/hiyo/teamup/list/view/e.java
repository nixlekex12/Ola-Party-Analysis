package com.yy.hiyo.teamup.list.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends YYTextView {
    private final int a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private FilterContentBean c;
    private final int d;
    private final int f;
    private boolean g;

    @JvmOverloads
    public e(@NotNull Context r2, int r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r4, r5);
        this.a = r3;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        String r6 = "#0b0505";
        if (r3 != 1) goto L5;
        int r7 = Color.parseColor("#0b0505");
    L6:
        this.d = r7;
        if (r3 == 1) goto L10;
        r6 = "#333333";
    L10:
        this.f = Color.parseColor(r6);
        setGravity(17);
        setTextSize(1, 14.0f);
        setPadding(CommonExtensionsKt.d(14).intValue(), 0, CommonExtensionsKt.d(14).intValue(), 0);
        setMinWidth(CommonExtensionsKt.d(48).intValue());
        return;
    L5:
        r7 = Color.parseColor("#FFC102");
        goto L6
    }

    public /* synthetic */ e(Context r2, int r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = 0;
    L11:
        this(r2, r3, r4, r5);
    }

    @Nullable
    public final FilterContentBean getData() {
        return this.c;
    }

    public final boolean getSelect() {
        return this.g;
    }

    public final int getStyle() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull FilterContentBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.c = r2;
        this.b.a();
        this.b.d(r2);
    }

    public final void setSelect(boolean r2) {
        this.g = r2;
        if (r2 == false) goto L8;
        setTextColor(this.d);
        setTypeface(Typeface.DEFAULT_BOLD);
        if (this.a != 1) goto L7;
        int r3 = R.drawable.shape_teamup_popwindow_filter_selected_bg;
    L12:
        setBackgroundResource(r3);
        return;
    L7:
        r3 = R.drawable.shape_teamup_filter_selected_bg;
        goto L12
    L8:
        setTextColor(this.f);
        setTypeface(Typeface.DEFAULT);
        if (this.a != 1) goto L11;
        r3 = R.drawable.shape_teamup_popwindow_filter_unselected_bg;
        goto L12
    L11:
        r3 = R.drawable.shape_teamup_filter_unselected_bg;
        goto L12
    }

    @KvoMethodAnnotation(name = "kvo_filter_content_bean_is_select", sourceClass = FilterContentBean.class)
    public final void updateSelect(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(false)");
        setSelect(((Boolean) r3).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_filter_content_bean_name", sourceClass = FilterContentBean.class)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(\"\")");
        setText((String) r3);
    }
}
