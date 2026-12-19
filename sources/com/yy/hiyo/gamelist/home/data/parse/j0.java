package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import net.ihago.rec.srv.home.GameItemDynamic;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface j0 {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GridModuleItemData a(j0 r9, GridModuleItemData r10, Map r11, TabStatic r12, Tab r13, int r14, int r15, Function2 r16, int r17, Object r18) {
            if (r18 != null) goto L10;
            if ((r17 & 64) == 0) goto L6;
            Function2 r8 = null;
        L8:
            return r9.d(r10, r11, r12, r13, r14, r15, r8);
        L6:
            r8 = r16;
            goto L8
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseGridTab");
        }
    }

    <T extends AModuleData> void b(@NotNull T r1, @NotNull TabStatic r2, @NotNull Tab r3);

    @Nullable
    AItemData c(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r1, @NotNull Tab r2, @NotNull TabStatic r3, @NotNull Item r4, @NotNull AModuleData r5, int r6);

    @NotNull
    GridModuleItemData d(@NotNull GridModuleItemData r1, @NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r2, @NotNull TabStatic r3, @NotNull Tab r4, int r5, int r6, @Nullable Function2<? super Integer, ? super Item, ? extends AItemData> r7);

    @NotNull
    LinearModuleItemData f(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r1, @NotNull TabStatic r2, @NotNull Tab r3);

    @NotNull
    com.yy.hiyo.gamelist.home.data.u g();

    @NotNull
    <T extends AGameItemData> com.yy.hiyo.gamelist.home.data.t j(@NotNull T r1, @NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r2, long r3, @NotNull GameItemDynamic r5, @Nullable Item r6);

    void k(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r1, @NotNull Tab r2, @NotNull TabStatic r3, @NotNull LinearModuleItemData r4, int r5, int r6);

    @NotNull
    LinearModuleItemData n(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r1, @NotNull TabStatic r2, @NotNull Tab r3, @NotNull LinearModuleItemData r4);
}
