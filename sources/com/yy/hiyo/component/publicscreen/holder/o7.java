package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.cbase.module.teamup.utils.TeamUpShowInfoUtils;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpGameCardMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o7 extends e<TeamUpGameCardMsg> {

    @NotNull
    public static final a B = null;

    @NotNull
    private String A;
    private final boolean s;

    @NotNull
    private final CircleImageView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYTextView v;

    @NotNull
    private final RoundImageView w;

    @NotNull
    private final YYTextView x;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final YYTextView z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ o7 a;

        b(o7 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("TeamUpGameCardHolder", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            com.yy.base.logger.m.l("TeamUpGameCardHolder", "onUISuccess", new Object[0]);
            o7 r1 = this.a;
            com.yy.base.logger.m.l("TeamUpGameCardHolder", "userInfo " + r6.get(0).avatar, new Object[0]);
            com.yy.base.imageloader.g.Q(o7.m0(r1), r6.get(0).avatar + com.yy.base.utils.x1.s(75));
            o7.n0(r1).setText(r6.get(0).nick);
        }
    }

    static {
        B = new a(null);
    }

    public o7(@NotNull View r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        this.s = r4;
        View r5 = this.itemView.findViewById(R.id.ownerAvatarView);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ownerAvatarView)");
        CircleImageView r6 = (CircleImageView) r5;
        this.t = r6;
        View r7 = this.itemView.findViewById(R.id.ownerNameView);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.ownerNameView)");
        this.u = (YYTextView) r7;
        View r8 = this.itemView.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_game_name)");
        this.v = (YYTextView) r8;
        View r9 = this.itemView.findViewById(R.id.ownerGameAvatar);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.ownerGameAvatar)");
        this.w = (RoundImageView) r9;
        View r10 = this.itemView.findViewById(R.id.game_id);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.game_id)");
        this.x = (YYTextView) r10;
        View r11 = this.itemView.findViewById(R.id.game_nick);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.game_nick)");
        this.y = (YYTextView) r11;
        View r12 = this.itemView.findViewById(R.id.three_text);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.three_text)");
        this.z = (YYTextView) r12;
        this.A = "";
        r6.setOnClickListener(new m7(this));
        this.itemView.setOnClickListener(new n7(this));
    }

    public static /* synthetic */ void i0(o7 r0, View r1) {
        l0(r0, r1);
    }

    public static /* synthetic */ void j0(o7 r0, View r1) {
        k0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void k0(o7 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.k;
        r4.arg1 = 0;
        r4.obj = Long.valueOf(((TeamUpGameCardMsg) r2.E()).getFrom());
        com.yy.hiyo.component.publicscreen.callback.e r5 = r2.d;
        Intrinsics.e(r5);
        r5.b(r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void l0(o7 r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        TeamUpGameInfoBean r10 = ((TeamUpGameCardMsg) r8.E()).getTeamUpInfoBean();
        if (r10 == null) goto L5;
        String r11 = r10.getGid();
    L6:
        String r12 = CommonExtensionsKt.h(r11);
        if (r12 == null) goto L14;
        WebEnvSettings r0 = new WebEnvSettings();
        boolean r1 = true;
        r0.hideTitleBar = true;
        r0.hideMinimizedRoomPanel = true;
        if (com.yy.appbase.account.b.n() != ((TeamUpGameCardMsg) r8.E()).getFrom()) goto L12;
        r1 = false;
    L12:
        r0.url = UriProvider.n1(r12, Boolean.valueOf(r1), Long.valueOf(((TeamUpGameCardMsg) r8.E()).getFrom()), false);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
        return;
    L14:
        return;
    L5:
        r11 = null;
        goto L6
    }

    public static final /* synthetic */ CircleImageView m0(o7 r0) {
        return r0.t;
    }

    public static final /* synthetic */ YYTextView n0(o7 r0) {
        return r0.u;
    }

    private final void o0(boolean r2) {
        if (this.d == null) goto L10;
        Message r0 = Message.obtain();
        if (r2 == false) goto L7;
        int r3 = com.yy.hiyo.channel.base.bean.a.e0;
    L8:
        r0.what = r3;
        r0.obj = this.A;
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        Intrinsics.e(r4);
        r4.b(r0);
        return;
    L7:
        r3 = com.yy.hiyo.channel.base.bean.a.d0;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        r0((TeamUpGameCardMsg) r1);
    }

    public void r0(@Nullable TeamUpGameCardMsg r11) {
        super.P(r11);
        com.yy.base.logger.m.l("TeamUpGameCardHolder", "bindView", new Object[0]);
        if (r11 == null) goto L25;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r11.getFrom(), new b(this));
        TeamUpGameInfoBean r1 = r11.getTeamUpInfoBean();
        if (r1 == null) goto L20;
        String r2 = r1.getGid();
        if (r2 == null) goto L20;
        this.A = r2;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        String r4 = null;
        if (r3 == null) goto L11;
        GameInfo r5 = r3.getGameInfoByGid(r2);
    L12:
        YYTextView r6 = this.v;
        if (r5 == null) goto L15;
        String r7 = r5.getGname();
    L16:
        r6.setText(r7);
        RoundImageView r8 = this.w;
        StringBuilder r9 = new StringBuilder();
        if (r5 == null) goto L19;
        r4 = r5.getIconUrl();
    L19:
        r9.append(r4);
        r9.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.Q(r8, r9.toString());
        goto L20
    L15:
        r7 = null;
        goto L16
    L11:
        r5 = null;
    L20:
        TeamUpGameInfoBean r10 = r11.getTeamUpInfoBean();
        if (r10 == null) goto L23;
        TeamUpShowInfoUtils.c(TeamUpShowInfoUtils.a, 11, r10, kotlin.collections.r.p(new YYTextView[]{this.x, this.y, this.z}), 0, 8, null);
    L23:
        o0(false);
        return;
    }
}
