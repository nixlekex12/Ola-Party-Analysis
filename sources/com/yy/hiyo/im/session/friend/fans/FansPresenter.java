package com.yy.hiyo.im.session.friend.fans;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.base.friend.NewFansAndFriend;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FansPresenter extends AbsFanFollowPresenter {

    @NotNull
    public static final a p = null;

    @NotNull
    private final j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public FansPresenter() {
        super(true);
        this.o = k.b(FansPresenter$model$2.INSTANCE);
    }

    public static /* synthetic */ void H() {
        J();
    }

    private final com.yy.hiyo.relation.base.fans.c I() {
        return (com.yy.hiyo.relation.base.fans.c) this.o.getValue();
    }

    private static final void J() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        com.yy.hiyo.relation.base.friend.a r1 = (com.yy.hiyo.relation.base.friend.a) r0.U(com.yy.hiyo.relation.base.friend.a.class);
        if (r1 == null) goto L14;
        com.yy.hiyo.relation.base.friend.b r2 = r1.Sz(com.yy.appbase.account.b.n());
        if (r2 == null) goto L15;
        r2.i();
        r2.b().setFans(0);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int A() {
        return 2;
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int B() {
        return (int) s().getFansNum();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int C() {
        return R.string.title_fans_count;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void G() {
        request();
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public boolean b(boolean r1) {
        return true;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void c(boolean r3) {
        if (r3 == false) goto L4;
        long r0 = 2000;
    L5:
        u.X(new b(), r0);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public int f() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return 0;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L15;
        com.yy.hiyo.relation.base.friend.a r1 = (com.yy.hiyo.relation.base.friend.a) r0.U(com.yy.hiyo.relation.base.friend.a.class);
        if (r1 == null) goto L16;
        com.yy.hiyo.relation.base.friend.b r2 = r1.Sz(com.yy.appbase.account.b.n());
        if (r2 == null) goto L17;
        NewFansAndFriend r3 = r2.b();
        if (r3 != null) goto L14;
        return 0;
    L14:
        return r3.getFans();
    L17:
        return 0;
    L16:
        return 0;
    L15:
        return 0;
    }

    @KvoMethodAnnotation(name = "fansNum", sourceClass = RelationNumInfo.class)
    public final void onFanNumUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        D();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public String u() {
        return "key_fans_tab_had_shown" + com.yy.appbase.account.b.n();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public com.yy.hiyo.relation.base.fans.c v() {
        return I();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public com.yy.hiyo.im.session.friend.base.b w(@NotNull Context r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return new com.yy.hiyo.im.session.friend.fans.a(this, r3, 10, r(r3));
    }
}
