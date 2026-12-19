package com.yy.hiyo.report.base;

import com.yy.hiyo.proto.GlobalBanInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.hiyo.report.base.a$a, reason: collision with other inner class name */
    public static final class C2307a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, String r1, Function0 r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.ME(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkShowVipUnbanDialog");
        }
    }

    void Ez(@NotNull j r1, long r2, int r4);

    void ME(@NotNull String r1, @Nullable Function0<Unit> r2);

    void Vy(long r1, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8);

    void dL(@NotNull GlobalBanInterface.b r1);

    void gh(@NotNull String r1, @NotNull String r2);

    boolean mB();

    void om(@NotNull PunishType... r1);

    void rv(@NotNull g r1);

    void tb(int r1, @NotNull String r2, @NotNull String r3, @NotNull String r4);
}
