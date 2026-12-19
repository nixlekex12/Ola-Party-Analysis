package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common;

import android.util.Log;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r7, "reqJson");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("InterceptBackKeyHandler", "callApp reqJson: " + r7, new Object[0]);
        JSONObject r9 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L20
        String r1 = r9.optString("gid");     // Catch: Exception -> L20
        boolean r10 = r9.optBoolean("intercept", false);     // Catch: Exception -> L20
        if (r1 != null) goto L6;
    L9:
        boolean r3 = true;
    L10:
        if (r3 == true) goto L22;
        Intrinsics.checkNotNullExpressionValue(r1, "gid");     // Catch: Exception -> L20
        String r0 = r1.toLowerCase(Locale.ROOT);     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).toLowerCase(Locale.ROOT)");     // Catch: Exception -> L20
        if (h.U(r0, "soloshow", false, 2, null) == false) goto L14;
        v.r().e(com.yy.appbase.a.q.d, Boolean.valueOf(r10));     // Catch: Exception -> L20
        goto L22
    L14:
        j r2 = ((l) ServiceManagerProxy.getService(l.class)).T0();     // Catch: Exception -> L20
        if (r2 == null) goto L22;
        y r4 = r2.x();     // Catch: Exception -> L20
        if (r4 == null) goto L22;
        r4.D2("party3d_intercept_back_key", Boolean.valueOf(r10));     // Catch: Exception -> L20
    L22:
        r8.callGame(JsonParam.Companion.c(""));
        return;
    L6:
        if (h.C(r1) == true) goto L9;
        r3 = false;
    L20:
        e = move-exception;
        m.d("InterceptBackKeyHandler", "callApp error: " + Log.getStackTraceString(e), new Object[0]);
        goto L22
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
        return "hg.interceptBackKey";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.interceptBackKey.callback";
    }
}
