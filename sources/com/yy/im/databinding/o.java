package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    private o(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull CircleImageView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static o a(@NonNull View r9) {
        int r0 = R.id.bl_delete;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.bl_delete);
        if (r4 == null) goto L15;
        r0 = R.id.black_time_txt;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.black_time_txt);
        if (r5 == null) goto L15;
        r0 = R.id.ivAvatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.ivAvatar);
        if (r6 == null) goto L15;
        r0 = R.id.name_layout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.name_layout);
        if (r7 == null) goto L15;
        r0 = R.id.tv_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_name);
        if (r8 == null) goto L15;
        return new o((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_im_float_msg_block, r3, false);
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
