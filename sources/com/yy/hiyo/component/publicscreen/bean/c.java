package com.yy.hiyo.component.publicscreen.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    private final j a;

    @NotNull
    private final String b;

    @NotNull
    private final List<com.yy.hiyo.component.publicscreen.bean.a> c;

    @NotNull
    private final LinkedList<BaseImMsg> d;

    @NotNull
    private final v0.b e;

    @NotNull
    private final t f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CallbackType.values().length];
            r0[CallbackType.MsgStatuChanged.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[CallbackType.DeleteMsg.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[CallbackType.ReceiveMsg.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[CallbackType.MsgReplaced.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[CallbackType.LocalMsg.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class b implements t {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable y r11) {
            boolean r1 = false;
            if (r11 != null) goto L5;
        L7:
            if (r1 == false) goto L12;
            Object r12 = r11.b;
            if ((r12 instanceof com.yy.hiyo.wallet.base.revenue.gift.param.a) == false) goto L13;
            com.yy.hiyo.wallet.base.revenue.gift.param.a r4 = (com.yy.hiyo.wallet.base.revenue.gift.param.a) r12;
            BaseImMsg r13 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().C(c.c(this.a).e(), r4, c.c(this.a).T2().g6().getSeatIndex(r4.j()), c.c(this.a).T2().g6().getSeatIndex(r4.i()), c.c(this.a).t3().H1(r4.j()), false, false);
            r13.setMsgState(1);
            c.b(this.a).add(new com.yy.hiyo.component.publicscreen.bean.a(CallbackType.LocalMsg, r.e(r13)));
            c.a(this.a);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            if (r11.a != a0.p0) goto L7;
            r1 = true;
            goto L7
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.bean.c$c, reason: collision with other inner class name */
    public static final class C1783c implements v0.b {
        final /* synthetic */ c a;

        C1783c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
            w0.f(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void He(@Nullable BaseImMsg r6, @Nullable BaseImMsg r7, int r8) {
            c.b(this.a).add(new com.yy.hiyo.component.publicscreen.bean.a(CallbackType.MsgReplaced, r.p(new Object[]{r6, r7, Integer.valueOf(r8)})));
            c.a(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void S(boolean r1) {
            w0.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
            return w0.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void W(@NotNull BaseImMsg r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "baseImMsg");
            c.b(this.a).add(new com.yy.hiyo.component.publicscreen.bean.a(CallbackType.MsgStatuChanged, r.p(new Object[]{r6, Integer.valueOf(r7)})));
            c.a(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void af(String r1, long r2) {
            w0.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void lg(@NotNull String r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MSGID);
            c.b(this.a).add(new com.yy.hiyo.component.publicscreen.bean.a(CallbackType.DeleteMsg, r.p(new String[]{r6, r7})));
            c.a(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean y(int r1) {
            return w0.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void ye(@NotNull BaseImMsg r4) {
            Intrinsics.checkNotNullParameter(r4, "section");
            c.b(this.a).add(new com.yy.hiyo.component.publicscreen.bean.a(CallbackType.ReceiveMsg, r.e(r4)));
            c.a(this.a);
        }
    }

    public c(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        this.a = r3;
        this.b = "PublicScreenWatcher";
        this.c = new ArrayList();
        this.d = new LinkedList();
        C1783c r0 = new C1783c(this);
        this.e = r0;
        b r1 = new b(this);
        this.f = r1;
        r3.u3().n0(r0);
        z.i().p(a0.p0, r1);
    }

    public static final /* synthetic */ void a(c r0) {
        r0.d();
    }

    public static final /* synthetic */ List b(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ j c(c r0) {
        return r0.a;
    }

    private final void d() {
        if (this.c.size() <= ec.c.h()) goto L6;
        this.c.remove(0);
        return;
    }

    public final void e() {
        this.a.u3().Fc(this.e);
        z.i().t(a0.p0, this.f);
        this.c.clear();
        this.d.clear();
    }

    @NotNull
    public final LinkedList<BaseImMsg> f() {
        return this.d;
    }

    public final void g(@NotNull v0.b r10, @NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.j r11) {
        Intrinsics.checkNotNullParameter(r10, "realListener");
        Intrinsics.checkNotNullParameter(r11, "publicScreenPresenter");
        this.a.u3().Fc(this.e);
        z.i().t(a0.p0, this.f);
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.component.publicscreen.bean.a r1 = (com.yy.hiyo.component.publicscreen.bean.a) r0.next();
        CallbackType r2 = r1.b();
        int r3 = a.a[r2.ordinal()];
        if (r3 != 1) goto L8;
        Object r4 = r1.a().get(0);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.publicscreen.BaseImMsg");
        Object r5 = r1.a().get(1);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        r10.W((BaseImMsg) r4, ((Integer) r5).intValue());
        goto L4
    L8:
        if (r3 != 2) goto L10;
        Object r6 = r1.a().get(0);
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        Object r7 = r1.a().get(1);
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");
        r10.lg((String) r6, (String) r7);
        goto L4
    L10:
        if (r3 != 3) goto L12;
        Object r8 = r1.a().get(0);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.publicscreen.BaseImMsg");
        r10.ye((BaseImMsg) r8);
        goto L4
    L12:
        if (r3 != 4) goto L14;
        BaseImMsg r9 = (BaseImMsg) r1.a().get(0);
        BaseImMsg r12 = (BaseImMsg) r1.a().get(1);
        Object r13 = r1.a().get(2);
        Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.Int");
        r10.He(r9, r12, ((Integer) r13).intValue());
        goto L4
    L14:
        if (r3 != 5) goto L4;
        Object r14 = r1.a().get(0);
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.hiyo.channel.publicscreen.BaseImMsg");
        r11.Xa((BaseImMsg) r14);
        goto L4
    L21:
        this.c.clear();
    }

    public final void h(@NotNull List<? extends BaseImMsg> r2) {
        Intrinsics.checkNotNullParameter(r2, "currMsgList");
        this.d.clear();
        this.d.addAll(r2);
    }
}
