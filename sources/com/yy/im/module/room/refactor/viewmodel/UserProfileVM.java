package com.yy.im.module.room.refactor.viewmodel;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UserProfileVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    private final String f;

    @NotNull
    private final kotlin.j g;

    public UserProfileVM() {
        this.f = "UserProfileVM";
        this.g = kotlin.k.a(LazyThreadSafetyMode.NONE, new UserProfileVM$useOptimization$2(this));
    }

    private final void bf() {
        String r0 = com.yy.hiyo.im.v.e(Ye(), com.yy.appbase.account.b.n());
        long r1 = System.currentTimeMillis();
        ImMessageDBBean r2 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r0).i(1).E0(0).E(100).I0(Ye()).j(r1).z0(r1).g();
        getMvpContext().A().nf(new com.yy.im.model.a(r2), true);
    }

    public final boolean cf() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public void df(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.u, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.NOTIFICATION);
        if (r8.a == com.yy.hiyo.im.q.u) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        Object r9 = r8.b;
        Object r1 = null;
        if ((r9 instanceof List) == false) goto L10;
        List r10 = (List) r9;
    L11:
        if (r10 != null) goto L13;
        return;
    L13:
        if (r10.size() <= 1000) goto L15;
        r10 = r10.subList(r10.size() - 1000, r10.size());
    L15:
        Iterator r11 = r10.iterator();
    L16:
        boolean r2 = true;
        if (r11.hasNext() == false) goto L26;
        Object r0 = r11.next();
        ImMessageDBBean r4 = (ImMessageDBBean) r0;
        if (Intrinsics.c(r4.getSessionId(), Ze()) == true) goto L21;
    L23:
        boolean r5 = false;
    L24:
        if (r5 == false) goto L16;
        r1 = r0;
        goto L26
    L21:
        if (r4.getMsgType() != 100) goto L23;
        r5 = true;
    L26:
        if (r1 != null) goto L29;
        r2 = false;
    L29:
        if (r2 == true) goto L39;
        bf();
        return;
    L39:
        return;
    L10:
        r10 = null;
        goto L11
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.z.i().t(com.yy.hiyo.im.q.u, this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        df((IMContext) r1);
    }
}
