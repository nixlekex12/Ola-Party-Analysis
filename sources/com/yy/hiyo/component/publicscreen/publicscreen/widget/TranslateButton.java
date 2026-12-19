package com.yy.hiyo.component.publicscreen.publicscreen.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.utils.x0;
import com.yy.hiyo.component.publicscreen.databinding.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class TranslateButton extends YYLinearLayout {

    @NotNull
    private final k a;

    @JvmOverloads
    public TranslateButton(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TranslateButton(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k r8 = k.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…teButtonBinding::inflate)");
        this.a = r8;
        setOrientation(0);
        setGravity(16);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = k.b(r9, this);
        goto L7
    }

    public /* synthetic */ TranslateButton(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r(int r4) {
        if (r4 == 0) goto L7;
        if (r4 == 1) goto L6;
        YYProgressBar r5 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.pbLoading");
        com.yy.weight.extensions.k.E(r5);
        this.a.c.setTextColor(x0.b(R.color.color_cccccc));
        this.a.c.setText(x0.k(R.string.btn_translated));
        setClickable(false);
        return;
    L6:
        YYProgressBar r6 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.pbLoading");
        com.yy.weight.extensions.k.Y(r6);
        this.a.c.setTextColor(x0.b(R.color.color_ffb802));
        this.a.c.setText(x0.k(R.string.btn_translating));
        return;
    L7:
        YYProgressBar r7 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.pbLoading");
        com.yy.weight.extensions.k.E(r7);
        this.a.c.setTextColor(x0.b(R.color.color_ffb802));
        this.a.c.setText(x0.k(R.string.translate));
        setClickable(true);
    }
}
