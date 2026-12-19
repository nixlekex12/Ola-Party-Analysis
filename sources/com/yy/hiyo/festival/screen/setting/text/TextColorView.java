package com.yy.hiyo.festival.screen.setting.text;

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
import com.yy.hiyo.channel.plugins.festival.databinding.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TextColorView extends YYConstraintLayout {

    @NotNull
    private final j d;

    @NotNull
    private final f f;
    private int g;

    @Nullable
    private Function2<? super TextColorBean, ? super Integer, Unit> h;

    @Nullable
    private com.yy.hiyo.festival.base.b i;

    @Nullable
    private Function0<Unit> j;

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
            if (e0.i() == true) goto L6;
            if (r6 == 0) goto L9;
            r2.left = CommonExtensionsKt.d(20).intValue();
            return;
        L9:
            return;
        L6:
            if (r6 == 0) goto L11;
            r2.right = CommonExtensionsKt.d(20).intValue();
            return;
        }
    }

    @JvmOverloads
    public TextColorView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j r7 = j.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ctorViewBinding::inflate)");
        this.d = r7;
        this.f = new f();
        s3(r4);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ void r3(TextColorView r0, TextColorBean r1, int r2) {
        r0.t3(r1, r2);
    }

    private final void s3(Context r4) {
        this.d.b.setLayoutManager(new LinearLayoutManager(r4, 0, false));
        this.d.b.setAdapter(this.f);
        this.f.w(TextColorBean.class, b.g.a(new TextColorView$initRecyclerView$1(this)));
        this.d.b.addItemDecoration(new a());
    }

    private final void t3(TextColorBean r5, int r6) {
        if (this.g != r6) goto L5;
        return;
    L5:
        if (r5.isLocked() == false) goto L9;
        Function0<Unit> r7 = this.j;
        if (r7 == null) goto L28;
        r7.invoke();
        return;
    L28:
        return;
    L9:
        int r0 = this.f.s().size();
        int r1 = this.g;
        if (r1 < 0) goto L13;
        if (r1 >= r0) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == false) goto L23;
        Object r3 = this.f.s().get(this.g);
        if ((r3 instanceof TextColorBean) == false) goto L18;
        TextColorBean r4 = (TextColorBean) r3;
    L19:
        if (r4 == null) goto L22;
        r4.setSelected(false);
    L22:
        this.f.notifyItemChanged(this.g);
        goto L23
    L18:
        r4 = null;
    L23:
        r5.setSelected(true);
        this.g = r6;
        this.f.notifyItemChanged(r6);
        Function2<? super TextColorBean, ? super Integer, Unit> r8 = this.h;
        if (r8 == null) goto L30;
        r8.invoke(r5, Integer.valueOf(r6));
        return;
    L30:
        return;
    L13:
        r2 = false;
        goto L14
    }

    @Nullable
    public final Function2<TextColorBean, Integer, Unit> getOnSelectedChangeListener() {
        return this.h;
    }

    @Nullable
    public final Function0<Unit> getOnUnlockListener() {
        return this.j;
    }

    @Nullable
    public final com.yy.hiyo.festival.base.b getParams() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull List<TextColorBean> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Iterator<TextColorBean> r0 = r4.iterator();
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

    public final void setOnSelectedChangeListener(@Nullable Function2<? super TextColorBean, ? super Integer, Unit> r1) {
        this.h = r1;
    }

    public final void setOnUnlockListener(@Nullable Function0<Unit> r1) {
        this.j = r1;
    }

    public final void setParams(@Nullable com.yy.hiyo.festival.base.b r1) {
        this.i = r1;
    }
}
