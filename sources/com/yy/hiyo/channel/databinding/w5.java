package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class w5 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final View c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    private w5(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull View r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8) {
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
    public static w5 a(@NonNull View r11) {
        int r0 = R.id.vsrssni_content;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.vsrssni_content);
        if (r4 == null) goto L19;
        r0 = R.id.vsrssni_level_icon;
        View r5 = androidx.viewbinding.b.a(r11, R.id.vsrssni_level_icon);
        if (r5 == null) goto L19;
        r0 = R.id.vsrssni_level_layout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.vsrssni_level_layout);
        if (r6 == null) goto L19;
        r0 = R.id.vsrssni_level_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrssni_level_text);
        if (r7 == null) goto L19;
        r0 = R.id.vsrssni_num;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrssni_num);
        if (r8 == null) goto L19;
        r0 = R.id.vsrssni_unlock_level_layout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.vsrssni_unlock_level_layout);
        if (r9 == null) goto L19;
        r0 = R.id.vsrssni_unlock_level_text;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrssni_unlock_level_text);
        if (r10 == null) goto L19;
        return new w5((YYRelativeLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_set_seat_num_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
