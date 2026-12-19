package com.yy.hiyo.teamup.list.bean;

import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class TeamUpFilter$gameInfoUpdateListener$2 extends Lambda implements Function0<u> {
    final /* synthetic */ TeamUpFilter this$0;

    TeamUpFilter$gameInfoUpdateListener$2(TeamUpFilter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(TeamUpFilter r0) {
        invoke$lambda$1$lambda$0(r0);
    }

    public static /* synthetic */ void b(TeamUpFilter r0, GameInfoSource r1, List r2) {
        invoke$lambda$1(r0, r1, r2);
    }

    private static final void invoke$lambda$1(final TeamUpFilter r0, GameInfoSource r1, List r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r1 != GameInfoSource.IN_VOICE_ROOM) goto L6;
        TeamUpFilter.access$addGameFilter(r0);
        com.yy.base.taskexecutor.u.W(new c(r0));
        return;
    }

    private static final void invoke$lambda$1$lambda$0(TeamUpFilter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        TeamUpFilter.access$getGameService$p(r1).removeGameInfoListener(TeamUpFilter.access$getGameInfoUpdateListener(r1));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u invoke() {
        final TeamUpFilter r0 = this.this$0;
        return new d(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ u invoke() {
        return invoke();
    }
}
