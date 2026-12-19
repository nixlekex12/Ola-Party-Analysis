package com.yy.hiyo.festival.screen.setting.predefined;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.plugins.festival.databinding.h;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PredefinedView extends YYConstraintLayout {

    @NotNull
    private final h d;

    @NotNull
    private final f f;
    private int g;

    @Nullable
    private Function1<? super PredefinedBean, Unit> h;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ PredefinedView a;

        a(PredefinedView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.i() == true) goto L10;
            if (r6 == 0) goto L6;
            Number r7 = CommonExtensionsKt.d(10);
        L7:
            r2.left = r7.intValue();
            if (r6 != (PredefinedView.r3(this.a).getItemCount() - 1)) goto L17;
            r2.right = CommonExtensionsKt.d(15).intValue();
            return;
        L17:
            return;
        L6:
            r7 = CommonExtensionsKt.d(15);
            goto L7
        L10:
            if (r6 == 0) goto L12;
            Number r8 = CommonExtensionsKt.d(10);
        L13:
            r2.right = r8.intValue();
            if (r6 != (PredefinedView.r3(this.a).getItemCount() - 1)) goto L19;
            r2.left = CommonExtensionsKt.d(15).intValue();
            return;
        L19:
            return;
        L12:
            r8 = CommonExtensionsKt.d(15);
            goto L13
        }
    }

    @JvmOverloads
    public PredefinedView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h r7 = h.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…inedViewBinding::inflate)");
        this.d = r7;
        this.f = new f();
        this.g = -1;
        t3(r4);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ f r3(PredefinedView r0) {
        return r0.f;
    }

    public static final /* synthetic */ void s3(PredefinedView r0, PredefinedBean r1, int r2) {
        r0.u3(r1, r2);
    }

    private final void t3(Context r4) {
        this.d.b.setLayoutManager(new LinearLayoutManager(r4, 0, false));
        this.d.b.setAdapter(this.f);
        this.f.w(PredefinedBean.class, b.g.a(new PredefinedView$initRecyclerView$1(this)));
        this.d.b.addItemDecoration(new a(this));
    }

    private final void u3(PredefinedBean r5, int r6) {
        if (this.g == r6) goto L21;
        int r0 = this.f.s().size();
        int r1 = this.g;
        if (r1 < 0) goto L8;
        if (r1 >= r0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L17;
        Object r3 = this.f.s().get(this.g);
        if ((r3 instanceof PredefinedBean) == false) goto L13;
        PredefinedBean r4 = (PredefinedBean) r3;
    L14:
        if (r4 == null) goto L17;
        r4.setSelected(false);
        goto L17
    L13:
        r4 = null;
    L17:
        r5.setSelected(true);
        this.g = r6;
        Function1<? super PredefinedBean, Unit> r7 = this.h;
        if (r7 == null) goto L22;
        r7.invoke(r5);
        return;
    L22:
        return;
    L8:
        r2 = false;
        goto L9
    }

    public final int getCurSelected() {
        return this.g;
    }

    @Nullable
    public final Function1<PredefinedBean, Unit> getOnSelectedChangeListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setCurSelected(int r1) {
        this.g = r1;
    }

    public final void setData(@NotNull List<PredefinedBean> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Iterator<PredefinedBean> r0 = r4.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().isSelected() == true) goto L10;
        r1 = r1 + 1;
    L10:
        this.g = r1;
        this.f.y(r4);
        this.f.notifyDataSetChanged();
        return;
    L9:
        r1 = -1;
        goto L10
    }

    public final void setOnSelectedChangeListener(@Nullable Function1<? super PredefinedBean, Unit> r1) {
        this.h = r1;
    }
}
