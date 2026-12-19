package com.yy.hiyo.user.profile.userlevel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.user.databinding.r;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class LevelGuideItemView extends YYConstraintLayout {

    @NotNull
    private final r d;

    @JvmOverloads
    public LevelGuideItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LevelGuideItemView(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        r r0 = r.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lev…uideItemBinding::inflate)");
        this.d = r0;
        int r3 = w0.d(12.5f);
        int r4 = w0.d(20.0f);
        setPadding(r4, r3, r4, r3);
        TypedArray r8 = r5.getTheme().obtainStyledAttributes(r6, new int[]{R.attr.item_exp, R.attr.item_img, R.attr.item_limit, R.attr.item_text}, r7, 0);
        Intrinsics.checkNotNullExpressionValue(r8, "context.theme.obtainStyl…temView, defStyleAttr, 0)");
        CharSequence r9 = r8.getText(3);
        Drawable r10 = r8.getDrawable(1);
        int r11 = r8.getInteger(0, 0);
        CharSequence r12 = r8.getText(2);
        r8.recycle();
        r0.b.setText(r9);
        r0.d.setImageDrawable(r10);
        r0.c.setText(f.a.f(r11));
        if (TextUtils.isEmpty(r12) == true) goto L10;
        r0.f.setText(r12);
        return;
    L10:
        YYTextView r13 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.limitTv");
        k.E(r13);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r14 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r0 = r.b(r14, this);
        goto L7
    }

    public /* synthetic */ LevelGuideItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
