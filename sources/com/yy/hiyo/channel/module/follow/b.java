package com.yy.hiyo.channel.module.follow;

import androidx.annotation.NonNull;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private h a;

    public b() {
    }

    public static /* synthetic */ Unit a(b r0, long r1, RelationInfo r3, int r4) {
        return r0.e(r1, r3, r4);
    }

    private /* synthetic */ Unit e(long r1, RelationInfo r3, int r4) {
        d(r1, r3, r4);
        return Unit.a;
    }

    private void g(final long r16, @NonNull final RelationInfo r18, final int r19) {
        if (this.a != null) goto L5;
        return;
    L5:
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r16);
        if (r0 != null) goto L8;
        return;
    L8:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).yi(r0.uid, "", "", "", null, new a(this, r16, r18, r19));
    }

    public void b(long r5, int r7) {
        RelationInfo r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(r5);
        m.l("FollowHandler", "follow uid: %s ,follow status: %s", new Object[]{Long.valueOf(r5), Integer.valueOf(r0.getRelation().getValue())});
        if (r0.isFollow() == false) goto L5;
        g(r5, r0, r7);
        return;
    L5:
        c(r5, r0, r7);
    }

    public void c(long r1, @NonNull RelationInfo r3, int r4) {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).sO(r1, null, null);
    }

    public void d(long r7, @NonNull RelationInfo r9, int r10) {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).Bd(r7, r10, null, null);
    }

    public void f(h r1) {
        this.a = r1;
    }
}
