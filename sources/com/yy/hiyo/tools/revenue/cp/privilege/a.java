package com.yy.hiyo.tools.revenue.cp.privilege;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.i;
import com.yy.base.logger.m;
import com.yy.hiyo.tools.revenue.cp.privilege.ui.CpMicEffectPreview;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.appbase.ui.widget.banner.b<CpMicEffectPreview> {

    @NotNull
    private final String b;

    @Nullable
    private List<com.yy.hiyo.tools.revenue.cp.privilege.data.a> c;

    @Nullable
    private CpMicEffectPreview d;

    @NotNull
    private i<CpMicEffectPreview> e;

    public a() {
        this.b = "ActivityImageBannerAdapter";
        this.e = new i();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        List<com.yy.hiyo.tools.revenue.cp.privilege.data.a> r0 = this.c;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void e(int r1, View r2) {
        k(r1, (CpMicEffectPreview) r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void i(int r1, View r2) {
        l(r1, (CpMicEffectPreview) r2);
    }

    @Nullable
    public CpMicEffectPreview j(@NotNull Context r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        List<com.yy.hiyo.tools.revenue.cp.privilege.data.a> r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        com.yy.hiyo.tools.revenue.cp.privilege.data.a r1 = r0.get(r5);
        CpMicEffectPreview r2 = new CpMicEffectPreview(r4);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r2.setData(r1);
        this.e.l(r5, r2);
        return r2;
    }

    public void k(int r1, @NotNull CpMicEffectPreview r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        r2.onHide();
    }

    public void l(int r1, @NotNull CpMicEffectPreview r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        this.d = r2;
        r2.onShow();
    }

    public final void m(@Nullable List<com.yy.hiyo.tools.revenue.cp.privilege.data.a> r4) {
        String r0 = this.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("updateData actionList: ");
        if (r4 == null) goto L5;
        Integer r2 = Integer.valueOf(r4.size());
    L6:
        r1.append(r2);
        m.b(r0, r1.toString(), new Object[0]);
        this.c = r4;
        f();
        return;
    L5:
        r2 = null;
        goto L6
    }
}
