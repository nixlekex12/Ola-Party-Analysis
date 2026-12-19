package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final SeekBar b;

    @NonNull
    public final SeekBar c;

    private m(@NonNull YYLinearLayout r1, @NonNull SeekBar r2, @NonNull SeekBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static m a(@NonNull View r3) {
        int r0 = R.id.ww_game_volume;
        SeekBar r1 = (SeekBar) androidx.viewbinding.b.a(r3, R.id.ww_game_volume);
        if (r1 == null) goto L9;
        r0 = R.id.ww_player_volume;
        SeekBar r2 = (SeekBar) androidx.viewbinding.b.a(r3, R.id.ww_player_volume);
        if (r2 == null) goto L9;
        return new m((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_radio_cloud_game_volume, r3, false);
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
