package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.databinding.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends YYRelativeLayout {

    @NotNull
    private final s a;
    private int b;

    public a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s r6 = s.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…evelViewBinding::inflate)");
        this.a = r6;
        T(w0.d(12.0f));
        FontUtils.d(r6.d, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = s.b(r7, this);
        goto L7
    }

    public final void S(@NotNull String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "bgNinePatchUrl");
        Intrinsics.checkNotNullParameter(r5, "leftIconUrl");
        this.a.d.setText(r6);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        this.a.b.setImageResource(R.drawable.bg_0091ff_corner_2);
    L6:
        com.yy.base.imageloader.g.Q(this.a.c, r5);
        return;
    L5:
        NinePatchImageView r7 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.bgNinePatchImg");
        NinePatchImageView.r(r7, r4, 0, 2, null);
        goto L6
    }

    public final void T(int r4) {
        if (this.b != r4) goto L5;
        return;
    L5:
        this.b = r4;
        setLayoutParams(new ViewGroup.LayoutParams(-2, this.b));
        YYSvgaImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tagImg");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L10;
        r1.width = w0.d(2.0f) + r4;
        r1.height = r4;
        r0.setLayoutParams(r1);
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTextBold(boolean r2) {
        YYTextView r0 = this.a.d;
        if (r2 == false) goto L5;
        Typeface r3 = Typeface.DEFAULT_BOLD;
    L6:
        r0.setTypeface(r3);
        return;
    L5:
        r3 = Typeface.DEFAULT;
        goto L6
    }

    public final void setTextSize(float r3) {
        this.a.d.setTextSize(0, r3);
    }
}
