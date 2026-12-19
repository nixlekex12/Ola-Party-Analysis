package com.yy.hiyo.cactivity.base.service;

import com.yy.hiyo.cactivity.base.bean.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.channel.srv.callact.GetPermitRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a {
        @NotNull
        public static com.yy.hiyo.cactivity.base.bean.c a(@NotNull e r0) {
            return com.yy.hiyo.cactivity.base.bean.d.c.a();
        }
    }

    void a(@NotNull String r1, @Nullable com.yy.appbase.callback.b<Theme> r2);

    void b(@Nullable com.yy.appbase.callback.b<GetPermitRes> r1);

    void c(@NotNull String r1, @NotNull Function1<? super com.yy.hiyo.cactivity.base.bean.d, Unit> r2);

    @NotNull
    com.yy.hiyo.cactivity.base.bean.d d(@NotNull String r1);

    @NotNull
    com.yy.hiyo.cactivity.base.bean.c getData();
}
