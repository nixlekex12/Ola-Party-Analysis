package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class ShowUserInfoDialogHandler implements IGameCallAppHandler {

    @NotNull
    private final GameMvpContext a;

    @NotNull
    private final String b;

    public ShowUserInfoDialogHandler(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
        this.b = "ShowUserInfoDialogHandler";
    }

    public static /* synthetic */ void a(ShowUserInfoDialogHandler r0, long r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(Object r0, ShowUserInfoDialogHandler r1) {
        c(r0, r1);
    }

    private static final void c(Object r3, ShowUserInfoDialogHandler r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.e(com.yy.base.utils.json.a.f((String) r3).optLong("uid", 0));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e(r4.b, e);
    }

    private final void f(final long r5) {
        com.yy.base.logger.m.l(this.b, "showUserInfoDialog params %s", new Object[]{Long.valueOf(r5)});
        com.yy.base.taskexecutor.u.W(new o1(this, r5));
    }

    private static final void g(ShowUserInfoDialogHandler r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e(r2);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if ((r3 instanceof Map) == false) goto L11;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("RequestPaymentHandler", "e:" + e, new Object[0]);
        return;
    L5:
        if ((((Map) r3).get("uid") instanceof Long) == false) goto L16;
        Object r5 = ((Map) r3).get("uid");     // Catch: Exception -> L8
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Long");     // Catch: Exception -> L8
        f(((Long) r5).longValue());     // Catch: Exception -> L8
        return;
    L16:
        return;
    L11:
        if ((r3 instanceof String) == false) goto L18;
        com.yy.base.taskexecutor.u.q(new n1(r3, this));
        return;
    }

    @NotNull
    public final GameMvpContext d() {
        return this.a;
    }

    protected final void e(final long r2) {
        com.yy.weight.extensions.k.w(this, new ShowUserInfoDialogHandler$showProfileCard$1(this, r2));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.showUserCard;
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
        return "hg.showUserCard";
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
