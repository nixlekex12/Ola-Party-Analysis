package com.yy.hiyo.channel.plugins.teamup.profile;

import android.content.Context;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h;
import com.yy.appbase.service.h0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.plugins.teamup.profile.view.d;
import com.yy.hiyo.channel.plugins.teamup.profile.view.m0;
import com.yy.hiyo.channel.plugins.teamup.profile.view.q;
import com.yy.hiyo.channel.plugins.teamup.profile.view.w;
import com.yy.webservice.WebEnvSettings;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpGamePresenter implements ITeamUpGameProfileService {

    @Nullable
    private q a;

    @Nullable
    private d b;
    private final Context c;

    @NotNull
    private final j d;

    @Nullable
    private w e;

    @Nullable
    private m0 f;

    public static final class a implements ITeamUpGameProfileService.c {
        final /* synthetic */ TeamUpGamePresenter a;
        final /* synthetic */ ITeamUpGameProfileService.c b;

        a(TeamUpGamePresenter r1, ITeamUpGameProfileService.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            ITeamUpGameProfileService.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void onHide() {
            TeamUpGamePresenter.h(this.a, null);
        }
    }

    public static final class b implements ITeamUpGameProfileService.b {
        final /* synthetic */ ITeamUpGameProfileService.b a;
        final /* synthetic */ ITeamUpGameProfileService.OpenTeamUpSource b;
        final /* synthetic */ TeamUpGamePresenter c;

        b(ITeamUpGameProfileService.b r1, ITeamUpGameProfileService.OpenTeamUpSource r2, TeamUpGamePresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void S1() {
            ITeamUpGameProfileService.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.S1();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void T1(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "currentGid");
            h0 r0 = (h0) ServiceManagerProxy.getService(h0.class);
            WebEnvSettings r1 = new WebEnvSettings();
            ITeamUpGameProfileService.OpenTeamUpSource r2 = this.b;
            boolean r3 = true;
            r1.hideTitleBar = true;
            r1.hideMinimizedRoomPanel = true;
            Boolean r4 = Boolean.FALSE;
            Long r5 = Long.valueOf(com.yy.appbase.account.b.n());
            if (r2 == ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_MASTER_LIST_EDIT_PROFILE) goto L6;
            r3 = false;
        L6:
            r1.url = UriProvider.n1(r8, r4, r5, r3);
            r0.loadUrl(r1);
            ITeamUpGameProfileService.b r6 = this.a;
            if (r6 == null) goto L10;
            r6.T1(r8);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void U1(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "currentGid");
            ((m1) ServiceManagerProxy.getService(m1.class)).Cy(r2);
            ITeamUpGameProfileService.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.U1(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void V1(@Nullable String r2) {
            ITeamUpGameProfileService.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.V1(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void onHide() {
            ITeamUpGameProfileService.b r0 = this.a;
            if (r0 == null) goto L5;
            r0.onHide();
        L5:
            TeamUpGamePresenter.g(this.c, null);
        }
    }

    public TeamUpGamePresenter() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        this.c = ((h) r0.U(h.class)).mN().getContext();
        this.d = k.b(new TeamUpGamePresenter$mDialogLinkManager$2(this));
    }

    public static final /* synthetic */ Context e(TeamUpGamePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h f(TeamUpGamePresenter r0) {
        return r0.i();
    }

    public static final /* synthetic */ void g(TeamUpGamePresenter r0, d r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void h(TeamUpGamePresenter r0, q r1) {
        r0.a = r1;
    }

    private final com.yy.framework.core.ui.dialog.frame.h i() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService
    public void a(@Nullable ITeamUpGameProfileService.e r4, boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        if (this.f != null) goto L5;
        Context r1 = this.c;
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.f = new m0(r1, r5);
    L5:
        i().a();
        i().x(this.f);
        m0 r0 = this.f;
        if (r0 == null) goto L9;
        r0.X(r6, r5, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService
    public void b(@Nullable String r7, @NotNull ITeamUpGameProfileService.OpenTeamUpSource r8, @Nullable ITeamUpGameProfileService.b r9, @Nullable ITeamUpGameProfileService.c r10) {
        Intrinsics.checkNotNullParameter(r8, "type");
        if (this.b != null) goto L9;
        c0 r11 = ServiceManagerProxy.d();
        Intrinsics.e(r11);
        AbstractWindow r12 = ((h) r11.U(h.class)).mN().k2().f();
        if ((r12 instanceof DefaultWindow) == false) goto L7;
        DefaultWindow r13 = (DefaultWindow) r12;
    L8:
        Context r2 = this.c;
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        this.b = new d(r7, r2, r13, r8, new b(r9, r8, this));
        goto L9
    L7:
        r13 = null;
    L9:
        d r14 = this.b;
        if (r14 == null) goto L13;
        r14.P3();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService
    public void c(@Nullable String r3, @NotNull String r4, boolean r5, @NotNull ITeamUpGameProfileService.OpenTeamUpSource r6, @Nullable ITeamUpGameProfileService.c r7) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Intrinsics.checkNotNullParameter(r6, "type");
        if (this.a != null) goto L5;
        this.a = new q(r3, new a(this, r7), r6);
    L5:
        i().a();
        i().x(this.a);
        q r8 = this.a;
        if (r8 == null) goto L9;
        r8.C(r4, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService
    public void d(@NotNull final Function0<Unit> r3, @NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "btnClickListener");
        Intrinsics.checkNotNullParameter(r4, "cancelListener");
        if (this.e != null) goto L5;
        w r0 = new w(1);
        r0.s(new TeamUpGamePresenter$showGameCardFillGuideDialog$1$1(r3, this));
        r0.t(new TeamUpGamePresenter$showGameCardFillGuideDialog$1$2(r4));
        this.e = r0;
    L5:
        i().a();
        i().x(this.e);
    }
}
