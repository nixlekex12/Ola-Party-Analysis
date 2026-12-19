package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.h2;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.o2;
import androidx.appcompat.widget.p2;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.e3;
import androidx.core.view.g3;
import androidx.core.view.u0;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class AppCompatDelegateImpl extends AppCompatDelegate implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {
    private static final androidx.collection.h<String, Integer> c0 = null;
    private static final boolean d0 = false;
    private static final int[] e0 = null;
    private static final boolean f0 = false;
    private static final boolean g0 = false;
    private boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    boolean F;
    private boolean G;
    private PanelFeatureState[] H;
    private PanelFeatureState I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f803J;
    private boolean K;
    private boolean L;
    boolean M;
    private Configuration N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private p S;
    private p T;
    boolean U;
    int V;
    private final Runnable W;
    private boolean X;
    private Rect Y;
    private Rect Z;
    private androidx.appcompat.app.i a0;
    private androidx.appcompat.app.j b0;
    final Object d;
    final Context f;
    Window g;
    private n h;
    final androidx.appcompat.app.c i;
    ActionBar j;
    MenuInflater k;
    private CharSequence l;
    private i1 m;
    private h n;
    private t o;
    androidx.appcompat.view.b p;
    ActionBarContextView q;
    PopupWindow r;
    Runnable s;
    e3 t;
    private boolean u;
    private boolean v;
    ViewGroup w;
    private TextView x;
    private View y;
    private boolean z;

    protected static final class PanelFeatureState {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;
        ViewGroup g;
        View h;
        View i;
        androidx.appcompat.view.menu.f j;
        androidx.appcompat.view.menu.d k;
        Context l;
        boolean m;
        boolean n;
        boolean o;
        public boolean p;
        boolean q;
        boolean r;
        Bundle s;

        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = null;
            int featureId;
            boolean isOpen;
            Bundle menuState;

            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                public SavedState a(Parcel r2) {
                    return SavedState.readFromParcel(r2, null);
                }

                public SavedState b(Parcel r1, ClassLoader r2) {
                    return SavedState.readFromParcel(r1, r2);
                }

                public SavedState[] c(int r1) {
                    return new SavedState[r1];
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
                    return a(r1);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                    return b(r1, r2);
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
                    return c(r1);
                }
            }

            static {
                CREATOR = new a();
            }

            SavedState() {
            }

            static SavedState readFromParcel(Parcel r3, ClassLoader r4) {
                SavedState r0 = new SavedState();
                r0.featureId = r3.readInt();
                boolean r2 = true;
                if (r3.readInt() == 1) goto L6;
                r2 = false;
            L6:
                r0.isOpen = r2;
                if (r2 == false) goto L9;
                r0.menuState = r3.readBundle(r4);
            L9:
                return r0;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel r1, int r2) {
                r1.writeInt(this.featureId);
                r1.writeInt(this.isOpen ? 1 : 0);
                if (this.isOpen == false) goto L6;
                r1.writeBundle(this.menuState);
                return;
            }
        }

        PanelFeatureState(int r1) {
            this.a = r1;
        }

        androidx.appcompat.view.menu.m a(androidx.appcompat.view.menu.l.a r4) {
            if (this.j != null) goto L7;
            return null;
        L7:
            if (this.k != null) goto L10;
            androidx.appcompat.view.menu.d r0 = new androidx.appcompat.view.menu.d(this.l, R.layout.abc_list_menu_item_layout);
            this.k = r0;
            r0.setCallback(r4);
            this.j.addMenuPresenter(this.k);
        L10:
            return this.k.b(this.g);
        }

        public boolean b() {
            if (this.h != null) goto L6;
            return false;
        L6:
            if (this.i == null) goto L9;
            return true;
        L9:
            if (this.k.a().getCount() <= 0) goto L12;
            return true;
        L12:
            return false;
        }

        void c(androidx.appcompat.view.menu.f r3) {
            androidx.appcompat.view.menu.f r0 = this.j;
            if (r3 != r0) goto L5;
            return;
        L5:
            if (r0 == null) goto L7;
            r0.removeMenuPresenter(this.k);
        L7:
            this.j = r3;
            if (r3 == null) goto L13;
            androidx.appcompat.view.menu.d r1 = this.k;
            if (r1 == null) goto L14;
            r3.addMenuPresenter(r1);
            return;
        L14:
            return;
        }

        void d(Context r5) {
            TypedValue r0 = new TypedValue();
            Resources.Theme r1 = r5.getResources().newTheme();
            r1.setTo(r5.getTheme());
            r1.resolveAttribute(R.attr.actionBarPopupTheme, r0, true);
            int r2 = r0.resourceId;
            if (r2 == 0) goto L5;
            r1.applyStyle(r2, true);
        L5:
            r1.resolveAttribute(R.attr.panelMenuListTheme, r0, true);
            int r3 = r0.resourceId;
            if (r3 != 0) goto L9;
            r3 = R.style.Theme_AppCompat_CompactMenu;
        L9:
            r1.applyStyle(r3, true);
            androidx.appcompat.view.d r4 = new androidx.appcompat.view.d(r5, 0);
            r4.getTheme().setTo(r1);
            this.l = r4;
            TypedArray r6 = r4.obtainStyledAttributes(new int[]{android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle});
            this.b = r6.getResourceId(86, 0);
            this.f = r6.getResourceId(1, 0);
            r6.recycle();
        }
    }

    class a implements Runnable {
        final /* synthetic */ AppCompatDelegateImpl a;

        a(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl r0 = this.a;
            if ((r0.V & 1) == 0) goto L5;
            r0.V(0);
        L5:
            AppCompatDelegateImpl r1 = this.a;
            if ((r1.V & 4096) == 0) goto L8;
            r1.V(108);
        L8:
            AppCompatDelegateImpl r2 = this.a;
            r2.U = false;
            r2.V = 0;
        }
    }

    class b implements u0 {
        final /* synthetic */ AppCompatDelegateImpl a;

        b(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.u0
        public WindowInsetsCompat onApplyWindowInsets(View r5, WindowInsetsCompat r6) {
            int r0 = r6.l();
            int r1 = this.a.L0(r6, null);
            if (r0 == r1) goto L6;
            r6 = r6.q(r6.j(), r1, r6.k(), r6.i());
        L6:
            return ViewCompat.j0(r5, r6);
        }
    }

    class c implements ContentFrameLayout.a {
        final /* synthetic */ AppCompatDelegateImpl a;

        c(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            this.a.T();
        }
    }

    class d implements Runnable {
        final /* synthetic */ AppCompatDelegateImpl a;

        class a extends g3 {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // androidx.core.view.f3
            public void b(View r2) {
                this.a.a.q.setAlpha(1.0f);
                this.a.a.t.k(null);
                this.a.a.t = null;
            }

            @Override // androidx.core.view.g3, androidx.core.view.f3
            public void c(View r2) {
                this.a.a.q.setVisibility(0);
            }
        }

        d(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl r0 = this.a;
            r0.r.showAtLocation(r0.q, 55, 0, 0);
            this.a.W();
            if (this.a.E0() == false) goto L5;
            this.a.q.setAlpha(0.0f);
            AppCompatDelegateImpl r1 = this.a;
            r1.t = ViewCompat.e(r1.q).b(1.0f);
            this.a.t.k(new a(this));
            return;
        L5:
            this.a.q.setAlpha(1.0f);
            this.a.q.setVisibility(0);
        }
    }

    class e extends g3 {
        final /* synthetic */ AppCompatDelegateImpl a;

        e(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            this.a.q.setAlpha(1.0f);
            this.a.t.k(null);
            this.a.t = null;
        }

        @Override // androidx.core.view.g3, androidx.core.view.f3
        public void c(View r2) {
            this.a.q.setVisibility(0);
            if ((this.a.q.getParent() instanceof View) == false) goto L6;
            ViewCompat.u0((View) this.a.q.getParent());
            return;
        }
    }

    private class f implements androidx.appcompat.app.a {
        final /* synthetic */ AppCompatDelegateImpl a;

        f(AppCompatDelegateImpl r1) {
            this.a = r1;
        }
    }

    interface g {
        boolean a(int r1);

        @Nullable
        View onCreatePanelView(int r1);
    }

    private final class h implements androidx.appcompat.view.menu.l.a {
        final /* synthetic */ AppCompatDelegateImpl a;

        h(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f r3) {
            Window.Callback r0 = this.a.g0();
            if (r0 == null) goto L7;
            r0.onMenuOpened(108, r3);
            return true;
        L7:
            return true;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.f r1, boolean r2) {
            this.a.M(r1);
        }
    }

    class i implements androidx.appcompat.view.b.a {
        private androidx.appcompat.view.b.a a;
        final /* synthetic */ AppCompatDelegateImpl b;

        class a extends g3 {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // androidx.core.view.f3
            public void b(View r2) {
                this.a.b.q.setVisibility(8);
                AppCompatDelegateImpl r3 = this.a.b;
                PopupWindow r0 = r3.r;
                if (r0 == null) goto L6;
                r0.dismiss();
            L8:
                this.a.b.q.k();
                this.a.b.t.k(null);
                AppCompatDelegateImpl r4 = this.a.b;
                r4.t = null;
                ViewCompat.u0(r4.w);
                return;
            L6:
                if ((r3.q.getParent() instanceof View) == false) goto L8;
                ViewCompat.u0((View) this.a.b.q.getParent());
                goto L8
            }
        }

        public i(AppCompatDelegateImpl r1, androidx.appcompat.view.b.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b r2, Menu r3) {
            return this.a.a(r2, r3);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b r2, MenuItem r3) {
            return this.a.b(r2, r3);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b r2, Menu r3) {
            ViewCompat.u0(this.b.w);
            return this.a.c(r2, r3);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b r3) {
            this.a.d(r3);
            AppCompatDelegateImpl r4 = this.b;
            if (r4.r == null) goto L5;
            r4.g.getDecorView().removeCallbacks(this.b.s);
        L5:
            AppCompatDelegateImpl r5 = this.b;
            if (r5.q == null) goto L8;
            r5.W();
            AppCompatDelegateImpl r6 = this.b;
            r6.t = ViewCompat.e(r6.q).b(0.0f);
            this.b.t.k(new a(this));
        L8:
            AppCompatDelegateImpl r7 = this.b;
            androidx.appcompat.app.c r0 = r7.i;
            if (r0 == null) goto L11;
            r0.onSupportActionModeFinished(r7.p);
        L11:
            AppCompatDelegateImpl r8 = this.b;
            r8.p = null;
            ViewCompat.u0(r8.w);
        }
    }

    @RequiresApi
    static class j {
        static Context a(@NonNull Context r0, @NonNull Configuration r1) {
            return r0.createConfigurationContext(r1);
        }

        static void b(@NonNull Configuration r0, @NonNull Configuration r1, @NonNull Configuration r2) {
            int r3 = r0.densityDpi;
            int r4 = r1.densityDpi;
            if (r3 == r4) goto L6;
            r2.densityDpi = r4;
            return;
        }
    }

    @RequiresApi
    static class k {
        static boolean a(PowerManager r0) {
            return r0.isPowerSaveMode();
        }
    }

    @RequiresApi
    static class l {
        static void a(@NonNull Configuration r1, @NonNull Configuration r2, @NonNull Configuration r3) {
            LocaleList r4 = androidx.appcompat.app.d.a(r1);
            LocaleList r0 = androidx.appcompat.app.d.a(r2);
            if (androidx.appcompat.app.e.a(r4, r0) == true) goto L6;
            androidx.appcompat.app.f.a(r3, r0);
            r3.locale = r2.locale;
            return;
        }
    }

    @RequiresApi
    static class m {
        static void a(@NonNull Configuration r3, @NonNull Configuration r4, @NonNull Configuration r5) {
            int r0 = r3.colorMode & 3;
            int r1 = r4.colorMode;
            if (r0 == (r1 & 3)) goto L5;
            r5.colorMode |= r1 & 3;
        L5:
            int r6 = r3.colorMode & 12;
            int r7 = r4.colorMode;
            if (r6 == (r7 & 12)) goto L9;
            r5.colorMode |= r7 & 12;
            return;
        }
    }

    class n extends androidx.appcompat.view.m {
        private g b;
        final /* synthetic */ AppCompatDelegateImpl c;

        n(AppCompatDelegateImpl r1, Window.Callback r2) {
            this.c = r1;
            super(r2);
        }

        void b(@Nullable g r1) {
            this.b = r1;
        }

        final ActionMode c(ActionMode.Callback r3) {
            androidx.appcompat.view.f.a r0 = new androidx.appcompat.view.f.a(this.c.f, r3);
            androidx.appcompat.view.b r4 = this.c.F(r0);
            if (r4 != null) goto L5;
            return null;
        L5:
            return r0.e(r4);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent r2) {
            if (this.c.U(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (super.dispatchKeyEvent(r2) == true) goto L8;
            return false;
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent r3) {
            if (super.dispatchKeyShortcutEvent(r3) == false) goto L5;
        L8:
            return true;
        L5:
            if (this.c.s0(r3.getKeyCode(), r3) == true) goto L8;
            return false;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public boolean onCreatePanelMenu(int r2, Menu r3) {
            if (r2 != 0) goto L8;
            if ((r3 instanceof androidx.appcompat.view.menu.f) == true) goto L8;
            return false;
        L8:
            return super.onCreatePanelMenu(r2, r3);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public View onCreatePanelView(int r2) {
            g r0 = this.b;
            if (r0 == null) goto L8;
            View r1 = r0.onCreatePanelView(r2);
            if (r1 == null) goto L8;
            return r1;
        L8:
            return super.onCreatePanelView(r2);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public boolean onMenuOpened(int r1, Menu r2) {
            super.onMenuOpened(r1, r2);
            this.c.v0(r1);
            return true;
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public void onPanelClosed(int r1, Menu r2) {
            super.onPanelClosed(r1, r2);
            this.c.w0(r1);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public boolean onPreparePanel(int r5, View r6, Menu r7) {
            if ((r7 instanceof androidx.appcompat.view.menu.f) == false) goto L5;
            androidx.appcompat.view.menu.f r0 = (androidx.appcompat.view.menu.f) r7;
        L7:
            if (r5 != 0) goto L10;
            if (r0 != null) goto L10;
            return false;
        L10:
            boolean r2 = true;
            if (r0 == null) goto L13;
            r0.setOverrideVisibleItems(true);
        L13:
            g r3 = this.b;
            if (r3 != null) goto L16;
        L18:
            r2 = false;
        L19:
            if (r2 == true) goto L21;
            r2 = super.onPreparePanel(r5, r6, r7);
        L21:
            if (r0 == null) goto L23;
            r0.setOverrideVisibleItems(false);
        L23:
            return r2;
        L16:
            if (r3.a(r5) == false) goto L18;
        L5:
            r0 = null;
            goto L7
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        @RequiresApi
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> r4, Menu r5, int r6) {
            PanelFeatureState r0 = this.c.e0(0, true);
            if (r0 == null) goto L7;
            androidx.appcompat.view.menu.f r1 = r0.j;
            if (r1 == null) goto L7;
            super.onProvideKeyboardShortcuts(r4, r1, r6);
            return;
        L7:
            super.onProvideKeyboardShortcuts(r4, r5, r6);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback r3) {
            if (Build.VERSION.SDK_INT < 23) goto L7;
            return null;
        L7:
            if (this.c.n0() == false) goto L11;
            return c(r3);
        L11:
            return super.onWindowStartingActionMode(r3);
        }

        @Override // androidx.appcompat.view.m, android.view.Window.Callback
        @RequiresApi
        public ActionMode onWindowStartingActionMode(ActionMode.Callback r2, int r3) {
            if (this.c.n0() == false) goto L9;
            if (r3 != 0) goto L9;
            return c(r2);
        L9:
            return super.onWindowStartingActionMode(r2, r3);
        }
    }

    private class o extends p {
        private final PowerManager c;
        final /* synthetic */ AppCompatDelegateImpl d;

        o(@NonNull AppCompatDelegateImpl r1, Context r2) {
            this.d = r1;
            super(r1);
            this.c = (PowerManager) r2.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter r0 = new IntentFilter();
            r0.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return r0;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            if (k.a(this.c) == false) goto L5;
            return 2;
        L5:
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            this.d.G();
        }
    }

    @RestrictTo
    @VisibleForTesting
    abstract class p {
        private BroadcastReceiver a;
        final /* synthetic */ AppCompatDelegateImpl b;

        class a extends BroadcastReceiver {
            final /* synthetic */ p a;

            a(p r1) {
                this.a = r1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context r1, Intent r2) {
                this.a.d();
            }
        }

        p(AppCompatDelegateImpl r1) {
            this.b = r1;
        }

        void a() {
            BroadcastReceiver r0 = this.a;
            if (r0 == null) goto L10;
            this.b.f.unregisterReceiver(r0);     // Catch: IllegalArgumentException -> L7
        L5:
            this.a = null;
            return;
        }

        @Nullable
        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter r0 = b();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.countActions() != 0) goto L8;
            return;
        L8:
            if (this.a != null) goto L10;
            this.a = new a(this);
        L10:
            this.b.f.registerReceiver(this.a, r0);
        }
    }

    private class q extends p {
        private final androidx.appcompat.app.n c;
        final /* synthetic */ AppCompatDelegateImpl d;

        q(@NonNull AppCompatDelegateImpl r1, androidx.appcompat.app.n r2) {
            this.d = r1;
            super(r1);
            this.c = r2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        IntentFilter b() {
            IntentFilter r0 = new IntentFilter();
            r0.addAction("android.intent.action.TIME_SET");
            r0.addAction("android.intent.action.TIMEZONE_CHANGED");
            r0.addAction("android.intent.action.TIME_TICK");
            return r0;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public int c() {
            if (this.c.d() == false) goto L5;
            return 2;
        L5:
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.p
        public void d() {
            this.d.G();
        }
    }

    @RequiresApi
    private static class r {
        static void a(ContextThemeWrapper r0, Configuration r1) {
            r0.applyOverrideConfiguration(r1);
        }
    }

    private class s extends ContentFrameLayout {
        final /* synthetic */ AppCompatDelegateImpl j;

        public s(AppCompatDelegateImpl r1, Context r2) {
            this.j = r1;
            super(r2);
        }

        private boolean b(int r2, int r3) {
            if (r2 < (-5)) goto L11;
            if (r3 < (-5)) goto L11;
            if (r2 > (getWidth() + 5)) goto L11;
            if (r3 > (getHeight() + 5)) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent r2) {
            if (this.j.U(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (super.dispatchKeyEvent(r2) == true) goto L8;
            return false;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r3) {
            if (r3.getAction() != 0) goto L9;
            if (b((int) r3.getX(), (int) r3.getY()) == false) goto L9;
            this.j.O(0);
            return true;
        L9:
            return super.onInterceptTouchEvent(r3);
        }

        @Override // android.view.View
        public void setBackgroundResource(int r2) {
            setBackgroundDrawable(androidx.appcompat.content.res.a.b(getContext(), r2));
        }
    }

    private final class t implements androidx.appcompat.view.menu.l.a {
        final /* synthetic */ AppCompatDelegateImpl a;

        t(AppCompatDelegateImpl r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f r3) {
            if (r3 != r3.getRootMenu()) goto L13;
            AppCompatDelegateImpl r0 = this.a;
            if (r0.B == false) goto L14;
            Window.Callback r1 = r0.g0();
            if (r1 != null) goto L9;
            return true;
        L9:
            if (this.a.M == true) goto L16;
            r1.onMenuOpened(108, r3);
            return true;
        L16:
            return true;
        L14:
            return true;
        L13:
            return true;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.f r5, boolean r6) {
            androidx.appcompat.view.menu.f r0 = r5.getRootMenu();
            if (r0 == r5) goto L5;
            boolean r2 = true;
        L6:
            AppCompatDelegateImpl r3 = this.a;
            if (r2 == false) goto L9;
            r5 = r0;
        L9:
            PanelFeatureState r7 = r3.Z(r5);
            if (r7 == null) goto L15;
            if (r2 == false) goto L13;
            this.a.L(r7.a, r7, r0);
            this.a.P(r7, true);
            return;
        L13:
            this.a.P(r7, r6);
            return;
        L15:
            return;
        L5:
            r2 = false;
            goto L6
        }
    }

    static {
        c0 = new androidx.collection.h();
        d0 = false;
        e0 = new int[]{android.R.attr.windowBackground};
        f0 = !"robolectric".equals(Build.FINGERPRINT);
        g0 = true;
    }

    AppCompatDelegateImpl(Activity r2, androidx.appcompat.app.c r3) {
        this(r2, null, r3, r2);
    }

    AppCompatDelegateImpl(Dialog r3, androidx.appcompat.app.c r4) {
        this(r3.getContext(), r3.getWindow(), r4, r3);
    }

    private AppCompatDelegateImpl(Context r3, Window r4, androidx.appcompat.app.c r5, Object r6) {
        this.u = true;
        this.O = -100;
        this.W = new a(this);
        this.f = r3;
        this.i = r5;
        this.d = r6;
        if (this.O != (-100)) goto L10;
        if ((r6 instanceof Dialog) == false) goto L10;
        AppCompatActivity r7 = I0();
        if (r7 == null) goto L10;
        this.O = r7.getDelegate().j();
    L10:
        if (this.O != (-100)) goto L14;
        androidx.collection.h<String, Integer> r8 = c0;
        Integer r9 = r8.get(r6.getClass().getName());
        if (r9 == null) goto L14;
        this.O = r9.intValue();
        r8.remove(r6.getClass().getName());
    L14:
        if (r4 == null) goto L16;
        J(r4);
    L16:
        androidx.appcompat.widget.g.h();
    }

    private boolean A0(PanelFeatureState r3, int r4, KeyEvent r5, int r6) {
        boolean r1 = false;
        if (r5.isSystem() == false) goto L6;
        return false;
    L6:
        if (r3.m == false) goto L8;
    L9:
        androidx.appcompat.view.menu.f r0 = r3.j;
        if (r0 == null) goto L12;
        r1 = r0.performShortcut(r4, r5, r6);
    L12:
        if (r1 == true) goto L14;
    L18:
        return r1;
    L14:
        if ((r6 & 1) != 0) goto L18;
        if (this.m != null) goto L18;
        P(r3, true);
        goto L18
    L8:
        if (B0(r3, r5) == false) goto L12;
        goto L9
    }

    private boolean B0(PanelFeatureState r9, KeyEvent r10) {
        if (this.M == false) goto L6;
        return false;
    L6:
        if (r9.m == false) goto L8;
        return true;
    L8:
        PanelFeatureState r0 = this.I;
        if (r0 == null) goto L12;
        if (r0 == r9) goto L12;
        P(r0, false);
    L12:
        Window.Callback r1 = g0();
        if (r1 == null) goto L15;
        r9.i = r1.onCreatePanelView(r9.a);
    L15:
        int r3 = r9.a;
        if (r3 != 0) goto L18;
    L21:
        boolean r4 = true;
    L22:
        if (r4 == false) goto L27;
        i1 r5 = this.m;
        if (r5 == null) goto L27;
        r5.f();
    L27:
        if (r9.i != null) goto L76;
        if (r4 == true) goto L30;
    L31:
        androidx.appcompat.view.menu.f r6 = r9.j;
        if (r6 != null) goto L34;
    L35:
        if (r6 == null) goto L37;
    L41:
        if (r4 == true) goto L43;
    L48:
        r9.j.stopDispatchingItemsChanged();
        if (r1.onCreatePanelMenu(r9.a, r9.j) == true) goto L56;
        r9.c(null);
        if (r4 == false) goto L55;
        i1 r11 = this.m;
        if (r11 == null) goto L55;
        r11.e(null, this.n);
    L55:
        return false;
    L56:
        r9.r = false;
    L57:
        r9.j.stopDispatchingItemsChanged();
        Bundle r7 = r9.s;
        if (r7 == null) goto L61;
        r9.j.restoreActionViewStates(r7);
        r9.s = null;
    L61:
        if (r1.onPreparePanel(0, r9.i, r9.j) == true) goto L68;
        if (r4 == false) goto L66;
        i1 r12 = this.m;
        if (r12 == null) goto L66;
        r12.e(null, this.n);
    L66:
        r9.j.startDispatchingItemsChanged();
        return false;
    L68:
        if (r10 == null) goto L70;
        int r13 = r10.getDeviceId();
    L72:
        if (KeyCharacterMap.load(r13).getKeyboardType() == 1) goto L74;
        boolean r14 = true;
    L75:
        r9.p = r14;
        r9.j.setQwertyMode(r14);
        r9.j.startDispatchingItemsChanged();
        goto L76
    L74:
        r14 = false;
        goto L75
    L70:
        r13 = -1;
        goto L72
    L43:
        if (this.m == null) goto L48;
        if (this.n != null) goto L47;
        this.n = new h(this);
    L47:
        this.m.e(r9.j, this.n);
        goto L48
    L37:
        if (k0(r9) == true) goto L39;
    L40:
        return false;
    L39:
        if (r9.j != null) goto L41;
    L34:
        if (r9.r == false) goto L57;
    L30:
        if ((z0() instanceof androidx.appcompat.app.l) == false) goto L31;
    L76:
        r9.m = true;
        r9.n = false;
        this.I = r9;
        return true;
    L18:
        if (r3 == 108) goto L21;
        r4 = false;
        goto L22
    }

    private void C0(boolean r6) {
        i1 r0 = this.m;
        if (r0 != null) goto L5;
    L33:
        PanelFeatureState r7 = e0(0, true);
        r7.q = true;
        P(r7, false);
        y0(r7, null);
        return;
    L5:
        if (r0.a() == false) goto L33;
        if (ViewConfiguration.get(this.f).hasPermanentMenuKey() == true) goto L9;
    L10:
        Window.Callback r1 = g0();
        if (this.m.c() == false) goto L17;
        if (r6 == false) goto L17;
        this.m.d();
        if (this.M == true) goto L35;
        r1.onPanelClosed(108, e0(0, true).j);
        return;
    L35:
        return;
    L17:
        if (r1 != null) goto L19;
        return;
    L19:
        if (this.M == false) goto L21;
        return;
    L21:
        if (this.U == true) goto L23;
    L25:
        PanelFeatureState r8 = e0(0, true);
        androidx.appcompat.view.menu.f r2 = r8.j;
        if (r2 != null) goto L28;
        return;
    L28:
        if (r8.r == false) goto L30;
        return;
    L30:
        if (r1.onPreparePanel(0, r8.i, r2) == false) goto L41;
        r1.onMenuOpened(108, r8.j);
        this.m.b();
        return;
    L41:
        return;
    L23:
        if ((this.V & 1) == 0) goto L25;
        this.g.getDecorView().removeCallbacks(this.W);
        this.W.run();
        goto L25
    L9:
        if (this.m.g() == false) goto L33;
        goto L10
    }

    private int D0(int r3) {
        if (r3 != 8) goto L7;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
        return 108;
    L7:
        if (r3 != 9) goto L10;
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    L10:
        return r3;
    }

    private boolean F0(ViewParent r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        View r1 = this.g.getDecorView();
    L6:
        if (r4 == null) goto L7;
        if (r4 == r1) goto L16;
        if ((r4 instanceof View) == false) goto L16;
        if (ViewCompat.a0((View) r4) == true) goto L16;
        r4 = r4.getParent();
    L16:
        return false;
    L7:
        return true;
    }

    private boolean H(boolean r3) {
        if (this.M == false) goto L6;
        return false;
    L6:
        int r0 = K();
        boolean r4 = J0(o0(this.f, r0), r3);
        if (r0 != 0) goto L9;
        d0(this.f).e();
    L13:
        if (r0 != 3) goto L15;
        c0(this.f).e();
    L18:
        return r4;
    L15:
        p r1 = this.T;
        if (r1 == null) goto L18;
        r1.a();
        goto L18
    L9:
        p r2 = this.S;
        if (r2 == null) goto L13;
        r2.a();
        goto L13
    }

    private void H0() {
        if (this.v == true) goto L6;
        return;
    L6:
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    private void I() {
        ContentFrameLayout r0 = (ContentFrameLayout) this.w.findViewById(android.R.id.content);
        View r1 = this.g.getDecorView();
        r0.a(r1.getPaddingLeft(), r1.getPaddingTop(), r1.getPaddingRight(), r1.getPaddingBottom());
        TypedArray r2 = this.f.obtainStyledAttributes(new int[]{android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle});
        r2.getValue(124, r0.getMinWidthMajor());
        r2.getValue(125, r0.getMinWidthMinor());
        if (r2.hasValue(122) == false) goto L6;
        r2.getValue(122, r0.getFixedWidthMajor());
    L6:
        if (r2.hasValue(123) == false) goto L9;
        r2.getValue(123, r0.getFixedWidthMinor());
    L9:
        if (r2.hasValue(120) == false) goto L12;
        r2.getValue(120, r0.getFixedHeightMajor());
    L12:
        if (r2.hasValue(121) == false) goto L14;
        r2.getValue(121, r0.getFixedHeightMinor());
    L14:
        r2.recycle();
        r0.requestLayout();
    }

    @Nullable
    private AppCompatActivity I0() {
        Context r0 = this.f;
    L4:
        if (r0 == null) goto L12;
        if ((r0 instanceof AppCompatActivity) == true) goto L8;
        if ((r0 instanceof ContextWrapper) == false) goto L12;
        r0 = ((ContextWrapper) r0).getBaseContext();
        goto L4
    L8:
        return (AppCompatActivity) r0;
    L12:
        return null;
    }

    private void J(@NonNull Window r4) {
        if (this.g != null) goto L14;
        Window.Callback r0 = r4.getCallback();
        if ((r0 instanceof n) == true) goto L12;
        n r1 = new n(this, r0);
        this.h = r1;
        r4.setCallback(r1);
        h2 r2 = h2.u(this.f, null, e0);
        Drawable r3 = r2.h(0);
        if (r3 == null) goto L9;
        r4.setBackgroundDrawable(r3);
    L9:
        r2.w();
        this.g = r4;
        return;
    L12:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    L14:
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private boolean J0(int r7, boolean r8) {
        Configuration r0 = Q(this.f, r7, null);
        boolean r2 = m0();
        Configuration r3 = this.N;
        if (r3 != null) goto L5;
        r3 = this.f.getResources().getConfiguration();
    L5:
        int r4 = r3.uiMode & 48;
        int r1 = r0.uiMode & 48;
        boolean r5 = true;
        if (r4 == r1) goto L20;
        if (r8 == false) goto L20;
        if (r2 == true) goto L20;
        if (this.K == false) goto L20;
        if (f0 == false) goto L14;
    L15:
        Object r9 = this.d;
        if ((r9 instanceof Activity) == false) goto L20;
        if (((Activity) r9).isChild() == true) goto L20;
        androidx.core.app.b.f((Activity) this.d);
        boolean r10 = true;
    L21:
        if (r10 == true) goto L24;
        if (r4 == r1) goto L24;
        K0(r1, r2, null);
    L25:
        if (r5 == false) goto L29;
        Object r11 = this.d;
        if ((r11 instanceof AppCompatActivity) == false) goto L29;
        ((AppCompatActivity) r11).onNightModeChanged(r7);
    L29:
        return r5;
    L24:
        r5 = r10;
        goto L25
    L14:
        if (this.L == true) goto L15;
    L20:
        r10 = false;
        goto L21
    }

    private int K() {
        int r0 = this.O;
        if (r0 == (-100)) goto L6;
        return r0;
    L6:
        return AppCompatDelegate.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(int r4, boolean r5, @Nullable Configuration r6) {
        Resources r0 = this.f.getResources();
        Configuration r1 = new Configuration(r0.getConfiguration());
        if (r6 == null) goto L5;
        r1.updateFrom(r6);
    L5:
        r1.uiMode = r4 | (r0.getConfiguration().uiMode & (-49));
        r0.updateConfiguration(r1, null);
        int r7 = Build.VERSION.SDK_INT;
        if (r7 >= 26) goto L8;
        androidx.appcompat.app.k.a(r0);
    L8:
        int r8 = this.P;
        if (r8 == 0) goto L13;
        this.f.setTheme(r8);
        if (r7 < 23) goto L13;
        this.f.getTheme().applyStyle(this.P, true);
    L13:
        if (r5 == false) goto L27;
        Object r9 = this.d;
        if ((r9 instanceof Activity) == false) goto L28;
        Activity r10 = (Activity) r9;
        if ((r10 instanceof androidx.lifecycle.n) == false) goto L22;
        if (((androidx.lifecycle.n) r10).getLifecycle().b().isAtLeast(Lifecycle.State.CREATED) == false) goto L29;
    L25:
        r10.onConfigurationChanged(r1);
        return;
    L29:
        return;
    L22:
        if (this.L == true) goto L24;
        return;
    L24:
        if (this.M == false) goto L25;
        return;
    L28:
        return;
    }

    private void M0(View r3) {
        if ((ViewCompat.U(r3) & Segment.SIZE) == 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        Context r1 = this.f;
        int r2 = R.color.abc_decor_view_status_guard_light;
    L9:
        r3.setBackgroundColor(ContextCompat.getColor(r1, r2));
        return;
    L8:
        r1 = this.f;
        r2 = R.color.abc_decor_view_status_guard;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    private void N() {
        p r0 = this.S;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        p r1 = this.T;
        if (r1 == null) goto L9;
        r1.a();
        return;
    }

    @NonNull
    private Configuration Q(@NonNull Context r2, int r3, @Nullable Configuration r4) {
        if (r3 != 1) goto L5;
        int r5 = 16;
    L9:
        Configuration r6 = new Configuration();
        r6.fontScale = 0.0f;
        if (r4 == null) goto L12;
        r6.setTo(r4);
    L12:
        r6.uiMode = r5 | (r6.uiMode & (-49));
        return r6;
    L5:
        if (r3 == 2) goto L7;
        r5 = r2.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        goto L9
    L7:
        r5 = 32;
        goto L9
    }

    private ViewGroup R() {
        TypedArray r0 = this.f.obtainStyledAttributes(new int[]{android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle});
        if (r0.hasValue(117) == true) goto L5;
        r0.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    L5:
        if (r0.getBoolean(126, false) == false) goto L8;
        y(1);
    L11:
        if (r0.getBoolean(118, false) == false) goto L14;
        y(109);
    L14:
        if (r0.getBoolean(119, false) == false) goto L16;
        y(10);
    L16:
        this.E = r0.getBoolean(0, false);
        r0.recycle();
        Y();
        this.g.getDecorView();
        LayoutInflater r1 = LayoutInflater.from(this.f);
        if (this.F == true) goto L38;
        if (this.E == false) goto L22;
        ViewGroup r2 = (ViewGroup) r1.inflate(R.layout.abc_dialog_title_material, null);
        this.C = false;
        this.B = false;
    L42:
        if (r2 == null) goto L57;
        ViewCompat.M0(r2, new b(this));
        if (this.m != null) goto L46;
        this.x = (TextView) r2.findViewById(R.id.title);
    L46:
        p2.c(r2);
        ContentFrameLayout r3 = (ContentFrameLayout) r2.findViewById(R.id.action_bar_activity_content);
        ViewGroup r4 = (ViewGroup) this.g.findViewById(android.R.id.content);
        if (r4 != null) goto L49;
    L54:
        this.g.setContentView(r2);
        r3.setAttachListener(new c(this));
        return r2;
    L49:
        if (r4.getChildCount() <= 0) goto L51;
        View r6 = r4.getChildAt(0);
        r4.removeViewAt(0);
        r3.addView(r6);
        goto L49
    L51:
        r4.setId(-1);
        r3.setId(android.R.id.content);
        if ((r4 instanceof FrameLayout) == false) goto L54;
        ((FrameLayout) r4).setForeground(null);
        goto L54
    L57:
        throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.B + ", windowActionBarOverlay: " + this.C + ", android:windowIsFloating: " + this.E + ", windowActionModeOverlay: " + this.D + ", windowNoTitle: " + this.F + " }");
    L22:
        if (this.B == false) goto L36;
        TypedValue r5 = new TypedValue();
        this.f.getTheme().resolveAttribute(R.attr.actionBarTheme, r5, true);
        if (r5.resourceId == 0) goto L26;
        Context r7 = new androidx.appcompat.view.d(this.f, r5.resourceId);
    L27:
        r2 = (ViewGroup) LayoutInflater.from(r7).inflate(R.layout.abc_screen_toolbar, null);
        i1 r8 = (i1) r2.findViewById(R.id.decor_content_parent);
        this.m = r8;
        r8.setWindowCallback(g0());
        if (this.C == false) goto L31;
        this.m.h(109);
    L31:
        if (this.z == false) goto L34;
        this.m.h(2);
    L34:
        if (this.A == false) goto L42;
        this.m.h(5);
        goto L42
    L26:
        r7 = this.f;
        goto L27
    L36:
        r2 = null;
        goto L42
    L38:
        if (this.D == false) goto L40;
        int r9 = R.layout.abc_screen_simple_overlay_action_mode;
    L41:
        r2 = (ViewGroup) r1.inflate(r9, null);
        goto L42
    L40:
        r9 = R.layout.abc_screen_simple;
        goto L41
    L8:
        if (r0.getBoolean(117, false) == false) goto L11;
        y(108);
        goto L11
    }

    private void X() {
        if (this.v == true) goto L22;
        this.w = R();
        CharSequence r0 = f0();
        if (TextUtils.isEmpty(r0) == true) goto L15;
        i1 r1 = this.m;
        if (r1 == null) goto L10;
        r1.setWindowTitle(r0);
        goto L15
    L10:
        if (z0() == null) goto L12;
        z0().x(r0);
        goto L15
    L12:
        TextView r2 = this.x;
        if (r2 == null) goto L15;
        r2.setText(r0);
    L15:
        I();
        x0(this.w);
        this.v = true;
        PanelFeatureState r3 = e0(0, false);
        if (this.M == true) goto L23;
        if (r3 != null) goto L19;
    L20:
        l0(108);
        return;
    L19:
        if (r3.j == null) goto L20;
        return;
    L23:
        return;
    }

    private void Y() {
        if (this.g != null) goto L8;
        Object r0 = this.d;
        if ((r0 instanceof Activity) == false) goto L8;
        J(((Activity) r0).getWindow());
    L8:
        if (this.g == null) goto L11;
        return;
    L11:
        throw new IllegalStateException("We have not been given a Window");
    }

    @NonNull
    private static Configuration a0(@NonNull Configuration r5, @Nullable Configuration r6) {
        Configuration r0 = new Configuration();
        r0.fontScale = 0.0f;
        if (r6 != null) goto L5;
    L71:
        return r0;
    L5:
        if (r5.diff(r6) == 0) goto L71;
        float r1 = r5.fontScale;
        float r2 = r6.fontScale;
        if (r1 == r2) goto L10;
        r0.fontScale = r2;
    L10:
        int r3 = r5.mcc;
        int r4 = r6.mcc;
        if (r3 == r4) goto L13;
        r0.mcc = r4;
    L13:
        int r7 = r5.mnc;
        int r8 = r6.mnc;
        if (r7 == r8) goto L16;
        r0.mnc = r8;
    L16:
        int r9 = Build.VERSION.SDK_INT;
        if (r9 < 24) goto L20;
        l.a(r5, r6, r0);
    L22:
        int r10 = r5.touchscreen;
        int r11 = r6.touchscreen;
        if (r10 == r11) goto L25;
        r0.touchscreen = r11;
    L25:
        int r12 = r5.keyboard;
        int r13 = r6.keyboard;
        if (r12 == r13) goto L28;
        r0.keyboard = r13;
    L28:
        int r14 = r5.keyboardHidden;
        int r15 = r6.keyboardHidden;
        if (r14 == r15) goto L31;
        r0.keyboardHidden = r15;
    L31:
        int r16 = r5.navigation;
        int r17 = r6.navigation;
        if (r16 == r17) goto L34;
        r0.navigation = r17;
    L34:
        int r18 = r5.navigationHidden;
        int r19 = r6.navigationHidden;
        if (r18 == r19) goto L37;
        r0.navigationHidden = r19;
    L37:
        int r20 = r5.orientation;
        int r21 = r6.orientation;
        if (r20 == r21) goto L40;
        r0.orientation = r21;
    L40:
        int r22 = r5.screenLayout & 15;
        int r23 = r6.screenLayout;
        if (r22 == (r23 & 15)) goto L43;
        r0.screenLayout |= r23 & 15;
    L43:
        int r24 = r5.screenLayout & 192;
        int r25 = r6.screenLayout;
        if (r24 == (r25 & 192)) goto L46;
        r0.screenLayout |= r25 & 192;
    L46:
        int r26 = r5.screenLayout & 48;
        int r27 = r6.screenLayout;
        if (r26 == (r27 & 48)) goto L49;
        r0.screenLayout |= r27 & 48;
    L49:
        int r28 = r5.screenLayout & 768;
        int r29 = r6.screenLayout;
        if (r28 == (r29 & 768)) goto L53;
        r0.screenLayout |= r29 & 768;
    L53:
        if (r9 < 26) goto L55;
        m.a(r5, r6, r0);
    L55:
        int r30 = r5.uiMode & 15;
        int r31 = r6.uiMode;
        if (r30 == (r31 & 15)) goto L58;
        r0.uiMode |= r31 & 15;
    L58:
        int r32 = r5.uiMode & 48;
        int r33 = r6.uiMode;
        if (r32 == (r33 & 48)) goto L61;
        r0.uiMode |= r33 & 48;
    L61:
        int r34 = r5.screenWidthDp;
        int r35 = r6.screenWidthDp;
        if (r34 == r35) goto L64;
        r0.screenWidthDp = r35;
    L64:
        int r36 = r5.screenHeightDp;
        int r37 = r6.screenHeightDp;
        if (r36 == r37) goto L67;
        r0.screenHeightDp = r37;
    L67:
        int r38 = r5.smallestScreenWidthDp;
        int r39 = r6.smallestScreenWidthDp;
        if (r38 == r39) goto L70;
        r0.smallestScreenWidthDp = r39;
    L70:
        j.b(r5, r6, r0);
        goto L71
    L20:
        if (androidx.core.util.c.a(r5.locale, r6.locale) == true) goto L22;
        r0.locale = r6.locale;
        goto L22
    }

    private p c0(@NonNull Context r2) {
        if (this.T != null) goto L6;
        this.T = new o(this, r2);
    L6:
        return this.T;
    }

    private p d0(@NonNull Context r2) {
        if (this.S != null) goto L6;
        this.S = new q(this, androidx.appcompat.app.n.a(r2));
    L6:
        return this.S;
    }

    private void h0() {
        X();
        if (this.B == true) goto L5;
        return;
    L5:
        if (this.j != null) goto L20;
        Object r0 = this.d;
        if ((r0 instanceof Activity) == false) goto L12;
        androidx.appcompat.app.o r1 = new androidx.appcompat.app.o((Activity) this.d, this.C);
    L10:
        this.j = r1;
    L14:
        ActionBar r2 = this.j;
        if (r2 == null) goto L19;
        r2.t(this.X);
        return;
    L19:
        return;
    L12:
        if ((r0 instanceof Dialog) == false) goto L14;
        r1 = new androidx.appcompat.app.o((Dialog) this.d);
        goto L10
    }

    private boolean i0(PanelFeatureState r4) {
        View r0 = r4.i;
        if (r0 == null) goto L7;
        r4.h = r0;
        return true;
    L7:
        if (r4.j != null) goto L10;
        return false;
    L10:
        if (this.o != null) goto L12;
        this.o = new t(this);
    L12:
        View r1 = (View) r4.a(this.o);
        r4.h = r1;
        if (r1 != null) goto L17;
        return false;
    L17:
        return true;
    }

    private boolean j0(PanelFeatureState r3) {
        r3.d(b0());
        r3.g = new s(this, r3.l);
        r3.c = 81;
        return true;
    }

    private boolean k0(PanelFeatureState r8) {
        Context r0 = this.f;
        int r1 = r8.a;
        if (r1 == 0) goto L7;
        if (r1 == 108) goto L7;
    L19:
        androidx.appcompat.view.menu.f r2 = new androidx.appcompat.view.menu.f(r0);
        r2.setCallback(this);
        r8.c(r2);
        return true;
    L7:
        if (this.m == null) goto L19;
        TypedValue r3 = new TypedValue();
        Resources.Theme r4 = r0.getTheme();
        r4.resolveAttribute(R.attr.actionBarTheme, r3, true);
        Resources.Theme r5 = null;
        if (r3.resourceId == 0) goto L11;
        r5 = r0.getResources().newTheme();
        r5.setTo(r4);
        r5.applyStyle(r3.resourceId, true);
        r5.resolveAttribute(R.attr.actionBarWidgetTheme, r3, true);
    L13:
        if (r3.resourceId == 0) goto L17;
        if (r5 != null) goto L16;
        r5 = r0.getResources().newTheme();
        r5.setTo(r4);
    L16:
        r5.applyStyle(r3.resourceId, true);
    L17:
        if (r5 == null) goto L19;
        androidx.appcompat.view.d r6 = new androidx.appcompat.view.d(r0, 0);
        r6.getTheme().setTo(r5);
        r0 = r6;
        goto L19
    L11:
        r4.resolveAttribute(R.attr.actionBarWidgetTheme, r3, true);
        goto L13
    }

    private void l0(int r3) {
        int r4 = 1 << r3;
        this.V = r4 | this.V;
        if (this.U == true) goto L6;
        ViewCompat.p0(this.g.getDecorView(), this.W);
        this.U = true;
        return;
    }

    private boolean m0() {
        if (this.R == false) goto L5;
    L25:
        this.R = true;
        return this.Q;
    L5:
        if ((this.d instanceof Activity) == false) goto L25;
        PackageManager r0 = this.f.getPackageManager();
        if (r0 != null) goto L27;
        return false;
    L27:
        int r3 = Build.VERSION.SDK_INT;     // Catch: PackageManager.NameNotFoundException -> L24
        if (r3 < 29) goto L13;
        int r4 = 269221888;
    L16:
        ActivityInfo r1 = r0.getActivityInfo(new ComponentName(this.f, this.d.getClass()), r4);     // Catch: PackageManager.NameNotFoundException -> L24
        if (r1 != null) goto L19;
    L21:
        boolean r2 = false;
    L22:
        this.Q = r2;     // Catch: PackageManager.NameNotFoundException -> L24
        goto L25
    L19:
        if ((r1.configChanges & 512) == 0) goto L21;
        r2 = true;
        goto L22
    L13:
        if (r3 < 24) goto L15;
        r4 = 786432;
        goto L16
    L15:
        r4 = 0;
    L24:
        this.Q = false;
        goto L25
    }

    private boolean r0(int r2, KeyEvent r3) {
        if (r3.getRepeatCount() != 0) goto L8;
        PanelFeatureState r4 = e0(r2, true);
        if (r4.o == false) goto L7;
        return false;
    L7:
        return B0(r4, r3);
    L8:
        return false;
    }

    private boolean u0(int r5, KeyEvent r6) {
        if (this.p == null) goto L5;
        return false;
    L5:
        boolean r0 = true;
        PanelFeatureState r2 = e0(r5, true);
        if (r5 != 0) goto L21;
        i1 r7 = this.m;
        if (r7 == null) goto L21;
        if (r7.a() == false) goto L21;
        if (ViewConfiguration.get(this.f).hasPermanentMenuKey() == true) goto L21;
        if (this.m.c() == false) goto L16;
        r0 = this.m.d();
    L36:
        if (r0 == false) goto L41;
        AudioManager r8 = (AudioManager) this.f.getApplicationContext().getSystemService("audio");
        if (r8 == null) goto L40;
        r8.playSoundEffect(0);
        goto L41
    L40:
        Log.w("AppCompatDelegate", "Couldn't get audio manager");
    L41:
        return r0;
    L16:
        if (this.M == false) goto L18;
    L34:
        r0 = false;
        goto L36
    L18:
        if (B0(r2, r6) == false) goto L34;
        r0 = this.m.b();
    L21:
        boolean r9 = r2.o;
        if (r9 == false) goto L24;
    L35:
        P(r2, true);
        r0 = r9;
        goto L36
    L24:
        if (r2.n == true) goto L35;
        if (r2.m == false) goto L34;
        if (r2.r == false) goto L31;
        r2.m = false;
        boolean r10 = B0(r2, r6);
    L32:
        if (r10 == false) goto L34;
        y0(r2, r6);
        goto L36
    L31:
        r10 = true;
        goto L32
    }

    private void y0(PanelFeatureState r14, KeyEvent r15) {
        if (r14.o == false) goto L5;
        return;
    L5:
        if (this.M == false) goto L8;
        return;
    L8:
        if (r14.a == 0) goto L10;
    L15:
        Window.Callback r0 = g0();
        if (r0 != null) goto L18;
    L21:
        WindowManager r1 = (WindowManager) this.f.getSystemService("window");
        if (r1 != null) goto L25;
        return;
    L25:
        if (B0(r14, r15) == true) goto L27;
        return;
    L27:
        ViewGroup r16 = r14.g;
        if (r16 != null) goto L30;
    L39:
        if (r16 != null) goto L46;
        if (j0(r14) == true) goto L43;
        return;
    L43:
        if (r14.g != null) goto L51;
        return;
    L51:
        if (i0(r14) == true) goto L53;
    L67:
        r14.q = true;
        return;
    L53:
        if (r14.b() == false) goto L67;
        ViewGroup.LayoutParams r17 = r14.h.getLayoutParams();
        if (r17 != null) goto L58;
        r17 = new ViewGroup.LayoutParams(-2, -2);
    L58:
        int r3 = r14.b;
        r14.g.setBackgroundResource(r3);
        ViewParent r4 = r14.h.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L61;
        ((ViewGroup) r4).removeView(r14.h);
    L61:
        r14.g.addView(r14.h, r17);
        if (r14.h.hasFocus() == true) goto L64;
        r14.h.requestFocus();
    L64:
        int r6 = -2;
    L65:
        r14.n = false;
        WindowManager.LayoutParams r18 = new WindowManager.LayoutParams(r6, -2, r14.d, r14.e, 1002, 8519680, -3);
        r18.gravity = r14.c;
        r18.windowAnimations = r14.f;
        r1.addView(r14.g, r18);
        r14.o = true;
        return;
    L46:
        if (r14.q == false) goto L51;
        if (r16.getChildCount() <= 0) goto L51;
        r14.g.removeAllViews();
        goto L51
    L30:
        if (r14.q == true) goto L39;
        View r19 = r14.i;
        if (r19 == null) goto L64;
        ViewGroup.LayoutParams r110 = r19.getLayoutParams();
        if (r110 == null) goto L64;
        if (r110.width != (-1)) goto L64;
        r6 = -1;
        goto L65
    L18:
        if (r0.onMenuOpened(r14.a, r14.j) == true) goto L21;
        P(r14, true);
        return;
    L10:
        if ((this.f.getResources().getConfiguration().screenLayout & 15) != 4) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        return;
    L12:
        r2 = false;
        goto L13
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void A(View r3) {
        X();
        ViewGroup r0 = (ViewGroup) this.w.findViewById(android.R.id.content);
        r0.removeAllViews();
        r0.addView(r3);
        this.h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void B(View r3, ViewGroup.LayoutParams r4) {
        X();
        ViewGroup r0 = (ViewGroup) this.w.findViewById(android.R.id.content);
        r0.removeAllViews();
        r0.addView(r3, r4);
        this.h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void C(Toolbar r4) {
        if ((this.d instanceof Activity) == true) goto L5;
        return;
    L5:
        ActionBar r0 = l();
        if ((r0 instanceof androidx.appcompat.app.o) == true) goto L17;
        this.k = null;
        if (r0 == null) goto L10;
        r0.o();
    L10:
        this.j = null;
        if (r4 == null) goto L13;
        androidx.appcompat.app.l r1 = new androidx.appcompat.app.l(r4, f0(), this.h);
        this.j = r1;
        this.h.b(r1.c);
    L14:
        n();
        return;
    L13:
        this.h.b(null);
        goto L14
    L17:
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void D(@StyleRes int r1) {
        this.P = r1;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void E(CharSequence r2) {
        this.l = r2;
        i1 r0 = this.m;
        if (r0 == null) goto L6;
        r0.setWindowTitle(r2);
        return;
    L6:
        if (z0() == null) goto L8;
        z0().x(r2);
        return;
    L8:
        TextView r1 = this.x;
        if (r1 == null) goto L14;
        r1.setText(r2);
        return;
    }

    final boolean E0() {
        if (this.v == false) goto L9;
        ViewGroup r0 = this.w;
        if (r0 == null) goto L9;
        if (ViewCompat.b0(r0) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public androidx.appcompat.view.b F(@NonNull androidx.appcompat.view.b.a r3) {
        if (r3 == null) goto L19;
        androidx.appcompat.view.b r0 = this.p;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        i r1 = new i(this, r3);
        ActionBar r4 = l();
        if (r4 == null) goto L14;
        androidx.appcompat.view.b r5 = r4.z(r1);
        this.p = r5;
        if (r5 == null) goto L14;
        androidx.appcompat.app.c r2 = this.i;
        if (r2 == null) goto L14;
        r2.onSupportActionModeStarted(r5);
    L14:
        if (this.p != null) goto L17;
        this.p = G0(r1);
    L17:
        return this.p;
    L19:
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    public boolean G() {
        return H(true);
    }

    androidx.appcompat.view.b G0(@NonNull androidx.appcompat.view.b.a r8) {
        W();
        androidx.appcompat.view.b r0 = this.p;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if ((r8 instanceof i) == true) goto L8;
        r8 = new i(this, r8);
    L8:
        androidx.appcompat.app.c r1 = this.i;
        if (r1 != null) goto L11;
    L15:
        androidx.appcompat.view.b r2 = null;
    L16:
        if (r2 == null) goto L18;
        this.p = r2;
    L48:
        androidx.appcompat.view.b r9 = this.p;
        if (r9 == null) goto L54;
        androidx.appcompat.app.c r3 = this.i;
        if (r3 == null) goto L54;
        r3.onSupportActionModeStarted(r9);
    L54:
        return this.p;
    L18:
        boolean r4 = true;
        if (this.q != null) goto L31;
        if (this.E == false) goto L27;
        TypedValue r5 = new TypedValue();
        Resources.Theme r6 = this.f.getTheme();
        r6.resolveAttribute(R.attr.actionBarTheme, r5, true);
        if (r5.resourceId == 0) goto L25;
        Resources.Theme r7 = this.f.getResources().newTheme();
        r7.setTo(r6);
        r7.applyStyle(r5.resourceId, true);
        Context r10 = new androidx.appcompat.view.d(this.f, 0);
        r10.getTheme().setTo(r7);
    L26:
        this.q = new ActionBarContextView(r10);
        PopupWindow r11 = new PopupWindow(r10, null, R.attr.actionModePopupWindowStyle);
        this.r = r11;
        androidx.core.widget.n.b(r11, 2);
        this.r.setContentView(this.q);
        this.r.setWidth(-1);
        r10.getTheme().resolveAttribute(R.attr.actionBarSize, r5, true);
        this.q.setContentHeight(TypedValue.complexToDimensionPixelSize(r5.data, r10.getResources().getDisplayMetrics()));
        this.r.setHeight(-2);
        this.s = new d(this);
        goto L31
    L25:
        r10 = this.f;
        goto L26
    L27:
        ViewStubCompat r12 = (ViewStubCompat) this.w.findViewById(R.id.action_mode_bar_stub);
        if (r12 == null) goto L31;
        r12.setLayoutInflater(LayoutInflater.from(b0()));
        this.q = (ActionBarContextView) r12.a();
    L31:
        if (this.q == null) goto L48;
        W();
        this.q.k();
        Context r13 = this.q.getContext();
        ActionBarContextView r14 = this.q;
        if (this.r == null) goto L36;
        r4 = false;
    L36:
        androidx.appcompat.view.e r15 = new androidx.appcompat.view.e(r13, r14, r8, r4);
        if (r8.a(r15, r15.c()) == false) goto L47;
        r15.i();
        this.q.h(r15);
        this.p = r15;
        if (E0() == false) goto L41;
        this.q.setAlpha(0.0f);
        e3 r16 = ViewCompat.e(this.q).b(1.0f);
        this.t = r16;
        r16.k(new e(this));
    L45:
        if (this.r == null) goto L48;
        this.g.getDecorView().post(this.s);
        goto L48
    L41:
        this.q.setAlpha(1.0f);
        this.q.setVisibility(0);
        if ((this.q.getParent() instanceof View) == false) goto L45;
        ViewCompat.u0((View) this.q.getParent());
        goto L45
    L47:
        this.p = null;
        goto L48
    L11:
        if (this.M == true) goto L15;
        r2 = r1.onWindowStartingSupportActionMode(r8);     // Catch: AbstractMethodError -> L14
        goto L16
    }

    void L(int r3, PanelFeatureState r4, Menu r5) {
        if (r5 != null) goto L10;
        if (r4 != null) goto L8;
        if (r3 < 0) goto L8;
        PanelFeatureState[] r0 = this.H;
        if (r3 >= r0.length) goto L8;
        r4 = r0[r3];
    L8:
        if (r4 == null) goto L10;
        r5 = r4.j;
    L10:
        if (r4 == null) goto L15;
        if (r4.o == true) goto L15;
        return;
    L15:
        if (this.M == true) goto L18;
        this.h.a().onPanelClosed(r3, r5);
        return;
    }

    final int L0(@Nullable WindowInsetsCompat r11, @Nullable Rect r12) {
        int r0 = 0;
        if (r11 == null) goto L5;
        int r1 = r11.l();
    L8:
        ActionBarContextView r2 = this.q;
        if (r2 != null) goto L11;
    L69:
        boolean r13 = false;
    L70:
        View r14 = this.y;
        if (r14 == null) goto L76;
        if (r13 == true) goto L75;
        r0 = 8;
    L75:
        r14.setVisibility(r0);
    L76:
        return r1;
    L11:
        if ((r2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L69;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        boolean r5 = true;
        if (this.q.isShown() == false) goto L64;
        if (this.Y != null) goto L17;
        this.Y = new Rect();
        this.Z = new Rect();
    L17:
        Rect r4 = this.Y;
        Rect r6 = this.Z;
        if (r11 != null) goto L20;
        r4.set(r12);
    L21:
        p2.a(this.w, r4, r6);
        int r15 = r4.top;
        int r16 = r4.left;
        int r7 = r4.right;
        WindowInsetsCompat r8 = ViewCompat.O(this.w);
        if (r8 != null) goto L24;
        int r9 = 0;
    L25:
        if (r8 != null) goto L27;
        int r10 = 0;
    L29:
        if (r3.topMargin == r15) goto L31;
    L36:
        r3.topMargin = r15;
        r3.leftMargin = r16;
        r3.rightMargin = r7;
        boolean r17 = true;
    L37:
        if (r15 > 0) goto L39;
    L41:
        View r18 = this.y;
        if (r18 == null) goto L50;
        ViewGroup.MarginLayoutParams r19 = (ViewGroup.MarginLayoutParams) r18.getLayoutParams();
        int r20 = r19.height;
        int r21 = r3.topMargin;
        if (r20 == r21) goto L46;
    L49:
        r19.height = r21;
        r19.leftMargin = r9;
        r19.rightMargin = r10;
        this.y.setLayoutParams(r19);
        goto L50
    L46:
        if (r19.leftMargin != r9) goto L49;
        if (r19.rightMargin != r10) goto L49;
    L50:
        View r110 = this.y;
        if (r110 != null) goto L54;
        r5 = false;
    L54:
        if (r5 == false) goto L59;
        if (r110.getVisibility() == 0) goto L59;
        M0(this.y);
    L59:
        if (this.D == true) goto L62;
        if (r5 == false) goto L62;
        r1 = 0;
    L62:
        r13 = r5;
        r5 = r17;
    L67:
        if (r5 == false) goto L70;
        this.q.setLayoutParams(r3);
        goto L70
    L39:
        if (this.y != null) goto L41;
        View r111 = new View(this.f);
        this.y = r111;
        r111.setVisibility(8);
        FrameLayout.LayoutParams r112 = new FrameLayout.LayoutParams(-1, r3.topMargin, 51);
        r112.leftMargin = r9;
        r112.rightMargin = r10;
        this.w.addView(this.y, -1, r112);
        goto L50
    L31:
        if (r3.leftMargin != r16) goto L36;
        if (r3.rightMargin != r7) goto L36;
        r17 = false;
        goto L37
    L27:
        r10 = r8.k();
        goto L29
    L24:
        r9 = r8.j();
        goto L25
    L20:
        r4.set(r11.j(), r11.l(), r11.k(), r11.i());
        goto L21
    L64:
        if (r3.topMargin == 0) goto L66;
        r3.topMargin = 0;
        r13 = false;
        goto L67
    L66:
        r13 = false;
        r5 = false;
        goto L67
    L5:
        if (r12 == null) goto L7;
        r1 = r12.top;
        goto L8
    L7:
        r1 = 0;
        goto L8
    }

    void M(@NonNull androidx.appcompat.view.menu.f r3) {
        if (this.G == false) goto L5;
        return;
    L5:
        this.G = true;
        this.m.i();
        Window.Callback r0 = g0();
        if (r0 != null) goto L8;
    L10:
        this.G = false;
        return;
    L8:
        if (this.M == true) goto L10;
        r0.onPanelClosed(108, r3);
        goto L10
    }

    void O(int r2) {
        P(e0(r2, true), true);
    }

    void P(PanelFeatureState r4, boolean r5) {
        if (r5 == true) goto L4;
    L11:
        WindowManager r0 = (WindowManager) this.f.getSystemService("window");
        if (r0 != null) goto L14;
    L20:
        r4.m = false;
        r4.n = false;
        r4.o = false;
        r4.h = null;
        r4.q = true;
        if (this.I != r4) goto L24;
        this.I = null;
        return;
    L24:
        return;
    L14:
        if (r4.o == false) goto L20;
        ViewGroup r2 = r4.g;
        if (r2 == null) goto L20;
        r0.removeView(r2);
        if (r5 == false) goto L20;
        L(r4.a, r4, null);
        goto L20
    L4:
        if (r4.a != 0) goto L11;
        i1 r1 = this.m;
        if (r1 == null) goto L11;
        if (r1.c() == false) goto L11;
        M(r4.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View S(View r12, String r13, @NonNull Context r14, @NonNull AttributeSet r15) {
        boolean r1 = false;
        if (this.a0 != null) goto L12;
        String r0 = this.f.obtainStyledAttributes(new int[]{android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle}).getString(116);
        if (r0 != null) goto L30;
        androidx.appcompat.app.i r2 = new androidx.appcompat.app.i();
    L7:
        this.a0 = r2;
        goto L12
    L30:
        this.a0 = (androidx.appcompat.app.i) this.f.getClassLoader().loadClass(r0).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + r0 + ". Falling back to default.", th);
        r2 = new androidx.appcompat.app.i();
    L12:
        boolean r8 = d0;
        if (r8 == true) goto L15;
        boolean r7 = false;
    L29:
        return this.a0.createView(r12, r13, r14, r15, r7, r8, true, o2.c());
    L15:
        if (this.b0 != null) goto L18;
        this.b0 = new androidx.appcompat.app.j();
    L18:
        if (this.b0.a(r15) == false) goto L21;
        r7 = true;
        goto L29
    L21:
        if ((r15 instanceof XmlPullParser) == true) goto L23;
        r1 = F0((ViewParent) r12);
    L26:
        r7 = r1;
        goto L29
    L23:
        if (((XmlPullParser) r15).getDepth() <= 1) goto L26;
        r1 = true;
        goto L26
    }

    void T() {
        i1 r0 = this.m;
        if (r0 == null) goto L6;
        r0.i();
    L6:
        if (this.r == null) goto L11;
        this.g.getDecorView().removeCallbacks(this.s);
        if (this.r.isShowing() == true) goto L18;
    L10:
        this.r = null;
        goto L11
    L18:
        this.r.dismiss();     // Catch: IllegalArgumentException -> L17
    L11:
        W();
        PanelFeatureState r1 = e0(0, false);
        if (r1 == null) goto L20;
        androidx.appcompat.view.menu.f r2 = r1.j;
        if (r2 == null) goto L21;
        r2.close();
        return;
    L21:
        return;
    }

    boolean U(KeyEvent r4) {
        Object r0 = this.d;
        boolean r2 = true;
        if ((r0 instanceof androidx.core.view.s.a) == false) goto L5;
    L6:
        View r1 = this.g.getDecorView();
        if (r1 != null) goto L9;
    L12:
        if (r4.getKeyCode() == 82) goto L14;
    L16:
        int r3 = r4.getKeyCode();
        if (r4.getAction() == 0) goto L20;
        r2 = false;
    L20:
        if (r2 == false) goto L23;
        return q0(r3, r4);
    L23:
        return t0(r3, r4);
    L14:
        if (this.h.a().dispatchKeyEvent(r4) == false) goto L16;
        return true;
    L9:
        if (androidx.core.view.s.d(r1, r4) == false) goto L12;
        return true;
    L5:
        if ((r0 instanceof androidx.appcompat.app.g) == false) goto L12;
        goto L6
    }

    void V(int r5) {
        PanelFeatureState r1 = e0(r5, true);
        if (r1.j == null) goto L8;
        Bundle r2 = new Bundle();
        r1.j.saveActionViewStates(r2);
        if (r2.size() <= 0) goto L7;
        r1.s = r2;
    L7:
        r1.j.stopDispatchingItemsChanged();
        r1.j.clear();
    L8:
        r1.r = true;
        r1.q = true;
        if (r5 == 108) goto L12;
        if (r5 == 0) goto L12;
        return;
    L12:
        if (this.m == null) goto L18;
        PanelFeatureState r0 = e0(0, false);
        if (r0 == null) goto L19;
        r0.m = false;
        B0(r0, null);
        return;
    L19:
        return;
    }

    void W() {
        e3 r0 = this.t;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    PanelFeatureState Z(Menu r6) {
        PanelFeatureState[] r0 = this.H;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.length;
    L6:
        if (r1 >= r2) goto L13;
        PanelFeatureState r3 = r0[r1];
        if (r3 == null) goto L12;
        if (r3.j != r6) goto L12;
        return r3;
    L12:
        r1 = r1 + 1;
        goto L6
    L13:
        return null;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void b(View r3, ViewGroup.LayoutParams r4) {
        X();
        ((ViewGroup) this.w.findViewById(android.R.id.content)).addView(r3, r4);
        this.h.a().onContentChanged();
    }

    final Context b0() {
        ActionBar r0 = l();
        if (r0 == null) goto L5;
        Context r1 = r0.j();
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return this.f;
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    @CallSuper
    public Context d(@NonNull Context r7) {
        boolean r0 = true;
        this.K = true;
        int r1 = o0(r7, K());
        Configuration r3 = null;
        if (g0 == false) goto L11;
        if ((r7 instanceof ContextThemeWrapper) == false) goto L11;
        r.a((ContextThemeWrapper) r7, Q(r7, r1, null));     // Catch: IllegalStateException -> L9
        return r7;
    L11:
        if ((r7 instanceof androidx.appcompat.view.d) == false) goto L17;
        ((androidx.appcompat.view.d) r7).a(Q(r7, r1, null));     // Catch: IllegalStateException -> L15
        return r7;
    L17:
        if (f0 == false) goto L19;
        Configuration r2 = new Configuration();
        r2.uiMode = -1;
        r2.fontScale = 0.0f;
        Configuration r4 = j.a(r7, r2).getResources().getConfiguration();
        Configuration r5 = r7.getResources().getConfiguration();
        r4.uiMode = r5.uiMode;
        if (r4.equals(r5) == true) goto L23;
        r3 = a0(r4, r5);
    L23:
        Configuration r6 = Q(r7, r1, r3);
        androidx.appcompat.view.d r8 = new androidx.appcompat.view.d(r7, R.style.Theme_AppCompat_Empty);
        r8.a(r6);
        boolean r9 = false;
        if (r7.getTheme() != null) goto L28;
        r0 = false;
    L28:
        r9 = r0;
    L30:
        if (r9 == false) goto L33;
        androidx.core.content.res.g.f.a(r8.getTheme());
    L33:
        return super.d(r8);
    L19:
        return super.d(r7);
    }

    protected PanelFeatureState e0(int r4, boolean r5) {
        PanelFeatureState[] r6 = this.H;
        if (r6 != null) goto L5;
    L6:
        PanelFeatureState[] r0 = new PanelFeatureState[r4 + 1];
        if (r6 == null) goto L9;
        System.arraycopy(r6, 0, r0, 0, r6.length);
    L9:
        this.H = r0;
        r6 = r0;
    L10:
        PanelFeatureState r1 = r6[r4];
        if (r1 != null) goto L14;
        PanelFeatureState r2 = new PanelFeatureState(r4);
        r6[r4] = r2;
        return r2;
    L14:
        return r1;
    L5:
        if (r6.length > r4) goto L10;
        goto L6
    }

    final CharSequence f0() {
        Object r0 = this.d;
        if ((r0 instanceof Activity) == false) goto L7;
        return ((Activity) r0).getTitle();
    L7:
        return this.l;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    public <T extends View> T g(@IdRes int r2) {
        X();
        return (T) this.g.findViewById(r2);
    }

    final Window.Callback g0() {
        return this.g.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final androidx.appcompat.app.a i() {
        return new f(this);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int j() {
        return this.O;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater k() {
        if (this.k != null) goto L10;
        h0();
        ActionBar r1 = this.j;
        if (r1 == null) goto L7;
        Context r2 = r1.j();
    L8:
        this.k = new androidx.appcompat.view.g(r2);
        goto L10
    L7:
        r2 = this.f;
    L10:
        return this.k;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar l() {
        h0();
        return this.j;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void m() {
        LayoutInflater r0 = LayoutInflater.from(this.f);
        if (r0.getFactory() != null) goto L6;
        androidx.core.view.t.a(r0, this);
        return;
    L6:
        if ((r0.getFactory2() instanceof AppCompatDelegateImpl) == true) goto L10;
        Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        return;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void n() {
        if (z0() != null) goto L5;
        return;
    L5:
        if (l().m() == true) goto L10;
        l0(0);
        return;
    }

    public boolean n0() {
        return this.u;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void o(Configuration r2) {
        if (this.B == true) goto L5;
    L9:
        androidx.appcompat.widget.g.b().g(this.f);
        this.N = new Configuration(this.f.getResources().getConfiguration());
        H(false);
        return;
    L5:
        if (this.v == false) goto L9;
        ActionBar r0 = l();
        if (r0 == null) goto L9;
        r0.n(r2);
        goto L9
    }

    int o0(@NonNull Context r3, int r4) {
        if (r4 == (-100)) goto L24;
        if (r4 == (-1)) goto L23;
        if (r4 == 0) goto L18;
        if (r4 == 1) goto L23;
        if (r4 == 2) goto L23;
        if (r4 != 3) goto L16;
        p r5 = c0(r3);
    L14:
        return r5.c();
    L16:
        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
    L18:
        if (Build.VERSION.SDK_INT >= 23) goto L20;
    L22:
        r5 = d0(r3);
        goto L14
    L20:
        if (((UiModeManager) r3.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) goto L22;
        return -1;
    L23:
        return r4;
    L24:
        return -1;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View r1, String r2, Context r3, AttributeSet r4) {
        return S(r1, r2, r3, r4);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String r2, Context r3, AttributeSet r4) {
        return onCreateView(null, r2, r3, r4);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.f r3, @NonNull MenuItem r4) {
        Window.Callback r0 = g0();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.M == true) goto L12;
        PanelFeatureState r5 = Z(r3.getRootMenu());
        if (r5 != null) goto L9;
        return false;
    L9:
        return r0.onMenuItemSelected(r5.a, r4);
    L12:
        return false;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.f r1) {
        C0(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void p(Bundle r3) {
        this.K = true;
        H(false);
        Y();
        Object r0 = this.d;
        if ((r0 instanceof Activity) == false) goto L14;
        String r1 = null;
        r1 = androidx.core.app.q.c((Activity) r0);     // Catch: IllegalArgumentException -> L7
    L8:
        if (r1 == null) goto L13;
        ActionBar r2 = z0();
        if (r2 != null) goto L12;
        this.X = true;
        goto L13
    L12:
        r2.t(true);
    L13:
        AppCompatDelegate.a(this);
    L14:
        this.N = new Configuration(this.f.getResources().getConfiguration());
        this.L = true;
    }

    boolean p0() {
        androidx.appcompat.view.b r0 = this.p;
        if (r0 == null) goto L6;
        r0.a();
        return true;
    L6:
        ActionBar r1 = l();
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r1.g() == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void q() {
        if ((this.d instanceof Activity) == false) goto L6;
        AppCompatDelegate.w(this);
    L6:
        if (this.U == false) goto L8;
        this.g.getDecorView().removeCallbacks(this.W);
    L8:
        this.M = true;
        if (this.O == (-100)) goto L15;
        Object r0 = this.d;
        if ((r0 instanceof Activity) == false) goto L15;
        if (((Activity) r0).isChangingConfigurations() == false) goto L15;
        c0.put(this.d.getClass().getName(), Integer.valueOf(this.O));
    L16:
        ActionBar r1 = this.j;
        if (r1 == null) goto L19;
        r1.o();
    L19:
        N();
        return;
    L15:
        c0.remove(this.d.getClass().getName());
        goto L16
    }

    boolean q0(int r4, KeyEvent r5) {
        boolean r1 = true;
        if (r4 == 4) goto L10;
        if (r4 != 82) goto L14;
        r0(0, r5);
        return true;
    L14:
        return false;
    L10:
        if ((r5.getFlags() & TJ.FLAG_FORCESSE3) != 0) goto L13;
        r1 = false;
    L13:
        this.f803J = r1;
        goto L14
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void r(Bundle r1) {
        X();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void s() {
        ActionBar r0 = l();
        if (r0 == null) goto L6;
        r0.v(true);
        return;
    }

    boolean s0(int r4, KeyEvent r5) {
        ActionBar r0 = l();
        if (r0 != null) goto L5;
    L7:
        PanelFeatureState r6 = this.I;
        if (r6 == null) goto L16;
        if (A0(r6, r5.getKeyCode(), r5, 1) == false) goto L16;
        PanelFeatureState r7 = this.I;
        if (r7 == null) goto L14;
        r7.n = true;
    L14:
        return true;
    L16:
        if (this.I != null) goto L20;
        PanelFeatureState r8 = e0(0, true);
        B0(r8, r5);
        boolean r9 = A0(r8, r5.getKeyCode(), r5, 1);
        r8.m = false;
        if (r9 == false) goto L20;
        return true;
    L20:
        return false;
    L5:
        if (r0.p(r4, r5) == false) goto L7;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void t(Bundle r1) {
    }

    boolean t0(int r4, KeyEvent r5) {
        if (r4 != 4) goto L5;
        boolean r6 = this.f803J;
        this.f803J = false;
        PanelFeatureState r7 = e0(0, false);
        if (r7 == null) goto L17;
        if (r7.o == false) goto L17;
        if (r6 == true) goto L15;
        P(r7, true);
    L15:
        return true;
    L17:
        if (p0() == false) goto L19;
        return true;
    L19:
        return false;
    L5:
        if (r4 != 82) goto L19;
        u0(0, r5);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void u() {
        G();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void v() {
        ActionBar r0 = l();
        if (r0 == null) goto L6;
        r0.v(false);
        return;
    }

    void v0(int r2) {
        if (r2 != 108) goto L8;
        ActionBar r3 = l();
        if (r3 == null) goto L9;
        r3.h(true);
        return;
    L9:
        return;
    }

    void w0(int r3) {
        if (r3 != 108) goto L7;
        ActionBar r4 = l();
        if (r4 == null) goto L12;
        r4.h(false);
        return;
    L12:
        return;
    L7:
        if (r3 != 0) goto L14;
        PanelFeatureState r5 = e0(r3, true);
        if (r5.o == false) goto L15;
        P(r5, false);
        return;
    L15:
        return;
    }

    void x0(ViewGroup r1) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean y(int r5) {
        int r6 = D0(r5);
        if (this.F == false) goto L7;
        if (r6 != 108) goto L7;
        return false;
    L7:
        if (this.B == false) goto L10;
        if (r6 != 1) goto L10;
        this.B = false;
    L10:
        if (r6 != 1) goto L12;
        H0();
        this.F = true;
        return true;
    L12:
        if (r6 != 2) goto L14;
        H0();
        this.z = true;
        return true;
    L14:
        if (r6 != 5) goto L16;
        H0();
        this.A = true;
        return true;
    L16:
        if (r6 == 10) goto L26;
        if (r6 != 108) goto L19;
        H0();
        this.B = true;
        return true;
    L19:
        if (r6 != 109) goto L21;
        H0();
        this.C = true;
        return true;
    L21:
        return this.g.requestFeature(r6);
    L26:
        H0();
        this.D = true;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void z(int r3) {
        X();
        ViewGroup r0 = (ViewGroup) this.w.findViewById(android.R.id.content);
        r0.removeAllViews();
        LayoutInflater.from(this.f).inflate(r3, r0);
        this.h.a().onContentChanged();
    }

    final ActionBar z0() {
        return this.j;
    }
}
