package com.yy.appbase.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.Keep;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.f;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseItemBinder<T, H extends ViewHolder<T>> extends me.drakeet.multitype.d<T, H> {

    public static class ViewHolder<T> extends RecyclerView.a0 implements g.a {
        private static boolean sEnableLog;
        private boolean isRecycleView;
        private boolean isViewDetach;
        private T itemData;

        static {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Keep
        public ViewHolder(View r3) {
            super(r3);
            if ((r3 instanceof g) == false) goto L5;
            ((g) r3).addListener(this);
            this.isRecycleView = true;
        L6:
            this.isViewDetach = false;
            return;
        L5:
            this.isRecycleView = false;
            goto L6
        }

        public T getData() {
            return this.itemData;
        }

        public boolean isViewHide() {
            View r0 = this.itemView;
            if ((r0 instanceof g) == false) goto L13;
            if (r0.isAttachedToWindow() == true) goto L7;
        L10:
            return true;
        L7:
            if (((g) this.itemView).isWindowInVisible() == true) goto L10;
            return false;
        L13:
            return this.isViewDetach;
        }

        public void onPartialUpdate(T r1, List<Object> r2) {
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public /* synthetic */ void onStartAnimation(g r1, Animation r2) {
            f.a(this, r1, r2);
        }

        public void onViewAttach() {
            if (this.isRecycleView == false) goto L5;
            return;
        L5:
            this.isViewDetach = false;
            onViewShow();
            if (sEnableLog == false) goto L9;
            m.l("ViewHolder", "onViewAttach holder:%s, view:%s", new Object[]{toString(), this.itemView.toString()});
            return;
        }

        public void onViewDetach() {
            if (this.isRecycleView == false) goto L5;
            return;
        L5:
            this.isViewDetach = true;
            onViewHide();
            if (sEnableLog == false) goto L9;
            m.l("ViewHolder", "onViewDetach holder:%s, view:%s", new Object[]{toString(), this.itemView.toString()});
            return;
        }

        public void onViewHide() {
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public void onViewInvisible(g r3) {
            onViewHide();
            if (sEnableLog == false) goto L6;
            m.l("ViewHolder", "onWindowInvisible holder:%s, view:%s", new Object[]{toString(), this.itemView.toString()});
            return;
        }

        public void onViewShow() {
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public void onViewVisible(g r3) {
            onViewShow();
            if (sEnableLog == false) goto L6;
            m.l("ViewHolder", "onWindowRealVisible holder:%s, view:%s", new Object[]{toString(), this.itemView.toString()});
            return;
        }

        public void setData(@NonNull T r1) {
            this.itemData = r1;
        }
    }

    public static class a<T> extends ViewHolder<T> {
        public a(View r1) {
            super(r1);
        }

        public static /* synthetic */ void s(View.OnClickListener r0, View r1) {
            t(r0, r1);
        }

        private static /* synthetic */ void t(View.OnClickListener r0, View r1) {
            r0.onClick(r1);
        }

        public void u(final View.OnClickListener r3) {
            this.itemView.setOnClickListener(new com.yy.appbase.ui.adapter.a(r3));
        }
    }

    public BaseItemBinder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me.drakeet.multitype.d
    protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
        l((ViewHolder) r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me.drakeet.multitype.d
    protected /* bridge */ /* synthetic */ void e(@NonNull RecyclerView.a0 r1, @NonNull Object r2, @NonNull List r3) {
        m((ViewHolder) r1, r2, r3);
    }

    @Override // me.drakeet.multitype.d
    @NonNull
    protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        return n(r1, r2);
    }

    @Override // me.drakeet.multitype.d
    protected /* bridge */ /* synthetic */ void h(@NonNull RecyclerView.a0 r1) {
        o((ViewHolder) r1);
    }

    @Override // me.drakeet.multitype.d
    protected /* bridge */ /* synthetic */ void i(@NonNull RecyclerView.a0 r1) {
        p((ViewHolder) r1);
    }

    protected View k(@NonNull LayoutInflater r2, @NonNull ViewGroup r3, @LayoutRes int r4) {
        return r2.inflate(r4, r3, false);
    }

    protected void l(@NonNull H r1, @NonNull T r2) {
        r1.setData(r2);
    }

    protected void m(@NonNull H r2, @NonNull T r3, @NonNull List<Object> r4) {
        if (r.f(r4) == false) goto L5;
        super.e(r2, r3, r4);
        return;
    L5:
        r2.onPartialUpdate(r3, r4);
    }

    @NonNull
    protected abstract H n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2);

    protected void o(@NonNull H r1) {
        super.h(r1);
        r1.onViewAttach();
    }

    protected void p(@NonNull H r1) {
        super.i(r1);
        r1.onViewDetach();
    }
}
