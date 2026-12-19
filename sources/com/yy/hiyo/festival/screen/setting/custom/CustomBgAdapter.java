package com.yy.hiyo.festival.screen.setting.custom;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class CustomBgAdapter extends com.yy.appbase.ui.widget.banner.b<CustomBgItemView> {

    @NotNull
    private final List<CustomBgBean> b;

    public CustomBgAdapter() {
        this.b = new ArrayList();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        return this.b.size();
    }

    @NotNull
    public CustomBgItemView j(@NotNull Context r4, final int r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        CustomBgItemView r0 = new CustomBgItemView(r4, null, 2, null);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r0.setData(this.b.get(r5));
        r0.setOnReUploadListener(new CustomBgAdapter$createItem$1(this, r5));
        r0.setOnDeleteListener(new CustomBgAdapter$createItem$2(this, r5));
        return r0;
    }

    @NotNull
    public final List<CustomBgBean> k() {
        return this.b;
    }

    @Nullable
    public final CustomBgBean l(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return null;
    L9:
        return this.b.get(r3);
    L5:
        if (r3 >= this.b.size()) goto L7;
        r0 = true;
        goto L7
    }

    public void m(int r1) {
        throw null;
    }

    public void n(int r1) {
        throw null;
    }

    public final void o(@NotNull List<CustomBgBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.b.clear();
        this.b.addAll(r2);
        f();
    }
}
