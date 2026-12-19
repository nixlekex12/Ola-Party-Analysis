package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    @Nullable
    public static final CharSequence a(@Nullable CharSequence r7, int r8, @Nullable CharSequence r9) {
        if (r7 == null) goto L9;
        if (r9 != null) goto L6;
        return r9;
    L6:
        if ((r7 instanceof Spanned) == false) goto L10;
        SpannableString r0 = new SpannableString(r9);
        TextUtils.copySpansFrom((Spanned) r7, r8, r0.length(), null, r0, 0);
        return r0;
    L10:
        return r9;
    L9:
        return r9;
    }
}
