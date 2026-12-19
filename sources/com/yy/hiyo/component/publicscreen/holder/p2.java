package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameRankMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class p2 extends e<GameRankMsg> {
    private final RecycleImageView s;
    private final YYTextView t;
    private final View u;
    private final YYTextView v;
    private final YYTextView w;
    private final YYTextView x;
    private final YYTextView y;

    public p2(@NotNull View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3, r4);
        this.s = (RecycleImageView) r3.findViewById(R.id.iv_game_icon);
        this.t = (YYTextView) r3.findViewById(R.id.tv_game_name);
        View r5 = r3.findViewById(R.id.bg_content);
        this.u = r5;
        this.v = (YYTextView) r3.findViewById(R.id.tv_desc);
        this.w = (YYTextView) r3.findViewById(R.id.tv_rate);
        YYTextView r0 = (YYTextView) r3.findViewById(R.id.btn_view);
        this.x = r0;
        YYTextView r6 = (YYTextView) r3.findViewById(R.id.btn_join);
        this.y = r6;
        r5.setOnClickListener(new m2(this));
        r0.setOnClickListener(new n2(this));
        r6.setOnClickListener(new o2(this));
    }

    public static /* synthetic */ void i0(p2 r0, View r1) {
        l0(r0, r1);
    }

    public static /* synthetic */ void j0(p2 r0, View r1) {
        n0(r0, r1);
    }

    public static /* synthetic */ void k0(p2 r0, View r1) {
        m0(r0, r1);
    }

    private static final void l0(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o0();
    }

    private static final void m0(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o0();
    }

    private static final void n0(p2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0() {
        com.yy.hiyo.game.service.q r1 = (com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class);
        String r2 = ((GameRankMsg) E()).getCid();
        Intrinsics.checkNotNullExpressionValue(r2, "itemMsg.cid");
        com.yy.hiyo.component.publicscreen.msg.b r0 = ((GameRankMsg) E()).getBean();
        String r7 = null;
        if (r0 == null) goto L5;
        String r3 = r0.a();
    L6:
        com.yy.hiyo.game.service.q.a.a(r1, r2, r3, null, 4, null);
        com.yy.hiyo.component.publicscreen.msg.b r4 = ((GameRankMsg) E()).getBean();
        if (r4 == null) goto L9;
        r7 = r4.a();
    L9:
        r0(r7);
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void r0(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023779");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "wins_rank_message_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("game_id", r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    private final void s0(String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023779");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "wins_rank_message_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("game_id", r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        t0((GameRankMsg) r1);
    }

    public void t0(@NotNull GameRankMsg r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.P(r7);
        com.yy.hiyo.component.publicscreen.msg.b r8 = r7.getBean();
        if (r8 == null) goto L14;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L9;
        GameInfo r2 = r1.getGameInfoByGid(r8.a());
    L10:
        if (r2 == null) goto L12;
        com.yy.base.imageloader.g.Q(this.s, r2.getIconUrl());
        this.t.setText(r2.getGname());
    L12:
        this.v.setText(com.yy.base.utils.x0.l(R.string.game_match_win_count_title, new Object[]{Integer.valueOf(r8.c())}));
        this.w.setText(com.yy.base.utils.x0.l(R.string.game_rank_msg_title, new Object[]{Integer.valueOf(r8.b())}));
        s0(r8.a());
        return;
    L9:
        r2 = null;
        goto L10
    }
}
