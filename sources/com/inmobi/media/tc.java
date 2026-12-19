package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class tc extends j9 {

    @Nullable
    public RecyclerView b;

    public tc(@NotNull Context r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // com.inmobi.media.j9
    public void a(@NotNull r8 r1, @NotNull k9 r2, int r3, int r4, @Nullable j9.a r5) {
        Intrinsics.checkNotNullParameter(r1, "scrollableContainerAsset");
        Intrinsics.checkNotNullParameter(r2, "dataSource");
        RecyclerView r6 = new RecyclerView(getContext());
        this.b = r6;
        r6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r6.setLayoutManager(new LinearLayoutManager(r6.getContext(), 0, false));
        if ((r2 instanceof NativeRecyclerViewAdapter) == false) goto L5;
        NativeRecyclerViewAdapter r7 = (NativeRecyclerViewAdapter) r2;
    L6:
        r6.setAdapter(r7);
        addView(this.b);
        return;
    L5:
        r7 = null;
        goto L6
    }
}
