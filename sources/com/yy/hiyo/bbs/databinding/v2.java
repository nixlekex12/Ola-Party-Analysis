package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes6.dex */
public final class v2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYToolBar h;

    private v2(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull CommonStatusLayout r4, @NonNull YYEditText r5, @NonNull YYTextView r6, @NonNull YYToolBar r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static v2 a(@NonNull View r10) {
        int r0 = R.id.cover;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.cover);
        if (r4 == null) goto L17;
        r0 = R.id.okBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.okBtn);
        if (r5 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r6 == null) goto L17;
        r0 = R.id.tagIntroduction;
        YYEditText r7 = (YYEditText) androidx.viewbinding.b.a(r10, R.id.tagIntroduction);
        if (r7 == null) goto L17;
        r0 = R.id.tagIntroductionTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tagIntroductionTitle);
        if (r8 == null) goto L17;
        r0 = R.id.toolBar;
        YYToolBar r9 = (YYToolBar) androidx.viewbinding.b.a(r10, R.id.toolBar);
        if (r9 == null) goto L17;
        return new v2((YYLinearLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.topic_tag_edit, r3, false);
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
