package com.yy.appbase.resource.file;

import java.util.HashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @JvmStatic
    @JvmOverloads
    public static final void a(@NotNull String r2, long r3, @NotNull LoadStatus r5, @Nullable HashMap<String, String> r6) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r5, "loadStatus");
        com.yy.yylite.commonbase.hiido.i.J("res_gift/" + r2, r3, r5.getCode(), r6);
    }

    public static /* synthetic */ void b(String r0, long r1, LoadStatus r3, HashMap r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        a(r0, r1, r3, r4);
    }
}
