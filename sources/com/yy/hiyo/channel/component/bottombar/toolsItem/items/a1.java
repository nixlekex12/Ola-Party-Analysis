package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ a1 a;
        final /* synthetic */ WaitingSeatKvoData b;

        a(a1 r1, WaitingSeatKvoData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            a1.s(this.a, this.b);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.base.logger.m.l("BaseToolEvent", "showConfirmDialog cancel", new Object[0]);
        }
    }

    public a1() {
    }

    public static final /* synthetic */ void s(a1 r0, WaitingSeatKvoData r1) {
        r0.t(r1);
    }

    private final void t(WaitingSeatKvoData r3) {
        ((com.yy.hiyo.channel.service.seat.b) i().c3(com.yy.hiyo.channel.service.seat.b.class)).R3(!r3.isOpenedWaitingSeat());
    }

    private final com.yy.hiyo.channel.base.bean.e u(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        if (r8 == false) goto L5;
        String r0 = com.yy.base.utils.x0.k(R.string.tools_btn_waiting_seat_close);
        String r1 = "{\n                Resour…seat_close)\n            }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        r6.C(r0);
        r6.s(R.drawable.channel_tools_btn_waiting_seat);
        if (r8 == false) goto L9;
        r6.x("ON");
        r6.z(com.yy.base.utils.x0.b(R.color.white));
        int r9 = R.drawable.bg_30cd99_24dp;
    L10:
        r6.y(r9);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    L9:
        r6.x("OFF");
        r6.z(com.yy.base.utils.x0.b(R.color.color_1E2027));
        r9 = R.drawable.bg_c8ccd1_24dp;
        goto L10
    L5:
        r0 = com.yy.base.utils.x0.k(R.string.tools_btn_waiting_seat_open);
        r1 = "{\n                Resour…_seat_open)\n            }";
        goto L6
    }

    private final void v() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mic_line_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", i().e()).p("user_role", String.valueOf(i().t3().d4())));
    }

    private final void w() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mic_line_enter_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", i().e()).p("user_role", String.valueOf(i().t3().d4())));
    }

    private final void x(WaitingSeatKvoData r4) {
        com.yy.appbase.ui.dialog.e0 r0 = new com.yy.appbase.ui.dialog.e0();
        String r1 = com.yy.base.utils.x0.k(R.string.tools_btn_waiting_seat_close_tips);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tools…_waiting_seat_close_tips)");
        r0.q(r1);
        r0.n(new a(this, r4));
        new com.yy.framework.core.ui.dialog.frame.h(j().getContext()).x(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.WAITING_SEAT;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        WaitingSeatKvoData r4 = ((com.yy.hiyo.channel.service.seat.b) i().c3(com.yy.hiyo.channel.service.seat.b.class)).t1();
        if (r4.isWhiteRoom() == false) goto L5;
        r3.onSuccess(u(r4.isOpenedWaitingSeat()));
        w();
        return;
    L5:
        com.yy.base.logger.m.l("BaseToolEvent", "checkPermission no permission!", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        WaitingSeatKvoData r3 = ((com.yy.hiyo.channel.service.seat.b) i().c3(com.yy.hiyo.channel.service.seat.b.class)).t1();
        if (r3.isOpenedWaitingSeat() == false) goto L5;
        x(r3);
    L6:
        v();
        return;
    L5:
        t(r3);
        goto L6
    }
}
