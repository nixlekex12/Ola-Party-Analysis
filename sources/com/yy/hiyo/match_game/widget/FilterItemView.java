package com.yy.hiyo.match_game.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FilterItemView extends YYTextView {

    @NotNull
    private final a a;

    @Nullable
    private FilterContentBean b;
    private final int c;
    private final int d;
    private boolean f;

    @JvmOverloads
    public FilterItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FilterItemView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new a(this);
        this.c = Color.parseColor("#FFC102");
        this.d = Color.parseColor("#333333");
        setGravity(17);
        setTextSize(1, 14.0f);
        setPadding(CommonExtensionsKt.d(14).intValue(), 0, CommonExtensionsKt.d(14).intValue(), 0);
        setMinWidth(CommonExtensionsKt.d(48).intValue());
        setBackgroundResource(R.drawable.selector_match_filter);
    }

    public /* synthetic */ FilterItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Nullable
    public final FilterContentBean getData() {
        return this.b;
    }

    public final boolean getSelect() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull FilterContentBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b = r2;
        this.a.d(r2);
    }

    public final void setSelect(boolean r1) {
        this.f = r1;
        setSelected(r1);
        if (r1 == false) goto L5;
        setTextColor(this.c);
        Typeface r2 = Typeface.DEFAULT_BOLD;
    L6:
        setTypeface(r2);
        return;
    L5:
        setTextColor(this.d);
        r2 = Typeface.DEFAULT;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_filter_content_bean_is_select", sourceClass = FilterContentBean.class)
    public final void updateSelect(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(false)");
        setSelect(((Boolean) r3).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_filter_content_bean_name", sourceClass = FilterContentBean.class)
    public final void updateText(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(\"\")");
        setText((String) r3);
    }
}
