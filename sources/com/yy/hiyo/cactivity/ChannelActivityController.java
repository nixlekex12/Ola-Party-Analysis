package com.yy.hiyo.cactivity;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.cactivity.create.ActivityCreateWindow;
import com.yy.hiyo.cactivity.create.d0;
import com.yy.hiyo.cactivity.edit.ActivityEditWindow;
import com.yy.hiyo.cactivity.hall.ActivityHallWindow;
import com.yy.hiyo.cactivity.list.ActivityListWindow;
import com.yy.hiyo.cactivity.mine.ActivityMineWindow;
import com.yy.hiyo.cactivity.setting.ActivitySettingWindow;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetPermitRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelActivityController extends com.yy.framework.core.k implements d0 {

    @Nullable
    private ActivityCreateWindow a;

    @Nullable
    private ActivityEditWindow b;

    @Nullable
    private ActivityListWindow c;

    @Nullable
    private ActivityHallWindow d;

    @Nullable
    private ActivityMineWindow f;

    @Nullable
    private ActivitySettingWindow g;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.cactivity.ChannelActivityController$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1180a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1180a(Function1 r1) {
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

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.cactivity.base.service.d.class, new C1180a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class b extends com.yy.appbase.callback.a<GetPermitRes> {
        final /* synthetic */ com.yy.hiyo.cactivity.base.service.e a;
        final /* synthetic */ ChannelActivityController b;
        final /* synthetic */ com.yy.hiyo.cactivity.base.param.a c;

        b(com.yy.hiyo.cactivity.base.service.e r1, ChannelActivityController r2, com.yy.hiyo.cactivity.base.param.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((GetPermitRes) r1, r2);
        }

        public void a(@NotNull GetPermitRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, "res");
            Intrinsics.checkNotNullParameter(r5, "ext");
            String r6 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "res.cid");
            if (r6.length() <= 0) goto L5;
            boolean r7 = true;
        L6:
            if (r7 == false) goto L9;
            com.yy.hiyo.cactivity.base.service.e r8 = this.a;
            ChannelActivityController r1 = this.b;
            com.yy.hiyo.cactivity.base.param.a r2 = this.c;
            String r9 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r9, "res.cid");
            ChannelActivityController.yO(r8, r1, r2, r9);
            return;
        L9:
            return;
        L5:
            r7 = false;
            goto L6
        }
    }

    public ChannelActivityController(@Nullable m r1) {
        super(r1);
    }

    public static final /* synthetic */ void AO(ChannelActivityController r0, ActivityEditWindow r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void BO(ChannelActivityController r0, ActivityListWindow r1) {
        r0.c = r1;
    }

    private static final void CO(com.yy.hiyo.cactivity.base.service.e r1, final ChannelActivityController r2, final com.yy.hiyo.cactivity.base.param.a r3, String r4) {
        r1.c(r4, new ChannelActivityController$handleMessage$jumpToCreate$1(r2, r3));
    }

    public static final /* synthetic */ ActivityCreateWindow tO(ChannelActivityController r0) {
        return r0.a;
    }

    public static final /* synthetic */ ActivityEditWindow uO(ChannelActivityController r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context vO(ChannelActivityController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f wO(ChannelActivityController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ ActivityListWindow xO(ChannelActivityController r0) {
        return r0.c;
    }

    public static final /* synthetic */ void yO(com.yy.hiyo.cactivity.base.service.e r0, ChannelActivityController r1, com.yy.hiyo.cactivity.base.param.a r2, String r3) {
        CO(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void zO(ChannelActivityController r0, ActivityCreateWindow r1) {
        r0.a = r1;
    }

    @Override // com.yy.hiyo.cactivity.create.d0
    public void Le(boolean r3) {
        ActivityEditWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(r3, r0);
        return;
    }

    @Override // com.yy.hiyo.cactivity.create.d0
    public void Uf() {
        ActivityCreateWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        int r1 = r5.what;
        if (r1 != com.yy.appbase.a.b.a) goto L9;
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.cactivity.base.param.CreateParam");
        com.yy.hiyo.cactivity.base.param.a r7 = (com.yy.hiyo.cactivity.base.param.a) r6;
        com.yy.hiyo.cactivity.base.service.e r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q();
        if (r7.c() != 1) goto L7;
        r0.b(new b(r0, this, r7));
        return;
    L7:
        CO(r0, this, r7, r7.a());
        return;
    L9:
        if (r1 != com.yy.appbase.a.b.b) goto L12;
        Object r8 = r5.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.cactivity.base.param.OpenListParam");
        final com.yy.hiyo.cactivity.base.param.d r9 = (com.yy.hiyo.cactivity.base.param.d) r8;
        ServiceManagerProxy.b(new a(new AnonymousClass2(r9, this)));
        return;
    L12:
        if (r1 != com.yy.appbase.a.b.c) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L28;
        Object r10 = r5.obj;
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.cactivity.base.param.OpenHallParam");
        com.yy.hiyo.cactivity.base.param.c r11 = (com.yy.hiyo.cactivity.base.param.c) r10;
        if (this.d != null) goto L23;
        this.d = new ActivityHallWindow(r11, this.mContext, this);
    L23:
        if (r11.a() == null) goto L25;
        this.mWindowMgr.i(this.d, r11.a());
        return;
    L25:
        com.yy.framework.core.ui.f r12 = this.mWindowMgr;
        AbstractWindow r3 = this.d;
    L26:
        r12.r(r3, true);
        return;
    L28:
        if (r1 != com.yy.appbase.a.b.d) goto L31;
        Object r13 = r5.obj;
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.cactivity.base.param.EditParam");
        final com.yy.hiyo.cactivity.base.param.b r14 = (com.yy.hiyo.cactivity.base.param.b) r13;
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().c(r14.b(), new AnonymousClass3(this, r14));
        return;
    L31:
        if (r1 != com.yy.appbase.a.b.e) goto L37;
        Object r15 = r5.obj;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.cactivity.base.param.OpenMineParam");
        com.yy.hiyo.cactivity.base.param.e r16 = (com.yy.hiyo.cactivity.base.param.e) r15;
        if (this.f != null) goto L35;
        this.f = new ActivityMineWindow(r16, this.mContext, this);
    L35:
        r12 = this.mWindowMgr;
        r3 = this.f;
        goto L26
    L37:
        if (r1 == com.yy.appbase.a.b.f) goto L39;
        return;
    L39:
        if (this.g != null) goto L41;
        this.g = new ActivitySettingWindow(this.mContext, this);
    L41:
        r12 = this.mWindowMgr;
        r3 = this.g;
        goto L26
    L15:
        if (r1 == com.yy.appbase.a.b.g) goto L13;
        r2 = false;
        goto L18
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        ActivityEditWindow r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.Y6());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        return true;
    L11:
        return super.onWindowBackKeyEvent();
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (Intrinsics.c(r3, this.a) == false) goto L6;
        this.a = null;
        return;
    L6:
        if (Intrinsics.c(r3, this.c) == false) goto L9;
        this.c = null;
        return;
    L9:
        if (Intrinsics.c(r3, this.d) == false) goto L12;
        this.d = null;
        return;
    L12:
        if (Intrinsics.c(r3, this.b) == false) goto L15;
        this.b = null;
        return;
    L15:
        if (Intrinsics.c(r3, this.f) == false) goto L18;
        this.f = null;
        return;
    L18:
        if (Intrinsics.c(r3, this.g) == false) goto L26;
        this.g = null;
        return;
    }

    @Override // com.yy.hiyo.cactivity.create.d0
    public void qh() {
        ActivityListWindow r0 = this.c;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    }
}
