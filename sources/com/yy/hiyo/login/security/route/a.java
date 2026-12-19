package com.yy.hiyo.login.security.route;

import com.yy.appbase.service.n0;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.hiyo.login.s0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends n0 {

    /* JADX INFO: renamed from: com.yy.hiyo.login.security.route.a$a, reason: collision with other inner class name */
    public static final class C2066a {
        @NotNull
        public static m a(@NotNull a r0) {
            return n0.a.a(r0);
        }

        public static void b(@NotNull a r1, int r2, int r3) {
            v.r().c(s0.z, r2, r3);
        }
    }

    boolean Gh();

    void Kg();

    void Qb();

    void cM();

    void ge();

    void oE(int r1, int r2);

    void p3(@NotNull Function0<Unit> r1);

    void qE(@NotNull String r1, @NotNull Function1<? super String, Unit> r2, @NotNull Function2<? super String, ? super Integer, Unit> r3);

    void qk(int r1);

    void qs(@NotNull String r1, @NotNull Function1<? super String, Unit> r2, @NotNull Function2<? super String, ? super Integer, Unit> r3);
}
