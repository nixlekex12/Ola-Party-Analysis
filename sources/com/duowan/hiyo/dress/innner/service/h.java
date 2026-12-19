package com.duowan.hiyo.dress.innner.service;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class h {
    private final long a;

    @NotNull
    private final Map<Integer, DressMallCategoryUiData> b;
    private boolean c;

    public h(long r1) {
        this.a = r1;
        this.b = new LinkedHashMap();
    }

    private final DressMallCategoryUiData f(int r6) {
        if (this.c == true) goto L5;
    L12:
        Map<Integer, DressMallCategoryUiData> r0 = this.b;
        Integer r1 = Integer.valueOf(r6);
        DressMallCategoryUiData r2 = r0.get(r1);
        if (r2 != null) goto L16;
        r2 = new DressMallCategoryUiData(this.a, r6);
        r0.put(r1, r2);
    L16:
        return r2;
    L5:
        if (com.yy.base.env.l.F() == true) goto L11;
        if (com.yy.base.utils.g.e() == false) goto L9;
        com.yy.base.logger.m.c("FTDressMallUiData", "had been destroy", new IllegalAccessException("已经销毁不能再被使用"), new Object[0]);
        goto L12
    L9:
        com.yy.base.logger.m.d("FTDressMallUiData", "had been destroy", new Object[0]);
        goto L12
    L11:
        throw new IllegalAccessException("已经销毁不能再被使用");
    }

    public final boolean a(int r1) {
        return f(r1).b();
    }

    @NotNull
    public final ItemUiState b(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        Map<c, ItemUiState> r0 = f(r3.a()).c();
        ItemUiState r1 = r0.get(r3);
        if (r1 != null) goto L6;
        r1 = new ItemUiState();
        r0.put(r3, r1);
    L6:
        return r1;
    }

    @NotNull
    public final TabUiState c(@NotNull SubMallTab r3) {
        Intrinsics.checkNotNullParameter(r3, "sub");
        Map<String, TabUiState> r0 = f(r3.getKey().a()).e();
        String r4 = r3.idKey();
        TabUiState r1 = r0.get(r4);
        if (r1 != null) goto L6;
        r1 = new TabUiState();
        r0.put(r4, r1);
    L6:
        return r1;
    }

    @NotNull
    public final TabUiState d(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        Map<c, TabUiState> r0 = f(r3.a()).f();
        TabUiState r1 = r0.get(r3);
        if (r1 != null) goto L6;
        r1 = new TabUiState();
        r0.put(r3, r1);
    L6:
        return r1;
    }

    @NotNull
    public final DressMallCategoryData e(int r1) {
        return f(r1).d();
    }

    public final void g(int r1, boolean r2) {
        f(r1).h(r2);
    }
}
