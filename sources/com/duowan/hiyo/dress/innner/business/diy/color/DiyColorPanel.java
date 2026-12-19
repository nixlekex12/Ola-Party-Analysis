package com.duowan.hiyo.dress.innner.business.diy.color;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyColorPanel extends YYConstraintLayout {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.a d;

    @NotNull
    private final j f;

    @Nullable
    private e0 g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final f i;

    @NotNull
    private final v j;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            int r8 = r6.getChildAdapterPosition(r5);
            float r9 = 0;
            int r0 = w0.d(r9);
            int r10 = w0.d(r9);
            int r11 = r8 % 5;
            if (r11 != 0) goto L6;
            r0 = w0.d(5);
        L8:
            r4.set(r0, 0, r10, w0.d(20));
            return;
        L6:
            if (r11 != 4) goto L8;
            r10 = w0.d(5);
            goto L8
        }
    }

    public final class b extends BaseItemBinder<String, com.duowan.hiyo.dress.innner.business.diy.color.b> {
        final /* synthetic */ DiyColorPanel b;

        public b(DiyColorPanel r1) {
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
        protected com.duowan.hiyo.dress.innner.business.diy.color.b q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new com.duowan.hiyo.dress.innner.business.diy.color.b(r8, this.b.getCallback(), null, 4, null);
        }
    }

    public DiyColorPanel(@NotNull final Context r6, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.a r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r6);
        this.d = r7;
        this.f = k.b(new DiyColorPanel$mPanel$2(r6));
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = new f();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        v r9 = v.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…lorPanelBinding::inflate)");
        this.j = r9;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        getMPanel().setCanHideOutside(false);
        r9.b.setOnClickListener(new c(this));
        getMPanel().setOnClickListener(new d());
        r9.c.setLayoutManager(new GridLayoutManager(r6, 5));
        this.i.v(String.class).c(new me.drakeet.multitype.d[]{new b(this)}).b(new e(this));
        r9.c.setAdapter(this.i);
        r9.c.addItemDecoration(new a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = v.c(r10, this, true);
        goto L7
    }

    private final l getMPanel() {
        return (l) this.f.getValue();
    }

    public static /* synthetic */ void r3(DiyColorPanel r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        v3(r0);
    }

    private final void setData(com.yy.base.event.kvo.list.a<String> r2) {
        this.i.y(r2);
        this.i.notifyDataSetChanged();
    }

    public static /* synthetic */ Class t3(DiyColorPanel r0, int r1, String r2) {
        return w3(r0, r1, r2);
    }

    private static final void u3(DiyColorPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.hiido.a.a.a();
        r0.y3(true);
    }

    private static final void v3(View r0) {
    }

    private static final Class w3(DiyColorPanel r0, int r1, String r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "t");
        new b(r0);
        return b.class;
    }

    private final void y3(boolean r3) {
        e0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.jc(getMPanel(), r3);
    L5:
        this.h.a();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.diy.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_colorList", sourceClass = DiyModuleData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        setData(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getColorList());
    }

    public final void z3(@Nullable e0 r3) {
        this.g = r3;
        this.h.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
        if (r3 == null) goto L6;
        r3.Ac(getMPanel(), true);
        return;
    }
}
