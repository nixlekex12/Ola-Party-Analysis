package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.LocalSeatPatternBean;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.seatnum.ChangeSeatNumPresenter;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class o0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public o0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s(boolean r9) {
        if (i().R2().yf().mode == 22) goto L5;
        v();
    L5:
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r1 = com.yy.base.utils.x0.k(R.string.mic_num_change_event_text);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.mic_num_change_event_text)");
        r0.C(r1);
        r0.s(R.drawable.icon_bottom_add_change_seat);
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
        r0.v(r9);
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a t() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20028823\")");
        return r0;
    }

    private final void u() {
        com.yy.yylite.commonbase.hiido.i.O(t().p("function_id", "room_seat_enter_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", i().e()));
    }

    private final void v() {
        com.yy.yylite.commonbase.hiido.i.O(t().p("function_id", "room_seat_enter_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.CHANGE_SEAT;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r7) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super.e(r6, r7);
        if (i().R2().yf().mode != 10) goto L21;
        Iterator<T> r8 = i().T2().Z0().iterator();
        boolean r1 = false;
    L6:
        if (r8.hasNext() == false) goto L18;
        LocalSeatPatternBean r2 = (LocalSeatPatternBean) r8.next();
        if (Intrinsics.c(r2.getPluginId(), "chat") == false) goto L6;
        if (r2.getPatterns().contains(2) == true) goto L17;
        if (r2.getPatterns().contains(3) == true) goto L17;
        if (r2.getPatterns().contains(4) == true) goto L17;
        if (r2.getPatterns().contains(5) == false) goto L6;
    L17:
        r1 = true;
        goto L6
    L18:
        if (r1 == true) goto L24;
        return;
    L24:
        if (i().t3().O(com.yy.appbase.account.b.n()) == false) goto L26;
    L28:
        r7.onSuccess(s(false));
        return;
    L26:
        if (i().t3().N() == true) goto L28;
        return;
    L21:
        if (i().R2().yf().mode == 22) goto L24;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        if (i().R2().yf().mode == 22) goto L5;
        u();
    L5:
        ((ChangeSeatNumPresenter) k(ChangeSeatNumPresenter.class)).tf();
    }
}
