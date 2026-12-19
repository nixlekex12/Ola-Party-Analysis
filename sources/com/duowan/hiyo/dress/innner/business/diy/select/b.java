package com.duowan.hiyo.dress.innner.business.diy.select;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.v1;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<CommodityItem> {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.d b;

    @NotNull
    private final v1 c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public b(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.d r3, @NotNull v1 r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        Intrinsics.checkNotNullParameter(r4, "vb");
        super(r4.b());
        this.b = r3;
        this.c = r4;
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r5;
        r4.b.setOnClickListener(new a(this));
        r5.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
    }

    public /* synthetic */ b(ViewGroup r1, com.duowan.hiyo.dress.innner.business.diy.callback.d r2, v1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = v1.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.duowan.hiyo.dress.innner.business.diy.callback.d r3 = r1.b;
        CommodityItem r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.gx(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.d.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommodityItem r1) {
        u(r1);
    }

    public void u(@NotNull CommodityItem r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        g.C(this.c.b, r9.getIcon(), (int) (((double) a1.f().j()) * 0.5d), (int) (((double) a1.f().j()) * 0.5d));
        YYTextView r0 = this.c.c;
        String r10 = r9.getName();
        if (r10 != null) goto L6;
        r10 = "";
    L6:
        r0.setText(r10);
    }

    @KvoMethodAnnotation(name = "kvo_select_item", sourceClass = DiyModuleData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        CommodityItem r7 = ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getSelectCommodityItem();
        boolean r0 = false;
        if (r7 == null) goto L11;
        com.duowan.hiyo.virtualmall.resource.a r8 = r7.getIdKey();
        if (r8 == null) goto L11;
        if (r8.a() != getData().getIdKey().a()) goto L11;
        if (r8.b() != getData().getIdKey().b()) goto L11;
        r0 = true;
    L11:
        this.c.b.setSelected(r0);
    }
}
