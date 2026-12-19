package com.yy.hiyo.bbs.bussiness.publish.mention.friend;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.bussiness.publish.mention.b;
import com.yy.hiyo.relation.base.data.LoadState;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements b {

    @Nullable
    private com.yy.hiyo.bbs.bussiness.publish.mention.ui.b a;
    private boolean b;

    public a() {
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.publish.mention.ui.b a(@NotNull Context r2, @NotNull com.yy.hiyo.bbs.bussiness.publish.mention.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = new com.yy.hiyo.bbs.bussiness.publish.mention.ui.b(this, r2, r3);
        this.a = r0;
        r0.setCountVisible(8);
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r4 = this.a;
        if (r4 == null) goto L5;
        r4.mc(false);
    L5:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r5 = this.a;
        if (r5 == null) goto L8;
        r5.pc(false);
    L8:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r6 = this.a;
        Intrinsics.e(r6);
        return r6;
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.b
    public void loadMore() {
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public final void onFriendsList(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source()");
        FriendInfoList r10 = (FriendInfoList) r9;
        if (r10.getLoadState() != LoadState.SUCCESS) goto L26;
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = this.a;
        if (r0 == null) goto L8;
        r0.uc();
    L8:
        if (r.f(r10.getFriendList()) == false) goto L14;
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r11 = this.a;
        if (r11 == null) goto L38;
        r11.xc();
        return;
    L38:
        return;
    L14:
        if ((!r10.getFriendList().isEmpty()) == false) goto L39;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r10.getFriendList().iterator();
    L17:
        if (r2.hasNext() == false) goto L22;
        com.yy.hiyo.relation.base.friend.data.a r3 = (com.yy.hiyo.relation.base.friend.data.a) r2.next();
        com.yy.hiyo.bbs.bussiness.publish.mention.data.b r4 = new com.yy.hiyo.bbs.bussiness.publish.mention.data.b();
        String r5 = r3.a().avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "it.userInfo.avatar");
        r4.e(r5);
        String r6 = r3.a().nick;
        Intrinsics.checkNotNullExpressionValue(r6, "it.userInfo.nick");
        r4.f(r6);
        r4.h(r3.a().uid);
        if ((r10.getFriendList().indexOf(r3) % 10) != 0) goto L21;
        r4.g(true);
    L21:
        r1.add(r4);
        goto L17
    L22:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r12 = this.a;
        if (r12 == null) goto L40;
        r12.setData(r1);
        return;
    L40:
        return;
    L39:
        return;
    L26:
        if (r10.getLoadState() != LoadState.FAIL) goto L42;
        Object[] r7 = new Object[1];
        com.yy.hiyo.relation.base.data.b r13 = r10.getFailStateMsg();
        if (r13 == null) goto L30;
        String r14 = r13.a();
    L31:
        r7[0] = r14;
        m.l("FriendPresenter", "load friend list fail %s", r7);
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r15 = this.a;
        if (r15 == null) goto L43;
        r15.l5();
        return;
    L43:
        return;
    L30:
        r14 = null;
        goto L31
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.mention.b
    public void request() {
        if (g.N(com.yy.base.g.b) == true) goto L12;
        if (this.b == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L7:
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r0 = this.a;
        if (r0 == null) goto L19;
        r0.Ac();
        return;
    L19:
        return;
    L12:
        if (this.b == true) goto L16;
        com.yy.hiyo.bbs.bussiness.publish.mention.ui.b r1 = this.a;
        if (r1 == null) goto L16;
        r1.O6();
    L16:
        com.yy.base.event.kvo.a.c(((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false), this);
    }
}
