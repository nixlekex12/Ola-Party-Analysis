package com.yy.hiyo.newchannellist.internal;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: Add missing generic type declarations: [VH, T] */
    public static final class a<T, VH> extends BaseItemBinder<T, VH> {
        final /* synthetic */ Function1<ViewGroup, VH> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super ViewGroup, ? extends VH> r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        /* JADX WARN: Incorrect return type in method signature: (Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)TVH; */
        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder n(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
            Intrinsics.checkNotNullParameter(r2, "inflater");
            Intrinsics.checkNotNullParameter(r3, "parent");
            return (BaseItemBinder.ViewHolder) this.b.invoke(r3);
        }
    }

    public static final <T, VH extends BaseItemBinder.ViewHolder<T>> void a(@NotNull f r1, @NotNull kotlin.reflect.c<T> r2, @NotNull Function1<? super ViewGroup, ? extends VH> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "createHolder");
        r1.w(kotlin.jvm.a.a(r2), new a(r3));
    }
}
