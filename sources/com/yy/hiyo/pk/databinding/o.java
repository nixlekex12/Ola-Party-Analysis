package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CommonEffectsPlayer c;

    @NonNull
    public final YYTextView d;

    private o(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull CommonEffectsPlayer r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o a(@NonNull View r4) {
        int r0 = R.id.pk_award_item_info_ly;
        YYConstraintLayout r1 = (YYConstraintLayout) androidx.viewbinding.b.a(r4, R.id.pk_award_item_info_ly);
        if (r1 == null) goto L11;
        r0 = R.id.pk_award_item_info_player;
        CommonEffectsPlayer r2 = (CommonEffectsPlayer) androidx.viewbinding.b.a(r4, R.id.pk_award_item_info_player);
        if (r2 == null) goto L11;
        r0 = R.id.pk_award_item_info_tv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.pk_award_item_info_tv);
        if (r3 == null) goto L11;
        return new o((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_level_award_item_dialog_icon_desc, r3, false);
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
