package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private q0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static q0 a(@NonNull View r8) {
        int r0 = R.id.count_tv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.count_tv);
        if (r4 == null) goto L13;
        r0 = R.id.help_img;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.help_img);
        if (r5 == null) goto L13;
        r0 = R.id.permission_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.permission_tv);
        if (r6 == null) goto L13;
        r0 = R.id.title_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title_tv);
        if (r7 == null) goto L13;
        return new q0((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_member_list_title_channel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
