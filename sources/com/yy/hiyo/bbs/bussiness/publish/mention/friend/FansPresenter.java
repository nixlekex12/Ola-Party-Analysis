package com.yy.hiyo.bbs.bussiness.publish.mention.friend;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.d0;
import com.yy.appbase.unifyconfig.config.e0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.m;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.fans.c;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FansPresenter implements com.yy.hiyo.bbs.bussiness.publish.mention.b {

    @Nullable
    private com.yy.hiyo.bbs.bussiness.publish.mention.ui.b a;
    private boolean b;

    @Nullable
    private Integer c;
    private int d;
    private int e;

    @NotNull
    private final j f;

    public static final class a implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FansPresenter a;

        a(FansPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = FansPresenter.b(this.a);
            if (r4 == null) goto L6;
            r4.wc();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r5 = FansPresenter.b(this.a);
            if (r5 == null) goto L5;
            r5.wc();
        L5:
            if (r3 == null) goto L12;
            FansPresenter r6 = this.a;
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = FansPresenter.b(r6);
            if (r0 == null) goto L13;
            r0.mc(r3.e());
            if (r.f(r3.a()) == true) goto L14;
            List<com.yy.hiyo.relation.base.fans.b> r7 = r3.a();
            Intrinsics.checkNotNullExpressionValue(r7, "it.data");
            r0.hc(FansPresenter.a(r6, r7, false));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FansPresenter a;

        b(FansPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = FansPresenter.b(this.a);
            if (r4 == null) goto L6;
            r4.l5();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 != null) goto L5;
        L22:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r7 = FansPresenter.b(this.a);
            if (r7 == null) goto L29;
            r7.xc();
            return;
        L29:
            return;
        L5:
            if (r.f(r5.a()) == true) goto L22;
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r8 = FansPresenter.b(this.a);
            if (r8 == null) goto L10;
            r8.qc();
        L10:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r9 = FansPresenter.b(this.a);
            if (r9 == null) goto L13;
            r9.uc();
        L13:
            List<com.yy.hiyo.relation.base.fans.b> r10 = r5.a();
            Intrinsics.checkNotNullExpressionValue(r10, "data.data");
            if ((!r10.isEmpty()) == false) goto L18;
            FansPresenter.c(this.a, true);
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r11 = FansPresenter.b(this.a);
            if (r11 == null) goto L26;
            FansPresenter r2 = this.a;
            r11.mc(r5.e());
            List<com.yy.hiyo.relation.base.fans.b> r12 = r5.a();
            Intrinsics.checkNotNullExpressionValue(r12, "data.data");
            r11.setData(FansPresenter.a(r2, r12, true));
            return;
        L26:
            return;
        L18:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r13 = FansPresenter.b(this.a);
            if (r13 == null) goto L28;
            r13.mc(false);
            r13.xc();
            return;
        }
    }

    public FansPresenter() {
        this.c = 3;
        this.e = 3;
        this.f = k.b(FansPresenter$model$2.INSTANCE);
    }

    public static final /* synthetic */ List a(FansPresenter r0, List r1, boolean r2) {
        return r0.d(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.mention.ui.b b(FansPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(FansPresenter r0, boolean r1) {
        r0.b = r1;
    }

    private final List<Object> d(List<com.yy.hiyo.relation.base.fans.b> r7, boolean r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r7.iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        com.yy.hiyo.relation.base.fans.b r2 = (com.yy.hiyo.relation.base.fans.b) r1.next();
        com.yy.hiyo.bbs.bussiness.publish.mention.data.b r3 = new com.yy.hiyo.bbs.bussiness.publish.mention.data.b();
        String r4 = r2.c().nick;
        Intrinsics.checkNotNullExpressionValue(r4, "it.userInfoKS.nick");
        r3.f(r4);
        r3.h(r2.c().uid);
        String r5 = r2.c().avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "it.userInfoKS.avatar");
        r3.e(r5);
        if (r8 == false) goto L11;
        if ((r7.indexOf(r2) % 10) != 0) goto L13;
    L12:
        r3.g(true);
    L13:
        r0.add(r3);
        goto L4
    L11:
        if ((((this.d + r7.indexOf(r2)) + 1) % 10) != 0) goto L13;
    L14:
        if (r8 == false) goto L16;
        this.d = r7.size();
    L17:
        if (r8 == true) goto L19;
    L27:
        return r0;
    L19:
        if (r0.size() <= 0) goto L27;
        if ((r0.get(0) instanceof com.yy.hiyo.bbs.bussiness.publish.mention.data.a) == true) goto L27;
        com.yy.hiyo.bbs.bussiness.publish.mention.data.a r9 = new com.yy.hiyo.bbs.bussiness.publish.mention.data.a();
        if (m.s(Calendar.getInstance(), d1.n("key_mention_all_fans_time" + com.yy.appbase.account.b.n(), System.currentTimeMillis())) == false) goto L25;
        int r6 = d1.l("key_mention_all_fans" + com.yy.appbase.account.b.n(), this.e);
    L26:
        r9.b(Integer.valueOf(r6));
        r0.add(0, r9);
        goto L27
    L25:
        r6 = this.e;
        goto L26
    L16:
        this.d += r7.size();
        goto L17
    }

    private final c f() {
        return (c) this.f.getValue();
    }

    private final void g() {
        d0 r0 = (d0) UnifyConfig.INSTANCE.getConfigData(BssCode.AT_FANS_COUNT);
        if (r0 == null) goto L8;
        e0 r1 = r0.a();
        if (r1 == null) goto L9;
        int r2 = r1.a();
        this.e = r2;
        com.yy.base.logger.m.l("FansPresenter", "initFansCount:%s", new Object[]{Integer.valueOf(r2)});
        return;
    L9:
        return;
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.publish.mention.ui.b e(@NotNull Context r2, @NotNull com.yy.hiyo.bbs.bussiness.publish.mention.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = new com.yy.hiyo.bbs.bussiness.publish.mention.ui.b(this, r2, r3);
        this.a = r0;
        r0.setCountVisible(8);
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = this.a;
        if (r4 == null) goto L5;
        r4.pc(false);
    L5:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r5 = this.a;
        Intrinsics.e(r5);
        return r5;
    }

    public final void h() {
        long r0 = System.currentTimeMillis();
        if (m.s(Calendar.getInstance(), d1.n("key_mention_all_fans_time" + com.yy.appbase.account.b.n(), r0)) == false) goto L9;
        Integer r2 = Integer.valueOf(d1.l("key_mention_all_fans" + com.yy.appbase.account.b.n(), this.e) - 1);
        this.c = r2;
        Intrinsics.e(r2);
        if (r2.intValue() >= 0) goto L7;
        this.c = 0;
    L8:
        String r1 = "key_mention_all_fans" + com.yy.appbase.account.b.n();
        Integer r3 = this.c;
        Intrinsics.e(r3);
        d1.w(r1, r3.intValue());
        com.yy.base.logger.m.l("FansPresenter", "updateFansAllCount same day:%s", new Object[]{this.c});
        return;
    L7:
        d1.x("key_mention_all_fans_time" + com.yy.appbase.account.b.n(), r0);
        goto L8
    L9:
        d0 r4 = (d0) UnifyConfig.INSTANCE.getConfigData(BssCode.AT_FANS_COUNT);
        if (r4 == null) goto L16;
        e0 r5 = r4.a();
        if (r5 == null) goto L17;
        int r6 = r5.a();
        this.c = Integer.valueOf(r6 - 1);
        this.e = r6;
        String r7 = "key_mention_all_fans" + com.yy.appbase.account.b.n();
        Integer r8 = this.c;
        Intrinsics.e(r8);
        d1.w(r7, r8.intValue());
        d1.x("key_mention_all_fans_time" + com.yy.appbase.account.b.n(), r0);
        com.yy.base.logger.m.l("FansPresenter", "updateFansAllCount other day:%s", new Object[]{this.c});
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.b
    public void loadMore() {
        if (g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L6:
        c r0 = f();
        if (r0 == null) goto L10;
        r0.b(new a(this));
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.b
    public void request() {
        g();
        if (g.N(com.yy.base.g.b) == true) goto L12;
        if (this.b == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L7:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = this.a;
        if (r0 == null) goto L21;
        r0.Ac();
        return;
    L21:
        return;
    L12:
        if (this.b == true) goto L16;
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r1 = this.a;
        if (r1 == null) goto L16;
        r1.O6();
    L16:
        c r2 = f();
        if (r2 == null) goto L22;
        r2.a(new b(this), false);
        return;
    }
}
