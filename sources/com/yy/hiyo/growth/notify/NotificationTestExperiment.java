package com.yy.hiyo.growth.notify;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r0;
import com.yy.base.utils.x0;
import com.yy.framework.core.e;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NotificationTestExperiment extends AbsExperiment {

    @NotNull
    public static final a o = null;

    @Nullable
    private com.yy.hiyo.growth.notify.a l;
    private int m;

    @Nullable
    private Boolean n;

    @GrowthExperimentCreator
    public static final class NotificationTestExperimentCreator extends com.yy.appbase.growth.d {
        public NotificationTestExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new NotificationTestExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return false;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NotificationTestExperiment a;

        public b(NotificationTestExperiment r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.i() == true) goto L5;
            return;
        L5:
            if (NotificationTestExperiment.S(this.a) == false) goto L7;
            NotificationTestExperiment.V(this.a, new com.yy.hiyo.growth.notify.a(this.a));
        L7:
            m.l("notificationTestExp", "should show notify " + NotificationTestExperiment.U(this.a), new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.appbase.account.a.a().getString("SP_NOTIFY_TEST", "");
            if (TextUtils.isEmpty(r0) == true) goto L5;
            List r1 = com.yy.base.utils.json.a.i(r0, NotifyTestData.class);
        L6:
            r1.add(new NotifyTestData(System.currentTimeMillis()));
            com.yy.appbase.account.a.a().putString("SP_NOTIFY_TEST", com.yy.base.utils.json.a.o(r1));
            return;
        L5:
            r1 = new ArrayList();
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ NotificationTestExperiment a;

        public d(NotificationTestExperiment r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.growth.notify.a r0 = NotificationTestExperiment.T(this.a);
            if (r0 == null) goto L6;
            r0.k();
            return;
        }
    }

    static {
        o = new a(null);
    }

    public NotificationTestExperiment() {
        m("notificationTestExp");
        L();
        a(com.yy.appbase.abtest.newab.d.W);
    }

    public static final /* synthetic */ boolean S(NotificationTestExperiment r0) {
        return r0.W();
    }

    public static final /* synthetic */ com.yy.hiyo.growth.notify.a T(NotificationTestExperiment r0) {
        return r0.l;
    }

    public static final /* synthetic */ Boolean U(NotificationTestExperiment r0) {
        return r0.n;
    }

    public static final /* synthetic */ void V(NotificationTestExperiment r0, com.yy.hiyo.growth.notify.a r1) {
        r0.l = r1;
    }

    private final boolean W() {
        Boolean r0 = this.n;
        Boolean r1 = Boolean.FALSE;
        boolean r2 = false;
        if (Intrinsics.c(r0, r1) == false) goto L6;
        return false;
    L6:
        if (r0.a(q()) == false) goto L9;
        this.n = r1;
        return false;
    L9:
        List r3 = com.yy.base.utils.json.a.i(com.yy.appbase.account.a.a().getString("SP_NOTIFY_TEST", ""), NotifyTestData.class);
        if (r3.size() != 0) goto L13;
        r1 = Boolean.TRUE;
    L32:
        this.n = r1;
        if (r1 != null) goto L35;
        return true;
    L35:
        return r1.booleanValue();
    L13:
        if (r3.size() >= 6) goto L32;
        long r5 = System.currentTimeMillis();
        Intrinsics.checkNotNullExpressionValue(r3, "list");
        if ((r5 - ((NotifyTestData) r.t0(r3)).getNotifyTime()) >= 86400000) goto L19;
    L31:
        r1 = Boolean.valueOf(r2);
        goto L32
    L19:
        if (r3.size() >= 2) goto L21;
    L30:
        r2 = true;
        goto L31
    L21:
        if ((r5 - ((NotifyTestData) r.t0(r3)).getNotifyTime()) <= 86400000) goto L23;
        boolean r4 = true;
    L25:
        if ((r5 - ((NotifyTestData) r3.get(r.o(r3) - 1)).getNotifyTime()) <= 345600000) goto L27;
        boolean r6 = true;
    L28:
        if (r4 == false) goto L31;
        if (r6 == false) goto L31;
    L27:
        r6 = false;
        goto L28
    L23:
        r4 = false;
        goto L25
    }

    private final void X(int r1) {
        this.m = r1;
    }

    private final void Z() {
        PushPermissionTipManager.h(PushPermissionTipManager.Source.IM, null, 2, null);
    }

    private final void a0() {
        if (r0.a(q()) == false) goto L6;
        this.n = Boolean.FALSE;
        this.l = null;
        return;
    L6:
        if (Intrinsics.c(this.n, Boolean.TRUE) == false) goto L10;
        this.n = Boolean.FALSE;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this), 0, r2.a());
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r0 = r4.what;
        if (r0 != com.yy.hiyo.im.m.z) goto L8;
        Object r5 = r4.obj;
        if ((r5 instanceof Integer) == false) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        X(((Integer) r5).intValue());
        return;
    L13:
        return;
    L8:
        if (r0 == l.C) goto L10;
        return;
    L10:
        if (this.n != null) goto L16;
        com.yy.weight.extensions.a.C2724a r6 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r6.a());
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what == com.yy.hiyo.im.m.A) goto L5;
        return null;
    L5:
        if (i() == true) goto L7;
        return null;
    L7:
        return x0.k(R.string.growth_notify_guide_im_float);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (i() == false) goto L20;
        int r0 = r3.a;
        if (r0 != com.yy.appbase.notify.a.u) goto L10;
        com.yy.hiyo.growth.notify.a r4 = this.l;
        if (r4 == null) goto L21;
        r4.d(q());
        return;
    L21:
        return;
    L10:
        if (r0 != e.r) goto L13;
        this.l = null;
        this.n = null;
        return;
    L13:
        if (Intrinsics.c(this.n, Boolean.FALSE) == true) goto L24;
        Object r5 = r3.b;
        if ((r5 instanceof List) == false) goto L25;
        com.yy.hiyo.growth.notify.a r1 = this.l;
        if (r1 == null) goto L26;
        r1.h((List) r5);
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        if (z() == false) goto L6;
        a0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (i() == true) goto L8;
        if (y() == false) goto L8;
        Z();
        return;
    L8:
        if (Intrinsics.c(r1, "MessagePage") == false) goto L19;
        if (Intrinsics.c(r2, "HomePageNew") == false) goto L19;
        if (this.m <= 0) goto L19;
        if (i() == false) goto L25;
        com.yy.hiyo.growth.notify.a r5 = this.l;
        if (r5 == null) goto L22;
        r5.g();
    L22:
        a0();
        return;
    L25:
        return;
    L19:
        if (Intrinsics.c(r2, "HomePageNew") == true) goto L21;
        return;
    L21:
        if (r4 == PageType.PLAY) goto L22;
    }

    public final void Y() {
        this.n = Boolean.FALSE;
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(), 0, r0.a());
    }

    @Override // com.yy.appbase.growth.e
    public boolean i() {
        boolean r0 = super.i();
        m.l("notificationTestExp", "IS MATCH B :" + r0, new Object[0]);
        return r0;
    }
}
