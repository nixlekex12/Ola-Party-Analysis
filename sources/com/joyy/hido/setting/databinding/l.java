package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    private l(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l a(@NonNull View r8) {
        int r0 = R.id.addDeviceBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.addDeviceBtn);
        if (r4 == null) goto L13;
        r0 = R.id.closeIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.closeIcon);
        if (r5 == null) goto L13;
        r0 = R.id.questionList;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.questionList);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new l((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_manage_v2_login_auth_add_list, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
