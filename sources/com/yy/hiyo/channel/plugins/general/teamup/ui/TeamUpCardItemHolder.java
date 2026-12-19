package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.callback.u;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.teamupmatch.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpCardItemHolder extends BaseItemBinder.ViewHolder<z1> {

    @NotNull
    public static final a t = null;

    @NotNull
    private final ITeamUpGameProfileService.d b;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j c;
    private final boolean d;
    private final YYImageView f;
    private final RecycleImageView g;
    private final YYTextView h;
    private final YYTextView i;
    private final YYTextView j;
    private final YYTextView k;
    private final YYRecyclerView l;
    private final RecycleImageView m;
    private final RoundImageView n;

    @NotNull
    private final r o;

    @NotNull
    private final kotlin.j p;

    @Nullable
    private o q;

    @NotNull
    private final kotlin.j r;

    @NotNull
    private final kotlin.j s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<List<? extends String>> {
        final /* synthetic */ TeamUpCardItemHolder a;

        b(TeamUpCardItemHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<String> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (TeamUpCardItemHolder.A(this.a) != null) goto L5;
            return;
        L5:
            String r5 = "";
            if (r3 == null) goto L14;
            Iterator<T> r6 = r3.iterator();
        L9:
            if (r6.hasNext() == false) goto L14;
            String r0 = (String) r6.next();
            if (TextUtils.isEmpty(r5) == true) goto L13;
            r5 = r5 + " / ";
        L13:
            r5 = r5 + r0;
        L14:
            TeamUpCardItemHolder.A(this.a).setText(r5);
        }
    }

    static {
        t = new a(null);
    }

    public TeamUpCardItemHolder(@NotNull final View r3, @NotNull ITeamUpGameProfileService.d r4, @NotNull com.yy.hiyo.channel.base.service.j r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "channel");
        super(r3);
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = (YYImageView) r3.findViewById(R.id.bgGameCard);
        this.g = (RecycleImageView) r3.findViewById(R.id.ivGameLabel);
        this.h = (YYTextView) r3.findViewById(R.id.leftTime);
        this.i = (YYTextView) r3.findViewById(R.id.tvCardName);
        this.j = (YYTextView) r3.findViewById(R.id.tvMatchInfo);
        this.k = (YYTextView) r3.findViewById(R.id.tvJoinBtn);
        this.l = (YYRecyclerView) r3.findViewById(R.id.cardListRv);
        RecycleImageView r7 = (RecycleImageView) r3.findViewById(R.id.ivClose);
        this.m = r7;
        RoundImageView r0 = (RoundImageView) r3.findViewById(R.id.ivEditIcon);
        this.n = r0;
        this.o = new r(r6, r4);
        this.p = kotlin.k.b(new TeamUpCardItemHolder$mDialogLinkManager$2(r3));
        this.r = kotlin.k.b(TeamUpCardItemHolder$gameService$2.INSTANCE);
        this.s = kotlin.k.b(new TeamUpCardItemHolder$gameInfoUpdateListener$2(this));
        r7.setOnClickListener(new e(this));
        r0.setOnClickListener(new f(this));
    }

    public static final /* synthetic */ YYTextView A(TeamUpCardItemHolder r0) {
        return r0.j;
    }

    private final void B() {
        GameInfo r0 = getData().b();
        if (r0 == null) goto L6;
        ((m1) ServiceManagerProxy.getService(m1.class)).nI(r0, new b(this));
        return;
    }

    private final u C() {
        return (u) this.s.getValue();
    }

    private final com.yy.hiyo.game.service.i D() {
        return (com.yy.hiyo.game.service.i) this.r.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h E() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.p.getValue();
    }

    private final void F(final boolean r3, final boolean r4) {
        YYTextView r0 = this.k;
        if (r3 == false) goto L6;
        int r1 = R.string.tips_team_up_card_completed;
    L9:
        r0.setText(x0.k(r1));
        YYTextView r2 = this.k;
        if (r3 == true) goto L14;
        if (r4 == false) goto L14;
        int r5 = R.drawable.bg_b3ffffff_ffffff_exit;
    L15:
        r2.setBackground(x0.e(r5));
        YYTextView r6 = this.k;
        if (r3 == true) goto L20;
        if (r4 == false) goto L20;
        String r7 = "#333333";
    L21:
        r6.setTextColor(com.yy.base.utils.i.e(r7));
        this.k.setOnClickListener(new g(r3, this, r4));
        return;
    L20:
        r7 = "#FFFFFF";
    L14:
        r5 = R.drawable.bg_264e81_275c9d_join;
        goto L15
    L6:
        if (r4 == false) goto L8;
        r1 = R.string.tips_team_up_card_exit;
        goto L9
    L8:
        r1 = R.string.tips_team_up_card_join;
        goto L9
    }

    private static final void G(boolean r1, TeamUpCardItemHolder r2, boolean r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == true) goto L5;
        ITeamUpGameProfileService.d r5 = r2.b;
        if (r3 == false) goto L11;
        r5.we(r2.getData().d());
        return;
    L11:
        r5.v3(r2.getData().d());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.o0(r2.getData().a(), r2.getData().c(), r2.getData().h().size(), r2.getData().d());
        return;
    L5:
        if (r2.getData().h().size() <= 1) goto L7;
        r2.b.Fa(r2.getData().i(), r2.getData().c(), r2.getData().d());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C(r2.getData().a(), r2.getData().c(), r2.getData().h().size(), r2.getData().d());
        return;
    L7:
        ToastUtils.l(r2.itemView.getContext(), R.string.team_up_makeup_team_at_least_two);
    }

    private final void I(long r6) {
        int r0 = this.c.t3().H1(r6);
        int r1 = this.c.t3().d4();
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
    L9:
        RoundImageView r7 = this.n;
        int r8 = 0;
    L10:
        r7.setVisibility(r8);
        return;
    L5:
        if (this.c.t3().O(com.yy.appbase.account.b.n()) == false) goto L8;
        if (r1 > r0) goto L9;
    L8:
        r7 = this.n;
        r8 = 8;
        goto L10
    }

    private final void J(String r5) {
        com.yy.hiyo.game.base.bean.GameInfo r0 = D().getGameInfoByIdWithType(r5, GameInfoSource.IN_VOICE_ROOM);
        if (r0 == null) goto L5;
        com.yy.base.imageloader.g.Q(this.f, r0.getIconUrl() + x1.q(210, 96));
    L6:
        com.yy.base.imageloader.g.Q(this.g, cc.b.a(r5));
        return;
    L5:
        D().removeGameInfoListener(C());
        D().addGameInfoListener(C(), false);
        goto L6
    }

    private final void K(List<Long> r7, String r8) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r7);
        int r1 = r7.size();
        sb.a r2 = sb.b;
        if (r1 <= r2.b(r8)) goto L6;
        r0.clear();
        r0.addAll(r7.subList(0, r2.b(r8) - 1));
    L16:
        if (sb.b.b(r8) > 5) goto L27;
    L18:
        if (this.l.getItemDecorationCount() <= 0) goto L20;
        this.l.removeItemDecorationAt(0);
        goto L18
    L20:
        YYRecyclerView r9 = this.l;
        if (this.d == false) goto L23;
        int r3 = 16;
    L24:
        d r4 = new d(CommonExtensionsKt.d(Integer.valueOf(r3)).intValue());
    L25:
        r9.addItemDecoration(r4);
        this.l.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        this.l.setAdapter(this.o);
        r r10 = this.o;
        YYRecyclerView r5 = this.l;
        Intrinsics.checkNotNullExpressionValue(r5, "cardListRv");
        r10.v(r5, r0, r8);
        return;
    L23:
        r3 = 7;
    L27:
        if (this.l.getItemDecorationCount() <= 0) goto L29;
        this.l.removeItemDecorationAt(0);
        goto L27
    L29:
        r9 = this.l;
        if (this.d == false) goto L32;
        int r6 = 9;
    L33:
        r4 = new d(CommonExtensionsKt.d(Integer.valueOf(r6)).intValue());
        goto L25
    L32:
        r6 = 8;
        goto L33
    L6:
        if (r7.size() >= r2.b(r8)) goto L13;
        if (r2.b(r8) > 5) goto L13;
        int r11 = r2.b(r8) - r7.size();
        int r12 = 0;
    L10:
        if (r12 >= r11) goto L16;
        r0.add(-1L);
        r12 = r12 + 1;
    L13:
        if (r2.b(r8) <= 5) goto L16;
        r0.add(0L);
        goto L16
    }

    private final void L(String r4, boolean r5) {
        com.yy.base.logger.m.l("TeamUpCardItemHolder", "showEditPanel", new Object[0]);
        this.b.u3();
        this.q = new o(r5, r4, this.b);
        E().a();
        E().x(this.q);
    }

    public static /* synthetic */ void s(TeamUpCardItemHolder r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void t(TeamUpCardItemHolder r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void u(boolean r0, TeamUpCardItemHolder r1, boolean r2, View r3) {
        G(r0, r1, r2, r3);
    }

    private static final void v(TeamUpCardItemHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.T6(r0.getData().d());
    }

    private static final void w(TeamUpCardItemHolder r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        String r7 = r5.getData().d();
        if (r5.getData().e() != com.yy.appbase.account.b.n()) goto L5;
        boolean r0 = true;
    L6:
        r5.L(r7, r0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D0();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static final /* synthetic */ YYImageView x(TeamUpCardItemHolder r0) {
        return r0.f;
    }

    public static final /* synthetic */ u y(TeamUpCardItemHolder r0) {
        return r0.C();
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.i z(TeamUpCardItemHolder r0) {
        return r0.D();
    }

    public void H(@NotNull z1 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        J(r6.c());
        this.i.setText(r6.i());
        r6.h();
        if (r6.e() != com.yy.appbase.account.b.n()) goto L5;
        boolean r0 = true;
    L6:
        F(r0, r6.h().contains(Long.valueOf(com.yy.appbase.account.b.n())));
        I(r6.e());
        K(r6.h(), r6.c());
        this.j.setText(r6.f());
        if (TextUtils.isEmpty(r6.f()) == false) goto L10;
        B();
        return;
    L10:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        D().removeGameInfoListener(C());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(z1 r1) {
        H(r1);
    }
}
