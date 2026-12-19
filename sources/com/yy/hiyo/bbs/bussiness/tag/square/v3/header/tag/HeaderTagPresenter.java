package com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.hiyo.bbs.bussiness.tag.bean.o;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class HeaderTagPresenter extends BasePresenter<h> {

    @NotNull
    private final List<Object> a;
    private long b;

    @Nullable
    private RecyclerView c;

    @NotNull
    private final j d;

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

    public HeaderTagPresenter() {
        this.a = new ArrayList();
        this.d = k.b(new HeaderTagPresenter$adapter$2(this));
    }

    public static /* synthetic */ void Xe(HeaderTagPresenter r0) {
        df(r0);
    }

    public static final /* synthetic */ List Ye(HeaderTagPresenter r0) {
        return r0.a;
    }

    private final me.drakeet.multitype.f af() {
        return (me.drakeet.multitype.f) this.d.getValue();
    }

    private static final void df(HeaderTagPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RecyclerView r4 = r3.c;
        if (r4 == null) goto L6;
        r4.setPadding(0, CommonExtensionsKt.d(15).intValue(), 0, CommonExtensionsKt.d(10).intValue());
        return;
    }

    @NotNull
    public final me.drakeet.multitype.f Ze(@NotNull RecyclerView r3) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        this.c = r3;
        com.yy.weight.extensions.k.Y(r3);
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r0).setMargins(0, 0, 0, 0);
        r3.setAdapter(af());
        return af();
    }

    public final void bf(@NotNull RecyclerView r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
    L4:
        if (r3.getItemDecorationCount() <= 0) goto L6;
        r3.removeItemDecorationAt(0);
        goto L4
    L6:
        r3.setLayoutManager(new LinearLayoutManager(r3.getContext(), 0, false));
        r3.addItemDecoration(new a());
    }

    public final void cf(@NotNull o r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.c r3, @NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.b r4, @NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e r5) {
        Intrinsics.checkNotNullParameter(r2, "hotTag");
        Intrinsics.checkNotNullParameter(r3, "weMeet");
        Intrinsics.checkNotNullParameter(r4, "discoverPeople");
        Intrinsics.checkNotNullParameter(r5, "tagTabBean");
        if ((!r5.b().isEmpty()) == false) goto L6;
        u.W(new f(this));
        this.a.clear();
        this.a.add(new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a(r5.a()));
        this.a.addAll(r5.b());
        af().notifyDataSetChanged();
        return;
    }

    public final void onShow() {
        if ((System.currentTimeMillis() - this.b) > 1500) goto L5;
    L7:
        this.b = System.currentTimeMillis();
        return;
    L5:
        if (this.a.size() <= 0) goto L7;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_top_module_show"));
        goto L7
    }
}
