package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.diy;

import androidx.annotation.Keep;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class GetUserDiyResourceHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @Keep
    public static final class Result {

        @NotNull
        private String filePath;

        public Result() {
            this.filePath = "";
        }

        @NotNull
        public final String getFilePath() {
            return this.filePath;
        }

        public final void setFilePath(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.filePath = r2;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public GetUserDiyResourceHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = k.b(new GetUserDiyResourceHandler$kvoBinder$2(this));
        this.d = k.b(GetUserDiyResourceHandler$callbackMap$2.INSTANCE);
        this.e = k.b(GetUserDiyResourceHandler$queueExecutor$2.INSTANCE);
    }

    public static /* synthetic */ void b(GetUserDiyResourceHandler r0, String r1, IComGameCallAppCallBack r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void c(DressResourceInfo r0, GetUserDiyResourceHandler r1) {
        p(r0, r1);
    }

    public static final /* synthetic */ void d(GetUserDiyResourceHandler r0, String r1, String r2, IComGameCallAppCallBack r3) {
        r0.o(r1, r2, r3);
    }

    private static final void e(GetUserDiyResourceHandler r1, String r2, IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$reqJson");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        r1.n(r2, r3);
    }

    private final void f(IComGameCallAppCallBack r5) {
        m.l("GetUserDiyResourceHandler", "callbackFinish callbackMap.size: " + k().size(), new Object[0]);
        r5.callGame(JsonParam.Companion.a(0, "finish", new Object()));
    }

    private final void g(IComGameCallAppCallBack r4, DressResourceInfo r5) {
        m.l("GetUserDiyResourceHandler", "callbackOneFail " + r5, new Object[0]);
        Result r6 = new Result();
        r6.setFilePath("");
        r4.callGame(JsonParam.Companion.a(10, "single fail", r6));
    }

    private final void h(IComGameCallAppCallBack r4, DressResourceInfo r5) {
        m.l("GetUserDiyResourceHandler", "callbackOneSuccess " + r5, new Object[0]);
        Result r0 = new Result();
        r0.setFilePath(r5.getFilePath());
        r4.callGame(JsonParam.Companion.a(1, "single success", r0));
    }

    private final void i() {
        m.l("GetUserDiyResourceHandler", "checkCallback start callbackMap.size: " + k().size(), new Object[0]);
        Iterator<Map.Entry<IComGameCallAppCallBack, List<DressResourceInfo>>> r0 = k().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        Map.Entry<IComGameCallAppCallBack, List<DressResourceInfo>> r2 = r0.next();
        Iterator<DressResourceInfo> r4 = r2.getValue().iterator();
    L7:
        if (r4.hasNext() == false) goto L15;
        DressResourceInfo r5 = r4.next();
        if (r5.isFileValid() == true) goto L10;
        if (r5.getState() != DressResourceInfo.State.FAIL) goto L7;
        r4.remove();
        l().b(r5.getUrl());
        g(r2.getKey(), r5);
        goto L7
    L10:
        r4.remove();
        l().b(r5.getUrl());
        h(r2.getKey(), r5);
        goto L7
    L15:
        if (r2.getValue().isEmpty() == true) goto L16;
        m.l("GetUserDiyResourceHandler", "checkCallback value size: " + r2.getValue().size(), new Object[0]);
        goto L4
    L16:
        r0.remove();
        f(r2.getKey());
        goto L4
    L19:
        if (k().isEmpty() == false) goto L21;
        l().a();
    L21:
        m.l("GetUserDiyResourceHandler", "checkCallback end callbackMap.size: " + k().size(), new Object[0]);
    }

    private final void j(Runnable r4) {
        m().execute(r4, 0);
    }

    private final Map<IComGameCallAppCallBack, List<DressResourceInfo>> k() {
        return (Map) this.d.getValue();
    }

    private final com.yy.base.event.kvo.helper.a l() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private final com.yy.base.taskexecutor.j m() {
        return (com.yy.base.taskexecutor.j) this.e.getValue();
    }

    private final void n(final String r5, final IComGameCallAppCallBack r6) {
        m.l("GetUserDiyResourceHandler", "getResource size: " + k().size() + ", reqJson: " + r5, new Object[0]);
        com.duowan.hiyo.virtualmall.resource.a r0 = ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.c().U(com.duowan.hiyo.dress.base.diy.b.class)).fK();
        if (r0 != null) goto L6;
        m.d("GetUserDiyResourceHandler", "getResource illegal  res == null reqJson: %s", new Object[]{r5});
        r6.callGame(JsonParam.Companion.b(-1, "illegal req param, res == null"));
        return;
    L6:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).rr(r.e(r0), new GetUserDiyResourceHandler$getResource$1(this, r5, r6));
    }

    private final void o(String r5, String r6, IComGameCallAppCallBack r7) {
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        m.d("GetUserDiyResourceHandler", "getResource illegal reqJson: %s", new Object[]{r6});
        r7.callGame(JsonParam.Companion.b(-1, "illegal req param"));
        return;
    L10:
        List<DressResourceInfo> r8 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).l2(r.e(r5));
        ArrayList r9 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
    L12:
        if (r10.hasNext() == false) goto L18;
        DressResourceInfo r1 = (DressResourceInfo) r10.next();
        if (r1.isFileValid() == true) goto L15;
        r9.add(r1);
        goto L12
    L15:
        h(r7, r1);
        goto L12
    L18:
        if (r9.isEmpty() == false) goto L20;
        f(r7);
        return;
    L20:
        k().put(r7, r9);
        m.l("GetUserDiyResourceHandler", "getResource map.size: " + k().size() + ", info size: " + r9.size(), new Object[0]);
        Iterator r11 = r9.iterator();
    L22:
        if (r11.hasNext() == false) goto L32;
        DressResourceInfo r12 = (DressResourceInfo) r11.next();
        l().e(r12.getUrl(), r12);
        goto L22
    L32:
        return;
    L5:
        r0 = false;
        goto L7
    }

    private static final void p(DressResourceInfo r2, GetUserDiyResourceHandler r3) {
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2.getState() != DressResourceInfo.State.FAIL) goto L5;
    L6:
        r3.i();
        return;
    L5:
        if (r2.getState() == DressResourceInfo.State.SUCCESS) goto L6;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull final String r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        j(new d(this, r2, r3));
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
        return "hg.getUserDiyResource";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getUserDiyResource.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = DressResourceInfo.class)
    public final void onUpdateState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r0 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r0, "event.source<DressResourceInfo>()");
        final DressResourceInfo r1 = (DressResourceInfo) r0;
        if (g.e() == false) goto L5;
        m.l("GetUserDiyResourceHandler", "onUpdateState old: " + r4.p() + ", new: " + r4.o() + " info: " + r1, new Object[0]);
    L5:
        j(new e(r1, this));
    }
}
