package com.yy.hiyo.module.setting.privacy;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.SwitchButton;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PrivacyItemView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.main.databinding.b d;

    @Nullable
    private Function1<? super Boolean, Unit> f;

    @JvmOverloads
    public PrivacyItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PrivacyItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.main.databinding.b r8 = com.yy.hiyo.main.databinding.b.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…vacyItemBinding::inflate)");
        this.d = r8;
        setupView(r4);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.main.databinding.b.b(r9, this);
        goto L7
    }

    public /* synthetic */ PrivacyItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(PrivacyItemView r0, SwitchButton r1, boolean r2, boolean r3) {
        s3(r0, r1, r2, r3);
    }

    private static final void s3(PrivacyItemView r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L8;
        Function1<? super Boolean, Unit> r4 = r0.f;
        if (r4 == null) goto L9;
        r4.invoke(Boolean.valueOf(r2));
        return;
    L9:
        return;
    }

    private final void setupView(AttributeSet r4) {
        this.d.getRoot().setBackgroundColor(x0.b(R.color.white));
        TypedArray r5 = getContext().obtainStyledAttributes(r4, new int[]{R.attr.piv_desc, R.attr.piv_title});
        Intrinsics.checkNotNullExpressionValue(r5, "context.obtainStyledAttr…tyleable.PrivacyItemView)");
        String r0 = r5.getString(1);
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r5.getString(0);
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        this.d.d.setText(r0);
        this.d.c.setText(r1);
        r5.recycle();
        this.d.b.setOnCheckedChangeListener(new c(this));
    }

    @NotNull
    public final TextView getDescText() {
        YYTextView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.tvDesc");
        return r0;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnCheckedChanged() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnCheckedChanged(@Nullable Function1<? super Boolean, Unit> r1) {
        this.f = r1;
    }

    public final void t3(int r2) {
        this.d.f.setVisibility(r2);
    }

    public final void u3(boolean r3) {
        this.d.b.setChecked(r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d("PrivacyItemView", "an error occurred: " + e, new Object[0]);
    }
}
