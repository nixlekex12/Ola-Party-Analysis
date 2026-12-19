package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ k0 b;

        b(IComGameCallAppCallBack r1, k0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r9, long r10) {
            IComGameCallAppCallBack r0 = this.a;
            k0 r1 = this.b;
            int r2 = (int) r10;
            if (r9 != null) goto L5;
            r9 = "";
        L5:
            r0.callGame(k0.a(r1, r2, r9, 0, 0));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r9) {
            Intrinsics.checkNotNullParameter(r9, "datas");
            if (com.yy.base.utils.r.f(r9) == false) goto L5;
            this.a.callGame(k0.a(this.b, 0, "failed", 0, 0));
            return;
        L5:
            this.a.callGame(k0.a(this.b, 0, "success", r9.get(0).firstLoginTime, r9.get(0).lastLastLoginTime));
        }
    }

    static {
        a = new a(null);
    }

    public k0() {
    }

    public static final /* synthetic */ String a(k0 r0, int r1, String r2, long r3, long r5) {
        return r0.b(r1, r2, r3, r5);
    }

    private final String b(int r4, String r5, long r6, long r8) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r0.put("code", r4);
        r0.put(RemoteMessageConst.MessageBody.MSG, r5);
        r1.put("firstLoginTime", r6);
        r1.put("lastLoginTime", r8);
        r0.put("extraInfo", r1.toString());
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "jsonObject.toString()");
        return r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r10, @NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        if ((r10 instanceof String) == true) goto L5;
        String r12 = b(-1, "param error", 0, 0);
    L9:
        r11.callGame(r12);
        return;
    L5:
        if (com.yy.base.utils.json.a.f((String) r10).optLong("uid") <= 0) goto L7;
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.MSG_GET_USER_EXTRA_INFO, new b(r11, this));
        return;
    L7:
        r12 = b(-1, "uid is invalid", 0, 0);
        goto L9
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getExtraUserInfo;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getExtraUserInfoCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getUserExtraInfo";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getUserExtraInfo.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
