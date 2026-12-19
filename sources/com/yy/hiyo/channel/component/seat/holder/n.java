package com.yy.hiyo.channel.component.seat.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.component.seat.holder.a;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n<T, V extends View & com.yy.hiyo.channel.component.seat.holder.a<T>> extends BaseItemBinder<T, a<T, V>> {

    public static class a<T, V extends View & com.yy.hiyo.channel.component.seat.holder.a<T>> extends BaseItemBinder.ViewHolder<T> {
        private V b;

        public a(V r1) {
            super(r1);
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public void setData(T r2) {
            super.setData(r2);
            ((com.yy.hiyo.channel.component.seat.holder.a) this.b).setData(r2);
        }
    }

    public n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
    protected /* bridge */ /* synthetic */ void e(@NonNull RecyclerView.a0 r1, @NonNull Object r2, @NonNull List r3) {
        r((a) r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
    @NonNull
    protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return s(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.ui.adapter.BaseItemBinder
    protected /* bridge */ /* synthetic */ void m(@NonNull BaseItemBinder.ViewHolder r1, @NonNull Object r2, @NonNull List r3) {
        r((a) r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder
    @NonNull
    protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return s(r1, r2);
    }

    public abstract V q(@NonNull LayoutInflater r1, @NonNull ViewGroup r2);

    protected void r(@NonNull a<T, V> r2, @NonNull T r3, @NonNull List<Object> r4) {
        if (r.f(r4) == false) goto L5;
        l(r2, r3);
        return;
    L5:
        t(r2, r3, r4);
    }

    @NonNull
    protected a<T, V> s(@NonNull LayoutInflater r2, @NonNull ViewGroup r3) {
        return new a(q(r2, r3));
    }

    protected void t(a<T, V> r1, @NonNull T r2, @NonNull List<Object> r3) {
    }
}
