package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zaz;
import com.google.android.gms.dynamic.RemoteCreator;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    private int zaa;
    private int zab;
    private View zac;

    @Nullable
    private View.OnClickListener zad;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    public SignInButton(@NonNull Context r2) {
        this(r2, null);
    }

    public SignInButton(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SignInButton(@NonNull Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        TypedArray r5 = r2.getTheme().obtainStyledAttributes(r3, new int[]{R.attr.buttonSize, R.attr.colorScheme, R.attr.scopeUris}, 0, 0);
        this.zaa = r5.getInt(0, 0);     // Catch: Throwable -> L6
        this.zab = r5.getInt(1, 2);     // Catch: Throwable -> L6
        r5.recycle();
        setStyle(this.zaa, this.zab);
        return;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    private final void zaa(Context r5) {
        View r0 = this.zac;
        if (r0 == null) goto L10;
        removeView(r0);
    L10:
        this.zac = zaz.zaa(r5, this.zaa, this.zab);     // Catch: RemoteCreator.RemoteCreatorException -> L7
    L8:
        addView(this.zac);
        this.zac.setEnabled(isEnabled());
        this.zac.setOnClickListener(this);
        return;
    L7:
        Log.w("SignInButton", "Sign in button not found, using placeholder instead");
        int r1 = this.zaa;
        int r2 = this.zab;
        zaaa r3 = new zaaa(r5, null);
        r3.zaa(r5.getResources(), r1, r2);
        this.zac = r3;
        goto L8
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View r3) {
        View.OnClickListener r0 = this.zad;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 != this.zac) goto L9;
        r0.onClick(this);
        return;
    }

    public void setColorScheme(int r2) {
        setStyle(this.zaa, r2);
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
        super.setEnabled(r2);
        this.zac.setEnabled(r2);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r1) {
        this.zad = r1;
        View r2 = this.zac;
        if (r2 == null) goto L6;
        r2.setOnClickListener(this);
        return;
    }

    @Deprecated
    public void setScopes(@NonNull Scope[] r2) {
        setStyle(this.zaa, this.zab);
    }

    public void setSize(int r2) {
        setStyle(r2, this.zab);
    }

    public void setStyle(int r1, int r2) {
        this.zaa = r1;
        this.zab = r2;
        zaa(getContext());
    }

    @Deprecated
    public void setStyle(int r1, int r2, @NonNull Scope[] r3) {
        setStyle(r1, r2);
    }
}
