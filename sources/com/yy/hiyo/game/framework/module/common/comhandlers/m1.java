package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.GameDialogType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class m1 implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @Nullable
    private final GameInfo a;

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

    public m1(@Nullable GameInfo r1) {
        this.a = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r19, @NotNull IComGameCallAppCallBack r20) {
        Intrinsics.checkNotNullParameter(r20, "callback");
        com.yy.base.logger.m.l("ShowCustomDialogHandler", "reqJson:" + r19, new Object[0]);     // Catch: Exception -> L44
        Intrinsics.f(r19, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L44
        JSONObject r0 = com.yy.base.utils.json.a.f((String) r19);     // Catch: Exception -> L44
        String r12 = "";
        if (r0.has("title") == false) goto L7;
        String r11 = r0.getString("title");     // Catch: Exception -> L44
    L9:
        if (r0.has(RemoteMessageConst.Notification.CONTENT) == false) goto L11;
        String r13 = r0.getString(RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L44
    L13:
        if (r0.has("confirmBt") == false) goto L15;
        String r14 = r0.getString("confirmBt");     // Catch: Exception -> L44
    L17:
        if (r0.has("cancelBt") == false) goto L19;
        String r15 = r0.getString("cancelBt");     // Catch: Exception -> L44
    L21:
        if (r0.has("type") == false) goto L23;
        String r2 = r0.getString("type");     // Catch: Exception -> L44
    L25:
        if (Intrinsics.c(r2, "verUpgrade") == false) goto L27;
        GameDialogType r3 = GameDialogType.VerUpgrade;     // Catch: Exception -> L44
    L29:
        if (r0.has("popupSource") == false) goto L31;
        String r10 = r0.getString("popupSource");     // Catch: Exception -> L44
    L33:
        if (r0.has("resourceId") == false) goto L50;
        r12 = r0.getString("resourceId");     // Catch: Exception -> L44
    L50:
        GameInfo r1 = this.a;     // Catch: Exception -> L42
        if (r1 == null) goto L52;
        String r4 = r1.gid;     // Catch: Exception -> L42
        if (r4 == null) goto L53;
        com.yy.hiyo.game.service.bean.g r5 = new com.yy.hiyo.game.service.bean.g();     // Catch: Exception -> L42
        r5.l(r4);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r11, "title");     // Catch: Exception -> L42
        r5.o(r11);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r13, RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L42
        r5.k(r13);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r14, "confirmBt");     // Catch: Exception -> L42
        r5.j(r14);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r15, "cancelBt");     // Catch: Exception -> L42
        r5.i(r15);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r10, "popupSource");     // Catch: Exception -> L42
        r5.n(r10);     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r12, "resourceId");     // Catch: Exception -> L42
        r5.m(r12);     // Catch: Exception -> L42
        r5.p(r3);     // Catch: Exception -> L42
        ((com.yy.hiyo.game.service.g) ServiceManagerProxy.getService(com.yy.hiyo.game.service.g.class)).J9(r5, r20);     // Catch: Exception -> L42
        return;
    L53:
        return;
    L52:
        return;
    L42:
        e = e;
    L46:
        e.printStackTrace();
        com.yy.base.logger.m.d("ShowCustomDialogHandler", "Exception", new Object[0]);
        return;
    L31:
        r10 = "";
        goto L33
    L27:
        r3 = GameDialogType.None;     // Catch: Exception -> L44
        goto L29
    L23:
        r2 = "";
        goto L25
    L19:
        r15 = "";
        goto L21
    L15:
        r14 = "";
        goto L17
    L11:
        r13 = "";
        goto L13
    L7:
        r11 = "";
    L44:
        e = e;
        goto L46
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
        return "hg.showCustomDialog";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.showCustomDialog.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
