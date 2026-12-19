package com.yy.hiyo.cactivity.create.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.cactivity.base.bean.Theme;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ThemeItemView extends YYTextView {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @Nullable
    private Theme b;
    private boolean c;

    @JvmOverloads
    public ThemeItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ThemeItemView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        setGravity(17);
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextColor(Color.parseColor("#0b0505"));
        setTextSize(2, 12.0f);
        setPadding(CommonExtensionsKt.d(14).intValue(), 0, CommonExtensionsKt.d(14).intValue(), 0);
        setMinWidth(CommonExtensionsKt.d(48).intValue());
        setMinHeight(CommonExtensionsKt.d(28).intValue());
    }

    public /* synthetic */ ThemeItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void setSelect(boolean r1) {
        this.c = r1;
        if (r1 == false) goto L5;
        int r2 = R.drawable.ca_theme_selected_bg;
    L6:
        setBackgroundResource(r2);
        return;
    L5:
        r2 = R.drawable.ca_theme_unselected_bg;
        goto L6
    }

    @Nullable
    public final Theme getData() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull Theme r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b = r2;
        this.a.a();
        this.a.d(r2);
    }

    @KvoMethodAnnotation(name = "kvo_is_select", sourceClass = Theme.class)
    public final void updateSelect(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(false)");
        setSelect(((Boolean) r3).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_is_name", sourceClass = Theme.class)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEventIntent.caseNewValue(\"\")");
        setText((String) r3);
    }
}
