package com.yy.hiyo.plugintools.throwthunder.service;

import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.throwthunder.GetPgInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.plugintools.throwthunder.service.a$a, reason: collision with other inner class name */
    public static final class C2245a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, Function2 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.C(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: endGame");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, Function2 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.R9(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMicThunder");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(a r0, Function2 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.L4(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: restartGame");
        }
    }

    void C(@Nullable Function2<? super Integer, ? super String, Unit> r1);

    void L4(@Nullable Function2<? super Integer, ? super String, Unit> r1);

    void R9(@Nullable Function2<? super Integer, ? super String, Unit> r1);

    @NotNull
    ThrowThunderData a();

    void e(@NotNull Function1<? super GetPgInfoRes, Unit> r1);

    void i();

    void i3(@NotNull List<Long> r1, boolean r2, @Nullable Function2<? super Integer, ? super String, Unit> r3);

    void m();

    void yg();
}
