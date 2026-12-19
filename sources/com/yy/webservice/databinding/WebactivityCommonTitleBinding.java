package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes10.dex */
public final class WebactivityCommonTitleBinding implements a {

    @NonNull
    public final RecycleImageView back;

    @NonNull
    public final RecycleImageView close;

    @NonNull
    public final YYView divider;

    @NonNull
    public final RecycleImageView imageTitle;

    @NonNull
    public final YYLinearLayout rightContainer;

    @NonNull
    public final YYRelativeLayout root;

    @NonNull
    private final YYLinearLayout rootView;

    @NonNull
    public final YYTextView textTitle;

    private WebactivityCommonTitleBinding(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull YYView r4, @NonNull RecycleImageView r5, @NonNull YYLinearLayout r6, @NonNull YYRelativeLayout r7, @NonNull YYTextView r8) {
        this.rootView = r1;
        this.back = r2;
        this.close = r3;
        this.divider = r4;
        this.imageTitle = r5;
        this.rightContainer = r6;
        this.root = r7;
        this.textTitle = r8;
    }

    @NonNull
    public static WebactivityCommonTitleBinding bind(@NonNull View r11) {
        int r0 = R.id.back;
        RecycleImageView r4 = (RecycleImageView) b.a(r11, R.id.back);
        if (r4 == null) goto L19;
        r0 = R.id.close;
        RecycleImageView r5 = (RecycleImageView) b.a(r11, R.id.close);
        if (r5 == null) goto L19;
        r0 = R.id.divider;
        YYView r6 = (YYView) b.a(r11, R.id.divider);
        if (r6 == null) goto L19;
        r0 = R.id.image_title;
        RecycleImageView r7 = (RecycleImageView) b.a(r11, R.id.image_title);
        if (r7 == null) goto L19;
        r0 = R.id.right_container;
        YYLinearLayout r8 = (YYLinearLayout) b.a(r11, R.id.right_container);
        if (r8 == null) goto L19;
        r0 = R.id.root;
        YYRelativeLayout r9 = (YYRelativeLayout) b.a(r11, R.id.root);
        if (r9 == null) goto L19;
        r0 = R.id.text_title;
        YYTextView r10 = (YYTextView) b.a(r11, R.id.text_title);
        if (r10 == null) goto L19;
        return new WebactivityCommonTitleBinding((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static WebactivityCommonTitleBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static WebactivityCommonTitleBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.webactivity_common_title, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return bind(r5);
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return getRoot();
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public YYLinearLayout getRoot() {
        return this.rootView;
    }
}
