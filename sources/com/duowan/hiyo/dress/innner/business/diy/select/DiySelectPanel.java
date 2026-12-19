package com.duowan.hiyo.dress.innner.business.diy.select;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.a0;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiySelectPanel extends YYConstraintLayout {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.d d;

    @NotNull
    private final j f;

    @Nullable
    private DefaultWindow g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final a0 j;

    public static final class a extends l.f {
        final /* synthetic */ DiySelectPanel a;

        a(DiySelectPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
            this.a.getCallBack().onHidden();
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            float r7 = 5;
            int r8 = w0.d(r7);
            int r9 = w0.d(r7);
            if ((r6 % 2) != 0) goto L5;
            r8 = w0.d(20);
        L6:
            r2.set(r8, 0, r9, 0);
            return;
        L5:
            r9 = w0.d(20);
            goto L6
        }
    }

    public final class c extends BaseItemBinder<CommodityItem, com.duowan.hiyo.dress.innner.business.diy.select.b> {
        final /* synthetic */ DiySelectPanel b;

        public c(DiySelectPanel r1) {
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
        protected com.duowan.hiyo.dress.innner.business.diy.select.b q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new com.duowan.hiyo.dress.innner.business.diy.select.b(r8, this.b.getCallBack(), null, 4, null);
        }
    }

    public DiySelectPanel(@NotNull final Context r5, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.d r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callBack");
        super(r5);
        this.d = r6;
        this.f = k.b(new DiySelectPanel$mPanel$2(r5));
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = new me.drakeet.multitype.f();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        a0 r8 = a0.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ectPanelBinding::inflate)");
        this.j = r8;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        r8.c.setOnClickListener(new com.duowan.hiyo.dress.innner.business.diy.select.c(this));
        r8.b().setOnClickListener(new d());
        getMPanel().setListener(new a(this));
        r8.d.setLayoutManager(new GridLayoutManager(r5, 2));
        r8.d.setAdapter(this.i);
        this.i.v(CommodityItem.class).c(new me.drakeet.multitype.d[]{new c(this)}).b(new e(this));
        r8.d.addItemDecoration(new b());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a0.c(r9, this, true);
        goto L7
    }

    private final l getMPanel() {
        return (l) this.f.getValue();
    }

    public static /* synthetic */ Class r3(DiySelectPanel r0, int r1, CommodityItem r2) {
        return w3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(DiySelectPanel r0, View r1) {
        u3(r0, r1);
    }

    private final void setData(com.yy.base.event.kvo.list.a<CommodityItem> r4) {
        this.i.y(r4);
        YYRecyclerView r0 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.selectRecy");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L11;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r4.size() <= 2) goto L7;
        String r5 = "360：296";
    L8:
        r2.B = r5;
        r0.setLayoutParams(r2);
        this.i.notifyDataSetChanged();
        return;
    L7:
        r5 = "360:182";
        goto L8
    L11:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public static /* synthetic */ void t3(View r0) {
        v3(r0);
    }

    private static final void u3(DiySelectPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.z();
    }

    private static final void v3(View r0) {
    }

    private static final Class w3(DiySelectPanel r0, int r1, CommodityItem r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "t");
        new c(r0);
        return c.class;
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.diy.callback.d getCallBack() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_diy_dress_list", sourceClass = DiyModuleData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        setData(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getDressList());
    }

    public final void x(@Nullable DefaultWindow r3) {
        this.g = r3;
        this.h.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }
}
