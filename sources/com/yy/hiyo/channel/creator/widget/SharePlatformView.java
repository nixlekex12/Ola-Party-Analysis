package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.creator.databinding.w;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SharePlatformView extends YYConstraintLayout {

    @NotNull
    private final w d;

    @NotNull
    private com.yy.hiyo.channel.creator.adapter.b f;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ SharePlatformView a;

        a(SharePlatformView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            int r7 = w0.d(7.5f);
            int r0 = w0.d(15.0f);
            int r8 = r5.getChildAdapterPosition(r4);
            if (r8 != 0) goto L6;
            r3.set(r0, 0, r7, 0);
            return;
        L6:
            if (r8 != (this.a.getAdapter().getItemCount() - 1)) goto L8;
            r3.set(r7, 0, r0, 0);
            return;
        L8:
            r3.set(r7, 0, r7, 0);
        }
    }

    public interface b {
        void a(int r1, @NotNull com.yy.hiyo.share.base.a r2);
    }

    @JvmOverloads
    public SharePlatformView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SharePlatformView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…PlatformBinding::inflate)");
        this.d = r8;
        this.f = new com.yy.hiyo.channel.creator.adapter.b();
        r8.b.setLayoutManager(new LinearLayoutManager(r3, 0, false));
        r8.b.setAdapter(this.f);
        r8.b.addItemDecoration(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = w.b(r9, this);
        goto L7
    }

    public /* synthetic */ SharePlatformView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @NotNull
    public final com.yy.hiyo.channel.creator.adapter.b getAdapter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAdapter(@NotNull com.yy.hiyo.channel.creator.adapter.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setData(@NotNull List<com.yy.hiyo.share.base.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        this.f.setData(r2);
    }

    public final void setOnItemClickListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f.w(r2);
    }
}
