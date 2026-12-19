package com.duowan.hiyo.dress.innner.business.diy.material;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyMaterialPanel extends YYConstraintLayout {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.b d;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private e0 g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final y j;

    public static final class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ DiyMaterialPanel a;

        a(DiyMaterialPanel r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.L3();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.N3();
        }
    }

    public final class b extends BaseItemBinder<String, com.duowan.hiyo.dress.innner.business.diy.material.b> {
        final /* synthetic */ DiyMaterialPanel b;

        public b(DiyMaterialPanel r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected com.duowan.hiyo.dress.innner.business.diy.material.b q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new com.duowan.hiyo.dress.innner.business.diy.material.b(r8, this.b.getCallback(), null, 4, null);
        }
    }

    public final class c extends BaseItemBinder<com.duowan.hiyo.dress.innner.business.diy.bean.a, n> {
        final /* synthetic */ DiyMaterialPanel b;

        public c(DiyMaterialPanel r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected n q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new n(r8, this.b.getCallback(), null, 4, null);
        }
    }

    public DiyMaterialPanel(@NotNull final Context r6, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.b r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6);
        this.d = r7;
        this.f = kotlin.k.b(new DiyMaterialPanel$mPanel$2(r6));
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = new me.drakeet.multitype.f();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        y r9 = y.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…alsPanelBinding::inflate)");
        this.j = r9;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        getMPanel().setCanHideOutside(false);
        getMPanel().setOnClickListener(new f());
        r9.b.setOnClickListener(new g(this));
        r9.d.setLayoutManager(new GridLayoutManager(r6, 3));
        this.i.v(String.class).c(new me.drakeet.multitype.d[]{new b(this)}).b(new h(this));
        this.i.v(com.duowan.hiyo.dress.innner.business.diy.bean.a.class).c(new me.drakeet.multitype.d[]{new c(this)}).b(new i(this));
        r9.c.U(new a(this));
        r9.f.setOnStatusClickListener(new j(this));
        r9.d.setAdapter(this.i);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = y.c(r10, this, true);
        goto L7
    }

    private static final void B3(DiyMaterialPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.K3(true);
    }

    private static final Class C3(DiyMaterialPanel r0, int r1, String r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "t");
        new b(r0);
        return b.class;
    }

    private static final Class D3(DiyMaterialPanel r0, int r1, com.duowan.hiyo.dress.innner.business.diy.bean.a r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "t");
        new c(r0);
        return c.class;
    }

    private static final void H3(DiyMaterialPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N3();
    }

    private final void J3(boolean r2) {
        this.j.c.K(r2);
    }

    private static final void M3(DiyMaterialPanel r1, com.yy.appbase.data.n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j.c.r();
        if (r2 == null) goto L6;
        r1.J3(r2.e());
        return;
    }

    private static final void O3(DiyMaterialPanel r0, com.yy.appbase.data.n r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j.c.w();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.f.getValue();
    }

    public static /* synthetic */ void r3(DiyMaterialPanel r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        z3(r0);
    }

    private final void setData(com.yy.base.event.kvo.list.a<String> r3) {
        ArrayList r0 = new ArrayList();
        r0.add(new com.duowan.hiyo.dress.innner.business.diy.bean.a());
        r0.addAll(r3);
        this.i.y(r0);
        this.i.notifyDataSetChanged();
    }

    public static /* synthetic */ void t3(DiyMaterialPanel r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void u3(DiyMaterialPanel r0, com.yy.appbase.data.n r1) {
        O3(r0, r1);
    }

    public static /* synthetic */ Class v3(DiyMaterialPanel r0, int r1, String r2) {
        return C3(r0, r1, r2);
    }

    public static /* synthetic */ void w3(DiyMaterialPanel r0, com.yy.appbase.data.n r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ Class y3(DiyMaterialPanel r0, int r1, com.duowan.hiyo.dress.innner.business.diy.bean.a r2) {
        return D3(r0, r1, r2);
    }

    private static final void z3(View r0) {
    }

    public final void K3(boolean r3) {
        e0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.jc(getMPanel(), r3);
    L5:
        this.h.a();
    }

    public final void L3() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L6:
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).Je(true, new l(this));
    }

    public final void N3() {
        J3(true);
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).Je(false, new k(this));
    }

    public final void P3(@Nullable e0 r3) {
        this.g = r3;
        this.h.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
        if (r3 == null) goto L5;
        r3.Ac(getMPanel(), true);
    L5:
        N3();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.diy.callback.b getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_materialList", sourceClass = DiyModuleData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        setData(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getMaterialList());
    }
}
