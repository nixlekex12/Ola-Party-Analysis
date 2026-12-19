package com.yy.hiyo.login.security.setting;

import com.yy.appbase.service.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface e extends x<AccountDevices> {
    void UJ();

    void cI(@NotNull Function1<? super List<AccountDevice>, Unit> r1, @NotNull Function1<? super Integer, Unit> r2);

    void cp(boolean r1, @NotNull Function1<? super Boolean, Unit> r2);

    void hd(@NotNull Function1<? super List<AccountDevice>, Unit> r1, @NotNull Function1<? super Integer, Unit> r2);

    void qx(@NotNull List<String> r1, @NotNull Function2<? super Boolean, ? super List<String>, Unit> r2);

    void tw(@NotNull String r1, @NotNull Function1<? super Boolean, Unit> r2);
}
