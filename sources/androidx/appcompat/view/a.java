package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.annotation.RestrictTo;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a {
    private Context a;

    private a(Context r1) {
        this.a = r1;
    }

    public static a b(Context r1) {
        return new a(r1);
    }

    public boolean a() {
        if (this.a.getApplicationInfo().targetSdkVersion >= 14) goto L5;
        return true;
    L5:
        return false;
    }

    public int c() {
        return this.a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration r0 = this.a.getResources().getConfiguration();
        int r1 = r0.screenWidthDp;
        int r2 = r0.screenHeightDp;
        if (r0.smallestScreenWidthDp > 600) goto L27;
        if (r1 <= 600) goto L6;
        return 5;
    L6:
        if (r1 <= 960) goto L8;
        if (r2 <= 720) goto L8;
        return 5;
    L8:
        if (r1 <= 720) goto L12;
        if (r2 <= 960) goto L12;
        return 5;
    L12:
        if (r1 < 500) goto L14;
        return 4;
    L14:
        if (r1 <= 640) goto L16;
        if (r2 <= 480) goto L16;
        return 4;
    L16:
        if (r1 <= 480) goto L20;
        if (r2 <= 640) goto L20;
        return 4;
    L20:
        if (r1 < 360) goto L23;
        return 3;
    L23:
        return 2;
    L27:
        return 5;
    }

    public int e() {
        return this.a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    public int f() {
        TypedArray r0 = this.a.obtainStyledAttributes(null, new int[]{R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle}, R.attr.actionBarStyle, 0);
        int r1 = r0.getLayoutDimension(13, 0);
        Resources r2 = this.a.getResources();
        if (g() == true) goto L5;
        r1 = Math.min(r1, r2.getDimensionPixelSize(R.dimen.abc_action_bar_stacked_max_height));
    L5:
        r0.recycle();
        return r1;
    }

    public boolean g() {
        return this.a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs);
    }

    public boolean h() {
        return true;
    }
}
