package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class c2 {
    private static final ThreadLocal<TypedValue> a = null;
    static final int[] b = null;
    static final int[] c = null;
    static final int[] d = null;
    static final int[] e = null;
    static final int[] f = null;
    static final int[] g = null;
    static final int[] h = null;
    static final int[] i = null;
    private static final int[] j = null;

    static {
        a = new ThreadLocal();
        b = new int[]{-16842910};
        c = new int[]{R.attr.state_focused};
        d = new int[]{R.attr.state_activated};
        e = new int[]{R.attr.state_pressed};
        f = new int[]{R.attr.state_checked};
        g = new int[]{R.attr.state_selected};
        h = new int[]{-16842919, -16842908};
        i = new int[0];
        j = new int[1];
    }

    public static void a(@NonNull View r3, @NonNull Context r4) {
        TypedArray r5 = r4.obtainStyledAttributes(new int[]{R.attr.windowIsFloating, R.attr.windowAnimationStyle, com.live.party.R.attr.actionBarDivider, com.live.party.R.attr.actionBarItemBackground, com.live.party.R.attr.actionBarPopupTheme, com.live.party.R.attr.actionBarSize, com.live.party.R.attr.actionBarSplitStyle, com.live.party.R.attr.actionBarStyle, com.live.party.R.attr.actionBarTabBarStyle, com.live.party.R.attr.actionBarTabStyle, com.live.party.R.attr.actionBarTabTextStyle, com.live.party.R.attr.actionBarTheme, com.live.party.R.attr.actionBarWidgetTheme, com.live.party.R.attr.actionButtonStyle, com.live.party.R.attr.actionDropDownStyle, com.live.party.R.attr.actionMenuTextAppearance, com.live.party.R.attr.actionMenuTextColor, com.live.party.R.attr.actionModeBackground, com.live.party.R.attr.actionModeCloseButtonStyle, com.live.party.R.attr.actionModeCloseContentDescription, com.live.party.R.attr.actionModeCloseDrawable, com.live.party.R.attr.actionModeCopyDrawable, com.live.party.R.attr.actionModeCutDrawable, com.live.party.R.attr.actionModeFindDrawable, com.live.party.R.attr.actionModePasteDrawable, com.live.party.R.attr.actionModePopupWindowStyle, com.live.party.R.attr.actionModeSelectAllDrawable, com.live.party.R.attr.actionModeShareDrawable, com.live.party.R.attr.actionModeSplitBackground, com.live.party.R.attr.actionModeStyle, com.live.party.R.attr.actionModeTheme, com.live.party.R.attr.actionModeWebSearchDrawable, com.live.party.R.attr.actionOverflowButtonStyle, com.live.party.R.attr.actionOverflowMenuStyle, com.live.party.R.attr.activityChooserViewStyle, com.live.party.R.attr.alertDialogButtonGroupStyle, com.live.party.R.attr.alertDialogCenterButtons, com.live.party.R.attr.alertDialogStyle, com.live.party.R.attr.alertDialogTheme, com.live.party.R.attr.autoCompleteTextViewStyle, com.live.party.R.attr.borderlessButtonStyle, com.live.party.R.attr.buttonBarButtonStyle, com.live.party.R.attr.buttonBarNegativeButtonStyle, com.live.party.R.attr.buttonBarNeutralButtonStyle, com.live.party.R.attr.buttonBarPositiveButtonStyle, com.live.party.R.attr.buttonBarStyle, com.live.party.R.attr.buttonStyle, com.live.party.R.attr.buttonStyleSmall, com.live.party.R.attr.checkboxStyle, com.live.party.R.attr.checkedTextViewStyle, com.live.party.R.attr.colorAccent, com.live.party.R.attr.colorBackgroundFloating, com.live.party.R.attr.colorButtonNormal, com.live.party.R.attr.colorControlActivated, com.live.party.R.attr.colorControlHighlight, com.live.party.R.attr.colorControlNormal, com.live.party.R.attr.colorError, com.live.party.R.attr.colorPrimary, com.live.party.R.attr.colorPrimaryDark, com.live.party.R.attr.colorSwitchThumbNormal, com.live.party.R.attr.controlBackground, com.live.party.R.attr.dialogCornerRadius, com.live.party.R.attr.dialogPreferredPadding, com.live.party.R.attr.dialogTheme, com.live.party.R.attr.dividerHorizontal, com.live.party.R.attr.dividerVertical, com.live.party.R.attr.dropDownListViewStyle, com.live.party.R.attr.dropdownListPreferredItemHeight, com.live.party.R.attr.editTextBackground, com.live.party.R.attr.editTextColor, com.live.party.R.attr.editTextStyle, com.live.party.R.attr.homeAsUpIndicator, com.live.party.R.attr.imageButtonStyle, com.live.party.R.attr.listChoiceBackgroundIndicator, com.live.party.R.attr.listChoiceIndicatorMultipleAnimated, com.live.party.R.attr.listChoiceIndicatorSingleAnimated, com.live.party.R.attr.listDividerAlertDialog, com.live.party.R.attr.listMenuViewStyle, com.live.party.R.attr.listPopupWindowStyle, com.live.party.R.attr.listPreferredItemHeight, com.live.party.R.attr.listPreferredItemHeightLarge, com.live.party.R.attr.listPreferredItemHeightSmall, com.live.party.R.attr.listPreferredItemPaddingEnd, com.live.party.R.attr.listPreferredItemPaddingLeft, com.live.party.R.attr.listPreferredItemPaddingRight, com.live.party.R.attr.listPreferredItemPaddingStart, com.live.party.R.attr.panelBackground, com.live.party.R.attr.panelMenuListTheme, com.live.party.R.attr.panelMenuListWidth, com.live.party.R.attr.popupMenuStyle, com.live.party.R.attr.popupWindowStyle, com.live.party.R.attr.radioButtonStyle, com.live.party.R.attr.ratingBarStyle, com.live.party.R.attr.ratingBarStyleIndicator, com.live.party.R.attr.ratingBarStyleSmall, com.live.party.R.attr.searchViewStyle, com.live.party.R.attr.seekBarStyle, com.live.party.R.attr.selectableItemBackground, com.live.party.R.attr.selectableItemBackgroundBorderless, com.live.party.R.attr.spinnerDropDownItemStyle, com.live.party.R.attr.spinnerStyle, com.live.party.R.attr.switchStyle, com.live.party.R.attr.textAppearanceLargePopupMenu, com.live.party.R.attr.textAppearanceListItem, com.live.party.R.attr.textAppearanceListItemSecondary, com.live.party.R.attr.textAppearanceListItemSmall, com.live.party.R.attr.textAppearancePopupMenuHeader, com.live.party.R.attr.textAppearanceSearchResultSubtitle, com.live.party.R.attr.textAppearanceSearchResultTitle, com.live.party.R.attr.textAppearanceSmallPopupMenu, com.live.party.R.attr.textColorAlertDialogListItem, com.live.party.R.attr.textColorSearchUrl, com.live.party.R.attr.toolbarNavigationButtonStyle, com.live.party.R.attr.toolbarStyle, com.live.party.R.attr.tooltipForegroundColor, com.live.party.R.attr.tooltipFrameBackground, com.live.party.R.attr.viewInflaterClass, com.live.party.R.attr.windowActionBar, com.live.party.R.attr.windowActionBarOverlay, com.live.party.R.attr.windowActionModeOverlay, com.live.party.R.attr.windowFixedHeightMajor, com.live.party.R.attr.windowFixedHeightMinor, com.live.party.R.attr.windowFixedWidthMajor, com.live.party.R.attr.windowFixedWidthMinor, com.live.party.R.attr.windowMinWidthMajor, com.live.party.R.attr.windowMinWidthMinor, com.live.party.R.attr.windowNoTitle});
    L8:
        th = move-exception;
        r5.recycle();
        throw th;
    L4:
        if (r5.hasValue(117) == true) goto L6;
        Log.e("ThemeUtils", "View " + r3.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");     // Catch: Throwable -> L8
    L6:
        r5.recycle();
    }

    public static int b(@NonNull Context r4, int r5) {
        ColorStateList r0 = e(r4, r5);
        if (r0 != null) goto L5;
    L8:
        TypedValue r1 = f();
        r4.getTheme().resolveAttribute(R.attr.disabledAlpha, r1, true);
        return d(r4, r5, r1.getFloat());
    L5:
        if (r0.isStateful() == false) goto L8;
        return r0.getColorForState(b, r0.getDefaultColor());
    }

    public static int c(@NonNull Context r2, int r3) {
        int[] r0 = j;
        r0[0] = r3;
        h2 r4 = h2.u(r2, null, r0);
        int r5 = r4.b(0, 0);     // Catch: Throwable -> L6
        r4.w();
        return r5;
    L6:
        th = move-exception;
        r4.w();
        throw th;
    }

    static int d(@NonNull Context r0, int r1, float r2) {
        int r3 = c(r0, r1);
        return androidx.core.graphics.c.f(r3, Math.round(Color.alpha(r3) * r2));
    }

    @Nullable
    public static ColorStateList e(@NonNull Context r2, int r3) {
        int[] r0 = j;
        r0[0] = r3;
        h2 r4 = h2.u(r2, null, r0);
        ColorStateList r5 = r4.c(0);     // Catch: Throwable -> L6
        r4.w();
        return r5;
    L6:
        th = move-exception;
        r4.w();
        throw th;
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> r0 = a;
        TypedValue r1 = r0.get();
        if (r1 != null) goto L6;
        TypedValue r2 = new TypedValue();
        r0.set(r2);
        return r2;
    L6:
        return r1;
    }
}
