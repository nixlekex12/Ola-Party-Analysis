package com.yy.hiyo.login.security.setting;

import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends x<AccountSecurityData> {
    void Bf(@NotNull LoginTypeData r1, @NotNull String r2, @NotNull String r3, int r4, @NotNull String r5, @NotNull String r6, @NotNull Function0<Unit> r7, @NotNull Function1<? super Integer, Unit> r8);

    void Db(@NotNull String r1, @NotNull String r2, @NotNull Function2<? super Boolean, ? super Long, Unit> r3);

    void Go(@NotNull String r1, @NotNull String r2, @NotNull Function0<Unit> r3, @NotNull Function1<? super Integer, Unit> r4);

    void I7(@NotNull Function1<? super List<BindItem>, Unit> r1);

    void Kz(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull Function0<Unit> r5, @NotNull Function1<? super Integer, Unit> r6);

    void Mg(@NotNull BindItem r1, @NotNull Function1<? super String, Unit> r2);

    void Q8(@NotNull Function0<Unit> r1, @NotNull Function1<? super Integer, Unit> r2);

    void TB(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull Function1<? super String, Unit> r4, @NotNull Function1<? super Integer, Unit> r5);

    void rk(@NotNull Function1<? super Boolean, Unit> r1);

    void s9();

    void ub(@NotNull BindItem r1, @NotNull Function2<? super Boolean, ? super Integer, Unit> r2);

    void vm(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull Function0<Unit> r4, @NotNull Function1<? super Integer, Unit> r5);

    void vt();
}
