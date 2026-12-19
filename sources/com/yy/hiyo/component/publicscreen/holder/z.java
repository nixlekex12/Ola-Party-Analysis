package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChallengeRankMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends e<ChallengeRankMsg> {

    @Nullable
    private YYTextView s;

    @Nullable
    private YYTextView t;

    @Nullable
    private YYTextView u;

    @Nullable
    private CircleImageView v;

    @Nullable
    private View w;
    private long x;

    public z(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        this.t = (YYTextView) r2.findViewById(R.id.tv_rank_num);
        this.v = (CircleImageView) r2.findViewById(R.id.avatar);
        this.s = (YYTextView) r2.findViewById(R.id.tv_win_num);
        this.u = (YYTextView) r2.findViewById(R.id.bottom_ranking);
        this.w = r2.findViewById(R.id.rank_click);
        View.OnClickListener r3 = new y(this);
        View r0 = this.w;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r3);
        return;
    }

    public static /* synthetic */ void i0(z r0, View r1) {
        j0(r0, r1);
    }

    private static final void j0(z r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        long r0 = System.currentTimeMillis();
        if ((r0 - r6.x) >= 1000) goto L5;
        return;
    L5:
        r6.x = r0;
        if (r6.d == null) goto L9;
        Message r8 = Message.obtain();
        r8.what = com.yy.hiyo.channel.base.bean.a.H;
        r8.obj = r6.E();
        com.yy.hiyo.component.publicscreen.callback.e r9 = r6.d;
        Intrinsics.e(r9);
        r9.b(r8);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((ChallengeRankMsg) r1, r2);
    }

    public void k0(@Nullable ChallengeRankMsg r11, int r12) {
        super.A(r11, r12);
        boolean r13 = true;
        Long r1 = null;
        if (r11 == null) goto L36;
        long r2 = r11.getUid();
        com.yy.appbase.kvomodule.module.c r4 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r4 == null) goto L7;
        UserInfoKS r5 = r4.p(r2, null);
    L8:
        int r6 = R.drawable.icon_avatar_default_female;
        if (r5 != null) goto L11;
    L13:
        boolean r7 = false;
    L14:
        if (r7 == false) goto L16;
        r6 = R.drawable.icon_avatar_default_male;
    L16:
        if (r5 == null) goto L18;
        String r8 = r5.nick;
    L19:
        String r9 = com.yy.appbase.util.z.b(r8, 10);
        if (r2 != com.yy.appbase.account.b.n()) goto L27;
        YYTextView r3 = this.t;
        if (r3 == null) goto L24;
        r3.setTextColor(com.yy.base.utils.x0.b(R.color.color_dc583c));
    L24:
        YYTextView r10 = this.s;
        if (r10 == null) goto L27;
        r10.setTextColor(com.yy.base.utils.x0.b(R.color.color_dc583c));
    L27:
        YYTextView r14 = this.u;
        if (r14 == null) goto L31;
        r14.setText(com.yy.base.utils.x0.l(R.string.tips_challenge_rank, new Object[]{r9}));
    L31:
        CircleImageView r15 = this.v;
        StringBuilder r16 = new StringBuilder();
        if (r5 == null) goto L34;
        String r17 = r5.avatar;
    L35:
        r16.append(r17);
        r16.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.R(r15, r16.toString(), r6);
        goto L36
    L34:
        r17 = null;
        goto L35
    L18:
        r8 = null;
        goto L19
    L11:
        if (r5.sex != 1) goto L13;
        r7 = true;
        goto L14
    L7:
        r5 = null;
    L36:
        YYTextView r18 = this.t;
        if (r18 == null) goto L43;
        if (r11 == null) goto L41;
        Long r19 = Long.valueOf(r11.getRank());
    L42:
        r18.setText(String.valueOf(r19));
        goto L43
    L41:
        r19 = null;
    L43:
        YYTextView r20 = this.s;
        if (r20 == null) goto L49;
        if (r11 == null) goto L48;
        r1 = Long.valueOf(r11.getStreakWins());
    L48:
        r20.setText(String.valueOf(r1));
    L49:
        com.yy.hiyo.channel.cbase.channelhiido.a r21 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r11 == null) goto L52;
        long r22 = r11.getUid();
    L54:
        if (r22 == com.yy.appbase.account.b.n()) goto L57;
        r13 = false;
    L57:
        r21.h1(r13);
        return;
    L52:
        r22 = 0;
        goto L54
    }
}
