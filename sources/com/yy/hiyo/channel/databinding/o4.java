package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class o4 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    private o4(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o4 a(@NonNull View r4) {
        int r0 = R.id.tv_cancel;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_cancel);
        if (r1 == null) goto L11;
        r0 = R.id.tv_copy_link;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_copy_link);
        if (r2 == null) goto L11;
        r0 = R.id.view_line;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r4, R.id.view_line);
        if (r3 == null) goto L11;
        return new o4((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_link_popup_more_dialog, r3, false);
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
