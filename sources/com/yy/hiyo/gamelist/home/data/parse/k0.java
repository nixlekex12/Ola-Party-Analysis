package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Map;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface k0 {

    public static final class a {
        public static void a(@NotNull k0 r0, boolean r1, boolean r2) {
        }
    }

    void a(boolean r1, boolean r2);

    @Nullable
    AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r1, @NotNull TabStatic r2, @NotNull Tab r3);

    boolean c(@NotNull Tab r1, @NotNull TabStatic r2);
}
