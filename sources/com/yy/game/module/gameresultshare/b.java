package com.yy.game.module.gameresultshare;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final String b(String r3) {
        String r4 = x0.l(R.string.title_share_play_game_together, new Object[]{r3});
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.title…_game_together, gameName)");
        return r4;
    }

    @NonNull
    @NotNull
    public final HagoShareData a(@NotNull String r25, @NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29) {
        Intrinsics.checkNotNullParameter(r25, "gameId");
        Intrinsics.checkNotNullParameter(r26, "gameName");
        Intrinsics.checkNotNullParameter(r27, "text");
        Intrinsics.checkNotNullParameter(r28, "jumpUrl");
        Intrinsics.checkNotNullParameter(r29, "image");
        HagoShareData.c r1 = HagoShareData.Companion;
        HagoShareData.a r0 = new HagoShareData.a(0, "game", com.yy.appbase.account.b.n(), r25, r27, "", b(r26), r28, r29, 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r0.C(1);
        return r0.a();
    }
}
