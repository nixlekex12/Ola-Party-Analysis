package com.yy.hiyo.channel.component.secret;

import android.view.Window;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SecretWinPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    public static final a n = null;
    private boolean h;
    private boolean i;
    private boolean j;

    @NotNull
    private final e k;

    @NotNull
    private final j.a<q> l;

    @NotNull
    private final y.g m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ SecretWinPresenter a;

        b(SecretWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            Object r5 = kotlin.collections.j.H(r4);
            if ((r5 instanceof Boolean) == false) goto L6;
            SecretWinPresenter.pf(this.a, ((Boolean) r5).booleanValue());
        L6:
            if (this.a.isDestroyed() == false) goto L8;
            return;
        L8:
            SecretWinPresenter.uf(this.a, false, 1, null);
        }

        public void a(@Nullable Map<Long, Boolean> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 == null) goto L10;
            LinkedHashMap r1 = new LinkedHashMap();
            Iterator<Map.Entry<Long, Boolean>> r7 = r5.entrySet().iterator();
        L6:
            if (r7.hasNext() == false) goto L11;
            Map.Entry<Long, Boolean> r2 = r7.next();
            if (r2.getValue().booleanValue() == false) goto L6;
            r1.put(r2.getKey(), r2.getValue());
        L11:
            SecretWinPresenter r8 = this.a;
            if (r1 != null) goto L14;
        L17:
            boolean r3 = true;
        L18:
            SecretWinPresenter.nf(r8, !r3);
            Object r9 = kotlin.collections.j.H(r6);
            if ((r9 instanceof Boolean) == false) goto L22;
            SecretWinPresenter.pf(this.a, ((Boolean) r9).booleanValue());
        L22:
            if (this.a.isDestroyed() == false) goto L24;
            return;
        L24:
            SecretWinPresenter.uf(this.a, false, 1, null);
            return;
        L14:
            if (r1.isEmpty() == true) goto L17;
            r3 = false;
            goto L18
        L10:
            r1 = null;
            goto L11
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ SecretWinPresenter a;

        c(SecretWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            SecretWinPresenter.uf(this.a, false, 1, null);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Map<Long, ? extends Boolean>> {
        final /* synthetic */ SecretWinPresenter a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        d(SecretWinPresenter r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<Long, ? extends Boolean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            Object r4 = kotlin.collections.j.H(r3);
            if ((r4 instanceof Boolean) == false) goto L5;
            SecretWinPresenter.pf(this.a, ((Boolean) r4).booleanValue());
        L5:
            this.b.O1(Boolean.valueOf(SecretWinPresenter.mf(this.a)), new Object[0]);
        }

        public void a(@Nullable Map<Long, Boolean> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            SecretWinPresenter r0 = this.a;
            if (r5 == null) goto L7;
            Boolean r7 = r5.get(Long.valueOf(r0.getChannel().getOwnerUid()));
            if (r7 == null) goto L7;
            boolean r8 = r7.booleanValue();
        L8:
            SecretWinPresenter.qf(r0, r8);
            Object r9 = kotlin.collections.j.H(r6);
            if ((r9 instanceof Boolean) == false) goto L11;
            SecretWinPresenter.pf(this.a, ((Boolean) r9).booleanValue());
        L11:
            this.b.O1(Boolean.valueOf(SecretWinPresenter.mf(this.a)), new Object[0]);
            return;
        L7:
            r8 = false;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.a {
        final /* synthetic */ SecretWinPresenter a;

        e(SecretWinPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.a
        public void u(@NotNull Object r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            if ((r9 instanceof Notify) == false) goto L15;
            Notify r10 = (Notify) r9;
            Map<Long, Boolean> r0 = r10.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.screen_capture_limit.limit_infos");
            if ((!r0.isEmpty()) == false) goto L23;
            Map<Long, Boolean> r11 = r10.screen_capture_limit.limit_infos;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.screen_capture_limit.limit_infos");
            SecretWinPresenter r1 = this.a;
            Iterator<Map.Entry<Long, Boolean>> r12 = r11.entrySet().iterator();
        L8:
            if (r12.hasNext() == false) goto L24;
            Map.Entry<Long, Boolean> r2 = r12.next();
            Long r3 = r2.getKey();
            long r4 = r1.getChannel().getOwnerUid();
            if (r3 == null) goto L8;
            if (r3.longValue() != r4) goto L8;
            Boolean r5 = r2.getValue();
            Intrinsics.checkNotNullExpressionValue(r5, "it.value");
            SecretWinPresenter.qf(r1, r5.booleanValue());
            SecretWinPresenter.uf(r1, false, 1, null);
            goto L8
        L24:
            return;
        L23:
            return;
        }
    }

    static {
        n = new a(null);
    }

    public SecretWinPresenter() {
        this.k = new e(this);
        this.l = new com.yy.hiyo.channel.component.secret.b(this);
        this.m = new com.yy.hiyo.channel.component.secret.c(this);
    }

    public static /* synthetic */ void jf(SecretWinPresenter r0) {
        yf(r0);
    }

    public static /* synthetic */ void kf(SecretWinPresenter r0, NotifyDataDefine.SetJoinMode r1) {
        wf(r0, r1);
    }

    public static /* synthetic */ void lf(SecretWinPresenter r0, q r1) {
        xf(r0, r1);
    }

    public static final /* synthetic */ boolean mf(SecretWinPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void nf(SecretWinPresenter r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void pf(SecretWinPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void qf(SecretWinPresenter r0, boolean r1) {
        r0.h = r1;
    }

    private final void sf() {
        m.l("SecretWinPresenter_", "dealSecure", new Object[0]);
        if (getChannel().t3().S1() == false) goto L6;
        m.l("SecretWinPresenter_", "isMeOwner", new Object[0]);
        return;
    L6:
        vf(new c(this));
    }

    private final void tf(boolean r6) {
        m.l("SecretWinPresenter_", "dealSecureInner", new Object[0]);
        if (this.i == false) goto L7;
        m.l("SecretWinPresenter_", "isMeInWhite", new Object[0]);
        return;
    L7:
        if (B() == 16) goto L11;
        if (B() == 17) goto L11;
    L15:
        if (getChannel().t3().S1() == false) goto L19;
        m.l("SecretWinPresenter_", "isMeOwner", new Object[0]);
        return;
    L19:
        if (getChannel().t().baseInfo.isLock() == true) goto L24;
        if (r6 == true) goto L24;
        zf(this.h);
        return;
    L24:
        m.l("SecretWinPresenter_", "lock channel", new Object[0]);
        zf(true);
        return;
    L11:
        if (this.j == false) goto L15;
        m.l("SecretWinPresenter_", "audioPkSecret true", new Object[0]);
        zf(true);
    }

    static /* synthetic */ void uf(SecretWinPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.tf(r1);
    }

    private final void vf(com.yy.appbase.callback.b<Boolean> r4) {
        m.l("SecretWinPresenter_", "getSecretConfig owner:" + getChannel().getOwnerUid(), new Object[0]);
        com.yy.appbase.screenshot.d.a.d(r.e(Long.valueOf(getChannel().getOwnerUid())), new d(this, r4));
    }

    private static final void wf(SecretWinPresenter r3, NotifyDataDefine.SetJoinMode r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("SecretWinPresenter_", "joinMode update:" + r4.joinmode, new Object[0]);
        if (r4.joinmode != 2) goto L5;
        r3.tf(true);
        return;
    L5:
        r3.sf();
    }

    private static final void xf(SecretWinPresenter r7, q r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        boolean r0 = true;
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L40;
        StringBuilder r3 = new StringBuilder();
        r3.append("UriJoinNotify user:");
        q.a r4 = r8.c;
        Long r5 = null;
        if (r4 == null) goto L14;
        NotifyDataDefine.JoinNotify r6 = r4.a;
        if (r6 == null) goto L14;
        Long r9 = Long.valueOf(r6.user);
    L15:
        r3.append(r9);
        r3.append(" seat:");
        q.a r10 = r8.c;
        if (r10 == null) goto L20;
        NotifyDataDefine.JoinNotify r11 = r10.a;
        if (r11 == null) goto L20;
        r5 = Long.valueOf(r11.seat);
    L20:
        r3.append(r5);
        m.b("SecretWinPresenter_", r3.toString(), new Object[0]);
        q.a r12 = r8.c;
        if (r12 == null) goto L27;
        NotifyDataDefine.JoinNotify r13 = r12.a;
        if (r13 == null) goto L27;
        if (r13.user != r7.getChannel().getOwnerUid()) goto L27;
        boolean r14 = true;
    L28:
        if (r14 == false) goto L41;
        q.a r15 = r8.c;
        if (r15 == null) goto L36;
        NotifyDataDefine.JoinNotify r16 = r15.a;
        if (r16 == null) goto L36;
        if (r16.seat != 1) goto L36;
    L37:
        if (r0 == false) goto L42;
        r7.sf();
        return;
    L42:
        return;
    L36:
        r0 = false;
        goto L37
    L41:
        return;
    L27:
        r14 = false;
    L14:
        r9 = null;
        goto L15
    L40:
        return;
    L5:
        if (r8.b != q.b.e) goto L7;
        r2 = true;
        goto L8
    }

    private static final void yf(SecretWinPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.sf();
    }

    private final void zf(boolean r4) {
        m.l("SecretWinPresenter_", "setSecureScreen isSecure:" + r4, new Object[0]);
        Window r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getWindow();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context.window");
        com.yy.appbase.screenshot.d.a.e(r0, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        z.i().p(v2.c, this);
        L2().a(this.l);
        getChannel().x().N1(this.m);
        u.X(new com.yy.hiyo.channel.component.secret.a(this), 500);
        getChannel().N2().D(this.k);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r6) {
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.a);
    L6:
        int r2 = v2.c;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L18;
        Object r7 = r6.b;
        if ((r7 instanceof f0) == false) goto L19;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.bean.MiniInfo");
        boolean r8 = ((f0) r7).c();
        m.l("SecretWinPresenter_", "minimizing " + r8, new Object[0]);
        if (r8 == true) goto L16;
        uf(this, false, 1, null);
        return;
    L16:
        zf(false);
        return;
    L19:
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        zf(false);
        getChannel().x().D0(this.m);
        L2().b(this.l);
        z.i().t(v2.c, this);
        getChannel().N2().dd(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void rf(@NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        if (r3.isEmpty() == false) goto L6;
        m.l("SecretWinPresenter_", "audioPkSecure isEmpty", new Object[0]);
        return;
    L6:
        com.yy.appbase.screenshot.d.a.d(r3, new b(this));
    }
}
