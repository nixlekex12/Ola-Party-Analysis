package com.yy.hiyo.component.publicscreen.holder;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpCodeMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h7 extends e<TeamUpCodeMsg> {
    private final CircleImageView s;
    private final YYTextView t;
    private final RoundImageView u;
    private final YYTextView v;

    public h7(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        this.s = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        this.t = (YYTextView) r2.findViewById(R.id.tv_nick);
        this.u = (RoundImageView) r2.findViewById(R.id.iv_game);
        this.v = (YYTextView) r2.findViewById(R.id.tv_code);
        r2.findViewById(R.id.tv_copy).setOnClickListener(new g7(this));
    }

    public static /* synthetic */ void i0(h7 r0, View r1) {
        j0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j0(h7 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.k0();
        String r4 = ((TeamUpCodeMsg) r2.E()).getCid();
        com.yy.hiyo.component.publicscreen.msg.g r0 = ((TeamUpCodeMsg) r2.E()).getBean();
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L6:
        r2.l0(r4, r1, String.valueOf(((TeamUpCodeMsg) r2.E()).getRole()));
        return;
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k0() {
        ClipboardManager r0 = com.yy.base.utils.q1.g(this.itemView.getContext());
        com.yy.hiyo.component.publicscreen.msg.g r1 = ((TeamUpCodeMsg) E()).getBean();
        if (r1 == null) goto L5;
        String r2 = r1.a();
    L6:
        r0.setPrimaryClip(ClipData.newPlainText("", r2));
        ToastUtils.l(this.itemView.getContext(), R.string.teamup_code_msg_has_copied);
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void l0(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_card_copy_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("gid", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("user_role", r6);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    private final void m0(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_card_show");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("gid", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("user_role", r6);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        n0((TeamUpCodeMsg) r1);
    }

    public void n0(@NotNull TeamUpCodeMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.P(r5);
        CircleImageView r0 = this.s;
        Intrinsics.checkNotNullExpressionValue(r0, "ivAvatar");
        com.yy.weight.extensions.k.s(r0, r5.getAvatarUrl());
        this.t.setText(r5.getNick());
        YYTextView r1 = this.v;
        com.yy.hiyo.component.publicscreen.msg.g r2 = r5.getBean();
        String r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.a();
    L6:
        r1.setText(r4);
        com.yy.hiyo.component.publicscreen.msg.g r6 = r5.getBean();
        if (r6 == null) goto L9;
        String r7 = r6.b();
    L10:
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r8 == null) goto L13;
        GameInfo r9 = r8.getGameInfoByGid(r7);
    L14:
        RoundImageView r10 = this.u;
        StringBuilder r11 = new StringBuilder();
        if (r9 == null) goto L17;
        String r12 = r9.getIconUrl();
    L18:
        r11.append(r12);
        r11.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.Q(r10, r11.toString());
        com.yy.base.logger.m.l("TeamUpCodeHolder", r5.getCid(), new Object[0]);
        String r13 = r5.getCid();
        com.yy.hiyo.component.publicscreen.msg.g r14 = r5.getBean();
        if (r14 == null) goto L21;
        r3 = r14.b();
    L21:
        m0(r13, r3, String.valueOf(r5.getRole()));
        return;
    L17:
        r12 = null;
        goto L18
    L13:
        r9 = null;
        goto L14
    L9:
        r7 = null;
        goto L10
    L5:
        r4 = null;
        goto L6
    }
}
