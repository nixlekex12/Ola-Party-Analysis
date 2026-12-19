package com.yy.appbase.util;

import com.yy.base.utils.p1;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    @NotNull
    public static final r a = null;

    static {
        a = new r();
    }

    private r() {
    }

    @JvmStatic
    public static final boolean a(@Nullable String r0, @Nullable String r1) {
        return !b(r0, r1);
    }

    @JvmStatic
    public static final boolean b(@Nullable String r0, @Nullable String r1) {
        if (r0 == null) goto L7;
        if (r1 == null) goto L7;
        if (p1.n(r0, r1) == false) goto L7;
        return true;
    L7:
        return false;
    }
}
