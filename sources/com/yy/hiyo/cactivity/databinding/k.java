package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final Switch c;

    @NonNull
    public final Switch d;

    @NonNull
    public final SimpleTitleBar f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private k(@NonNull YYConstraintLayout r1, @NonNull View r2, @NonNull Switch r3, @NonNull Switch r4, @NonNull SimpleTitleBar r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static k a(@NonNull View r11) {
        int r0 = R.id.feedbackClickView;
        View r3 = androidx.viewbinding.b.a(r11, R.id.feedbackClickView);
        if (r3 == null) goto L21;
        r0 = R.id.feedbackSwitch;
        Switch r4 = (Switch) androidx.viewbinding.b.a(r11, R.id.feedbackSwitch);
        if (r4 == null) goto L21;
        r0 = R.id.settingSwitch;
        Switch r5 = (Switch) androidx.viewbinding.b.a(r11, R.id.settingSwitch);
        if (r5 == null) goto L21;
        r0 = R.id.titleBar;
        SimpleTitleBar r6 = (SimpleTitleBar) androidx.viewbinding.b.a(r11, R.id.titleBar);
        if (r6 == null) goto L21;
        r0 = R.id.tvDesc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvDesc);
        if (r7 == null) goto L21;
        r0 = R.id.tvFeedbackDesc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvFeedbackDesc);
        if (r8 == null) goto L21;
        r0 = R.id.tvFeedbackTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvFeedbackTitle);
        if (r9 == null) goto L21;
        r0 = R.id.tvTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTitle);
        if (r10 == null) goto L21;
        return new k((YYConstraintLayout) r11, r3, r4, r5, r6, r7, r8, r9, r10);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_act_setting_window, r3, false);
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
