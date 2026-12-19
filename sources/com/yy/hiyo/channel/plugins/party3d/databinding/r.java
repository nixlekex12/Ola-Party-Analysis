package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final SwitchButton d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    private r(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull SwitchButton r4, @NonNull YYView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static r a(@NonNull View r9) {
        int r0 = R.id.content;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.content);
        if (r4 == null) goto L15;
        r0 = R.id.line;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r9, R.id.line);
        if (r5 == null) goto L15;
        r0 = R.id.soloShowSwitch;
        SwitchButton r6 = (SwitchButton) androidx.viewbinding.b.a(r9, R.id.soloShowSwitch);
        if (r6 == null) goto L15;
        r0 = R.id.switchLy;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r9, R.id.switchLy);
        if (r7 == null) goto L15;
        r0 = R.id.title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.title);
        if (r8 == null) goto L15;
        return new r((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party3d_solo_show_setting_panel, r3, false);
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
