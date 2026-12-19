package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import ikxd.msg.MsgInnerType;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        b(int r1, String r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(String r0, long r1, List r3) {
            d(r0, r1, r3);
        }

        private static final void d(String r10, long r11, List r13) {
            com.yy.hiyo.im.n r0 = com.yy.hiyo.im.n.a;
            String r2 = ((UserInfoKS) r13.get(0)).avatar;
            if (r2 != null) goto L5;
            String r4 = "";
        L6:
            String r14 = ((UserInfoKS) r13.get(0)).nick;
            if (r14 != null) goto L9;
            String r5 = "";
        L10:
            Pair r12 = com.yy.hiyo.im.n.K(r0, r10, r11, r4, r5, null, false, 48, null);
            if (ServiceManagerProxy.d() == null) goto L20;
            com.yy.appbase.service.c0 r15 = ServiceManagerProxy.d();
            if (r15 == null) goto L21;
            com.yy.hiyo.im.r r16 = (com.yy.hiyo.im.r) r15.U(com.yy.hiyo.im.r.class);
            if (r16 == null) goto L22;
            com.yy.hiyo.im.l r1 = r16.wx();
            if (r1 == null) goto L23;
            com.yy.hiyo.im.l.a.a(r1, (com.yy.hiyo.im.base.m) r12.first, (ImMessageDBBean) r12.second, null, 4, null);
            return;
        L23:
            return;
        L22:
            return;
        L21:
            return;
        L20:
            return;
        L9:
            r5 = r14;
            goto L10
        L5:
            r4 = r2;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable final List<UserInfoKS> r5) {
            if (com.yy.base.utils.r.f(r5) == true) goto L10;
            Intrinsics.e(r5);
            if (r5.get(0) != null) goto L7;
            return;
        L7:
            if (this.a != MsgInnerType.kMsgInnerTxt.getValue()) goto L12;
            final String r6 = this.b;
            final long r0 = this.c;
            com.yy.base.taskexecutor.u.q(new l1(r6, r0, r5));
            return;
        L12:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    static {
        a = new a(null);
    }

    public k1() {
    }

    private final void a(String r6) {
        com.yy.base.logger.m.l("SendMsgHandler", "sendImMsg reqJson=" + r6, new Object[0]);
        JSONObject r7 = com.yy.base.utils.json.a.f(r6);
        int r0 = r7.optInt("msgType");
        long r1 = r7.optLong("toUid");
        String r8 = r7.optString(RemoteMessageConst.Notification.CONTENT);
        com.yy.appbase.kvomodule.d r3 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r3);
        ((com.yy.appbase.kvomodule.module.c) r3).p(r1, new b(r0, r8, r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        a((String) r2);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.sendMsg;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.sendMsgCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.sendMsg";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
