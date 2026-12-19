package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.commodity;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.DressGetResourceHandler;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class GetCommodityPathHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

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
    private static final class CommodityId {
        private final int category;
        private final long id;

        @NotNull
        private final String type;

        public CommodityId(int r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "type");
            this.category = r2;
            this.id = r3;
            this.type = r5;
        }

        public final int getCategory() {
            return this.category;
        }

        public final long getId() {
            return this.id;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Keep
    public static final class Result {
        private int category;

        @NotNull
        private String filePath;
        private long id;

        @NotNull
        private String name;

        @NotNull
        private String resourceUrl;

        public Result() {
            this.name = "";
            this.resourceUrl = "";
            this.filePath = "";
        }

        public final int getCategory() {
            return this.category;
        }

        @NotNull
        public final String getFilePath() {
            return this.filePath;
        }

        public final long getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getResourceUrl() {
            return this.resourceUrl;
        }

        public final void setCategory(int r1) {
            this.category = r1;
        }

        public final void setFilePath(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.filePath = r2;
        }

        public final void setId(long r1) {
            this.id = r1;
        }

        public final void setName(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.name = r2;
        }

        public final void setResourceUrl(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.resourceUrl = r2;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ GetCommodityPathHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        public b(GetCommodityPathHandler r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetCommodityPathHandler.b(this.a, this.b, this.c);
        }
    }

    static {
        f = new a(null);
    }

    public GetCommodityPathHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = k.b(new GetCommodityPathHandler$kvoBinder$2(this));
        this.d = k.b(GetCommodityPathHandler$callbackMap$2.INSTANCE);
        this.e = k.b(GetCommodityPathHandler$itemMap$2.INSTANCE);
    }

    public static final /* synthetic */ void b(GetCommodityPathHandler r0, String r1, IComGameCallAppCallBack r2) {
        r0.h(r1, r2);
    }

    public static final /* synthetic */ void c(GetCommodityPathHandler r0, boolean r1, CommodityItem r2, IComGameCallAppCallBack r3) {
        r0.k(r1, r2, r3);
    }

    private final void d(IComGameCallAppCallBack r4, DressResourceInfo r5) {
        m.l("GetCommoditiesPathHandler", "callbackOneFail " + r5, new Object[0]);
        DressGetResourceHandler.Result r0 = new DressGetResourceHandler.Result();
        r0.setResourceUrl(r5.getUrl());
        r0.setFilePath("");
        r4.callGame(JsonParam.Companion.a(10, "single fail", r0));
    }

    private final void e(IComGameCallAppCallBack r5, DressResourceInfo r6, CommodityItem r7) {
        m.l("GetCommoditiesPathHandler", "callbackOneSuccess " + r6, new Object[0]);
        Result r0 = new Result();
        r0.setId(r7.getIdKey().b());
        r0.setCategory(r7.getIdKey().a());
        r0.setName(r7.getName());
        r0.setResourceUrl(r6.getUrl());
        r0.setFilePath(r6.getFilePath());
        r5.callGame(JsonParam.Companion.a(0, "single success", r0));
    }

    private final void f() {
        HashMap r0 = new HashMap(g());
        HashMap r1 = new HashMap(i());
        g().clear();
        i().clear();
        LinkedHashMap r2 = new LinkedHashMap();
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator r4 = r0.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L15;
        Map.Entry r5 = (Map.Entry) r4.next();
        DressResourceInfo r6 = (DressResourceInfo) r5.getValue();
        IComGameCallAppCallBack r7 = (IComGameCallAppCallBack) r5.getKey();
        CommodityItem r8 = (CommodityItem) r1.get(r7);
        if (r8 == null) goto L4;
        if (r6.isFileValid() == true) goto L9;
        if (r6.getState() == DressResourceInfo.State.FAIL) goto L12;
        Intrinsics.checkNotNullExpressionValue(r7, "key");
        Intrinsics.checkNotNullExpressionValue(r8, "this");
        r3.put(r7, r8);
        Intrinsics.checkNotNullExpressionValue(r6, "info");
        r2.put(r7, r6);
        goto L4
    L12:
        j().b(r6.getUrl());
        Object r9 = r5.getKey();
        Intrinsics.checkNotNullExpressionValue(r9, "entry.key");
        Intrinsics.checkNotNullExpressionValue(r6, "info");
        d((IComGameCallAppCallBack) r9, r6);
        goto L4
    L9:
        j().b(r6.getUrl());
        Object r10 = r5.getKey();
        Intrinsics.checkNotNullExpressionValue(r10, "entry.key");
        Intrinsics.checkNotNullExpressionValue(r6, "info");
        Intrinsics.checkNotNullExpressionValue(r8, "this");
        e((IComGameCallAppCallBack) r10, r6, r8);
        goto L4
    L15:
        if ((!r2.isEmpty()) == false) goto L17;
    L18:
        Iterator r11 = r2.entrySet().iterator();
    L20:
        if (r11.hasNext() == false) goto L25;
        Map.Entry r12 = (Map.Entry) r11.next();
        DressResourceInfo r13 = (DressResourceInfo) r12.getValue();
        IComGameCallAppCallBack r14 = (IComGameCallAppCallBack) r12.getKey();
        CommodityItem r15 = (CommodityItem) r3.get(r14);
        if (r15 == null) goto L20;
        i().put(r14, r15);
        g().put(r14, r13);
    L25:
        if (g().isEmpty() == false) goto L44;
        j().a();
        return;
    L44:
        return;
    L17:
        if ((!r3.isEmpty()) == false) goto L25;
        goto L18
    }

    private final ConcurrentHashMap<IComGameCallAppCallBack, DressResourceInfo> g() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    private final void h(String r9, final IComGameCallAppCallBack r10) {
        CommodityId r0 = (CommodityId) com.yy.base.utils.json.a.j(r9, CommodityId.class);
        if (r0 != null) goto L6;
        m.d("GetCommoditiesPathHandler", "getCommodity illegal reqJson: %s", new Object[]{r9});
        r10.callGame(JsonParam.Companion.b(-1, "illegal req param"));
        return;
    L6:
        final boolean r11 = Intrinsics.c(r0.getType(), "Unity");
        ArrayList r2 = new ArrayList();
        r2.add(new com.duowan.hiyo.virtualmall.resource.a(r0.getId(), r0.getCategory()));
        com.duowan.hiyo.virtualmall.resource.b.a.c((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r2, false, new GetCommodityPathHandler$getCommodity$1(this, r11, r10), new GetCommodityPathHandler$getCommodity$2(r10, this, r11), 2, null);
    }

    private final ConcurrentHashMap<IComGameCallAppCallBack, CommodityItem> i() {
        return (ConcurrentHashMap) this.e.getValue();
    }

    private final void k(boolean r3, CommodityItem r4, IComGameCallAppCallBack r5) {
        if (r3 == false) goto L10;
        if (TextUtils.isEmpty(r4.getUnityResourceUrl()) == false) goto L12;
        JsonParam.a r6 = JsonParam.Companion;
        String r7 = "get unityResourceUrl is empty";
    L7:
        r5.callGame(r6.b(-1, r7));
        return;
    L12:
        com.duowan.hiyo.dress.base.b r0 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        if (r3 == false) goto L15;
        String r8 = r4.getUnityResourceUrl();
    L16:
        DressResourceInfo r9 = r0.X7(r8);
        if (r9.isFileValid() == false) goto L19;
        e(r5, r9, r4);
        return;
    L19:
        j().e(r9.getUrl(), r9);
        i().put(r5, r4);
        g().put(r5, r9);
        return;
    L15:
        r8 = r4.getResourceUrl();
        goto L16
    L10:
        if (TextUtils.isEmpty(r4.getResourceUrl()) == false) goto L12;
        r6 = JsonParam.Companion;
        r7 = "get resourceUrl is empty";
        goto L7
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (u.O() == false) goto L5;
        u.S(new b(this, r2, r3));
        return;
    L5:
        b(this, r2, r3);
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
        return "hg.getCommodityPath";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getCommodityPath.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }

    @NotNull
    public final com.yy.base.event.kvo.helper.a j() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = DressResourceInfo.class)
    public final void onUpdateState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        e r0 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r0, "event.source<DressResourceInfo>()");
        DressResourceInfo r1 = (DressResourceInfo) r0;
        if (g.e() == false) goto L6;
        m.l("GetCommoditiesPathHandler", "onUpdateState old: " + r4.p() + ", new: " + r4.o() + " info: " + r1, new Object[0]);
    L6:
        if (r1.getState() != DressResourceInfo.State.FAIL) goto L8;
    L9:
        f();
        return;
    L8:
        if (r1.getState() == DressResourceInfo.State.SUCCESS) goto L9;
    }
}
