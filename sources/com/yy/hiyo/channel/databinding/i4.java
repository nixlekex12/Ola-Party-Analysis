package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class i4 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final YYTextView f;

    private i4(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYLinearLayout r3, @NonNull YYPlaceHolderView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static i4 a(@NonNull View r8) {
        int r0 = R.id.closeBtn;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.closeBtn);
        if (r4 == null) goto L13;
        r0 = R.id.ll_top;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.ll_top);
        if (r5 == null) goto L13;
        r0 = R.id.pageHolder;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r8, R.id.pageHolder);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new i4((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_room_record_page, r3, false);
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
