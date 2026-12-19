package com.yy.hiyo.channel.module.recommend.partymaster;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.recommend.bean.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.databinding.c2;
import com.yy.hiyo.channel.module.recommend.v2.common.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyMasterListPage extends YYFrameLayout implements com.yy.appbase.common.event.b {

    @NotNull
    private final k a;

    @NotNull
    private final c2 b;

    @NotNull
    private final List<n> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final kotlin.j f;

    public PartyMasterListPage(@NotNull Context r4, @NotNull k r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "actionHandler");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        c2 r7 = c2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.b = r7;
        ArrayList r8 = new ArrayList();
        this.c = r8;
        this.d = new me.drakeet.multitype.f(r8);
        this.f = kotlin.k.b(new PartyMasterListPage$thisEventHandlerProvider$2(this));
        uc();
        pc();
        r7.b.setRequestCallback(new g(this));
        refresh();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = c2.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(PartyMasterListPage r0, int r1) {
        mc(r0, r1);
    }

    private final PartyMasterListPage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (PartyMasterListPage$thisEventHandlerProvider$2.a) this.f.getValue();
    }

    public static /* synthetic */ void hc(PartyMasterListPage r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void jc(PartyMasterListPage r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void lc(PartyMasterListPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        qc(r0, r1);
    }

    private static final void mc(PartyMasterListPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.refresh();
    }

    private final void pc() {
        this.d.w(n.class, com.yy.hiyo.channel.module.recommend.partymaster.viewholder.b.g.a(getThisEventHandlerProvider()));
        this.b.c.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        this.b.c.addItemDecoration(new l(CommonExtensionsKt.d(10).intValue()));
        this.b.c.setAdapter(this.d);
        this.b.d.R(new h(this));
    }

    private static final void qc(PartyMasterListPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.loadMore();
    }

    private final void uc() {
        this.b.f.setLeftTitle(getResources().getString(R.string.party_master_list_title));
        this.b.f.C3(R.drawable.icon_nav_back, new i(this));
        this.b.f.D3(R.drawable.icon_party_master_help, new j(this));
    }

    private static final void wc(PartyMasterListPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.xK();
    }

    private static final void xc(PartyMasterListPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r3 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        new com.yy.hiyo.channel.module.recommend.partymaster.dialog.c(r3).show();
    }

    public final void Ac(@NotNull List<? extends n> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((!r3.isEmpty()) == false) goto L5;
        this.c.addAll(r3);
        this.d.notifyItemInserted(this.c.size() - r3.size());
        this.b.d.r();
        return;
    L5:
        this.b.d.v();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r9, @Nullable Map<String, ? extends Object> r10) {
        Intrinsics.checkNotNullParameter(r9, "event");
        if ((r9 instanceof m) == false) goto L16;
        m r11 = (m) r9;
        EnterParam.b r0 = EnterParam.of(r11.a().getId());
        r0.Z(19).a0(new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "2", null, 4, null));
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).n1(r11.b()) == false) goto L8;
        r0.o0("from_radio_video", Boolean.TRUE);
    L8:
        if ((r11.a() instanceof y0) == false) goto L10;
        r0.o0("is_live", Boolean.TRUE);
    L10:
        r0.h0("57");
        r0.Z(52);
        r0.o0("party_master_uid", Long.valueOf(r11.a().getOwnerUid()));
        if (r10 == null) goto L13;
        Object r12 = r10.get("type");
    L14:
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.String");
        com.yy.hiyo.channel.module.recommend.v2.common.b r2 = com.yy.hiyo.channel.module.recommend.v2.common.b.a;
        EnterParam r1 = r0.V();
        Intrinsics.checkNotNullExpressionValue(r1, "enterParamBuilder.build()");
        r2.d(r1, r11.a(), null);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "talent_card_enterroom").p("roomid", r11.a().getId()).p("talent_type", (String) r12));
        return;
    L13:
        r12 = null;
        goto L14
    }

    public final void refresh() {
        this.b.b.showLoading();
        this.a.vy();
    }

    public final void setData(@NotNull List<? extends n> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b.b.hideAllStatus();
        if (r2.isEmpty() == false) goto L5;
        this.b.b.showNoData();
        return;
    L5:
        this.c.clear();
        this.c.addAll(r2);
        this.d.notifyDataSetChanged();
    }

    public final void showError() {
        this.b.b.showError();
    }
}
