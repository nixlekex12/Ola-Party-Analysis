package com.yy.hiyo.emotion.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYButton g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final YYTextView i;

    private a(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5, @NonNull YYButton r6, @NonNull YYRelativeLayout r7, @NonNull YYTextView r8) {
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
    public static a a(@NonNull View r11) {
        int r0 = R.id.mBackSpace;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.mBackSpace);
        if (r4 == null) goto L19;
        r0 = R.id.mCustomEditTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mCustomEditTv);
        if (r5 == null) goto L19;
        r0 = R.id.mCustomEmijoRcv;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.mCustomEmijoRcv);
        if (r6 == null) goto L19;
        r0 = R.id.mDelteteMum;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mDelteteMum);
        if (r7 == null) goto L19;
        r0 = R.id.mEmojiDelete;
        YYButton r8 = (YYButton) androidx.viewbinding.b.a(r11, R.id.mEmojiDelete);
        if (r8 == null) goto L19;
        r0 = R.id.mEmojiDeleteLayout;
        YYRelativeLayout r9 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.mEmojiDeleteLayout);
        if (r9 == null) goto L19;
        r0 = R.id.mSelectTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mSelectTv);
        if (r10 == null) goto L19;
        return new a((YYFrameLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_custom_emoji_edit_pager, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
