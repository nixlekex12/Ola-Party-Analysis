package com.yy.hiyo.matchlist.area.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.matchlistbase.screening.b d;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.d f;

    @Nullable
    private com.yy.hiyo.matchlist.area.a g;

    public b(@NotNull Context r4, @NotNull com.yy.hiyo.matchlistbase.screening.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.d r8 = com.yy.hiyo.matchlist.databinding.d.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…AreaCityBinding::inflate)");
        this.f = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.matchlist.databinding.d.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void r3(b r0, List r1, AdapterView r2, View r3, int r4, long r5) {
        t3(r0, r1, r2, r3, r4, r5);
    }

    private static final void t3(b r0, List r1, AdapterView r2, View r3, int r4, long r5) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$allCitys");
        r0.d.a((com.yy.hiyo.matchlistbase.screening.a) r1.get(r4), "3");
    }

    @NotNull
    public final com.yy.hiyo.matchlist.databinding.d getBinding$match_list_release() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.matchlistbase.screening.b getCallback() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.matchlist.area.a getMAdapter() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull final List<com.yy.hiyo.matchlistbase.screening.a> r5) {
        Intrinsics.checkNotNullParameter(r5, "allCitys");
        if ((!r5.isEmpty()) == false) goto L7;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        com.yy.hiyo.matchlist.area.a r0 = new com.yy.hiyo.matchlist.area.a(r2, r5);
        this.g = r0;
        this.f.b.setAdapter(r0);
        com.yy.hiyo.matchlist.area.a r1 = this.g;
        if (r1 == null) goto L7;
        r1.notifyDataSetChanged();
    L7:
        this.f.b.setFastScrollEnabled(true);
        this.f.b.setFastScrollTextColor(i.e("#666666"));
        this.f.b.setFastScrollTextBgColor(i.e("#ffffff"));
        this.f.b.setOnItemClickListener(new a(this, r5));
    }

    public final void setMAdapter(@Nullable com.yy.hiyo.matchlist.area.a r1) {
        this.g = r1;
    }
}
