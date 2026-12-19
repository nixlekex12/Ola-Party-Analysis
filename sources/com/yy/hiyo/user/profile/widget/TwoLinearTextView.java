package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.databinding.p;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TwoLinearTextView extends YYLinearLayout {

    @NotNull
    private final p a;

    public TwoLinearTextView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "attributes");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p r7 = p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…TextviewBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p.c(r8, this, true);
        goto L7
    }

    @Nullable
    public final String getText() {
        return this.a.c.getText().toString();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @NotNull
    public final TwoLinearTextView r(int r2) {
        this.a.b.setImageResource(r2);
        return this;
    }

    @NotNull
    public final TwoLinearTextView s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.a.c.setText(r2);
        return this;
    }

    public final void u() {
        YYTextView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvRight");
        k.T(r0);
    }
}
