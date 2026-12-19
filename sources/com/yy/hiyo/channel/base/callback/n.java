package com.yy.hiyo.channel.base.callback;

import biz.PluginType;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface n {

    public static final class a {
        public static boolean a(@NotNull n r0, long r1, @NotNull com.yy.appbase.recommend.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "channel");
            if (r3.getPluginType() != PluginType.PT_MULTIVIDEO.getValue()) goto L5;
            return true;
        L5:
            if (r3.getPluginType() == PluginType.PT_RADIO.getValue()) goto L11;
            return false;
        L11:
            return true;
        }

        public static boolean b(@NotNull n r0, @NotNull com.yy.appbase.recommend.bean.c r1) {
            Intrinsics.checkNotNullParameter(r1, "channel");
            if ((r1 instanceof y0) == false) goto L5;
        L8:
            return true;
        L5:
            if (r1.getPluginType() == PluginType.PT_MULTIVIDEO.getValue()) goto L8;
            return false;
        }

        public static boolean c(@NotNull n r0, long r1) {
            return true;
        }
    }

    boolean a(long r1);

    boolean b(@NotNull com.yy.appbase.recommend.bean.c r1);

    boolean c(@NotNull RoomTabItem r1);

    boolean d(@NotNull com.yy.appbase.recommend.bean.c r1);

    boolean e(long r1, @NotNull com.yy.appbase.recommend.bean.c r3);
}
