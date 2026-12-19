package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final SimpleTitleBar i;

    private r(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull SimpleTitleBar r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static r a(@NonNull View r11) {
        int r0 = R.id.btn_back;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btn_back);
        if (r4 == null) goto L19;
        r0 = R.id.progress_subtitle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.progress_subtitle);
        if (r5 == null) goto L19;
        r0 = R.id.progress_title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.progress_title);
        if (r6 == null) goto L19;
        r0 = R.id.status_list;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.status_list);
        if (r7 == null) goto L19;
        r0 = R.id.subtitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.subtitle);
        if (r8 == null) goto L19;
        r0 = R.id.title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r9 == null) goto L19;
        r0 = R.id.titleBar;
        SimpleTitleBar r10 = (SimpleTitleBar) androidx.viewbinding.b.a(r11, R.id.titleBar);
        if (r10 == null) goto L19;
        return new r((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_status, r3, false);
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
