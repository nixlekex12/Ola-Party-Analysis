package com.yy.hiyo.bbs.me;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MeHeaderHelper {

    @NotNull
    private final List<Object> a;
    private long b;

    @Nullable
    private RecyclerView c;

    @NotNull
    private final kotlin.j d;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
            Intrinsics.checkNotNullParameter(r5, "outRect");
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, "parent");
            Intrinsics.checkNotNullParameter(r8, "state");
            super.getItemOffsets(r5, r6, r7, r8);
            RecyclerView.a0 r9 = r7.findContainingViewHolder(r6);
            if (r9 == null) goto L5;
            int r10 = r9.getAdapterPosition();
        L6:
            RecyclerView.Adapter r11 = r7.getAdapter();
            boolean r12 = false;
            if (r11 == null) goto L9;
            int r13 = r11.getItemCount();
        L11:
            if (e0.f() == false) goto L21;
            if (r10 != 0) goto L14;
        L13:
            r5.left = CommonExtensionsKt.d(15).intValue();
            return;
        L14:
            if (1 > r10) goto L17;
            if (r10 >= r13) goto L17;
            r12 = true;
        L17:
            if (r12 == false) goto L31;
            r5.left = CommonExtensionsKt.d(10).intValue();
            if (r10 != (r13 - 1)) goto L32;
        L22:
            r5.right = CommonExtensionsKt.d(15).intValue();
            return;
        L32:
            return;
        L31:
            return;
        L21:
            if (r10 == 0) goto L22;
            if (1 > r10) goto L26;
            if (r10 >= r13) goto L26;
            r12 = true;
        L26:
            if (r12 == false) goto L34;
            r5.right = CommonExtensionsKt.d(10).intValue();
            if (r10 == (r13 - 1)) goto L13;
            return;
        L34:
            return;
        L9:
            r13 = 0;
            goto L11
        L5:
            r10 = -1;
            goto L6
        }
    }

    public MeHeaderHelper() {
        this.a = new ArrayList();
        this.d = kotlin.k.b(new MeHeaderHelper$adapter$2(this));
    }

    public static /* synthetic */ void a(MeHeaderHelper r0) {
        h(r0);
    }

    public static final /* synthetic */ List b(MeHeaderHelper r0) {
        return r0.a;
    }

    private final me.drakeet.multitype.f d() {
        return (me.drakeet.multitype.f) this.d.getValue();
    }

    private static final void h(MeHeaderHelper r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RecyclerView r4 = r3.c;
        if (r4 == null) goto L6;
        r4.setPadding(0, CommonExtensionsKt.d(15).intValue(), 0, CommonExtensionsKt.d(10).intValue());
        return;
    }

    @NotNull
    public final me.drakeet.multitype.f c(@NotNull RecyclerView r3) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        this.c = r3;
        com.yy.weight.extensions.k.Y(r3);
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r0).setMargins(0, 0, 0, 0);
        r3.setAdapter(d());
        return d();
    }

    public final void e(@NotNull RecyclerView r4) {
        Intrinsics.checkNotNullParameter(r4, "recyclerView");
    L4:
        if (r4.getItemDecorationCount() <= 0) goto L6;
        r4.removeItemDecorationAt(0);
        goto L4
    L6:
        r4.setLayoutManager(new LinearLayoutManager(r4.getContext(), 0, false));
        r4.addItemDecoration(new a());
    }

    public final void f() {
        if ((System.currentTimeMillis() - this.b) > 1500) goto L5;
    L7:
        this.b = System.currentTimeMillis();
        return;
    L5:
        if (this.a.size() <= 0) goto L7;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_top_module_show"));
        goto L7
    }

    public final void g(@NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e r4) {
        Intrinsics.checkNotNullParameter(r4, "tagTabBean");
        if ((!r4.b().isEmpty()) == false) goto L6;
        com.yy.base.taskexecutor.u.W(new c(this));
        this.a.clear();
        this.a.add(new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a(r4.a()));
        this.a.addAll(r4.b());
        d().notifyDataSetChanged();
        return;
    }
}
