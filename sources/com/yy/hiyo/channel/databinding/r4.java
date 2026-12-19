package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class r4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYTextView d;

    private r4(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYConstraintLayout r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r4 a(@NonNull View r4) {
        int r0 = R.id.task_entrance_iv;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.task_entrance_iv);
        if (r1 == null) goto L11;
        r0 = R.id.task_entrance_reference_iv;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r4, R.id.task_entrance_reference_iv);
        if (r2 == null) goto L11;
        r0 = R.id.task_tv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.task_tv);
        if (r3 == null) goto L11;
        return new r4(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_task_entrance_view, r2);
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
