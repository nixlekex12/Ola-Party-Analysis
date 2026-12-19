package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.base.widget.FestivalCropBgView;
import com.yy.hiyo.channel.base.widget.FestivalCropWebPView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final FestivalCropBgView b;

    @NonNull
    public final FestivalCropWebPView c;

    private a(@NonNull View r1, @NonNull FestivalCropBgView r2, @NonNull FestivalCropWebPView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static a a(@NonNull View r3) {
        int r0 = R.id.cropBgView;
        FestivalCropBgView r1 = (FestivalCropBgView) androidx.viewbinding.b.a(r3, R.id.cropBgView);
        if (r1 == null) goto L9;
        r0 = R.id.webpBgView;
        FestivalCropWebPView r2 = (FestivalCropWebPView) androidx.viewbinding.b.a(r3, R.id.webpBgView);
        if (r2 == null) goto L9;
        return new a(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_screen_bg_view, r2);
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
