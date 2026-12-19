package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecyclerView c;

    @NonNull
    public final AppCompatTextView d;

    private u(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull RecyclerView r3, @NonNull AppCompatTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static u a(@NonNull View r4) {
        int r0 = R.id.bg_image;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.bg_image);
        if (r1 == null) goto L11;
        r0 = R.id.recycler_view;
        RecyclerView r2 = (RecyclerView) androidx.viewbinding.b.a(r4, R.id.recycler_view);
        if (r2 == null) goto L11;
        r0 = R.id.title;
        AppCompatTextView r3 = (AppCompatTextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r3 == null) goto L11;
        return new u((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_small_preview_event_container, r3, false);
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
