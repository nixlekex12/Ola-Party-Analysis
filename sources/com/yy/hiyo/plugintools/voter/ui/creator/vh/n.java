package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.plugintools.databinding.e0;
import com.yy.hiyo.plugintools.databinding.f0;
import com.yy.hiyo.plugintools.databinding.g0;
import com.yy.hiyo.plugintools.databinding.h0;
import com.yy.hiyo.plugintools.databinding.i0;
import com.yy.hiyo.plugintools.databinding.j0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class n {

    @NotNull
    public static final n a = null;

    public static final class a extends BaseItemBinder<t, com.yy.hiyo.plugintools.voter.ui.creator.vh.f> {
        final /* synthetic */ View.OnClickListener b;

        a(View.OnClickListener r1) {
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
        protected com.yy.hiyo.plugintools.voter.ui.creator.vh.f q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            e0 r5 = e0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new com.yy.hiyo.plugintools.voter.ui.creator.vh.f(r5, this.b);
        }
    }

    public static final class b extends BaseItemBinder<v, m> {
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.a b;

        b(com.yy.hiyo.plugintools.voter.ui.creator.vh.a r1) {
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
        protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            f0 r5 = f0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new m(r5, this.b);
        }
    }

    public static final class c extends BaseItemBinder<q, VoteCreatorMultiSelectItem> {
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Boolean, Unit> r1) {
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
        protected VoteCreatorMultiSelectItem q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            g0 r5 = g0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new VoteCreatorMultiSelectItem(r5, this.b);
        }
    }

    public static final class d extends BaseItemBinder<r, h> {
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.a b;

        d(com.yy.hiyo.plugintools.voter.ui.creator.vh.a r1) {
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
        protected h q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            f0 r5 = f0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new h(r5, this.b);
        }
    }

    public static final class e extends BaseItemBinder<s, j> {
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.b b;

        e(com.yy.hiyo.plugintools.voter.ui.creator.vh.b r1) {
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
        protected j q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            h0 r5 = h0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new j(r5, this.b);
        }
    }

    public static final class f extends BaseItemBinder<o, com.yy.hiyo.plugintools.voter.ui.creator.vh.d> {
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.a b;

        f(com.yy.hiyo.plugintools.voter.ui.creator.vh.a r1) {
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
        protected com.yy.hiyo.plugintools.voter.ui.creator.vh.d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            i0 r5 = i0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new com.yy.hiyo.plugintools.voter.ui.creator.vh.d(r5, this.b);
        }
    }

    public static final class g extends BaseItemBinder<u, VoteCreatorTextItem> {
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.a b;
        final /* synthetic */ com.yy.hiyo.plugintools.voter.ui.creator.vh.a c;

        g(com.yy.hiyo.plugintools.voter.ui.creator.vh.a r1, com.yy.hiyo.plugintools.voter.ui.creator.vh.a r2) {
            this.b = r1;
            this.c = r2;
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
        protected VoteCreatorTextItem q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            j0 r5 = j0.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            return new VoteCreatorTextItem(r5, this.b, this.c);
        }
    }

    static {
        a = new n();
    }

    private n() {
    }

    @NotNull
    public final BaseItemBinder<t, com.yy.hiyo.plugintools.voter.ui.creator.vh.f> a(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new a(r2);
    }

    @NotNull
    public final BaseItemBinder<v, m> b(@NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new b(r2);
    }

    @NotNull
    public final BaseItemBinder<q, VoteCreatorMultiSelectItem> c(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new c(r2);
    }

    @NotNull
    public final BaseItemBinder<r, h> d(@NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new d(r2);
    }

    @NotNull
    public final BaseItemBinder<s, j> e(@NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new e(r2);
    }

    @NotNull
    public final BaseItemBinder<o, com.yy.hiyo.plugintools.voter.ui.creator.vh.d> f(@NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return new f(r2);
    }

    @NotNull
    public final BaseItemBinder<u, VoteCreatorTextItem> g(@NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.a r2, @NotNull com.yy.hiyo.plugintools.voter.ui.creator.vh.a r3) {
        Intrinsics.checkNotNullParameter(r2, "editListener");
        Intrinsics.checkNotNullParameter(r3, "delListener");
        return new g(r2, r3);
    }
}
