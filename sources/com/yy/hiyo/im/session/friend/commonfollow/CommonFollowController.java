package com.yy.hiyo.im.session.friend.commonfollow;

import android.os.Message;
import biz.UserInfo;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.im.session.follow.c;
import com.yy.hiyo.im.session.friend.base.l;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CommonFollowController extends k implements c {

    @Nullable
    private CommonFollowWindow a;

    @NotNull
    private final j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ CommonFollowController a;
        final /* synthetic */ List b;

        public a(CommonFollowController r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommonFollowWindow r0 = CommonFollowController.tO(this.a);
            if (r0 == null) goto L6;
            r0.setData(r.X0(this.b));
            return;
        }
    }

    public CommonFollowController(@Nullable m r1) {
        super(r1);
        this.b = kotlin.k.b(CommonFollowController$model$2.INSTANCE);
    }

    public static final /* synthetic */ CommonFollowWindow tO(CommonFollowController r0) {
        return r0.a;
    }

    private final com.yy.hiyo.relation.base.fans.c uO() {
        return (com.yy.hiyo.relation.base.fans.c) this.b.getValue();
    }

    private final void vO(List<UserInfo> r4) {
        if (this.a != null) goto L5;
        this.a = new CommonFollowWindow(this.mContext, this);
    L5:
        this.mWindowMgr.r(this.a, true);
        u.X(new a(this, r4), 500);
    }

    @Override // com.yy.hiyo.im.session.follow.c
    @NotNull
    public l Yd() {
        h r1 = this.mDialogLinkManager;
        Intrinsics.checkNotNullExpressionValue(r1, "mDialogLinkManager");
        return new com.yy.hiyo.im.session.friend.commonfollow.a(r1, uO());
    }

    @Override // com.yy.hiyo.im.session.follow.c
    public void d() {
        CommonFollowWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        List r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = com.yy.hiyo.im.m.i;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L17;
        Object r5 = r4.obj;
        if ((r5 instanceof List) == false) goto L14;
        r0 = (List) r5;
    L14:
        if (r0 == null) goto L18;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.collections.List<biz.UserInfo>");
        vO((List) r5);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }
}
