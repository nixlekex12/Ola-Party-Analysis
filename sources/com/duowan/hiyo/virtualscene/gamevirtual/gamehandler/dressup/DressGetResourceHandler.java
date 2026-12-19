package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressGetResourceHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @Keep
    public static final class Param {

        @NotNull
        private final List<String> resourceUrls;

        public Param() {
            this.resourceUrls = r.m();
        }

        @NotNull
        public final List<String> getResourceUrls() {
            return this.resourceUrls;
        }
    }

    @Keep
    public static final class Result {

        @NotNull
        private String filePath;

        @NotNull
        private String resourceUrl;

        public Result() {
            this.resourceUrl = "";
            this.filePath = "";
        }

        @NotNull
        public final String getFilePath() {
            return this.filePath;
        }

        @NotNull
        public final String getResourceUrl() {
            return this.resourceUrl;
        }

        public final void setFilePath(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.filePath = r2;
        }

        public final void setResourceUrl(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.resourceUrl = r2;
        }
    }

    public DressGetResourceHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = k.b(new DressGetResourceHandler$kvoBinder$2(this));
        this.d = k.b(DressGetResourceHandler$callbackMap$2.INSTANCE);
        this.e = k.b(DressGetResourceHandler$queueExecutor$2.INSTANCE);
    }

    public static /* synthetic */ void b(DressGetResourceHandler r0, String r1, IComGameCallAppCallBack r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void c(DressResourceInfo r0, DressGetResourceHandler r1) {
        n(r0, r1);
    }

    private static final void d(DressGetResourceHandler r1, String r2, IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$reqJson");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        r1.m(r2, r3);
    }

    private final void e(IComGameCallAppCallBack r5) {
        m.l("FTDressGetResourceHandler", "callbackFinish callbackMap.size: " + j().size(), new Object[0]);
        r5.callGame(JsonParam.Companion.a(0, "finish", new Object()));
    }

    private final void f(IComGameCallAppCallBack r4, DressResourceInfo r5) {
        m.l("FTDressGetResourceHandler", "callbackOneFail " + r5, new Object[0]);
        Result r0 = new Result();
        r0.setResourceUrl(r5.getUrl());
        r0.setFilePath("");
        r4.callGame(JsonParam.Companion.a(10, "single fail", r0));
    }

    private final void g(IComGameCallAppCallBack r4, DressResourceInfo r5) {
        m.l("FTDressGetResourceHandler", "callbackOneSuccess " + r5, new Object[0]);
        Result r0 = new Result();
        r0.setResourceUrl(r5.getUrl());
        r0.setFilePath(r5.getFilePath());
        r4.callGame(JsonParam.Companion.a(1, "single success", r0));
    }

    private final void h() {
        m.l("FTDressGetResourceHandler", "checkCallback start callbackMap.size: " + j().size(), new Object[0]);
        Iterator<Map.Entry<IComGameCallAppCallBack, List<DressResourceInfo>>> r0 = j().entrySet().iterator();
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
        k().b(r5.getUrl());
        f(r2.getKey(), r5);
        goto L7
    L10:
        r4.remove();
        k().b(r5.getUrl());
        g(r2.getKey(), r5);
        goto L7
    L15:
        if (r2.getValue().isEmpty() == true) goto L16;
        m.l("FTDressGetResourceHandler", "checkCallback value size: " + r2.getValue().size(), new Object[0]);
        goto L4
    L16:
        r0.remove();
        e(r2.getKey());
        goto L4
    L19:
        if (j().isEmpty() == false) goto L21;
        k().a();
    L21:
        m.l("FTDressGetResourceHandler", "checkCallback end callbackMap.size: " + j().size(), new Object[0]);
    }

    private final void i(Runnable r4) {
        l().execute(r4, 0);
    }

    private final Map<IComGameCallAppCallBack, List<DressResourceInfo>> j() {
        return (Map) this.d.getValue();
    }

    private final com.yy.base.event.kvo.helper.a k() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private final com.yy.base.taskexecutor.j l() {
        return (com.yy.base.taskexecutor.j) this.e.getValue();
    }

    private final void m(String r6, IComGameCallAppCallBack r7) {
        m.l("FTDressGetResourceHandler", "getResource size: " + j().size() + ", reqJson: " + r6, new Object[0]);
        Param r0 = (Param) com.yy.base.utils.json.a.j(r6, Param.class);
        if (r0 == null) goto L28;
        List<String> r4 = r0.getResourceUrls();
        if (r4 != null) goto L7;
    L10:
        boolean r5 = true;
    L11:
        if (r5 == true) goto L28;
        List<DressResourceInfo> r8 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).l2(r0.getResourceUrls());
        ArrayList r1 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L15:
        if (r9.hasNext() == false) goto L21;
        DressResourceInfo r2 = (DressResourceInfo) r9.next();
        if (r2.isFileValid() == true) goto L18;
        r1.add(r2);
        goto L15
    L18:
        g(r7, r2);
        goto L15
    L21:
        if (r1.isEmpty() == false) goto L23;
        e(r7);
        return;
    L23:
        j().put(r7, r1);
        m.l("FTDressGetResourceHandler", "getResource map.size: " + j().size() + ", info size: " + r1.size(), new Object[0]);
        Iterator r10 = r1.iterator();
    L25:
        if (r10.hasNext() == false) goto L37;
        DressResourceInfo r11 = (DressResourceInfo) r10.next();
        k().e(r11.getUrl(), r11);
        goto L25
    L37:
        return;
    L7:
        if (r4.isEmpty() == true) goto L10;
        r5 = false;
    L28:
        m.d("FTDressGetResourceHandler", "getResource illegal reqJson: %s", new Object[]{r6});
        r7.callGame(JsonParam.Companion.b(-1, "illegal req param"));
    }

    private static final void n(DressResourceInfo r2, DressGetResourceHandler r3) {
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2.getState() != DressResourceInfo.State.FAIL) goto L5;
    L6:
        r3.h();
        return;
    L5:
        if (r2.getState() == DressResourceInfo.State.SUCCESS) goto L6;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull final String r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        i(new d(this, r2, r3));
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
        return "hg.dressGetResource";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressGetResource.callback";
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
        m.l("FTDressGetResourceHandler", "onUpdateState old: " + r4.p() + ", new: " + r4.o() + " info: " + r1, new Object[0]);
    L5:
        i(new e(r1, this));
    }
}
