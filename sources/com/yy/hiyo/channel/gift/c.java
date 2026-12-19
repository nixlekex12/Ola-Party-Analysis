package com.yy.hiyo.channel.gift;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c a = null;
    private static final int b = 0;

    static {
        a = new c();
        b = GiftChannel.VOICE_GAME_ROOM_USED_CHANNEL.getChannel();
    }

    private c() {
    }

    public final int a(int r9, @NotNull String r10, boolean r11, boolean r12, boolean r13, @Nullable String r14) {
        Intrinsics.checkNotNullParameter(r10, "pluginId");
        return ((k) ServiceManagerProxy.c().U(k.class)).i7().i(r9, r10, r11, r12, r13, r14);
    }

    public final int b(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        return c(r3, false, false, null);
    }

    public final int c(@NotNull j r9, boolean r10, boolean r11, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r9, "channel");
        String r3 = r9.R2().yf().getPluginId();
        int r0 = r9.R2().yf().mode;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r4 = r2.getGameInfoByGid(r9.R2().yf().getPluginId());
    L8:
        if (r4 != null) goto L10;
    L12:
        int r5 = r0;
    L13:
        boolean r6 = r9.R2().yf().isVideoMode();
        Intrinsics.checkNotNullExpressionValue(r3, "pluginId");
        return a(r5, r3, r6, r10, r11, r12);
    L10:
        if (r4.isRoomCheesGame() == false) goto L12;
        r5 = -1;
    L7:
        r4 = null;
        goto L8
    }
}
