package com.yy.hiyo.im.session.oas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.im.session.oas.data.msg.a;
import com.yy.hiyo.im.session.oas.ui.holder.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b<T extends com.yy.hiyo.im.session.oas.data.msg.a, H extends com.yy.hiyo.im.session.oas.ui.holder.d<T>> {
    private final int a;

    @NotNull
    private final Class<T> b;
    private final int c;

    @NotNull
    private final c<T, H> d;

    public static final class a extends BaseItemBinder<T, H> {
        final /* synthetic */ b<T, H> b;
        final /* synthetic */ com.yy.hiyo.im.session.oas.ui.a c;

        a(b<T, H> r1, com.yy.hiyo.im.session.oas.ui.a r2) {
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
        protected H q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(this.b.d(), r4, false);
            c<T, H> r6 = this.b.a();
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            return (H) r6.a(r5, this.c);
        }
    }

    public b(int r2, @NotNull Class<T> r3, int r4, @NotNull c<T, H> r5) {
        Intrinsics.checkNotNullParameter(r3, "dataCls");
        Intrinsics.checkNotNullParameter(r5, "creator");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final c<T, H> a() {
        return this.d;
    }

    @NotNull
    public final Class<T> b() {
        return this.b;
    }

    @NotNull
    public final BaseItemBinder<T, H> c(@NotNull com.yy.hiyo.im.session.oas.ui.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        return new a(this, r2);
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }
}
