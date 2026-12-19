package com.yy.hiyo.teamup.list;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.teamup.dialog.TeamUpRoomQuickJoinAndCreateDialog;
import com.yy.hiyo.teamup.list.bean.Game;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpListController extends com.yy.framework.core.k implements e {

    @NotNull
    public static final a c = null;

    @Nullable
    private TeamUpListWindow a;
    private boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newchannellist.h.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        c = new a(null);
    }

    public TeamUpListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.yy.hiyo.teamup.list.bean.Game] */
    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        int r0 = r5.what;
        if (r0 != com.yy.appbase.a.r.a) goto L9;
        String r6 = r5.getData().getString("defaultSelectGame", "");
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        if (TextUtils.isEmpty(r6) == true) goto L7;
        Intrinsics.checkNotNullExpressionValue(r6, "gid");
        r1.element = new Game(r6, "");
    L7:
        ServiceManagerProxy.b(new b(new AnonymousClass1(r1)));
        return;
    L9:
        if (r0 != com.yy.appbase.a.r.f) goto L12;
        com.yy.framework.core.ui.dialog.frame.h r2 = getDialogLinkManager();
        Object r7 = r5.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.teamup.list.config.TeamUpRoomMatchingOptimizationStrategyDialogFrom");
        r2.x(new com.yy.hiyo.teamup.dialog.i((com.yy.hiyo.teamup.list.config.a) r7));
        return;
    L12:
        if (r0 != com.yy.appbase.a.r.g) goto L17;
        getDialogLinkManager().x(new TeamUpRoomQuickJoinAndCreateDialog());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        super.notify(r4);
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L14;
        TeamUpListWindow r6 = this.a;
        if (r6 == null) goto L12;
        TeamUpListWindow.Nc(r6, false, 1, null);
    L12:
        z.i().t(com.yy.appbase.notify.a.H, this);
        return;
    L14:
        return;
    L5:
        if (com.yy.appbase.notify.a.H != r4.a) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.hiyo.teamup.list.e
    public void onBack() {
        TeamUpListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
    L6:
        if (this.b == false) goto L9;
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, null, 3, null);
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        TeamUpListWindow r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0.Vc();
    L6:
        return false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.a = null;
        getDialogLinkManager().g();
        z.i().t(com.yy.appbase.notify.a.H, this);
    }
}
