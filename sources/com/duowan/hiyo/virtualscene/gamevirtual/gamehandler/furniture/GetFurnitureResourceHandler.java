package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture;

import androidx.annotation.Keep;
import com.duowan.hiyo.furniture.base.model.bean.FurnitureResourceInfo;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class GetFurnitureResourceHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a e = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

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
        final /* synthetic */ GetFurnitureResourceHandler c;

        public b(String r1, IComGameCallAppCallBack r2, GetFurnitureResourceHandler r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<String> r0 = com.yy.base.utils.json.a.i(new JSONObject(this.a).optString("resourceUrls"), String.class);
            if (u.O() == true) goto L5;
            u.W(new c(r0, this.a, this.b, this.c));
            return;
        L5:
            if (r0 != null) goto L7;
        L10:
            boolean r3 = true;
        L12:
            if (r3 == false) goto L14;
            m.d("GetFurnitureResourceHandler", "illegal reqJson: " + this.a, new Object[0]);
            this.b.callGame(JsonParam.Companion.b(-1, "illegal req param"));
            return;
        L14:
            com.duowan.hiyo.furniture.base.c r4 = (com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class);
            Intrinsics.checkNotNullExpressionValue(r0, "resourceUrls");
            List<FurnitureResourceInfo> r1 = r4.l2(r0);
            m.l("GetFurnitureResourceHandler", "getResources, list=" + r1, new Object[0]);
            ArrayList r2 = new ArrayList();
            Iterator<T> r5 = r1.iterator();
        L16:
            if (r5.hasNext() == false) goto L22;
            FurnitureResourceInfo r6 = (FurnitureResourceInfo) r5.next();
            if (r6.isFileValid() == true) goto L19;
            r2.add(r6);
            goto L16
        L19:
            GetFurnitureResourceHandler.c(this.c, this.b, r6);
            goto L16
        L22:
            if (r2.isEmpty() == false) goto L24;
            GetFurnitureResourceHandler.b(this.c, this.b);
            return;
        L24:
            m.l("GetFurnitureResourceHandler", "getResource map.size: " + GetFurnitureResourceHandler.d(this.c).size() + ", info size: " + r2.size(), new Object[0]);
            GetFurnitureResourceHandler.d(this.c).put(this.b, r2);
            Iterator r7 = r2.iterator();
        L26:
            if (r7.hasNext() == false) goto L39;
            FurnitureResourceInfo r8 = (FurnitureResourceInfo) r7.next();
            GetFurnitureResourceHandler.e(this.c).e(r8.getUrl(), r8);
            goto L26
        L39:
            return;
        L7:
            if (r0.isEmpty() == true) goto L10;
            r3 = false;
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;
        final /* synthetic */ GetFurnitureResourceHandler d;

        public c(List r1, String r2, IComGameCallAppCallBack r3, GetFurnitureResourceHandler r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = this.a;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L10:
            if (r1 == false) goto L12;
            m.d("GetFurnitureResourceHandler", "illegal reqJson: " + this.b, new Object[0]);
            this.c.callGame(JsonParam.Companion.b(-1, "illegal req param"));
            return;
        L12:
            com.duowan.hiyo.furniture.base.c r2 = (com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class);
            Intrinsics.checkNotNullExpressionValue(this.a, "resourceUrls");
            List<FurnitureResourceInfo> r3 = r2.l2(this.a);
            m.l("GetFurnitureResourceHandler", "getResources, list=" + r3, new Object[0]);
            ArrayList r4 = new ArrayList();
            Iterator<T> r5 = r3.iterator();
        L14:
            if (r5.hasNext() == false) goto L20;
            FurnitureResourceInfo r6 = (FurnitureResourceInfo) r5.next();
            if (r6.isFileValid() == true) goto L17;
            r4.add(r6);
            goto L14
        L17:
            GetFurnitureResourceHandler.c(this.d, this.c, r6);
            goto L14
        L20:
            if (r4.isEmpty() == false) goto L22;
            GetFurnitureResourceHandler.b(this.d, this.c);
            return;
        L22:
            m.l("GetFurnitureResourceHandler", "getResource map.size: " + GetFurnitureResourceHandler.d(this.d).size() + ", info size: " + r4.size(), new Object[0]);
            GetFurnitureResourceHandler.d(this.d).put(this.c, r4);
            Iterator r7 = r4.iterator();
        L24:
            if (r7.hasNext() == false) goto L35;
            FurnitureResourceInfo r8 = (FurnitureResourceInfo) r7.next();
            GetFurnitureResourceHandler.e(this.d).e(r8.getUrl(), r8);
            goto L24
        L35:
            return;
        L5:
            if (r0.isEmpty() == true) goto L8;
            r1 = false;
            goto L10
        }
    }

    static {
        e = new a(null);
    }

    public GetFurnitureResourceHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = k.b(new GetFurnitureResourceHandler$kvoBinder$2(this));
        this.d = k.b(GetFurnitureResourceHandler$callbackMap$2.INSTANCE);
    }

    public static final /* synthetic */ void b(GetFurnitureResourceHandler r0, IComGameCallAppCallBack r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void c(GetFurnitureResourceHandler r0, IComGameCallAppCallBack r1, FurnitureResourceInfo r2) {
        r0.h(r1, r2);
    }

    public static final /* synthetic */ ConcurrentHashMap d(GetFurnitureResourceHandler r0) {
        return r0.j();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a e(GetFurnitureResourceHandler r0) {
        return r0.k();
    }

    private final void f(IComGameCallAppCallBack r5) {
        m.l("GetFurnitureResourceHandler", "callbackFinish callbackMap.size: " + j().size(), new Object[0]);
        r5.callGame(JsonParam.Companion.a(0, "finish", new Object()));
    }

    private final void g(IComGameCallAppCallBack r4, FurnitureResourceInfo r5) {
        m.l("GetFurnitureResourceHandler", "callbackOneFail " + r5, new Object[0]);
        Result r0 = new Result();
        r0.setResourceUrl(r5.getUrl());
        r0.setFilePath("");
        r4.callGame(JsonParam.Companion.a(10, "single fail", r0));
    }

    private final void h(IComGameCallAppCallBack r4, FurnitureResourceInfo r5) {
        m.l("GetFurnitureResourceHandler", "callbackOneSuccess " + r5, new Object[0]);
        Result r0 = new Result();
        r0.setResourceUrl(r5.getUrl());
        r0.setFilePath(r5.getFilePath());
        r4.callGame(JsonParam.Companion.a(1, "single success", r0));
    }

    private final void i() {
        HashMap r0 = new HashMap(j());
        j().clear();
        Iterator r1 = r0.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L19;
        Map.Entry r2 = (Map.Entry) r1.next();
        ArrayList r3 = new ArrayList();
        Object r4 = r2.getValue();
        Intrinsics.checkNotNullExpressionValue(r4, "entry.value");
        r3.addAll((Collection) r4);
        Object r5 = r2.getValue();
        Intrinsics.checkNotNullExpressionValue(r5, "entry.value");
        Iterator r6 = ((Iterable) r5).iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        FurnitureResourceInfo r7 = (FurnitureResourceInfo) r6.next();
        if (r7.isFileValid() == true) goto L10;
        if (r7.getState() != FurnitureResourceInfo.State.FAIL) goto L7;
        r3.remove(r7);
        k().b(r7.getUrl());
        Object r8 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r8, "entry.key");
        g((IComGameCallAppCallBack) r8, r7);
        goto L7
    L10:
        r3.remove(r7);
        k().b(r7.getUrl());
        Object r9 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r9, "entry.key");
        h((IComGameCallAppCallBack) r9, r7);
        goto L7
    L15:
        if ((!r3.isEmpty()) == true) goto L16;
        Object r10 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r10, "entry.key");
        f((IComGameCallAppCallBack) r10);
        goto L4
    L16:
        AbstractMap r11 = j();
        Object r12 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r12, "entry.key");
        r11.put(r12, r3);
        goto L4
    L19:
        if (j().isEmpty() == false) goto L36;
        k().a();
        return;
    }

    private final ConcurrentHashMap<IComGameCallAppCallBack, List<FurnitureResourceInfo>> j() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    private final com.yy.base.event.kvo.helper.a k() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("GetFurnitureResourceHandler", "callApp：" + r6, new Object[0]);
        if (u.O() == false) goto L5;
        u.S(new b(r6, r7, this));
        return;
    L5:
        List<String> r0 = com.yy.base.utils.json.a.i(new JSONObject(r6).optString("resourceUrls"), String.class);
        if (u.O() == false) goto L29;
        if (r0 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        m.d("GetFurnitureResourceHandler", "illegal reqJson: " + r6, new Object[0]);
        r7.callGame(JsonParam.Companion.b(-1, "illegal req param"));
        return;
    L15:
        com.duowan.hiyo.furniture.base.c r8 = (com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class);
        Intrinsics.checkNotNullExpressionValue(r0, "resourceUrls");
        List<FurnitureResourceInfo> r9 = r8.l2(r0);
        m.l("GetFurnitureResourceHandler", "getResources, list=" + r9, new Object[0]);
        ArrayList r1 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L17:
        if (r10.hasNext() == false) goto L23;
        FurnitureResourceInfo r2 = (FurnitureResourceInfo) r10.next();
        if (r2.isFileValid() == true) goto L20;
        r1.add(r2);
        goto L17
    L20:
        c(this, r7, r2);
        goto L17
    L23:
        if (r1.isEmpty() == false) goto L25;
        b(this, r7);
        return;
    L25:
        m.l("GetFurnitureResourceHandler", "getResource map.size: " + d(this).size() + ", info size: " + r1.size(), new Object[0]);
        d(this).put(r7, r1);
        Iterator r11 = r1.iterator();
    L27:
        if (r11.hasNext() == false) goto L41;
        FurnitureResourceInfo r12 = (FurnitureResourceInfo) r11.next();
        e(this).e(r12.getUrl(), r12);
        goto L27
    L41:
        return;
    L9:
        if (r0.isEmpty() == true) goto L12;
        r4 = false;
        goto L13
    L29:
        u.W(new c(r0, r6, r7, this));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.getFurnitureResource;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getFurnitureResourceCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getFurnitureResources";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getFurnitureResources.callback";
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = FurnitureResourceInfo.class)
    public final void onUpdateState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        e r0 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r0, "event.source<FurnitureResourceInfo>()");
        FurnitureResourceInfo r1 = (FurnitureResourceInfo) r0;
        if (g.e() == false) goto L6;
        m.l("GetFurnitureResourceHandler", "onUpdateState old: " + r4.p() + " info: " + r1, new Object[0]);
    L6:
        if (r1.getState() != FurnitureResourceInfo.State.FAIL) goto L8;
    L9:
        i();
        return;
    L8:
        if (r1.getState() == FurnitureResourceInfo.State.SUCCESS) goto L9;
    }
}
