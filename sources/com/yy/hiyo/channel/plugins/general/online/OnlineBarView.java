package com.yy.hiyo.channel.plugins.general.online;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OnlineBarView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.c d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @Nullable
    private Function0<Unit> g;

    @Nullable
    private Function1<? super MemberWithStatus, Unit> h;

    @Nullable
    private Function0<Unit> i;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.i() == true) goto L7;
            if (r6 == 0) goto L8;
            r2.left = CommonExtensionsKt.d(-12).intValue();
        L9:
            r2.right = 0;
            return;
        L8:
            r2.left = 0;
            goto L9
        L7:
            if (r6 == 0) goto L8;
            r2.left = 0;
            r2.right = CommonExtensionsKt.d(-12).intValue();
        }
    }

    @JvmOverloads
    public OnlineBarView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.c r7 = com.yy.hiyo.channel.plugins.general.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gen…arLayoutBinding::inflate)");
        this.d = r7;
        this.f = new me.drakeet.multitype.f();
        r7.getRoot().setBackgroundResource(R.drawable.bg_online_bar);
        v3();
        r7.b.setOnClickListener(new com.yy.hiyo.channel.plugins.general.online.a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.general.databinding.c.b(r8, this);
        goto L7
    }

    public /* synthetic */ OnlineBarView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(OnlineBarView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(OnlineBarView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View r3 = r1.d.getRoot();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        com.yy.weight.extensions.k.E(r3);
        Function0<Unit> r4 = r1.g;
        if (r4 == null) goto L6;
        r4.invoke();
        return;
    }

    public static final /* synthetic */ void t3(OnlineBarView r0, MemberWithStatus r1) {
        r0.w3(r1);
    }

    public static final /* synthetic */ void u3(OnlineBarView r0) {
        r0.y3();
    }

    private final void v3() {
        this.d.c.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.d.c.setAdapter(this.f);
        this.f.w(MemberWithStatus.class, l.f.a(new OnlineBarView$initRecyclerView$1(this)));
        this.f.w(h.class, j.d.a(new OnlineBarView$initRecyclerView$2(this)));
        this.d.c.addItemDecoration(new a());
    }

    private final void w3(MemberWithStatus r2) {
        Function1<? super MemberWithStatus, Unit> r0 = this.h;
        if (r0 == null) goto L6;
        r0.invoke(r2);
        return;
    }

    private final void y3() {
        Function0<Unit> r0 = this.i;
        if (r0 == null) goto L6;
        r0.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnCollapsed() {
        return this.g;
    }

    @Nullable
    public final Function1<MemberWithStatus, Unit> getOnItemClick() {
        return this.h;
    }

    @Nullable
    public final Function0<Unit> getOnMoreClick() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<MemberWithStatus> r3) {
        Intrinsics.checkNotNullParameter(r3, "onlines");
        List<?> r0 = new ArrayList();
        r0.addAll(r3);
        if (r0.size() <= 19) goto L5;
        r0 = r0.subList(0, 19);
        r0.add(new h());
    L5:
        this.f.y(r0);
        this.f.notifyDataSetChanged();
    }

    public final void setOnCollapsed(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }

    public final void setOnItemClick(@Nullable Function1<? super MemberWithStatus, Unit> r1) {
        this.h = r1;
    }

    public final void setOnMoreClick(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }
}
