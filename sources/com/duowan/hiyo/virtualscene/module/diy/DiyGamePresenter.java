package com.duowan.hiyo.virtualscene.module.diy;

import com.duowan.hiyo.dress.base.b;
import com.duowan.hiyo.dress.base.diy.bean.e;
import com.duowan.hiyo.dress.base.diy.c;
import com.duowan.hiyo.dress.base.diy.d;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.module.SceneContainerPresent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyGamePresenter extends BaseVirtualScenePresent {

    @NotNull
    public static final a d = null;

    @Nullable
    private c c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public DiyGamePresenter() {
    }

    public final void af() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public final void bf(@NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        e0 r0 = ((SceneContainerPresent) getMvpContext().getPresenter(SceneContainerPresent.class)).af();
        if (r0 != null) goto L9;
        m.d("DiyPresenter", "onDiyPageOpen why panel is null", new Object[0]);
        if (g.f == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("onDressPageOpen why panel is null");
    L9:
        com.duowan.hiyo.dress.base.dresspage.a r1 = new com.duowan.hiyo.dress.base.dresspage.a(Xe().d());
        r1.d(((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(Xe().b()));
        this.c = ((d) ServiceManagerProxy.getService(d.class)).Ms(r1, new DiyAppHandle(r6, getMvpContext()));
        e r7 = new e();
        c r2 = this.c;
        if (r2 == null) goto L13;
        r2.k(r0, getEnv(), r7);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c r0 = this.c;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        ((b) ServiceManagerProxy.getService(b.class)).hw(Xe().d());
    }
}
