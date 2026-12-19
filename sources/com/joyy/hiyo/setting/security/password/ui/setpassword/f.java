package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements InputFilter {

    @NotNull
    private final String a;

    public f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "digits");
        this.a = r2;
    }

    @Override // android.text.InputFilter
    @NotNull
    public CharSequence filter(@Nullable CharSequence r4, int r5, int r6, @Nullable Spanned r7, int r8, int r9) {
        if (r4 != null) goto L5;
    L8:
        boolean r10 = true;
    L9:
        if (r10 == false) goto L12;
        return "";
    L12:
        StringBuilder r11 = new StringBuilder();
    L13:
        if (r5 >= r6) goto L18;
        char r12 = r4.charAt(r5);
        if (kotlin.text.h.T(this.a, r12, false, 2, null) == false) goto L17;
        r11.append(r12);
    L17:
        r5 = r5 + 1;
        goto L13
    L18:
        return r11;
    L5:
        if (r4.length() == 0) goto L8;
        r10 = false;
        goto L9
    }
}
