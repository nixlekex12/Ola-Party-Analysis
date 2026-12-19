package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.gamelist.home.adapter.item.b<BbsPostItemData> {

    @NotNull
    public static final C1879a h = null;

    @NotNull
    private final Function1<BbsPostItemData, Unit> f;
    private long g;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.bbspost.a$a, reason: collision with other inner class name */
    public static final class C1879a {
        private C1879a() {
        }

        public /* synthetic */ C1879a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new C1879a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull View r3, @NotNull Function1<? super BbsPostItemData, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "onClickAction");
        super(r3);
        this.f = r4;
        com.yy.weight.press.d.c(r3);
        k.z(r3, 0.4f, CommonExtensionsKt.d(4).floatValue(), CommonExtensionsKt.d(5).floatValue());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        I((BbsPostItemData) r1);
    }

    protected void I(@NotNull BbsPostItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.C(r2);
        this.f.invoke(r2);
    }

    protected final void J(@NotNull BbsPostItemData r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_module_show").p("post_id", r4.getPostId()).p("token", r4.getPost().getToken());
        AModuleData r6 = r4.moduleData;
        if (r6 == null) goto L5;
        String r7 = r6.title;
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("module_name", r7).p("num_id", String.valueOf(r5)).p("post_pg_source", com.yy.hiyo.bbs.base.d.a.b(22)));
        return;
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        BbsPostItemData r0 = w();
        String r1 = null;
        if (r0 == null) goto L5;
        BasePostInfo r3 = r0.getPost();
    L6:
        StringBuilder r2 = new StringBuilder();
        r2.append("ONItemHide ");
        BbsPostItemData r4 = w();
        if (r4 == null) goto L9;
        r1 = r4.getName();
    L9:
        r2.append(r1);
        m.l("BbsPostItemHolder", r2.toString(), new Object[0]);
        if (this.g <= 0) goto L14;
        if (r3 == null) goto L15;
        ((com.yy.hiyo.bbs.base.service.h) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.h.class)).bj(r3, 22, System.currentTimeMillis() - this.g, -1, getAdapterPosition());
        this.g = 0;
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ONItemShow ");
        BbsPostItemData r1 = w();
        if (r1 == null) goto L5;
        String r2 = r1.getName();
    L6:
        r0.append(r2);
        m.l("BbsPostItemHolder", r0.toString(), new Object[0]);
        this.g = System.currentTimeMillis();
        return;
    L5:
        r2 = null;
        goto L6
    }
}
