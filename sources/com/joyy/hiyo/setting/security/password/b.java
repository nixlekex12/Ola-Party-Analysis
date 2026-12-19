package com.joyy.hiyo.setting.security.password;

import com.yy.appbase.service.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends n0 {

    public static final class a {
        @NotNull
        public static com.yy.framework.core.m a(@NotNull b r0) {
            return n0.a.a(r0);
        }

        public static void b(@NotNull b r0, int r1) {
            r0.ef().d(r1);
        }
    }

    void Cs();

    void Ex(int r1, @NotNull Function0<Unit> r2);

    void Jr();

    void Re();

    void Rq();

    @NotNull
    com.joyy.hiyo.setting.security.password.a ef();

    void ha();

    void k5(@NotNull Function1<? super Boolean, Unit> r1);
}
