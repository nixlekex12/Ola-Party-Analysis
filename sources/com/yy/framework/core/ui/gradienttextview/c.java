package com.yy.framework.core.ui.gradienttextview;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    public final void a(@NotNull TextView r3) {
        Intrinsics.checkNotNullParameter(r3, "textView");
        CharSequence r0 = r3.getText();
        if (r0 == null) goto L5;
        String r1 = r0.toString();
    L6:
        r3.setText(r1);
        r3.getPaint().setShader(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean b(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "gradientColor");
        if (e(r4) == false) goto L5;
    L9:
        return false;
    L5:
        if (r4.c() != 2) goto L9;
        if (r4.b() == 1) goto L9;
        return true;
    }

    public final boolean c(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "gradientColor");
        if (e(r3) == false) goto L5;
    L9:
        return false;
    L5:
        if (r3.c() != 1) goto L7;
        return true;
    L7:
        if (r3.b() != 1) goto L9;
        return true;
    }

    public final boolean d(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "gradientColor");
        return r2.d();
    }

    public final boolean e(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "gradientColor");
        if (r2.a().size() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final void f(@NotNull TextView r21, @NotNull a r22, @Nullable Canvas r23) {
        Intrinsics.checkNotNullParameter(r21, "textView");
        Intrinsics.checkNotNullParameter(r22, "gradientColor");
        if (e(r22) == false) goto L6;
        r21.setTextColor(r22.a().get(0).intValue());
        return;
    L6:
        if (c(r22) == false) goto L17;
        if (r22.b() != 2) goto L10;
        float r15 = r21.getWidth();
    L12:
        if (r22.b() != 1) goto L14;
        float r16 = r21.getHeight();
    L15:
        r21.getPaint().setShader(new LinearGradient(0.0f, 0.0f, r15, r16, r.T0(r22.a()), null, Shader.TileMode.CLAMP));
        return;
    L14:
        r16 = 0.0f;
        goto L15
    L10:
        r15 = 0.0f;
        goto L12
    L17:
        if (b(r22) == false) goto L35;
        CharSequence r12 = r21.getText();
        if (TextUtils.isEmpty(r12) == false) goto L21;
        return;
    L21:
        Intrinsics.e(r12);
        int r13 = r12.length();
        SpannableStringBuilder r14 = new SpannableStringBuilder();
        int r17 = 0;
    L22:
        if (r17 >= r13) goto L28;
        Rect r2 = new Rect();
        r21.getPaint().getTextBounds(String.valueOf(r12.charAt(r17)), 0, 1, r2);
        Layout r3 = r21.getLayout();
        if (r3 == null) goto L26;
        float r4 = r3.getPrimaryHorizontal(r17);
    L27:
        SpannableString r7 = new SpannableString(String.valueOf(r12.charAt(r17)));
        r7.setSpan(new b(r4, 0.0f, r4 + r2.width(), 0.0f, r22), 0, 1, 33);
        r14.append(r7);
        r17 = r17 + 1;
        goto L22
    L26:
        r4 = 0.0f;
        goto L27
    L28:
        r21.setText(r14);
        return;
    }
}
