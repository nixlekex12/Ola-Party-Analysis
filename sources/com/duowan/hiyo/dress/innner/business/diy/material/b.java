package com.duowan.hiyo.dress.innner.business.diy.material;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.p1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.b b;

    @NotNull
    private final p1 c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public b(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.b r3, @NotNull p1 r4) {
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

    public /* synthetic */ b(ViewGroup r1, com.duowan.hiyo.dress.innner.business.diy.callback.b r2, p1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = p1.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.duowan.hiyo.dress.innner.business.diy.callback.b r3 = r1.b;
        String r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.d.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        u(r1);
    }

    public void u(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        com.yy.base.imageloader.g.C(this.c.b, r8, (int) (((double) a1.f().j()) * 0.5d), (int) (((double) a1.f().j()) * 0.5d));
    }
}
