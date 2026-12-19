package com.yy.hiyo.component.publicscreen.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinTeamUpMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends d<JoinTeamUpMsg> {

    @NotNull
    public static final a z = null;

    @NotNull
    private final YYTextView r;

    @NotNull
    private final CircleImageView s;

    @NotNull
    private final RecycleImageView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYTextView v;

    @NotNull
    private String w;

    @NotNull
    private String x;

    @NotNull
    private String y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public v3(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3, false);
        View r4 = this.itemView.findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.btn_join)");
        YYTextView r5 = (YYTextView) r4;
        this.r = r5;
        View r0 = this.itemView.findViewById(R.id.ownerAvatarView);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.ownerAvatarView)");
        this.s = (CircleImageView) r0;
        View r1 = this.itemView.findViewById(R.id.roomRole);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.roomRole)");
        this.t = (RecycleImageView) r1;
        View r2 = this.itemView.findViewById(R.id.ownerNameView);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.ownerNameView)");
        this.u = (YYTextView) r2;
        View r6 = this.itemView.findViewById(R.id.tvRoomId);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tvRoomId)");
        this.v = (YYTextView) r6;
        this.w = "";
        this.x = "";
        this.y = "";
        this.itemView.setOnClickListener(new t3(this));
        r5.setOnClickListener(new u3(this));
    }

    public static /* synthetic */ void e0(v3 r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void f0(v3 r0, View r1) {
        h0(r0, r1);
    }

    private static final void g0(v3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("InviteJoinGameHolder", "itemView join onClick", new Object[0]);
        r2.j0(true);
    }

    private static final void h0(v3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("InviteJoinGameHolder", "InviteJoinGameHolder join onClick", new Object[0]);
        r2.j0(true);
    }

    private final void j0(boolean r5) {
        if (r5 == false) goto L7;
        if (Intrinsics.c(this.x, String.valueOf(com.yy.appbase.account.b.n())) == false) goto L7;
        return;
    L7:
        if (this.d == null) goto L14;
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("deepLink", this.w);
        r1.putString("invitedUid", this.x);
        r1.putString("cardId", this.y);
        if (r5 == false) goto L11;
        int r6 = com.yy.hiyo.channel.base.bean.a.a0;
    L12:
        r0.what = r6;
        r0.obj = r1;
        com.yy.hiyo.component.publicscreen.callback.e r7 = this.d;
        Intrinsics.e(r7);
        r7.b(r0);
        return;
    L11:
        r6 = com.yy.hiyo.channel.base.bean.a.b0;
        goto L12
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((JoinTeamUpMsg) r1, r2);
    }

    public void i0(@Nullable JoinTeamUpMsg r5, int r6) {
        super.A(r5, r6);
        if (r5 == null) goto L18;
        com.yy.base.imageloader.g.Q(this.s, r5.getAvatarUrl());
        this.u.setText(r5.getNick());
        int r7 = r5.getRole();
        if (r7 != 10) goto L7;
        RecycleImageView r8 = this.t;
        int r0 = R.drawable.icon_group_administrator;
    L11:
        com.yy.base.imageloader.g.P(r8, r0);
        TeamUpInfoBean r9 = r5.getTeamUpInfoBean();
        if (r9 == null) goto L16;
        this.v.setText(com.yy.base.utils.x0.l(R.string.tips_team_up_mlbb_room_id, new Object[]{r9.getRoomId()}));
        this.w = r9.getDeepLink();
        this.x = r9.getUserId();
        this.y = r9.getRoomId();
        if (Intrinsics.c(this.x, String.valueOf(com.yy.appbase.account.b.n())) == false) goto L16;
        this.r.setBackgroundResource(R.drawable.shape_gray_present_btn_bg);
    L16:
        com.yy.base.logger.m.l("InviteJoinGameHolder", "InviteJoinGameHolder show", new Object[0]);
        j0(false);
        return;
    L7:
        if (r7 == 15) goto L9;
        r8 = this.t;
        r0 = R.drawable.icon_group_member;
        goto L11
    L9:
        r8 = this.t;
        r0 = R.drawable.icon_group_host;
        goto L11
    }
}
