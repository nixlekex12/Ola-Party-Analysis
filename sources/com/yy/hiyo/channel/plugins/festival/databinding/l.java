package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.festival.screen.room.ScreenBgView;
import com.yy.hiyo.festival.screen.room.ScreenView;
import com.yy.hiyo.festival.screen.setting.custom.CustomBgView;
import com.yy.hiyo.festival.screen.setting.predefined.PredefinedView;
import com.yy.hiyo.festival.screen.setting.text.TextColorView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CustomBgView b;

    @NonNull
    public final YYEditText c;

    @NonNull
    public final Space d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final PredefinedView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final ScreenBgView i;

    @NonNull
    public final ScreenView j;

    @NonNull
    public final TextColorView k;

    @NonNull
    public final SimpleTitleBar l;

    private l(@NonNull YYConstraintLayout r1, @NonNull CustomBgView r2, @NonNull YYEditText r3, @NonNull Space r4, @NonNull YYImageView r5, @NonNull PredefinedView r6, @NonNull YYTextView r7, @NonNull ScreenBgView r8, @NonNull ScreenView r9, @NonNull TextColorView r10, @NonNull SimpleTitleBar r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
    }

    @NonNull
    public static l a(@NonNull View r14) {
        int r0 = R.id.customBg;
        CustomBgView r4 = (CustomBgView) androidx.viewbinding.b.a(r14, R.id.customBg);
        if (r4 == null) goto L25;
        r0 = R.id.editTips;
        YYEditText r5 = (YYEditText) androidx.viewbinding.b.a(r14, R.id.editTips);
        if (r5 == null) goto L25;
        r0 = R.id.guide1;
        Space r6 = (Space) androidx.viewbinding.b.a(r14, R.id.guide1);
        if (r6 == null) goto L25;
        r0 = R.id.ivEdit;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.ivEdit);
        if (r7 == null) goto L25;
        r0 = R.id.predefinedView;
        PredefinedView r8 = (PredefinedView) androidx.viewbinding.b.a(r14, R.id.predefinedView);
        if (r8 == null) goto L25;
        r0 = R.id.saveBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.saveBtn);
        if (r9 == null) goto L25;
        r0 = R.id.screenBgView;
        ScreenBgView r10 = (ScreenBgView) androidx.viewbinding.b.a(r14, R.id.screenBgView);
        if (r10 == null) goto L25;
        r0 = R.id.screenView;
        ScreenView r11 = (ScreenView) androidx.viewbinding.b.a(r14, R.id.screenView);
        if (r11 == null) goto L25;
        r0 = R.id.textColorView;
        TextColorView r12 = (TextColorView) androidx.viewbinding.b.a(r14, R.id.textColorView);
        if (r12 == null) goto L25;
        r0 = R.id.titleBar;
        SimpleTitleBar r13 = (SimpleTitleBar) androidx.viewbinding.b.a(r14, R.id.titleBar);
        if (r13 == null) goto L25;
        return new l((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_window_screen_setting_page, r3, false);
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
