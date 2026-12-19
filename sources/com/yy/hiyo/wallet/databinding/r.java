package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final FixEditTextView i;

    private r(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5, @NonNull Space r6, @NonNull YYConstraintLayout r7, @NonNull FixEditTextView r8) {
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
        int r0 = R.id.diy_gift_content_bg_player;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_bg_player);
        if (r4 == null) goto L19;
        r0 = R.id.diy_gift_content_input_btn;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_input_btn);
        if (r5 == null) goto L19;
        r0 = R.id.diy_gift_content_keys_v;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_keys_v);
        if (r6 == null) goto L19;
        r0 = R.id.diy_gift_content_limit_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_limit_tv);
        if (r7 == null) goto L19;
        r0 = R.id.diy_gift_content_space;
        Space r8 = (Space) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_space);
        if (r8 == null) goto L19;
        r0 = R.id.diy_gift_content_text_ly;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_text_ly);
        if (r9 == null) goto L19;
        r0 = R.id.diy_gift_content_tv;
        FixEditTextView r10 = (FixEditTextView) androidx.viewbinding.b.a(r11, R.id.diy_gift_content_tv);
        if (r10 == null) goto L19;
        return new r(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_new_gift_edit_content, r2);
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
