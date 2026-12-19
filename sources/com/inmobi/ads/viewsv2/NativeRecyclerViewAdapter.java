package com.inmobi.ads.viewsv2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.media.a9;
import com.inmobi.media.k9;
import com.inmobi.media.r8;
import com.inmobi.media.u8;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class NativeRecyclerViewAdapter extends RecyclerView.Adapter<a> implements k9 {

    @Nullable
    public u8 a;

    @Nullable
    public a9 b;

    @NotNull
    public final SparseArray<WeakReference<View>> c;

    public final class a extends RecyclerView.a0 {

        @NotNull
        public final ViewGroup a;

        public a(@NotNull NativeRecyclerViewAdapter r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "view");
            super(r3);
            this.a = (ViewGroup) r3;
        }
    }

    public NativeRecyclerViewAdapter(@NotNull u8 r2, @NotNull a9 r3) {
        Intrinsics.checkNotNullParameter(r2, "nativeDataModel");
        Intrinsics.checkNotNullParameter(r3, "nativeLayoutInflater");
        this.a = r2;
        this.b = r3;
        this.c = new SparseArray();
    }

    @Nullable
    public ViewGroup buildScrollableView(int r2, @NotNull ViewGroup r3, @NotNull r8 r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "pageContainerAsset");
        a9 r5 = this.b;
        if (r5 != null) goto L5;
        ViewGroup r6 = null;
    L6:
        if (r6 == null) goto L12;
        a9 r0 = this.b;
        if (r0 == null) goto L12;
        r0.a(r6, r3, r4);
    L12:
        return r6;
    L5:
        r6 = r5.a(r3, r4);
        goto L6
    }

    @Override // com.inmobi.media.k9
    public void destroy() {
        u8 r0 = this.a;
        if (r0 == null) goto L6;
        r0.m = null;
        r0.h = null;
    L6:
        this.a = null;
        this.b = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        u8 r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        onBindViewHolder((a) r1, r2);
    }

    public void onBindViewHolder(@NotNull a r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "holder");
        u8 r0 = this.a;
        View r1 = null;
        if (r0 != null) goto L5;
        r8 r2 = null;
    L6:
        WeakReference<View> r3 = this.c.get(r6);
        if (r2 == null) goto L19;
        if (r3 == null) goto L11;
        r1 = r3.get();
    L11:
        if (r1 != null) goto L13;
        r1 = buildScrollableView(r6, r5.a, r2);
    L13:
        if (r1 != null) goto L15;
        return;
    L15:
        if (r6 == (getItemCount() - 1)) goto L17;
        r5.a.setPadding(0, 0, 16, 0);
    L17:
        r5.a.addView(r1);
        this.c.put(r6, new WeakReference(r1));
        return;
    L19:
        return;
    L5:
        r2 = r0.c(r6);
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return onCreateViewHolder(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public a onCreateViewHolder(@NotNull ViewGroup r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "parent");
        return new a(this, new FrameLayout(r1.getContext()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.a0 r1) {
        onViewRecycled((a) r1);
    }

    public void onViewRecycled(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.a.removeAllViews();
        super.onViewRecycled(r2);
    }
}
