package com.yy.hiyo.im.session.follow;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.bbs.base.bean.t;
import com.yy.hiyo.im.session.friend.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FollowMeListController extends k implements c {

    @Nullable
    private FollowMeListWindow a;

    @NotNull
    private final j b;

    public FollowMeListController(@Nullable m r1) {
        super(r1);
        this.b = kotlin.k.b(FollowMeListController$model$2.INSTANCE);
    }

    private final com.yy.hiyo.relation.base.fans.c tO() {
        return (com.yy.hiyo.relation.base.fans.c) this.b.getValue();
    }

    private final void uO(List<t> r7) {
        LinkedHashMap r0 = new LinkedHashMap();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r7.iterator();
    L4:
        if (r2.hasNext() == false) goto L7;
        t r3 = (t) r2.next();
        r0.put(Long.valueOf(r3.h()), r3);
        r1.add(Long.valueOf(r3.h()));
        goto L4
    L7:
        if (this.a != null) goto L9;
        this.a = new FollowMeListWindow(this.mContext, this);
    L9:
        FollowMeListWindow r4 = this.a;
        Intrinsics.e(r4);
        r4.setData(r.X0(r7));
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.hiyo.im.session.follow.c
    @NotNull
    public l Yd() {
        h r1 = this.mDialogLinkManager;
        Intrinsics.checkNotNullExpressionValue(r1, "mDialogLinkManager");
        return new a(r1, tO());
    }

    @Override // com.yy.hiyo.im.session.follow.c
    public void d() {
        FollowMeListWindow r0 = this.a;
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
        int r2 = com.yy.hiyo.im.m.a;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L17;
        Object r5 = r4.obj;
        if ((r5 instanceof List) == false) goto L14;
        r0 = (List) r5;
    L14:
        if (r0 == null) goto L18;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.collections.List<com.yy.hiyo.bbs.base.bean.FollowNoticeUser>");
        uO((List) r5);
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
