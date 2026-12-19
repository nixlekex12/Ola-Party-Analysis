package com.yy.hiyo.share.panel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PlatformHolderView extends HorizontalScrollView {

    @NotNull
    private final LinearLayout a;

    @Nullable
    private Function1<? super Integer, Unit> b;

    @JvmOverloads
    public PlatformHolderView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PlatformHolderView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        YYLinearLayout r5 = new YYLinearLayout(r2);
        r5.setOrientation(0);
        this.a = r5;
        addView(r5);
    }

    public /* synthetic */ PlatformHolderView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(PlatformHolderView r0, int r1, View r2) {
        d(r0, r1, r2);
    }

    private static final View b(PlatformHolderView r3, int r4) {
        if (r4 != 1) goto L5;
        int r0 = R.id.share_platform_line;
        int r1 = R.drawable.select_share_line_bg;
        int r2 = R.string.share_platform_line;
    L28:
        return c(r3, r4, r0, r1, r2);
    L5:
        if (r4 != 2) goto L7;
        r0 = R.id.share_platform_whatsapp;
        r1 = R.drawable.select_share_whatsapp_bg;
        r2 = R.string.share_platform_whatsapp;
        goto L28
    L7:
        if (r4 != 3) goto L9;
        r0 = R.id.share_platform_instagram;
        r1 = R.drawable.select_share_ins_bg;
        r2 = R.string.share_platform_instagram;
        goto L28
    L9:
        if (r4 != 5) goto L11;
        r0 = R.id.share_platform_facebook;
        r1 = R.drawable.select_share_fb_bg;
        r2 = R.string.share_platform_facebook;
        goto L28
    L11:
        if (r4 != 6) goto L13;
        r0 = R.id.share_platform_messenger;
        r1 = R.drawable.select_share_messenger_bg;
        r2 = R.string.share_platform_messenger;
        goto L28
    L13:
        if (r4 != 9) goto L15;
        r0 = R.id.share_platform_vk;
        r1 = R.drawable.select_share_vk_bg;
        r2 = R.string.share_platform_vk;
        goto L28
    L15:
        if (r4 != 10) goto L17;
        r0 = R.id.share_copy_link;
        r1 = R.drawable.select_share_copy_bg;
        r2 = R.string.title_share_copy_link;
        goto L28
    L17:
        if (r4 == 13) goto L19;
        return null;
    L19:
        r0 = R.id.share_native;
        r1 = R.drawable.select_share_native_bg;
        r2 = R.string.string_friends;
        goto L28
    }

    private static final View c(final PlatformHolderView r3, final int r4, @IdRes int r5, @DrawableRes int r6, @StringRes int r7) {
        YYFrameLayout r0 = new YYFrameLayout(r3.getContext());
        r0.setId(r5);
        r0.setLayoutParams(new FrameLayout.LayoutParams(w0.d(80), w0.d(78)));
        r0.setOnClickListener(new a(r3, r4));
        View r8 = new YYImageView(r0.getContext());
        float r9 = 40;
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(w0.d(r9), w0.d(r9));
        r10.topMargin = w0.d(10);
        r10.gravity = 49;
        r8.setLayoutParams(r10);
        r8.setBackgroundResource(r6);
        r0.addView(r8);
        YYTextView r11 = new YYTextView(r0.getContext());
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-2, -2);
        r12.gravity = 81;
        r11.setLayoutParams(r12);
        r11.setMaxLines(1);
        r11.setEllipsize(TextUtils.TruncateAt.END);
        r11.setTextColor(i.e("#FF999999"));
        r11.setTextSize(11.0f);
        r11.setText(x0.k(r7));
        r0.addView(r11);
        return r0;
    }

    private static final void d(PlatformHolderView r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super Integer, Unit> r3 = r0.b;
        if (r3 == null) goto L6;
        r3.invoke(Integer.valueOf(r1));
        return;
    }

    public final void setPlatformClickListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.b = r1;
    }

    public final void setPlatformList(@NotNull List<Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "platformList");
        this.a.removeAllViews();
        Iterator<Integer> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        View r0 = b(this, r4.next().intValue());
        if (r0 == null) goto L4;
        this.a.addView(r0);
        goto L4
    }
}
