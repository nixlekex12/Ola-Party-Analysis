package androidx.core.internal.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface b extends MenuItem {
    @Nullable
    androidx.core.view.b a();

    @NonNull
    b b(@Nullable androidx.core.view.b r1);

    @Override // android.view.MenuItem
    boolean collapseActionView();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    @Nullable
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    @Nullable
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    @Nullable
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    @Nullable
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    @Nullable
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setActionView(int r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setActionView(@Nullable View r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setAlphabeticShortcut(char r1, int r2);

    @Override // android.view.MenuItem
    @NonNull
    b setContentDescription(@Nullable CharSequence r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setIconTintList(@Nullable ColorStateList r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setIconTintMode(@Nullable PorterDuff.Mode r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setNumericShortcut(char r1, int r2);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setShortcut(char r1, char r2, int r3, int r4);

    @Override // android.view.MenuItem
    void setShowAsAction(int r1);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setShowAsActionFlags(int r1);

    @Override // android.view.MenuItem
    @NonNull
    b setTooltipText(@Nullable CharSequence r1);
}
