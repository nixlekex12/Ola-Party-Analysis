package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.weight.bubble.BubbleLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final BubbleLinearLayout a;

    @NonNull
    public final ViewFlipper b;

    private r(@NonNull BubbleLinearLayout r1, @NonNull ViewFlipper r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static r a(@NonNull View r2) {
        ViewFlipper r1 = (ViewFlipper) androidx.viewbinding.b.a(r2, R.id.flipper);
        if (r1 == null) goto L7;
        return new r((BubbleLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.flipper)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.paid_live_ticket_notice, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
