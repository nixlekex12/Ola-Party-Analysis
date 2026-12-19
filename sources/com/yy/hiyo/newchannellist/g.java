package com.yy.hiyo.newchannellist;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.Banner;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface g {

    public static final class a {
        public static void a(@NotNull g r0, @NotNull RoomTabItem r1, @NotNull com.yy.appbase.recommend.bean.c r2) {
            Intrinsics.checkNotNullParameter(r1, "tabItem");
            Intrinsics.checkNotNullParameter(r2, "channel");
        }
    }

    void a(@NotNull me.drakeet.multitype.f r1, long r2, int r4, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r5);

    @NotNull
    String b(@NotNull l r1);

    boolean c(@NotNull Object r1);

    void d(@NotNull Banner r1, @NotNull com.yy.appbase.recommend.bean.a r2);

    void e(@NotNull RoomTabItem r1, @NotNull com.yy.appbase.recommend.bean.c r2);
}
