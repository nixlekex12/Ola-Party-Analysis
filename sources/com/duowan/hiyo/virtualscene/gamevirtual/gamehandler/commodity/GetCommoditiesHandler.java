package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.commodity;

import androidx.annotation.Keep;
import com.duowan.hiyo.virtualmall.resource.b;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class GetCommoditiesHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @Keep
    private static final class CommodityId {
        private final int category;
        private final long id;

        public CommodityId(int r1, long r2) {
            this.category = r1;
            this.id = r2;
        }

        public final int getCategory() {
            return this.category;
        }

        public final long getId() {
            return this.id;
        }
    }

    @Keep
    private static final class Param {

        @NotNull
        private final List<CommodityId> ids;

        public Param() {
            this.ids = r.m();
        }

        @NotNull
        public final List<CommodityId> getIds() {
            return this.ids;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ GetCommoditiesHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        public a(GetCommoditiesHandler r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetCommoditiesHandler.b(this.a, this.b, this.c);
        }
    }

    public GetCommoditiesHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    public static final /* synthetic */ void b(GetCommoditiesHandler r0, String r1, IComGameCallAppCallBack r2) {
        r0.c(r1, r2);
    }

    private final void c(String r8, final IComGameCallAppCallBack r9) {
        Param r0 = (Param) com.yy.base.utils.json.a.j(r8, Param.class);
        if (r0 == null) goto L19;
        List<CommodityId> r3 = r0.getIds();
        if (r3 != null) goto L7;
    L10:
        boolean r4 = true;
    L11:
        if (r4 == true) goto L19;
        List<CommodityId> r10 = r0.getIds();
        ArrayList r1 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L15:
        if (r11.hasNext() == false) goto L17;
        CommodityId r2 = (CommodityId) r11.next();
        r1.add(new com.duowan.hiyo.virtualmall.resource.a(r2.getId(), r2.getCategory()));
        goto L15
    L17:
        b.a.c((b) ServiceManagerProxy.getService(b.class), r1, false, new GetCommoditiesHandler$getCommodities$1(r9), new GetCommoditiesHandler$getCommodities$2(r9), 2, null);
        return;
    L7:
        if (r3.isEmpty() == true) goto L10;
        r4 = false;
    L19:
        m.d("GetCommoditiesHandler", "getCommodities illegal reqJson: %s", new Object[]{r8});
        r9.callGame(JsonParam.Companion.b(-1, "illegal req param"));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (u.O() == false) goto L5;
        u.S(new a(this, r2, r3));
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
        return "hg.getCommodities";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getCommodities.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
