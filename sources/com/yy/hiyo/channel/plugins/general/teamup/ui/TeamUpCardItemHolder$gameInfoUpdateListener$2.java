package com.yy.hiyo.channel.plugins.general.teamup.ui;

import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TeamUpCardItemHolder$gameInfoUpdateListener$2 extends Lambda implements Function0<u> {
    final /* synthetic */ TeamUpCardItemHolder this$0;

    TeamUpCardItemHolder$gameInfoUpdateListener$2(TeamUpCardItemHolder r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(TeamUpCardItemHolder r0) {
        invoke$lambda$1$lambda$0(r0);
    }

    public static /* synthetic */ void b(TeamUpCardItemHolder r0, GameInfoSource r1, List r2) {
        invoke$lambda$1(r0, r1, r2);
    }

    private static final void invoke$lambda$1(final TeamUpCardItemHolder r2, GameInfoSource r3, List r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        GameInfoSource r5 = GameInfoSource.IN_VOICE_ROOM;
        if (r3 != r5) goto L13;
        com.yy.hiyo.game.service.i r6 = TeamUpCardItemHolder.z(r2);
        z1 r0 = r2.getData();
        if (r0 == null) goto L7;
        String r1 = r0.c();
    L8:
        GameInfo r7 = r6.getGameInfoByIdWithType(r1, r5);
        if (r7 == null) goto L11;
        com.yy.base.imageloader.g.Q(TeamUpCardItemHolder.x(r2), r7.getIconUrl() + x1.q(210, 96));
    L11:
        com.yy.base.taskexecutor.u.W(new h(r2));
        return;
    L7:
        r1 = null;
        goto L8
    }

    private static final void invoke$lambda$1$lambda$0(TeamUpCardItemHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TeamUpCardItemHolder.z(r1).removeGameInfoListener(TeamUpCardItemHolder.y(r1));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u invoke() {
        final TeamUpCardItemHolder r0 = this.this$0;
        return new i(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u invoke() {
        return invoke();
    }
}
