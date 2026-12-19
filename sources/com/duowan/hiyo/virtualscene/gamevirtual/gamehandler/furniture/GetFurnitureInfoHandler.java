package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture;

import android.text.TextUtils;
import com.duowan.hiyo.furniture.base.c;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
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
public final class GetFurnitureInfoHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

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

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IComGameCallAppCallBack b;

        public b(String r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONObject r0 = new JSONObject(this.a);
            long r3 = r0.optLong("uid");
            String r5 = r0.optString("themeId");
            if (r3 > 0) goto L5;
        L8:
            this.b.callGame(JsonParam.Companion.b(-1, "illegal req param"));
            return;
        L5:
            if (TextUtils.isEmpty(r5) == true) goto L8;
            c r2 = (c) ServiceManagerProxy.getService(c.class);
            Intrinsics.checkNotNullExpressionValue(r5, "themeId");
            r2.XE(r3, r5, new GetFurnitureInfoHandler$callApp$1$1(this.b), new GetFurnitureInfoHandler$callApp$1$2(this.b));
        }
    }

    static {
        c = new a(null);
    }

    public GetFurnitureInfoHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r8, @NotNull IComGameCallAppCallBack r9) {
        Intrinsics.checkNotNullParameter(r8, "reqJson");
        Intrinsics.checkNotNullParameter(r9, "callback");
        m.l("GetFurnitureInfoHandler", "reqJson:" + r8, new Object[0]);
        if (u.O() == false) goto L5;
        u.S(new b(r8, r9));
        return;
    L5:
        JSONObject r0 = new JSONObject(r8);
        long r2 = r0.optLong("uid");
        String r4 = r0.optString("themeId");
        if (r2 > 0) goto L8;
    L11:
        r9.callGame(JsonParam.Companion.b(-1, "illegal req param"));
        return;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        c r1 = (c) ServiceManagerProxy.getService(c.class);
        Intrinsics.checkNotNullExpressionValue(r4, "themeId");
        r1.XE(r2, r4, new GetFurnitureInfoHandler$callApp$1$1(r9), new GetFurnitureInfoHandler$callApp$1$2(r9));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.getFurnitureInfo;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getFurnitureInfoCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getFurnitureInfo";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getFurnitureInfo.callback";
    }
}
