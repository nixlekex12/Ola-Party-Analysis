package com.yy.hiyo.gamelist.home.tag;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SelectCategoryPanel extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.o d;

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
            r2.left = CommonExtensionsKt.d(5).intValue();
            r2.right = CommonExtensionsKt.d(5).intValue();
            r2.bottom = CommonExtensionsKt.d(10).intValue();
        }
    }

    public static final class b extends BaseItemBinder<m, com.yy.hiyo.gamelist.home.tag.b> {
        final /* synthetic */ Function1<m, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super m, Unit> r1) {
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
        protected com.yy.hiyo.gamelist.home.tag.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.home_select_game_category_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…elect_game_category_item)");
            return new com.yy.hiyo.gamelist.home.tag.b(r5, this.b);
        }
    }

    @JvmOverloads
    public SelectCategoryPanel(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SelectCategoryPanel(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.gamelist.databinding.o r8 = com.yy.hiyo.gamelist.databinding.o.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Hom…CategoryBinding::inflate)");
        this.d = r8;
        setBackgroundResource(R.color.color_f6f6f6);
        me.drakeet.multitype.f r9 = new me.drakeet.multitype.f();
        r8.c.addItemDecoration(new a());
        r8.c.setAdapter(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.gamelist.databinding.o.b(r10, this);
        goto L7
    }

    public /* synthetic */ SelectCategoryPanel(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(Function0 r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(Function0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$onCloseAction");
        r0.invoke();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull LiveData<List<m>> r4, @NotNull Function1<? super m, Unit> r5, @NotNull final Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "onClickAction");
        Intrinsics.checkNotNullParameter(r6, "onCloseAction");
        RecyclerView.Adapter r0 = this.d.c.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        final me.drakeet.multitype.f r1 = (me.drakeet.multitype.f) r0;
        r1.w(m.class, new b(r5));
        this.d.b.setOnClickListener(new y(r6));
        r4.j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.r(new SelectCategoryPanel$setData$$inlined$observe$1(r1)));
    }
}
