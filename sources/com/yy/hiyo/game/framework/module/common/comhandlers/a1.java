package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.os.Message;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.ShareParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.framework.core.player.u a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public a1(@NotNull com.yy.hiyo.game.framework.core.player.u r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(a1 r0, ShareParam r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(ShareParam r0) {
        f(r0);
    }

    public static /* synthetic */ void c(Object r0, a1 r1) {
        d(r0, r1);
    }

    private static final void d(Object r4, final a1 r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if ((r4 instanceof String) == false) goto L12;
        boolean r1 = false;
        com.yy.base.logger.m.l("PreViewShareHandler", "callApp:" + r4, new Object[0]);
        final ShareParam r6 = (ShareParam) com.yy.base.utils.json.a.j((String) r4, ShareParam.class);
        if (r6.getComPath().length() <= 0) goto L8;
        r1 = true;
    L8:
        if (r1 == false) goto L10;
        String r2 = r5.a.yG().gid;
        Intrinsics.checkNotNullExpressionValue(r2, "mCallback.gamingInfo.gid");
        r6.setComPath(com.yy.hiyo.game.framework.engine.b.g(r2, r6.getComPath()));
    L10:
        String r3 = r5.a.yG().gid;
        Intrinsics.checkNotNullExpressionValue(r3, "mCallback.gamingInfo.gid");
        r6.setCoverPath(com.yy.hiyo.game.framework.engine.b.g(r3, r6.getCoverPath()));
        String r7 = r5.a.yG().gid;
        Intrinsics.checkNotNullExpressionValue(r7, "mCallback.gamingInfo.gid");
        r6.setPreViewPath(com.yy.hiyo.game.framework.engine.b.g(r7, r6.getPreViewPath()));
        String r8 = r5.a.yG().gid;
        Intrinsics.checkNotNullExpressionValue(r8, "mCallback.gamingInfo.gid");
        r6.setBgSoundPath(com.yy.hiyo.game.framework.engine.b.g(r8, r6.getBgSoundPath()));
        com.yy.base.taskexecutor.u.W(new y0(r5, r6));
        return;
    }

    private static final void e(a1 r1, final ShareParam r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.He(new z0(r2), true);
    }

    private static final void f(ShareParam r1) {
        Message r0 = new Message();
        r0.obj = r1;
        r0.what = com.yy.hiyo.game.framework.msg.a.k;
        com.yy.framework.core.v.r().n(r0);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.q(new x0(r2, this));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.openPreviewSharePage";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
