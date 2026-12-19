package com.yy.hiyo.wallet.base.service;

import com.yy.appbase.resource.file.ResPersistUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    @NotNull
    List<Integer> a();

    void b(int r1, @Nullable String r2, @Nullable String r3, @NotNull Function1<? super Boolean, Unit> r4);

    void c(int r1, @Nullable String r2, @Nullable String r3);

    boolean d(@NotNull ResPersistUtils.Dir r1);

    int e(@NotNull ResPersistUtils.Dir r1);

    int f();

    void g();

    int h();

    int i(int r1, @NotNull String r2, boolean r3, boolean r4, boolean r5, @Nullable String r6);
}
