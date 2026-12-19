package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.databinding.z;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EndRowView extends EndPageDataItemBaseView {

    @NotNull
    private final z b;
    private boolean c;
    private boolean d;

    @Nullable
    private CharSequence f;

    @JvmOverloads
    public EndRowView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public EndRowView(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        z r9 = z.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, End…oRowViewBinding::inflate)");
        this.b = r9;
        setHasDivider(true);
        TypedArray r10 = r5.obtainStyledAttributes(r6, new int[]{R.attr.prefixPlus});
        Intrinsics.checkNotNullExpressionValue(r10, "context.obtainStyledAttr…, R.styleable.EndRowView)");
        this.d = r10.getBoolean(0, false);
        r10.recycle();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = z.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ EndRowView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void setValue(CharSequence r5) {
        boolean r1 = false;
        if (this.d == false) goto L11;
        Boolean r2 = null;
        if (r5 == null) goto L8;
        r2 = Boolean.valueOf(h.P0(r5, "+", false, 2, null));
    L8:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L11;
        r5 = new SpannableStringBuilder().append("+").append(r5);
    L11:
        if (r5 != null) goto L13;
    L16:
        boolean r3 = true;
    L17:
        if (r3 == false) goto L19;
        this.b.d.setText("");
    L21:
        if (this.c == false) goto L28;
        if (r5 != null) goto L24;
    L25:
        r1 = true;
    L26:
        if (r1 == false) goto L28;
        k.E(this);
        return;
    L24:
        if (r5.length() != 0) goto L26;
    L28:
        k.Y(this);
        return;
    L19:
        this.b.d.setText(r5);
        goto L21
    L13:
        if (r5.length() == 0) goto L16;
        r3 = false;
        goto L17
    }

    public final boolean getHideIfTextEmpty() {
        return this.c;
    }

    public final boolean getPrefixPlus() {
        return this.d;
    }

    @Nullable
    public final CharSequence getText() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView
    public void r(@NotNull CharSequence r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "number");
        Intrinsics.checkNotNullParameter(r3, "type");
        super.r(r2, r3);
        setLabel(r3);
        setValue(r2);
    }

    @Override // com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView
    public void setGrowthData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "number");
    }

    public final void setHasDivider(boolean r3) {
        YYView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bottomDivider");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    public final void setHideIfTextEmpty(boolean r1) {
        this.c = r1;
    }

    public final void setLabel(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "label");
        this.b.c.setText(r2);
    }

    public final void setPrefixPlus(boolean r1) {
        this.d = r1;
    }

    public final void setText(@Nullable CharSequence r1) {
        setValue(r1);
        this.f = r1;
    }
}
