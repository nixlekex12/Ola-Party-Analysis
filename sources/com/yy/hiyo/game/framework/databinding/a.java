package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final b h;

    @NonNull
    public final YYTextView i;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYRecyclerView r3, @NonNull YYEditText r4, @NonNull YYEditText r5, @NonNull RecycleImageView r6, @NonNull b r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static a a(@NonNull View r11) {
        int r0 = R.id.btn_submit;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btn_submit);
        if (r4 == null) goto L19;
        r0 = R.id.feedback_list;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.feedback_list);
        if (r5 == null) goto L19;
        r0 = R.id.fk_phone_number;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r11, R.id.fk_phone_number);
        if (r6 == null) goto L19;
        r0 = R.id.fk_suggest_edit;
        YYEditText r7 = (YYEditText) androidx.viewbinding.b.a(r11, R.id.fk_suggest_edit);
        if (r7 == null) goto L19;
        r0 = R.id.iconClose;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.iconClose);
        if (r8 == null) goto L19;
        r0 = R.id.layoutPictureSelect;
        View r1 = androidx.viewbinding.b.a(r11, R.id.layoutPictureSelect);
        if (r1 == null) goto L19;
        b r9 = b.a(r1);
        r0 = R.id.tv_title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_title);
        if (r10 == null) goto L19;
        return new a((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_game_feedback, r3, false);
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
