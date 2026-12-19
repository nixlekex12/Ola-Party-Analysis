package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class x5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    private x5(@NonNull View r1, @NonNull YYRecyclerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static x5 a(@NonNull View r2) {
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r2, R.id.rv);
        if (r1 == null) goto L7;
        return new x5(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.rv)));
    }

    @NonNull
    public static x5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.voice_room_only_recycle, r2);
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
