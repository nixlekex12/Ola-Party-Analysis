package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RadioButton b;

    @NonNull
    public final RadioButton c;

    @NonNull
    public final RadioButton d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RadioButton g;

    @NonNull
    public final RadioButton h;

    @NonNull
    public final RadioGroup i;

    @NonNull
    public final RadioGroup j;

    private p(@NonNull YYLinearLayout r1, @NonNull RadioButton r2, @NonNull RadioButton r3, @NonNull RadioButton r4, @NonNull YYTextView r5, @NonNull RadioButton r6, @NonNull RadioButton r7, @NonNull RadioGroup r8, @NonNull RadioGroup r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static p a(@NonNull View r12) {
        int r0 = R.id.post_p_0;
        RadioButton r4 = (RadioButton) androidx.viewbinding.b.a(r12, R.id.post_p_0);
        if (r4 == null) goto L21;
        r0 = R.id.post_p_1;
        RadioButton r5 = (RadioButton) androidx.viewbinding.b.a(r12, R.id.post_p_1);
        if (r5 == null) goto L21;
        r0 = R.id.post_p_2;
        RadioButton r6 = (RadioButton) androidx.viewbinding.b.a(r12, R.id.post_p_2);
        if (r6 == null) goto L21;
        r0 = R.id.postPermissionConfirm;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.postPermissionConfirm);
        if (r7 == null) goto L21;
        r0 = R.id.top_p_0;
        RadioButton r8 = (RadioButton) androidx.viewbinding.b.a(r12, R.id.top_p_0);
        if (r8 == null) goto L21;
        r0 = R.id.top_p_1;
        RadioButton r9 = (RadioButton) androidx.viewbinding.b.a(r12, R.id.top_p_1);
        if (r9 == null) goto L21;
        r0 = R.id.whoCanPostView;
        RadioGroup r10 = (RadioGroup) androidx.viewbinding.b.a(r12, R.id.whoCanPostView);
        if (r10 == null) goto L21;
        r0 = R.id.whoCanTopView;
        RadioGroup r11 = (RadioGroup) androidx.viewbinding.b.a(r12, R.id.whoCanTopView);
        if (r11 == null) goto L21;
        return new p((YYLinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_post_permission_setting, r3, false);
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
