package com.yy.hiyo.emotion.base.gif.adapter;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.e;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.transform.c;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends RecyclerView.Adapter<b> {

    @NotNull
    public static final C1810a j = null;

    @NotNull
    private static final ColorDrawable k = null;

    @NotNull
    private ArrayList<GifSet> i;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.gif.adapter.a$a, reason: collision with other inner class name */
    public static final class C1810a {
        private C1810a() {
        }

        public /* synthetic */ C1810a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.a0 {
        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        public final void s(@NotNull GifSet r5) {
            Intrinsics.checkNotNullParameter(r5, "item");
            View r0 = this.itemView;
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.base.imageloader.view.RecycleImageView");
            RecycleImageView r1 = (RecycleImageView) r0;
            if (r5.getNanoGif() == null) goto L6;
            Gif r6 = r5.getNanoGif();
        L5:
            String r7 = r6.getUrl();
        L10:
            g.s0(r1, r7).g(true).d(true).i(a.r()).q(a.r()).C(new e[]{new com.yy.base.imageloader.transform.e(), new c(3)}).m();
            return;
        L6:
            r6 = r5.getGif();
            if (r6 != null) goto L5;
            r7 = null;
            goto L10
        }
    }

    static {
        j = new C1810a(null);
        k = new ColorDrawable(i.e("#f3f3f3"));
    }

    public a() {
        this.i = new ArrayList();
    }

    public static final /* synthetic */ ColorDrawable r() {
        return k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    @NotNull
    public final ArrayList<GifSet> s() {
        return this.i;
    }

    public void t(@NotNull b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        GifSet r4 = this.i.get(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "gifs[position]");
        r2.s(r4);
    }

    @NotNull
    public b u(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        RecycleImageView r5 = new RecycleImageView(r3.getContext());
        r5.setLayoutParams(new ViewGroup.LayoutParams(w0.d(94.0f), w0.d(60.0f)));
        return new b(r5);
    }

    public final void v(@NotNull List<GifSet> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "newGifs");
        if (r4 == false) goto L5;
        this.i.clear();
        this.i.addAll(r3);
        notifyDataSetChanged();
        return;
    L5:
        int r5 = this.i.size();
        int r0 = r3.size();
        this.i.clear();
        this.i.addAll(r3);
        notifyItemRangeInserted(r5, r0);
    }
}
