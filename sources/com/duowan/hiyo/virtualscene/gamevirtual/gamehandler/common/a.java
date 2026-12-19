package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final C0285a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.common.a$a, reason: collision with other inner class name */
    public static final class C0285a {
        private C0285a() {
        }

        public /* synthetic */ C0285a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {

        @SerializedName("key")
        @Nullable
        private String a;

        @Nullable
        public final String a() {
            return this.a;
        }
    }

    static {
        c = new C0285a(null);
    }

    public a(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r5, "reqJson");
        Intrinsics.checkNotNullParameter(r6, "callback");
        boolean r1 = false;
        m.l("GetChannelExpandHandler", "callApp  reqJson " + r5, new Object[0]);
        b r7 = (b) com.yy.base.utils.json.a.j(r5, b.class);
        String r0 = r7.a();
        if (r0 != null) goto L5;
    L6:
        r1 = true;
    L7:
        if (r1 == false) goto L11;
        Object r8 = JsonParam.Companion.b(-1, "key or value is null param error");
    L9:
        r6.callGame(r8);
        return;
    L11:
        j r2 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r3 = "";
        if (r2 == null) goto L16;
        y r4 = r2.x();
        if (r4 == null) goto L16;
        String r9 = (String) r4.G0(r7.a(), "");
    L17:
        if (r9 == null) goto L20;
        r3 = r9;
    L20:
        JSONObject r10 = com.yy.base.utils.json.a.e();
        r10.put("value", r3);
        r8 = r10.toString();
    L16:
        r9 = null;
        goto L17
    L5:
        if (r0.length() != 0) goto L7;
        goto L6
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
        return "hg.getChannelExpand";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getChannelExpand.callback";
    }
}
