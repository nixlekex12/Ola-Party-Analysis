package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetActsByPidReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ActView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.d d;

    @Nullable
    private String f;
    private me.drakeet.multitype.f g;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ ActView a;

        a(ActView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            super.getItemOffsets(r4, r5, r6, r7);
            int r8 = r6.getChildAdapterPosition(r5);
            me.drakeet.multitype.f r9 = null;
            if (e0.i() == true) goto L14;
            if (r8 != 0) goto L6;
            Number r10 = CommonExtensionsKt.d(15);
        L7:
            r4.left = r10.intValue();
            me.drakeet.multitype.f r11 = ActView.t3(this.a);
            if (r11 != null) goto L10;
            Intrinsics.x("adapter");
        L12:
            if (r8 != (r9.getItemCount() - 1)) goto L25;
            r4.right = CommonExtensionsKt.d(15).intValue();
            return;
        L25:
            return;
        L10:
            r9 = r11;
            goto L12
        L6:
            r10 = CommonExtensionsKt.d(10);
            goto L7
        L14:
            if (r8 != 0) goto L16;
            Number r12 = CommonExtensionsKt.d(15);
        L17:
            r4.right = r12.intValue();
            me.drakeet.multitype.f r13 = ActView.t3(this.a);
            if (r13 != null) goto L20;
            Intrinsics.x("adapter");
        L22:
            if (r8 != (r9.getItemCount() - 1)) goto L27;
            r4.left = CommonExtensionsKt.d(15).intValue();
            return;
        L27:
            return;
        L20:
            r9 = r13;
            goto L22
        L16:
            r12 = CommonExtensionsKt.d(10);
            goto L17
        }
    }

    @JvmOverloads
    public ActView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.d r7 = com.yy.hiyo.channel.plugins.family.databinding.d.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…duleViewBinding::inflate)");
        this.d = r7;
        setBackgroundColor(-1);
        w3();
        r7.c.setOnClickListener(new com.yy.hiyo.channel.plugins.family.home.view.a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.family.databinding.d.b(r8, this);
        goto L7
    }

    private final void V2(List<com.yy.hiyo.cactivity.base.bean.a> r4) {
        if (r.f(r4) == false) goto L5;
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        me.drakeet.multitype.f r0 = this.g;
        me.drakeet.multitype.f r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("adapter");
        r0 = null;
    L8:
        Intrinsics.e(r4);
        r0.y(r4);
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("adapter");
    L12:
        r1.notifyDataSetChanged();
        com.yy.weight.extensions.k.Y(this);
        com.yy.hiyo.channel.plugins.family.base.g.a.t();
        return;
    L11:
        r1 = r5;
        goto L12
    }

    public static /* synthetic */ void r3(ActView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(ActView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r3 = r1.f;
        if (r3 == null) goto L6;
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).N7().b(new com.yy.hiyo.cactivity.base.param.d(r3));
        com.yy.hiyo.channel.plugins.family.base.g.a.s();
        return;
    }

    public static final /* synthetic */ me.drakeet.multitype.f t3(ActView r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.d u3(ActView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void v3(ActView r0, List r1) {
        r0.V2(r1);
    }

    private final void w3() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.w(com.yy.hiyo.cactivity.base.bean.a.class, FamilyActItemVH.f.a(new ActView$initAdapter$1(this)));
        YYRecyclerView r1 = this.d.b;
        me.drakeet.multitype.f r2 = this.g;
        if (r2 != null) goto L5;
        Intrinsics.x("adapter");
        r2 = null;
    L5:
        r1.setAdapter(r2);
        GridLayoutManager r3 = new GridLayoutManager(getContext(), 1, 0, false);
        this.d.b.setLayoutManager(r3);
        this.d.b.addItemDecoration(new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void y3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        this.f = r4;
        Page r0 = new Page.Builder().limit(2L).offset(0L).snap(0L).build();
        GetActsByPidReq r5 = new GetActsByPidReq.Builder().pid(r4).page(r0).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((l) r2)).i(r5).a().a(new ActView$requestData$1(this)).a(new ActView$requestData$2(this));
    }
}
