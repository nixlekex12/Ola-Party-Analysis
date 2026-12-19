package com.yy.hiyo.channel.component.textgroup.gameplay.tabteamup;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TeamUpGameTabPresenter extends BaseGamePresenter {

    @NotNull
    private final ChannelPageContext<com.yy.hiyo.channel.cbase.c> c;

    @NotNull
    private List<GameInfo> d;

    @Nullable
    private TeamUpGamePanel e;
    private boolean f;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> j;

    @NotNull
    private final ITeamUpGameProfileService.e k;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ String a;
        final /* synthetic */ TeamUpGameTabPresenter b;

        a(String r1, TeamUpGameTabPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            String r6 = this.a;
            if (r6 == null) goto L6;
            TeamUpGameTabPresenter r7 = this.b;
            TeamUpGameTabPresenter.j(r7).a(TeamUpGameTabPresenter.i(r7), TeamUpGameTabPresenter.h(r7), r6);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.z5(r7.s().getChannel().e(), r6);
            return;
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            String r6 = this.a;
            if (r6 == null) goto L6;
            TeamUpGameTabPresenter r7 = this.b;
            TeamUpGameTabPresenter.j(r7).a(TeamUpGameTabPresenter.i(r7), TeamUpGameTabPresenter.h(r7), r6);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.z5(r7.s().getChannel().e(), r6);
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameTabPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> c;

        b(TeamUpGameTabPresenter r1, String r2, com.yy.appbase.callback.b<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L5;
            TeamUpGameTabPresenter.k(this.a).Xf(this.b, this.a.s().getChannel().e(), this.c);
            return;
        L5:
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L10;
            r5.W8(0, "getGameMatchConfig fail", new Object[0]);
            return;
        }
    }

    public static final class c implements IRoomGameListCallback {
        final /* synthetic */ i a;
        final /* synthetic */ TeamUpGameTabPresenter b;

        c(i r1, TeamUpGameTabPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r2) {
            i r3 = this.a;
            if (r3 == null) goto L7;
            List<GameInfo> r4 = r3.getCreateRoomOuterGameList();
            if (r4 == null) goto L7;
            TeamUpGameTabPresenter.l(this.b, r4);
        L7:
            TeamUpGameTabPresenter.n(this.b);
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ TeamUpGameTabPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        d(TeamUpGameTabPresenter r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m1 r0 = TeamUpGameTabPresenter.k(this.a);
            String r1 = this.a.s().getChannel().e();
            Intrinsics.checkNotNullExpressionValue(r1, "mMvpContext.channel.channelId");
            String r2 = this.b;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r0.Bc(r1, r2, this.c);
        }
    }

    public static final class e implements ITeamUpGameProfileService.e {
        final /* synthetic */ TeamUpGameTabPresenter a;

        e(TeamUpGameTabPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.e
        public void a(boolean r4, @Nullable String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "gid");
            if (r4 == false) goto L8;
            m1 r7 = TeamUpGameTabPresenter.k(this.a);
            String r2 = this.a.s().getChannel().e();
            Intrinsics.checkNotNullExpressionValue(r2, "mMvpContext.channel.channelId");
            if (r5 != null) goto L7;
            r5 = "";
        L7:
            r7.yj(r2, r5, r6);
        L19:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.y5(this.a.s().getChannel().e(), r6);
            return;
        L8:
            m1 r8 = TeamUpGameTabPresenter.k(this.a);
            String r3 = this.a.s().getChannel().e();
            Intrinsics.checkNotNullExpressionValue(r3, "mMvpContext.channel.channelId");
            if (r8.Br(r3) == false) goto L15;
            TeamUpGameTabPresenter r9 = this.a;
            if (r5 != null) goto L13;
            r5 = "";
        L13:
            TeamUpGameTabPresenter.m(r9, r5, r6);
            return;
        L15:
            m1 r10 = TeamUpGameTabPresenter.k(this.a);
            String r11 = this.a.s().getChannel().e();
            Intrinsics.checkNotNullExpressionValue(r11, "mMvpContext.channel.channelId");
            if (r5 != null) goto L18;
            r5 = "";
        L18:
            r10.Bc(r11, r5, r6);
            goto L19
        }
    }

    public TeamUpGameTabPresenter(@NotNull ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mMvpContext");
        this.c = r2;
        this.d = new ArrayList();
        this.g = new ArrayList();
        this.h = k.b(TeamUpGameTabPresenter$teamUpService$2.INSTANCE);
        this.i = k.b(TeamUpGameTabPresenter$teamUpGamePresenter$2.INSTANCE);
        this.j = new TeamUpGameTabPresenter$callback$1(this);
        this.k = new e(this);
    }

    public static final /* synthetic */ void g(TeamUpGameTabPresenter r0, String r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ boolean h(TeamUpGameTabPresenter r0) {
        return r0.f;
    }

    public static final /* synthetic */ ITeamUpGameProfileService.e i(TeamUpGameTabPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ ITeamUpGameProfileService j(TeamUpGameTabPresenter r0) {
        return r0.t();
    }

    public static final /* synthetic */ m1 k(TeamUpGameTabPresenter r0) {
        return r0.u();
    }

    public static final /* synthetic */ void l(TeamUpGameTabPresenter r0, List r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void m(TeamUpGameTabPresenter r0, String r1, String r2) {
        r0.y(r1, r2);
    }

    public static final /* synthetic */ void n(TeamUpGameTabPresenter r0) {
        r0.z();
    }

    private final void o(String r2) {
        p(r2, new a(r2, this));
    }

    private final void p(String r4, com.yy.appbase.callback.b<Boolean> r5) {
        m.l("TeamUpMatchPresenter", "fetchMatchConfigByGid", new Object[0]);
        if (r4 == null) goto L6;
        u().WI(r4, new b(this, r4, r5));
        return;
    }

    private final void q() {
        c0 r0 = this.c.getServiceManager();
        if (r0 == null) goto L5;
        i r1 = (i) r0.U(i.class);
    L6:
        if (r1 == null) goto L8;
        boolean r2 = r1.hasLoadInRoomGameList();
    L9:
        if (r2 == false) goto L15;
        if (r1 == null) goto L14;
        List<GameInfo> r3 = r1.getCreateRoomOuterGameList();
        if (r3 == null) goto L14;
        this.d = r3;
    L14:
        z();
        return;
    L15:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new c(r1, this));
        return;
    L8:
        r2 = false;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final ITeamUpGameProfileService t() {
        return (ITeamUpGameProfileService) this.i.getValue();
    }

    private final m1 u() {
        return (m1) this.h.getValue();
    }

    private final void y(String r8, String r9) {
        this.c.getDialogLinkManager().a();
        f0 r0 = new f0(x0.k(R.string.tip_has_create_teamup_card), x0.k(R.string.minor_dialog_ok), x0.k(R.string.cancel), true, new d(this, r8, r9));
        this.c.getDialogLinkManager().x(r0);
    }

    private final void z() {
        this.g.clear();
        Iterator<GameInfo> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        GameInfo r1 = r0.next();
        ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> r2 = this.g;
        String r5 = r1.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r5, "info.iconUrl");
        String r7 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r7, "info.gid");
        String r8 = r1.getGname();
        Intrinsics.checkNotNullExpressionValue(r8, "info.gname");
        String r9 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r9, "info.gid");
        r2.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a(2, r5, R.drawable.bg_b3ffffff_8dp, r7, r8, r9, r1.popupsProportion()));
        goto L4
    L6:
        TeamUpGamePanel r3 = this.e;
        if (r3 == null) goto L11;
        r3.s3(this.g);
        return;
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
    }

    @Nullable
    public View r() {
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.c;
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getContext();
        if (r1 == null) goto L7;
        TeamUpGamePanel r2 = new TeamUpGamePanel(r1, this.j);
    L8:
        this.e = r2;
        q();
        return this.e;
    L7:
        r2 = null;
        goto L8
    }

    @NotNull
    public final ChannelPageContext<com.yy.hiyo.channel.cbase.c> s() {
        return this.c;
    }

    public final void v() {
        this.g.clear();
    }

    public final void w(boolean r3, boolean r4) {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.B5(this.c.getChannel().e(), r3, r4);
    }

    public final void x(boolean r1) {
        this.f = r1;
    }
}
