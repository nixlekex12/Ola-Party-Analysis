package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    private m(@NonNull View r1, @NonNull YYFrameLayout r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static m a(@NonNull View r2) {
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r2, R.id.flContainer);
        if (r1 == null) goto L7;
        return new m(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.flContainer)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.im_chat_panel_session_container, r2);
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
