package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.spaceroomprofile.SpaceRoomProfileUnlockView;

/* JADX INFO: loaded from: classes7.dex */
public final class s5 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYRelativeLayout g;

    @NonNull
    public final YYProgressBar h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final SpaceRoomProfileUnlockView j;

    private s5(@NonNull YYRelativeLayout r1, @NonNull View r2, @NonNull YYRelativeLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYRelativeLayout r6, @NonNull YYProgressBar r7, @NonNull YYTextView r8, @NonNull SpaceRoomProfileUnlockView r9) {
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
    public static s5 a(@NonNull View r11) {
        int r0 = R.id.vsrpl_level_icon;
        View r3 = androidx.viewbinding.b.a(r11, R.id.vsrpl_level_icon);
        if (r3 == null) goto L21;
        r0 = R.id.vsrpl_level_layout;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.vsrpl_level_layout);
        if (r4 == null) goto L21;
        r0 = R.id.vsrpl_level_point_text;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrpl_level_point_text);
        if (r5 == null) goto L21;
        r0 = R.id.vsrpl_level_text;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrpl_level_text);
        if (r6 == null) goto L21;
        r0 = R.id.vsrpl_main_content_layout;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.vsrpl_main_content_layout);
        if (r7 == null) goto L21;
        r0 = R.id.vsrpl_progress;
        YYProgressBar r8 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.vsrpl_progress);
        if (r8 == null) goto L21;
        r0 = R.id.vsrpl_question;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vsrpl_question);
        if (r9 == null) goto L21;
        r0 = R.id.vsrpl_unlock;
        SpaceRoomProfileUnlockView r10 = (SpaceRoomProfileUnlockView) androidx.viewbinding.b.a(r11, R.id.vsrpl_unlock);
        if (r10 == null) goto L21;
        return new s5((YYRelativeLayout) r11, r3, r4, r5, r6, r7, r8, r9, r10);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile_level, r3, false);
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
