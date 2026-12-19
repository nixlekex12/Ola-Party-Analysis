package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class j0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private j0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static j0 a(@NonNull View r4) {
        int r0 = R.id.panelTextInput;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.panelTextInput);
        if (r1 == null) goto L11;
        r0 = R.id.panelTextIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.panelTextIv);
        if (r2 == null) goto L11;
        r0 = R.id.panelTextTipsLabel;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.panelTextTipsLabel);
        if (r3 == null) goto L11;
        return new j0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_vote_intro_text_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
