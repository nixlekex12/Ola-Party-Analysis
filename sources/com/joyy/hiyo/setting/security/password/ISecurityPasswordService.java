package com.joyy.hiyo.setting.security.password;

import com.yy.appbase.service.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface ISecurityPasswordService extends x<SecurityPasswordData> {

    public static final class DefaultImpls {
        public static void a(@NotNull ISecurityPasswordService r1) {
            r1.u7(ISecurityPasswordService$requestSetting$1.INSTANCE);
        }
    }

    void AI(@NotNull Function1<? super List<Question>, Unit> r1);

    void Kx(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull List<Question> r4, @NotNull Function0<Unit> r5, @NotNull Function1<? super Integer, Unit> r6);

    void Me(@NotNull String r1, @NotNull List<Question> r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull Function0<Unit> r8, @NotNull Function1<? super Integer, Unit> r9);

    void Qc();

    void j7(@NotNull String r1, @NotNull String r2, @NotNull Function0<Unit> r3, @NotNull Function2<? super Integer, ? super Integer, Unit> r4);

    void jN(@NotNull List<Question> r1, @NotNull Function0<Unit> r2, @NotNull kotlin.jvm.functions.n<? super List<VerifyQuestionsRes.a>, ? super Integer, ? super Integer, Unit> r3);

    void lr(@NotNull String r1, @NotNull List<Question> r2, @NotNull Function0<Unit> r3, @NotNull Function0<Unit> r4);

    void u7(@NotNull Function1<? super List<Question>, Unit> r1);

    void wr(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull Function0<Unit> r4, @NotNull Function1<? super Integer, Unit> r5);

    void z9(@NotNull String r1, @NotNull Function0<Unit> r2, @NotNull Function2<? super Integer, ? super Integer, Unit> r3);
}
