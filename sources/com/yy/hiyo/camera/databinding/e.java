package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.views.MyEditText;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final MyEditText b;

    @NonNull
    public final MyTextView c;

    private e(@NonNull YYLinearLayout r1, @NonNull MyEditText r2, @NonNull MyTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static e a(@NonNull View r3) {
        int r0 = R.id.folder_name;
        MyEditText r1 = (MyEditText) androidx.viewbinding.b.a(r3, R.id.folder_name);
        if (r1 == null) goto L9;
        r0 = R.id.folder_path;
        MyTextView r2 = (MyTextView) androidx.viewbinding.b.a(r3, R.id.folder_path);
        if (r2 == null) goto L9;
        return new e((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_create_new_folder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
