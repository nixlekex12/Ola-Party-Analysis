package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.seat.followbubble;

import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.mvp.base.callback.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GameFollowBubblePresenter$onInitFollowGuide$1 extends com.yy.hiyo.game.service.protocol.a {
    private boolean a;
    final /* synthetic */ GameFollowBubblePresenter b;

    GameFollowBubblePresenter$onInitFollowGuide$1(GameFollowBubblePresenter r1) {
        this.b = r1;
    }

    public static /* synthetic */ void h(GameFollowBubblePresenter r0, List r1) {
        i(r0, r1);
    }

    private static final void i(final GameFollowBubblePresenter r1, final List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$seatUid");
        GameFollowBubblePresenter.Gf(r1, new GameFollowBubblePresenter$onInitFollowGuide$1$onPlayGameFinish$1$1(r1, r2));
    }

    @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
    public void onPlayGameFinish(@Nullable j r10, int r11) {
        super.onPlayGameFinish(r10, r11);
        StringBuilder r0 = new StringBuilder();
        r0.append("onPlayGameFinish: ");
        if (r10 == null) goto L7;
        GameInfo r12 = r10.getGameInfo();
        if (r12 == null) goto L7;
        String r13 = r12.gid;
    L8:
        r0.append(r13);
        r0.append(", ");
        r0.append(r11);
        m.l(" GameFollowBubble", r0.toString(), new Object[0]);
        if (this.b.isDestroyed() == false) goto L11;
        return;
    L11:
        List<SeatItem> r14 = ((SeatPresenter) this.b.getPresenter(SeatPresenter.class)).U8().f();
        if (r14 != null) goto L14;
        r14 = r.m();
    L14:
        ArrayList r1 = new ArrayList(r.w(r14, 10));
        Iterator<T> r15 = r14.iterator();
    L16:
        if (r15.hasNext() == false) goto L18;
        r1.add(Long.valueOf(((SeatItem) r15.next()).uid));
        goto L16
    L18:
        final ArrayList r16 = new ArrayList();
        Iterator r2 = r1.iterator();
    L19:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L28;
        Object r4 = r2.next();
        if (((Number) r4).longValue() > 0) goto L25;
        r3 = false;
    L25:
        if (r3 == false) goto L19;
        r16.add(r4);
        goto L19
    L28:
        if (this.a == true) goto L40;
        if (r11 == 1) goto L31;
        return;
    L31:
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r16.contains(Long.valueOf(b.n())))) == false) goto L42;
        this.a = true;
        final GameFollowBubblePresenter r17 = this.b;
        u.X(n.f(r17, new a(r17, r16)), 1000);
        return;
    L42:
        return;
    L40:
        return;
    L7:
        r13 = null;
        goto L8
    }
}
