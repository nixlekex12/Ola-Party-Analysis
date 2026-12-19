package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.j;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.hiyo.gamelist.home.adapter.module.linear.f {
    public b(@NotNull ModuleContainer r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, true);
    }

    private final void V() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(INewHomeService::class.java)");
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) r0, null, 1, null);
    }

    private final void W(LinearModuleItemData r6, com.yy.appbase.common.event.a r7) {
        ArrayList r0 = new ArrayList();
        List<AItemData> r1 = r6.itemList;
        Intrinsics.checkNotNullExpressionValue(r1, "data.itemList");
        r0.addAll(r1);
        boolean r3 = true;
        if ((r7 instanceof c) == false) goto L15;
        int r8 = ((c) r7).a();
        if (r8 >= 0) goto L7;
    L9:
        r3 = false;
    L10:
        if (r3 == false) goto L29;
        m.l("BbsDiscoverPeopleModule", "deleteItemIndex " + r8, new Object[0]);
        r6.itemList.remove(r8);
        r0.remove(r8);
        S(r8);
        if (r0.isEmpty() == false) goto L30;
        v.r().e(com.yy.hiyo.gamelist.base.constants.b.h, r6);
        return;
    L30:
        return;
    L29:
        return;
    L7:
        if (r8 >= r0.size()) goto L9;
    L15:
        if ((r7 instanceof d) == false) goto L32;
        int r9 = ((d) r7).a();
        if (r9 >= 0) goto L19;
    L21:
        boolean r10 = false;
    L22:
        if (r10 == false) goto L33;
        m.l("BbsDiscoverPeopleModule", "followItemIndex " + r9, new Object[0]);
        int r11 = r9 + 1;
        if (r11 >= r.o(r0)) goto L34;
        Context r2 = getRecyclerView().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "recyclerView.context");
        j r12 = new j(r2);
        r12.setTargetPosition(r11);
        RecyclerView.m r13 = getRecyclerView().getLayoutManager();
        if (r13 == null) goto L35;
        r13.startSmoothScroll(r12);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L19:
        if (r9 >= r0.size()) goto L21;
        r10 = true;
        goto L22
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected void B(@Nullable com.yy.appbase.common.event.a r3) {
        T r0 = w();
        Intrinsics.checkNotNullExpressionValue(r0, "itemData");
        W((LinearModuleItemData) r0, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        X((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f
    protected boolean P() {
        return false;
    }

    protected void X(@NotNull LinearModuleItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        V();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_morebtn_click");
        String r5 = r4.moduleToken;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        i.O(r0.p("token", r5).p("source", "5"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        LinearModuleItemData r0 = (LinearModuleItemData) w();
        if (r0 == null) goto L7;
        List<AItemData> r1 = r0.itemList;
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L8:
        if (r2 <= 0) goto L17;
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_show").p("source", "5").p("page_show_source", "9");
        LinearModuleItemData r4 = (LinearModuleItemData) w();
        if (r4 == null) goto L12;
        String r5 = r4.moduleToken;
    L13:
        if (r5 != null) goto L15;
        r5 = "";
    L15:
        i.O(r3.p("token", r5));
        return;
    L12:
        r5 = null;
        goto L13
    L17:
        return;
    L7:
        r2 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewAttach() {
        super.onViewAttach();
        e.a.b(1);
    }
}
