package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class o3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    private o3(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o3 a(@NonNull View r4) {
        int r0 = R.id.deleteBtn;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.deleteBtn);
        if (r1 == null) goto L11;
        r0 = R.id.recyclerView;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recyclerView);
        if (r2 == null) goto L11;
        r0 = R.id.statusLayout;
        CommonStatusLayout r3 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.statusLayout);
        if (r3 == null) goto L11;
        return new o3(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_history_record_page, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
