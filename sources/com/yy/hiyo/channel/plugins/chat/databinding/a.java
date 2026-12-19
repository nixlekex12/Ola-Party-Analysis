package com.yy.hiyo.channel.plugins.chat.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private a(@NonNull YYFrameLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a a(@NonNull View r10) {
        int r0 = R.id.cancelBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.cancelBtn);
        if (r4 == null) goto L17;
        r0 = R.id.iv_title;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_title);
        if (r5 == null) goto L17;
        r0 = R.id.ly_title;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.ly_title);
        if (r6 == null) goto L17;
        r0 = R.id.okBtn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.okBtn);
        if (r7 == null) goto L17;
        r0 = R.id.tv_content;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_content);
        if (r8 == null) goto L17;
        r0 = R.id.tv_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_title);
        if (r9 == null) goto L17;
        return new a((YYFrameLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_theme_room_tips, r3, false);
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
