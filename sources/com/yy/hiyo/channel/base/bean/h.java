package com.yy.hiyo.channel.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.interact.api.room.BallTeam;
import net.ihago.interact.api.room.ScoreBoard;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    @NotNull
    public static final l1 a(@NotNull ScoreBoard r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Integer r1 = r3.team_blue_score;
        Intrinsics.checkNotNullExpressionValue(r1, "team_blue_score");
        int r2 = r1.intValue();
        Integer r4 = r3.team_red_score;
        Intrinsics.checkNotNullExpressionValue(r4, "team_red_score");
        return new l1(r2, r4.intValue());
    }

    @NotNull
    public static final y1 b(@NotNull BallTeam r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        List<Long> r1 = r3.team_blue_players;
        Intrinsics.checkNotNullExpressionValue(r1, "team_blue_players");
        List<Long> r4 = r3.team_red_players;
        Intrinsics.checkNotNullExpressionValue(r4, "team_red_players");
        return new y1(r1, r4);
    }
}
