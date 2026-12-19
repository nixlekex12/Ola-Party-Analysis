package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    private a(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull TextView r3, @NonNull TextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a a(@NonNull View r4) {
        int r0 = R.id.arrow_icon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.arrow_icon);
        if (r1 == null) goto L11;
        r0 = R.id.rightText;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r4, R.id.rightText);
        if (r2 == null) goto L11;
        r0 = R.id.title;
        TextView r3 = (TextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r3 == null) goto L11;
        return new a(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.create_family_row_first_level, r2);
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
