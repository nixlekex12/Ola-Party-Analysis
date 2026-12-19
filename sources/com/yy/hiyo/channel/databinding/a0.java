package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    private a0(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a0 a(@NonNull View r8) {
        int r0 = R.id.ivBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivBack);
        if (r4 == null) goto L13;
        r0 = R.id.rv;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.rv);
        if (r5 == null) goto L13;
        r0 = R.id.sb;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.sb);
        if (r6 == null) goto L13;
        r0 = R.id.simple_title_left_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.simple_title_left_text);
        if (r7 == null) goto L13;
        return new a0((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.family_member_living, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
