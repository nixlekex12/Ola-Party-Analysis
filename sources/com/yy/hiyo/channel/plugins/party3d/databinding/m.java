package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final YYTextView d;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYPlaceHolderView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static m a(@NonNull View r4) {
        int r0 = R.id.sceneBtn;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.sceneBtn);
        if (r1 == null) goto L11;
        r0 = R.id.sceneListHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r4, R.id.sceneListHolder);
        if (r2 == null) goto L11;
        r0 = R.id.switchTitle;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.switchTitle);
        if (r3 == null) goto L11;
        return new m((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party3d_scene_switch_panel, r3, false);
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
