package com.yy.hiyo.bbs.bussiness.publish.mention.friend;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.fans.c;
import java.util.ArrayList;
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
public final class FollowPresenter implements com.yy.hiyo.bbs.bussiness.publish.mention.b {

    @Nullable
    private com.yy.hiyo.bbs.bussiness.publish.mention.ui.b a;
    private boolean b;
    private int c;

    @NotNull
    private final j d;

    public static final class a implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FollowPresenter a;

        a(FollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = FollowPresenter.b(this.a);
            if (r4 == null) goto L6;
            r4.wc();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r5 = FollowPresenter.b(this.a);
            if (r5 == null) goto L5;
            r5.wc();
        L5:
            if (r3 == null) goto L12;
            FollowPresenter r6 = this.a;
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = FollowPresenter.b(r6);
            if (r0 == null) goto L13;
            r0.mc(r3.e());
            if (r.f(r3.a()) == true) goto L14;
            List<com.yy.hiyo.relation.base.fans.b> r7 = r3.a();
            Intrinsics.checkNotNullExpressionValue(r7, "it.data");
            r0.hc(FollowPresenter.a(r6, r7, false));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FollowPresenter a;

        b(FollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = FollowPresenter.b(this.a);
            if (r4 == null) goto L6;
            r4.l5();
            r4.mc(false);
            return;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 != null) goto L5;
        L22:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r7 = FollowPresenter.b(this.a);
            if (r7 == null) goto L29;
            r7.xc();
            return;
        L29:
            return;
        L5:
            if (r.f(r5.a()) == true) goto L22;
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r8 = FollowPresenter.b(this.a);
            if (r8 == null) goto L10;
            r8.qc();
        L10:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r9 = FollowPresenter.b(this.a);
            if (r9 == null) goto L13;
            r9.uc();
        L13:
            List<com.yy.hiyo.relation.base.fans.b> r10 = r5.a();
            Intrinsics.checkNotNullExpressionValue(r10, "data.data");
            if ((!r10.isEmpty()) == false) goto L18;
            FollowPresenter.c(this.a, true);
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r11 = FollowPresenter.b(this.a);
            if (r11 == null) goto L26;
            FollowPresenter r2 = this.a;
            r11.mc(r5.e());
            List<com.yy.hiyo.relation.base.fans.b> r12 = r5.a();
            Intrinsics.checkNotNullExpressionValue(r12, "data.data");
            r11.setData(FollowPresenter.a(r2, r12, true));
            return;
        L26:
            return;
        L18:
            com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r13 = FollowPresenter.b(this.a);
            if (r13 == null) goto L28;
            r13.mc(false);
            r13.xc();
            return;
        }
    }

    public FollowPresenter() {
        this.d = k.b(FollowPresenter$model$2.INSTANCE);
    }

    public static final /* synthetic */ List a(FollowPresenter r0, List r1, boolean r2) {
        return r0.d(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.publish.mention.ui.b b(FollowPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(FollowPresenter r0, boolean r1) {
        r0.b = r1;
    }

    private final List<Object> d(List<com.yy.hiyo.relation.base.fans.b> r8, boolean r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r8.iterator();
    L4:
        if (r1.hasNext() == false) goto L16;
        com.yy.hiyo.relation.base.fans.b r2 = (com.yy.hiyo.relation.base.fans.b) r1.next();
        UserInfoKS r3 = r2.c();
        if (r3 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r3, "userInfoKS");
        com.yy.hiyo.bbs.bussiness.publish.mention.data.b r4 = new com.yy.hiyo.bbs.bussiness.publish.mention.data.b();
        String r5 = r3.nick;
        Intrinsics.checkNotNullExpressionValue(r5, "userInfo.nick");
        r4.f(r5);
        r4.h(r3.uid);
        String r6 = r3.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "userInfo.avatar");
        r4.e(r6);
        if (r9 == false) goto L13;
        if ((r8.indexOf(r2) % 10) == 0) goto L14;
    L15:
        r0.add(r4);
    L14:
        r4.g(true);
        goto L15
    L13:
        if ((((this.c + r8.indexOf(r2)) + 1) % 10) != 0) goto L15;
    L16:
        if (r9 == false) goto L18;
        this.c = r8.size();
    L19:
        return r0;
    L18:
        this.c += r8.size();
        goto L19
    }

    private final c f() {
        return (c) this.d.getValue();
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
