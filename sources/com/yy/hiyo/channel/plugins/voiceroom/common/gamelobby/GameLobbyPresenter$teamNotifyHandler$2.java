package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.teamBattle.GameMatch;
import net.ihago.channel.srv.teamBattle.LabelTips;
import net.ihago.channel.srv.teamBattle.TeamListUpdate;
import net.ihago.channel.srv.teamBattle.TeamNotify;
import net.ihago.channel.srv.teamBattle.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class GameLobbyPresenter$teamNotifyHandler$2 extends Lambda implements Function0<com.yy.hiyo.mvp.base.j.a<TeamNotify>> {
    final /* synthetic */ GameLobbyPresenter this$0;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Uri.values().length];
            r0[Uri.UriGameMatchNotify.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[Uri.UriLabelTipsNotify.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[Uri.UriTeamListUpdateNotify.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    GameLobbyPresenter$teamNotifyHandler$2(GameLobbyPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameLobbyPresenter r0, TeamNotify r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(GameLobbyPresenter r2, TeamNotify r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Uri r0 = r3.uri;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L9;
        GameMatch r4 = r3.gameMatch;
        Intrinsics.checkNotNullExpressionValue(r4, "it\n                        .gameMatch");
        GameLobbyPresenter.xf(r2, r4);
        return;
    L9:
        if (r1 != 2) goto L11;
        LabelTips r5 = r3.labelTips;
        Intrinsics.checkNotNullExpressionValue(r5, "it.labelTips");
        GameLobbyPresenter.yf(r2, r5);
        return;
    L11:
        if (r1 != 3) goto L19;
        TeamListUpdate r6 = r3.teamListUpdate;
        Intrinsics.checkNotNullExpressionValue(r6, "it.teamListUpdate");
        GameLobbyPresenter.zf(r2, r6);
        return;
    L19:
        return;
    L5:
        r1 = a.a[r0.ordinal()];
        goto L7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.mvp.base.j.a<TeamNotify> invoke() {
        final GameLobbyPresenter r0 = this.this$0;
        return new s(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.j.a<TeamNotify> invoke() {
        return invoke();
    }
}
