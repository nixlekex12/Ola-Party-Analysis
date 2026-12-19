package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYConstraintLayout g;

    private f0(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull YYConstraintLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static f0 a(@NonNull View r9) {
        int r0 = R.id.module_icon_iv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.module_icon_iv);
        if (r4 == null) goto L15;
        r0 = R.id.module_name_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.module_name_tv);
        if (r5 == null) goto L15;
        r0 = R.id.more_text;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.more_text);
        if (r6 == null) goto L15;
        r0 = R.id.recyclerView;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.recyclerView);
        if (r7 == null) goto L15;
        r0 = R.id.tagModuleRl;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.tagModuleRl);
        if (r8 == null) goto L15;
        return new f0((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_tag_module, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
