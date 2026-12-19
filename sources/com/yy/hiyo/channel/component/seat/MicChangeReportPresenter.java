package com.yy.hiyo.channel.component.seat;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MicChangeReportPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;
    private boolean h;

    @NotNull
    private final j1 i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public MicChangeReportPresenter() {
        this.i = new c(this);
    }

    public static /* synthetic */ void jf(MicChangeReportPresenter r0, List r1) {
        pf(r0, r1);
    }

    private final void kf() {
        com.yy.yylite.commonbase.hiido.a r0 = lf("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "mic_off");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("room_id", e());
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("gid", cf());
        if (r3 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r4 = r3.p("session_id", (String) getChannel().v().getExtra("JOIN_SESSION", ""));
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r4);
        return;
    L11:
        r4 = null;
        goto L12
    }

    private final com.yy.yylite.commonbase.hiido.a lf(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    private final void mf() {
        com.yy.yylite.commonbase.hiido.a r0 = lf("20028823");
        com.yy.yylite.commonbase.hiido.a r1 = null;
        String r2 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        if (r0 == null) goto L17;
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("function_id", "mic_on");
        if (r3 == null) goto L17;
        com.yy.yylite.commonbase.hiido.a r4 = r3.p("room_id", e());
        if (r4 == null) goto L17;
        com.yy.yylite.commonbase.hiido.a r5 = r4.p("gid", cf());
        if (r5 == null) goto L17;
        EnterParam r6 = getChannel().v();
        String r7 = "";
        if (r6 == null) goto L13;
        r2 = (String) r6.getExtra("JOIN_SESSION", "");
    L13:
        if (r2 == null) goto L16;
        r7 = r2;
    L16:
        r1 = r5.p("session_id", r7);
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }

    private final void nf() {
        com.yy.base.logger.m.l("MicChangeReportPresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.i);
    }

    private static final void pf(MicChangeReportPresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("MicChangeReportPresenter", "seat update", new Object[0]);
        boolean r0 = e0.f(r3.getChannel().T2().H(com.yy.appbase.account.b.n()));
        if (r3.getChannel().T2().W8() == false) goto L10;
        if (r0 == false) goto L10;
        if (r3.h == true) goto L10;
        r3.mf();
        r3.h = true;
        return;
    L10:
        if (r3.getChannel().T2().W8() == true) goto L16;
        if (r3.h == false) goto L16;
        r3.kf();
        r3.h = false;
        return;
    L16:
        if (r3.getChannel().T2().W8() == true) goto L18;
        return;
    L18:
        if (r0 == true) goto L20;
    L23:
        if (r0 == false) goto L25;
        return;
    L25:
        if (r3.h == false) goto L29;
        r3.kf();
        r3.h = false;
        return;
    L29:
        return;
    L20:
        if (r3.h == true) goto L23;
        r3.mf();
        r3.h = true;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        nf();
        return;
    }
}
