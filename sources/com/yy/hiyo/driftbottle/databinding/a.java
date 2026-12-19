package com.yy.hiyo.driftbottle.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final FixEditTextView d;

    @NonNull
    public final Space f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private a(@NonNull View r1, @NonNull YYView r2, @NonNull YYConstraintLayout r3, @NonNull FixEditTextView r4, @NonNull Space r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a a(@NonNull View r10) {
        int r0 = R.id.drift_bottle_content_v;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.drift_bottle_content_v);
        if (r4 == null) goto L17;
        r0 = R.id.drift_bottle_edit_ly;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.drift_bottle_edit_ly);
        if (r5 == null) goto L17;
        r0 = R.id.drift_bottle_editText;
        FixEditTextView r6 = (FixEditTextView) androidx.viewbinding.b.a(r10, R.id.drift_bottle_editText);
        if (r6 == null) goto L17;
        r0 = R.id.drift_bottle_edit_top_sp;
        Space r7 = (Space) androidx.viewbinding.b.a(r10, R.id.drift_bottle_edit_top_sp);
        if (r7 == null) goto L17;
        r0 = R.id.drift_bottle_limit_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.drift_bottle_limit_tv);
        if (r8 == null) goto L17;
        r0 = R.id.drift_bottle_send_btn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.drift_bottle_send_btn);
        if (r9 == null) goto L17;
        return new a(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_drift_bottle_edit_view, r2);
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
