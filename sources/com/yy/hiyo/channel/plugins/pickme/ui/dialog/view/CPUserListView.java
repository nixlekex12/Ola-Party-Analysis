package com.yy.hiyo.channel.plugins.pickme.ui.dialog.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.pickme.databinding.g;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CPUserListView extends YYConstraintLayout {

    @NotNull
    private final g d;

    @NotNull
    private final f f;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.pickme.bean.a> g;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.a h;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.channel.plugins.pickme.bean.a) r4).c()), Long.valueOf(((com.yy.hiyo.channel.plugins.pickme.bean.a) r3).c()));
        }
    }

    @JvmOverloads
    public CPUserListView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        g r8 = g.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…UserListBinding::inflate)");
        this.d = r8;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        r8.c.setLayoutManager(new LinearLayoutManager(r5));
        f r9 = new f();
        this.f = r9;
        CommonExtensionsKt.s(r9, com.yy.hiyo.channel.plugins.pickme.bean.a.class, CPUserListView$1$1.INSTANCE);
        r9.y(r0);
        r8.c.setAdapter(r9);
        com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.a r10 = new com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.a();
        this.h = r10;
        r8.c.addItemDecoration(r10);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = g.c(r11, this, true);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void r3(@Nullable List<com.yy.hiyo.channel.plugins.pickme.bean.a> r3) {
        this.g.clear();
        if (r3 == null) goto L5;
        this.g.addAll(r.J0(r3, new a()));
        this.h.d(r3.size());
    L5:
        this.f.notifyDataSetChanged();
        if (this.g.isEmpty() == false) goto L8;
        YYRecyclerView r4 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.cpUserListViewLy");
        k.E(r4);
        YYImageView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.cpUserListEmptyViewLy");
        k.Y(r5);
        return;
    L8:
        YYRecyclerView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.cpUserListViewLy");
        k.Y(r6);
        YYImageView r7 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.cpUserListEmptyViewLy");
        k.E(r7);
    }

    public final void setBottomPadding(int r2) {
        this.h.b(r2);
    }
}
