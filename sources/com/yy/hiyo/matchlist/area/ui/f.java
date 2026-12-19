package com.yy.hiyo.matchlist.area.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.matchlistbase.screening.b d;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.f f;

    @NotNull
    private String g;

    public f(@NotNull Context r4, @NotNull com.yy.hiyo.matchlistbase.screening.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.f r8 = com.yy.hiyo.matchlist.databinding.f.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ularCityBinding::inflate)");
        this.f = r8;
        this.g = "";
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.matchlist.databinding.f.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(f r0, com.yy.hiyo.matchlistbase.screening.a r1, View r2) {
        t3(r0, r1, r2);
    }

    private final YYTextView s3(final com.yy.hiyo.matchlistbase.screening.a r6) {
        YYTextView r0 = new YYTextView(this.f.getRoot().getContext());
        r0.setText(r6.b());
        r0.setBackground(x0.e(R.drawable.bg_filter_area_unselect_item));
        if (Intrinsics.c(this.g, r6.a()) == false) goto L5;
        r0.setBackground(x0.e(R.drawable.bg_filter_area_select_item));
        k.D(r0, FontUtils.FontType.ROBOTO_BOLD);
    L6:
        r0.setTextSize(14.0f);
        r0.setTextColor(i.e("#333333"));
        r0.setPadding(CommonExtensionsKt.d(22).intValue(), CommonExtensionsKt.d(7).intValue(), CommonExtensionsKt.d(22).intValue(), CommonExtensionsKt.d(7).intValue());
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(-2, -2);
        r1.setMarginStart(CommonExtensionsKt.d(15).intValue());
        r1.bottomMargin = CommonExtensionsKt.d(15).intValue();
        r0.setLayoutParams(r1);
        r0.setOnClickListener(new e(this, r6));
        return r0;
    L5:
        r0.setBackground(x0.e(R.drawable.bg_filter_area_unselect_item));
        r0.setTypeface(null, 0);
        goto L6
    }

    private static final void t3(f r0, com.yy.hiyo.matchlistbase.screening.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$cityInfo");
        r0.d.a(r1, "2");
    }

    private final void u3(List<com.yy.hiyo.matchlistbase.screening.a> r3) {
        this.f.b.removeAllViews();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        YYTextView r0 = s3((com.yy.hiyo.matchlistbase.screening.a) r4.next());
        this.f.b.addView(r0);
        goto L4
    }

    @NotNull
    public final com.yy.hiyo.matchlist.databinding.f getBinding$match_list_release() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.matchlistbase.screening.b getCallback() {
        return this.d;
    }

    @NotNull
    public final String getMSelectId() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMSelectId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void v3(@NotNull List<com.yy.hiyo.matchlistbase.screening.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "popularCitys");
        u3(r2);
    }

    public final void w3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "selectId");
        this.g = r2;
    }
}
