package com.yy.hiyo.amongus;

import android.net.Uri;
import android.os.Message;
import androidx.lifecycle.LiveData;
import biz.CInfo;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PageType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends r {

    @NotNull
    public static final a f = null;

    @Nullable
    private AmongUsWindow b;

    @NotNull
    private final Runnable c;

    @NotNull
    private final Runnable d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        private boolean a;

        @NotNull
        private String b;

        public b() {
            this.b = "4";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }

        public final void c(boolean r1) {
            this.a = r1;
        }

        public final void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        @NotNull
        public String toString() {
            return "isDeepLink" + this.a + " showSource" + this.b;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.amongus.c$c, reason: collision with other inner class name */
    public static final class C1030c implements com.yy.appbase.callback.b<CInfo> {
        C1030c() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CInfo r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("AmongUsController", "createMyChannel match fail", new Object[0]);
            ToastUtils.m(com.yy.base.g.b, R.string.among_us_user_create_fail, 0);
        }

        public void a(@NotNull CInfo r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
        }
    }

    public static final class d implements com.yy.hiyo.amongus.base.e {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0, String r1, Boolean r2) {
            b(r0, r1, r2);
        }

        private static final void b(c r2, String r3, Boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$channelId");
            if (com.yy.appbase.extension.a.a(r4) == false) goto L6;
            com.yy.base.logger.m.l("AmongUsController", "enter room wait play finish", new Object[0]);
            c.zO(r2, r3);
            u.X(c.CO(r2), 1500);
            return;
        }

        @Override // com.yy.hiyo.amongus.base.e
        public void onFailed(int r2, @Nullable String r3) {
            AmongUsWindow r4 = c.AO(this.a);
            if (r4 == null) goto L5;
            r4.setMatching(false);
        L5:
            com.yy.base.logger.m.d("AmongUsController", "random match fail", new Object[0]);
            ToastUtils.l(c.BO(this.a).getContext(), R.string.among_us_room_match_fail);
        }

        @Override // com.yy.hiyo.amongus.base.e
        public void onSuccess(@NotNull final String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
            AmongUsWindow r0 = c.AO(this.a);
            if (r0 == null) goto L7;
            LiveData<Boolean> r1 = r0.Oc();
            if (r1 == null) goto L7;
            boolean r2 = Intrinsics.c(r1.f(), Boolean.TRUE);
        L8:
            if (r2 == false) goto L10;
            com.yy.base.logger.m.l("AmongUsController", "enter room has play finish", new Object[0]);
            c.zO(this.a, r5);
            u.X(c.CO(this.a), 1500);
            return;
        L10:
            AmongUsWindow r3 = c.AO(this.a);
            if (r3 == null) goto L17;
            LiveData<Boolean> r4 = r3.Oc();
            if (r4 == null) goto L18;
            com.yy.hiyo.mvp.base.i r6 = c.BO(this.a).G2();
            final c r7 = this.a;
            r4.j(r6, new com.yy.hiyo.amongus.d(r7, r5));
            return;
        L18:
            return;
        L17:
            return;
        L7:
            r2 = false;
            goto L8
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.c = new com.yy.hiyo.amongus.a(this);
        this.d = new com.yy.hiyo.amongus.b(this);
    }

    public static final /* synthetic */ AmongUsWindow AO(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h BO(c r0) {
        return r0.vO();
    }

    public static final /* synthetic */ Runnable CO(c r0) {
        return r0.d;
    }

    private final void DO(Uri r3) {
        y r0 = y.a(a0.e0);
        r0.b = r3;
        z.i().l(r0);
        String r4 = r3.getQueryParameter("gid");
        if (r4 != null) goto L5;
        r4 = "teamup";
    L5:
        y r1 = y.a(a0.f0);
        r1.b = r4;
        z.i().l(r1);
    }

    private static final void EO(c r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        AmongUsWindow r0 = r3.b;
        boolean r1 = true;
        if (r0 == null) goto L9;
        b r2 = r0.getParam();
        if (r2 == null) goto L9;
        if (r2.b() != true) goto L9;
    L10:
        if (r1 == false) goto L13;
        com.yy.base.logger.m.l("AmongUsController", "deeplink user auto startMatch", new Object[0]);
        com.yy.hiyo.amongus.base.b.a.e("2");
        r3.JO();
        return;
    L13:
        return;
    L9:
        r1 = false;
        goto L10
    }

    private final void HO(String r8) {
        EnterParam r9 = EnterParam.of(r8).Z(SourceEntry.SE_AMONGUS_ENTRY.getValue()).a0(new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "2", null, 4, null)).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9;
        v.r().v(r0);
    }

    private final boolean IO() {
        boolean r0 = d1.g("key_deep_link_show" + com.yy.appbase.account.b.n(), false);
        AmongUsWindow r2 = this.b;
        if (r2 == null) goto L7;
        b r3 = r2.getParam();
        if (r3 == null) goto L7;
        Boolean r4 = Boolean.valueOf(r3.b());
    L8:
        com.yy.base.logger.m.l("AmongUsController", "needAutoMatch hasShowed=" + r0 + " , deepLink = " + r4, new Object[0]);
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L13;
        if (r0 == true) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L7:
        r4 = null;
        goto L8
    }

    private static final void KO(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        AmongUsWindow r2 = r1.b;
        if (r2 == null) goto L6;
        r2.setMatching(false);
        return;
    }

    public static /* synthetic */ void xO(c r0) {
        EO(r0);
    }

    public static /* synthetic */ void yO(c r0) {
        KO(r0);
    }

    public static final /* synthetic */ void zO(c r0, String r1) {
        r0.HO(r1);
    }

    public final void FO() {
        com.yy.base.logger.m.l("AmongUsController", "cancelAutoMatchTask", new Object[0]);
        u.Z(this.c);
    }

    public final void GO() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.amongus.base.d r1 = (com.yy.hiyo.amongus.base.d) r0.U(com.yy.hiyo.amongus.base.d.class);
        if (r1 == null) goto L9;
        r1.Ce(new C1030c());
        return;
    L9:
        return;
    }

    public final void JO() {
        v.r().a(com.yy.framework.core.d.REAL_EXIT_CHANNEL);
        AmongUsWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.setMatching(true);
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        com.yy.hiyo.amongus.base.d r2 = (com.yy.hiyo.amongus.base.d) r1.U(com.yy.hiyo.amongus.base.d.class);
        if (r2 == null) goto L12;
        r2.Jg(new d(this));
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 == null) goto L5;
        Integer r0 = Integer.valueOf(r6.what);
    L6:
        int r1 = com.yy.framework.core.d.OPEN_AMONG_US_PAGE;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L20;
        b r2 = new b();
        Object r7 = r6.obj;
        if ((r7 instanceof Uri) == false) goto L17;
        Intrinsics.f(r7, "null cannot be cast to non-null type android.net.Uri");
        Uri r8 = (Uri) r7;
        r2.c(DeepLinkService.a.w(r8));
        String r3 = r8.getQueryParameter("source");
        if (r3 != null) goto L16;
        r3 = "4";
    L16:
        r2.d(r3);
        com.yy.base.logger.m.l("AmongUsController", "open among us from uri isDeepLink" + r2.b() + " showSource" + r2.a(), new Object[0]);
        DO(r8);
    L18:
        com.yy.hiyo.mvp.base.h r4 = vO();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext");
        AmongUsWindow r9 = new AmongUsWindow(r4, this, r2);
        this.b = r9;
        this.mWindowMgr.r(r9, true);
        com.yy.hiyo.amongus.base.b.a.a("gang_up_match_show", r2.a());
        return;
    L17:
        com.yy.base.logger.m.l("AmongUsController", "open among us from common msg", new Object[0]);
        goto L18
    L20:
        return;
    L5:
        r0 = null;
        goto L6
    }

    public final void onBack() {
        FO();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.appbase.service.home.a r1 = (com.yy.appbase.service.home.a) r0.U(com.yy.appbase.service.home.a.class);
        if (r1 == null) goto L7;
        PageType r2 = r1.Ta();
    L9:
        if (r2 != PageType.PLAY) goto L12;
        com.yy.hiyo.amongus.base.c.b(true);
        return;
    L12:
        return;
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r3) {
        super.onWindowAttach(r3);
        com.yy.base.logger.m.l("AmongUsController", "onWindowAttach", new Object[0]);
        if (IO() == false) goto L5;
        u.Y(this.c);
        u.X(this.c, 5000);
    L5:
        d1.u("key_deep_link_show" + com.yy.appbase.account.b.n(), true);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        com.yy.base.logger.m.l("AmongUsController", "onWindowDetach", new Object[0]);
        FO();
        u.Z(this.d);
        if (Intrinsics.c(this.b, r4) == false) goto L6;
        this.b = null;
        return;
    }
}
