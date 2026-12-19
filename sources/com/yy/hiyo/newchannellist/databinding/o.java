package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final Space a;

    private o(@NonNull Space r1) {
        this.a = r1;
    }

    @NonNull
    public static o a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new o((Space) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_no_more_event, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public Space b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
