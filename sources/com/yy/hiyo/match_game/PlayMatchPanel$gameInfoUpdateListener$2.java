package com.yy.hiyo.match_game;

import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class PlayMatchPanel$gameInfoUpdateListener$2 extends Lambda implements Function0<com.yy.hiyo.game.service.callback.u> {
    final /* synthetic */ PlayMatchPanel this$0;

    PlayMatchPanel$gameInfoUpdateListener$2(PlayMatchPanel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PlayMatchPanel r0, GameInfoSource r1, List r2) {
        invoke$lambda$4(r0, r1, r2);
    }

    public static /* synthetic */ void b(PlayMatchPanel r0, List r1) {
        invoke$lambda$4$lambda$3(r0, r1);
    }

    private static final void invoke$lambda$4(final PlayMatchPanel r1, GameInfoSource r2, final List r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != GameInfoSource.HOME) goto L6;
        com.yy.base.taskexecutor.u.W(new q(r1, r3));
        return;
    }

    private static final void invoke$lambda$4$lambda$3(PlayMatchPanel r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        PlayMatchPanel.f0(r9).removeGameInfoListener(PlayMatchPanel.d0(r9));
        PlayMatchPanel.g0(r9).clear();
        ArrayList r0 = new ArrayList();
        Object r1 = com.yy.framework.core.v.r().i(com.yy.appbase.a.p.e);
        if ((r1 instanceof Boolean) == false) goto L5;
        Boolean r2 = (Boolean) r1;
    L6:
        Iterator<T> r3 = r9.getGames().iterator();
    L8:
        if (r3.hasNext() == false) goto L43;
        MatchGameItemBean r4 = (MatchGameItemBean) r3.next();
        boolean r6 = true;
        if (r4.getSelected() == false) goto L22;
        if (r4.getGid() == null) goto L14;
        String r5 = r4.getGid();
        Intrinsics.e(r5);
        PlayMatchPanel.h0(r9, r5);
    L14:
        YYTextView r7 = PlayMatchPanel.Z(r9);
        if (r7 == null) goto L18;
        r7.setEnabled(true);
    L18:
        YYTextView r8 = PlayMatchPanel.Z(r9);
        if (r8 == null) goto L22;
        r8.setBackgroundResource(R.color.color_ffb802);
    L22:
        if (Intrinsics.c(r4.getGid(), "secretcall") == true) goto L24;
    L26:
        String r11 = r4.getCoverUrl();
        if (r11 != null) goto L29;
    L32:
        if (r6 == false) goto L25;
        Intrinsics.checkNotNullExpressionValue(r10, "list");
        Iterator r12 = r10.iterator();
    L35:
        if (r12.hasNext() == false) goto L39;
        Object r13 = r12.next();
        if (Intrinsics.c(((GameInfo) r13).gid, r4.getGid()) == false) goto L35;
    L40:
        GameInfo r14 = (GameInfo) r13;
        if (r14 == null) goto L25;
        r4.setCoverUrl(r14.getIconUrl());
        r4.setName(r14.getGname());
        goto L25
    L39:
        r13 = null;
    L25:
        r0.add(r4);
        goto L8
    L29:
        if (r11.length() == 0) goto L32;
        r6 = false;
        goto L32
    L24:
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L26;
    L43:
        PlayMatchPanel.g0(r9).add(new com.yy.hiyo.match_game.base.bean.a(r0));
        PlayMatchPanel.Y(r9).notifyDataSetChanged();
        return;
    L5:
        r2 = null;
        goto L6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.game.service.callback.u invoke() {
        final PlayMatchPanel r0 = this.this$0;
        return new s(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.service.callback.u invoke() {
        return invoke();
    }
}
