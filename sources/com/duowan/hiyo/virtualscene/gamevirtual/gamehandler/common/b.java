package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common;

import android.net.Uri;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameExtendMsg;
import com.yy.hiyo.game.base.GameGetExtendMsg;
import com.yy.hiyo.game.base.module.jscallappmodule.GameCallAppHandlerWrapper;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends GameCallAppHandlerWrapper {

    @NotNull
    private final com.duowan.hiyo.virtualscene.core.b a;

    @NotNull
    private final String b;
    private boolean c;
    private boolean d;

    public b(@NotNull com.duowan.hiyo.virtualscene.core.b r2) {
        Intrinsics.checkNotNullParameter(r2, "sceneRunningData");
        this.a = r2;
        this.b = "GetGameExtendMsgHandler";
    }

    private final void a(String r11, IComGameCallAppCallBack r12) {
        if (p1.E(r11) == false) goto L69;
        return;
    L69:
        ArrayList r2 = new ArrayList();     // Catch: JSONException -> L66
        List r13 = com.yy.base.utils.json.a.i(r11, GameGetExtendMsg.class);     // Catch: JSONException -> L66
        Intrinsics.checkNotNullExpressionValue(r13, "getList");     // Catch: JSONException -> L66
        if ((!r13.isEmpty()) == false) goto L63;
        Iterator r14 = r13.iterator();     // Catch: JSONException -> L66
    L9:
        if (r14.hasNext() == false) goto L63;
        GameGetExtendMsg r3 = (GameGetExtendMsg) r14.next();     // Catch: JSONException -> L66
        String r5 = r3.getExtendKey();     // Catch: JSONException -> L66
        String r8 = "";
        if (Intrinsics.c(r5, "deeplink") == true) goto L13;
        if (Intrinsics.c(r5, "enterParam") == false) goto L9;
        if (this.d == false) goto L46;
        String r9 = r8;
    L56:
        if (Intrinsics.c(r3.getExtendMode(), "1") == false) goto L62;
        this.d = true;     // Catch: JSONException -> L66
        com.duowan.hiyo.virtualscene.base.bean.b r4 = this.a.e();     // Catch: JSONException -> L66
        if (r4 == null) goto L62;
        com.duowan.hiyo.virtualscene.base.c r6 = r4.j();     // Catch: JSONException -> L66
        if (r6 == null) goto L62;
        r6.b();     // Catch: JSONException -> L66
    L62:
        m.l(this.b, "extend:" + r9, new Object[0]);     // Catch: JSONException -> L66
        GameExtendMsg r7 = new GameExtendMsg("enterParam", r9);     // Catch: JSONException -> L66
    L40:
        r2.add(r7);     // Catch: JSONException -> L66
        goto L9
    L46:
        com.duowan.hiyo.virtualscene.base.bean.b r10 = this.a.e();     // Catch: JSONException -> L66
        Object r15 = r8;
        if (r10 == null) goto L54;
        Map<String, Object> r16 = r10.c();     // Catch: JSONException -> L66
        r15 = r8;
        if (r16 == null) goto L54;
        Object r17 = r16.get("enter_params");     // Catch: JSONException -> L66
        if (r17 != null) goto L53;
        r15 = r8;
        goto L54
    L53:
        r15 = r17;
    L54:
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L66
        r9 = (String) r15;     // Catch: JSONException -> L66
        goto L56
    L13:
        com.duowan.hiyo.virtualscene.base.bean.b r18 = this.a.e();     // Catch: JSONException -> L66
        String r19 = null;
        if (r18 == null) goto L18;
        Map<String, Object> r20 = r18.c();     // Catch: JSONException -> L66
        if (r20 == null) goto L18;
        Object r21 = r20.get("deep_link");     // Catch: JSONException -> L66
    L20:
        if ((r21 instanceof Uri) == false) goto L22;
        Uri r22 = (Uri) r21;     // Catch: JSONException -> L66
    L23:
        if (r22 == null) goto L25;
        r19 = r22.getQueryParameter("gameExtend");     // Catch: JSONException -> L66
    L25:
        if (r19 != null) goto L27;
        r19 = "";
    L29:
        if (this.c == false) goto L31;
        String r23 = r8;
    L33:
        if (Intrinsics.c(r3.getExtendMode(), "1") == false) goto L39;
        this.c = true;     // Catch: JSONException -> L66
        com.duowan.hiyo.virtualscene.base.bean.b r24 = this.a.e();     // Catch: JSONException -> L66
        if (r24 == null) goto L39;
        com.duowan.hiyo.virtualscene.base.c r25 = r24.j();     // Catch: JSONException -> L66
        if (r25 == null) goto L39;
        r25.c();     // Catch: JSONException -> L66
    L39:
        r7 = new GameExtendMsg("deeplink", r23);     // Catch: JSONException -> L66
        goto L40
    L31:
        r23 = r19;
        goto L33
    L27:
        Intrinsics.checkNotNullExpressionValue(r19, "deepLinkUri?.getQueryParameter(\"gameExtend\") ?: \"\"");     // Catch: JSONException -> L66
        goto L29
    L22:
        r22 = null;
    L18:
        r21 = null;
    L63:
        if (r12 == null) goto L77;
        r12.callGame(r2);     // Catch: JSONException -> L66
        return;
    L77:
        return;
    L66:
        e = move-exception;
        m.e(this.b, e);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.GameCallAppHandlerWrapper
    public void callApp(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        a(r2, r3);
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
    @NotNull
    public String getType() {
        return "hg.getGameExtendMsg";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getGameExtendMsg.callback";
    }
}
