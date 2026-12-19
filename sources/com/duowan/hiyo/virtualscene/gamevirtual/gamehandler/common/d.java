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

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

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

    public final class b {

        @SerializedName("key")
        @Nullable
        private String a;

        @SerializedName("value")
        @Nullable
        private String b;

        @Nullable
        public final String a() {
            return this.a;
        }

        @Nullable
        public final String b() {
            return this.b;
        }
    }

    static {
        c = new a(null);
    }

    public d(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r5, "reqJson");
        Intrinsics.checkNotNullParameter(r6, "callback");
        boolean r1 = false;
        m.l("SaveExpandToChannelHandler", "callApp  reqJson " + r5, new Object[0]);
        b r7 = (b) com.yy.base.utils.json.a.j(r5, b.class);
        String r0 = r7.a();
        if (r0 != null) goto L5;
    L6:
        r1 = true;
    L7:
        if (r1 == false) goto L9;
    L17:
        r6.callGame(JsonParam.Companion.b(-1, "key or value is null param error"));
        return;
    L9:
        if (r7.b() == null) goto L17;
        r6.callGame(JsonParam.Companion.c(""));
        j r8 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r8 == null) goto L19;
        y r9 = r8.x();
        if (r9 == null) goto L20;
        r9.D2(r7.a(), r7.b());
        return;
    L20:
        return;
    L19:
        return;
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
        return "hg.saveChannelExpand";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.saveChannelExpand.callback";
    }
}
