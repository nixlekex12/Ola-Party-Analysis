package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class q5 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final View d;

    @NonNull
    public final View f;

    private q5(@NonNull YYRelativeLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull View r4, @NonNull View r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static q5 a(@NonNull View r8) {
        int r0 = R.id.info_text;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.info_text);
        if (r4 == null) goto L13;
        r0 = R.id.online_text;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.online_text);
        if (r5 == null) goto L13;
        r0 = R.id.vsrpid_middle;
        View r6 = androidx.viewbinding.b.a(r8, R.id.vsrpid_middle);
        if (r6 == null) goto L13;
        r0 = R.id.vsrpid_slider;
        View r7 = androidx.viewbinding.b.a(r8, R.id.vsrpid_slider);
        if (r7 == null) goto L13;
        return new q5((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile_indicator, r3, false);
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
