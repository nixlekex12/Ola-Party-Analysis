package com.duowan.hiyo.dress.innner.service;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    public static final i a = null;

    @NotNull
    private static final Map<Integer, DressCategoryRedDotCache> b = null;

    static {
        a = new i();
        b = new LinkedHashMap();
    }

    private i() {
    }

    private final DressCategoryRedDotCache a(int r4) {
        Map<Integer, DressCategoryRedDotCache> r0 = b;
        Integer r1 = Integer.valueOf(r4);
        DressCategoryRedDotCache r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new DressCategoryRedDotCache(r4);
        r0.put(r1, r2);
    L6:
        return r2;
    }

    public final void b(@NotNull SubMallTab r2) {
        Intrinsics.checkNotNullParameter(r2, "sub");
        a(r2.getKey().a()).i(r2);
    }

    public final void c(@NotNull SubMallTab r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "sub");
        Intrinsics.checkNotNullParameter(r3, "callback");
        a(r2.getKey().a()).n(r2, r3);
    }
}
