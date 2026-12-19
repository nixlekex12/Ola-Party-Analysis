package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.e;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    private final h d;

    @NotNull
    private final List<AnchorScheduleInfo> f;

    @Nullable
    private f g;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.d h;

    public b(@Nullable Context r4, @NotNull h r5) {
        Intrinsics.checkNotNullParameter(r5, "clickListener");
        super(r4);
        this.d = r5;
        this.f = new ArrayList();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.d r7 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.d.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eTabPageBinding::inflate)");
        this.h = r7;
        r7.b.setLayoutManager(new LinearLayoutManager(r4));
        r7.c.setOnClickListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.d.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(b r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.b();
    }

    private final void t3() {
        if (this.f.isEmpty() == false) goto L6;
        u3();
        return;
    L6:
        YYRecyclerView r0 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.anchorListView");
        if (r0.getVisibility() == 0) goto L9;
        r0.setVisibility(0);
    L9:
        YYConstraintLayout r1 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.emptyContainer");
        if (r1.getVisibility() == 8) goto L13;
        r1.setVisibility(8);
    L13:
        if (this.g != null) goto L15;
        f r2 = new f(this.f);
        this.g = r2;
        Intrinsics.e(r2);
        r2.w(AnchorScheduleInfo.class, e.d.a(this.d));
        this.h.b.setAdapter(this.g);
    L15:
        f r3 = this.g;
        if (r3 == null) goto L19;
        r3.y(this.f);
    L19:
        f r4 = this.g;
        if (r4 == null) goto L23;
        r4.notifyDataSetChanged();
        return;
    }

    private final void u3() {
        f r0 = this.g;
        if (r0 == null) goto L6;
        r0.y(this.f);
    L6:
        f r1 = this.g;
        if (r1 == null) goto L9;
        r1.notifyDataSetChanged();
    L9:
        YYRecyclerView r2 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.anchorListView");
        if (r2.getVisibility() == 8) goto L12;
        r2.setVisibility(8);
    L12:
        YYConstraintLayout r3 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.emptyContainer");
        if (r3.getVisibility() == 0) goto L16;
        r3.setVisibility(0);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<AnchorScheduleInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "anchorList");
        this.f.clear();
        this.f.addAll(r2);
        t3();
    }
}
