package com.facebook.login;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class v {

    @NotNull
    public static final v a = null;

    static {
        a = new v();
    }

    private v() {
    }

    @JvmStatic
    public static final boolean a(@Nullable String r9) {
        boolean r0 = false;
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return false;
    L12:
        if (kotlin.text.h.g0(r9, ' ', 0, false, 6, null) < 0) goto L15;
        r0 = true;
    L15:
        return !r0;
    L5:
        if (r9.length() == 0) goto L8;
        r2 = false;
        goto L9
    }
}
