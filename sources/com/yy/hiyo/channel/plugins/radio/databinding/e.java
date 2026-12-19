package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundScrollView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RadioSoundScrollView c;

    private e(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull RadioSoundScrollView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static e a(@NonNull View r3) {
        int r0 = R.id.audioLayout;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r3, R.id.audioLayout);
        if (r1 == null) goto L9;
        r0 = R.id.lcrlp_sound_scroll;
        RadioSoundScrollView r2 = (RadioSoundScrollView) androidx.viewbinding.b.a(r3, R.id.lcrlp_sound_scroll);
        if (r2 == null) goto L9;
        return new e(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_bottom_audio_effect, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
