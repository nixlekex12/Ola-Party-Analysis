package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class g {
    private static final PorterDuff.Mode b = null;
    private static g c;
    private x1 a;

    class a implements x1.f {
        private final int[] a;
        private final int[] b;
        private final int[] c;
        private final int[] d;
        private final int[] e;
        private final int[] f;

        a() {
            this.a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
            this.b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            this.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
            this.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
            this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
        }

        private boolean f(int[] r5, int r6) {
            int r0 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L9;
            if (r5[r2] == r6) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        private ColorStateList g(@NonNull Context r2) {
            return h(r2, 0);
        }

        private ColorStateList h(@NonNull Context r6, @ColorInt int r7) {
            int r2 = c2.c(r6, R.attr.colorControlHighlight);
            int r8 = c2.b(r6, R.attr.colorButtonNormal);
            return new ColorStateList(new int[][]{c2.b, c2.e, c2.c, c2.i}, new int[]{r8, androidx.core.graphics.c.c(r2, r7), androidx.core.graphics.c.c(r2, r7), r7});
        }

        private ColorStateList i(@NonNull Context r2) {
            return h(r2, c2.c(r2, R.attr.colorAccent));
        }

        private ColorStateList j(@NonNull Context r2) {
            return h(r2, c2.c(r2, R.attr.colorButtonNormal));
        }

        private ColorStateList k(Context r10) {
            int[][] r1 = new int[3][];
            int[] r0 = new int[3];
            ColorStateList r3 = c2.e(r10, R.attr.colorSwitchThumbNormal);
            if (r3 != null) goto L5;
        L7:
            r1[0] = c2.b;
            r0[0] = c2.b(r10, R.attr.colorSwitchThumbNormal);
            r1[1] = c2.f;
            r0[1] = c2.c(r10, R.attr.colorControlActivated);
            r1[2] = c2.i;
            r0[2] = c2.c(r10, R.attr.colorSwitchThumbNormal);
        L9:
            return new ColorStateList(r1, r0);
        L5:
            if (r3.isStateful() == false) goto L7;
            int[] r2 = c2.b;
            r1[0] = r2;
            r0[0] = r3.getColorForState(r2, 0);
            r1[1] = c2.f;
            r0[1] = c2.c(r10, R.attr.colorControlActivated);
            r1[2] = c2.i;
            r0[2] = r3.getDefaultColor();
            goto L9
        }

        private LayerDrawable l(@NonNull x1 r5, @NonNull Context r6, @DimenRes int r7) {
            int r8 = r6.getResources().getDimensionPixelSize(r7);
            Drawable r0 = r5.j(r6, R.drawable.abc_star_black_48dp);
            Drawable r9 = r5.j(r6, R.drawable.abc_star_half_black_48dp);
            if ((r0 instanceof BitmapDrawable) == true) goto L5;
        L9:
            Bitmap r10 = Bitmap.createBitmap(r8, r8, Bitmap.Config.ARGB_8888);
            Canvas r2 = new Canvas(r10);
            r0.setBounds(0, 0, r8, r8);
            r0.draw(r2);
            BitmapDrawable r1 = new BitmapDrawable(r10);
            BitmapDrawable r11 = new BitmapDrawable(r10);
        L10:
            r11.setTileModeX(Shader.TileMode.REPEAT);
            if ((r9 instanceof BitmapDrawable) == true) goto L13;
        L17:
            Bitmap r3 = Bitmap.createBitmap(r8, r8, Bitmap.Config.ARGB_8888);
            Canvas r4 = new Canvas(r3);
            r9.setBounds(0, 0, r8, r8);
            r9.draw(r4);
            BitmapDrawable r12 = new BitmapDrawable(r3);
        L18:
            LayerDrawable r13 = new LayerDrawable(new Drawable[]{r1, r12, r11});
            r13.setId(0, android.R.id.background);
            r13.setId(1, android.R.id.secondaryProgress);
            r13.setId(2, android.R.id.progress);
            return r13;
        L13:
            if (r9.getIntrinsicWidth() != r8) goto L17;
            if (r9.getIntrinsicHeight() != r8) goto L17;
            r12 = (BitmapDrawable) r9;
            goto L18
        L5:
            if (r0.getIntrinsicWidth() != r8) goto L9;
            if (r0.getIntrinsicHeight() != r8) goto L9;
            r1 = (BitmapDrawable) r0;
            r11 = new BitmapDrawable(r1.getBitmap());
            goto L10
        }

        private void m(Drawable r2, int r3, PorterDuff.Mode r4) {
            if (k1.a(r2) == false) goto L5;
            r2 = r2.mutate();
        L5:
            if (r4 != null) goto L7;
            r4 = g.a();
        L7:
            r2.setColorFilter(g.e(r3, r4));
        }

        @Override // androidx.appcompat.widget.x1.f
        public Drawable a(@NonNull x1 r4, @NonNull Context r5, int r6) {
            if (r6 != R.drawable.abc_cab_background_top_material) goto L7;
            return new LayerDrawable(new Drawable[]{r4.j(r5, R.drawable.abc_cab_background_internal_bg), r4.j(r5, R.drawable.abc_cab_background_top_mtrl_alpha)});
        L7:
            if (r6 != R.drawable.abc_ratingbar_material) goto L12;
            int r7 = R.dimen.abc_star_big;
        L10:
            return l(r4, r5, r7);
        L12:
            if (r6 != R.drawable.abc_ratingbar_indicator_material) goto L15;
            r7 = R.dimen.abc_star_medium;
            goto L10
        L15:
            if (r6 != R.drawable.abc_ratingbar_small_material) goto L17;
            r7 = R.dimen.abc_star_small;
            goto L10
        L17:
            return null;
        }

        @Override // androidx.appcompat.widget.x1.f
        public ColorStateList b(@NonNull Context r2, int r3) {
            if (r3 != R.drawable.abc_edit_text_material) goto L7;
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_edittext);
        L7:
            if (r3 != R.drawable.abc_switch_track_mtrl_alpha) goto L11;
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_switch_track);
        L11:
            if (r3 != R.drawable.abc_switch_thumb_material) goto L15;
            return k(r2);
        L15:
            if (r3 != R.drawable.abc_btn_default_mtrl_shape) goto L19;
            return j(r2);
        L19:
            if (r3 != R.drawable.abc_btn_borderless_material) goto L23;
            return g(r2);
        L23:
            if (r3 != R.drawable.abc_btn_colored_material) goto L27;
            return i(r2);
        L27:
            if (r3 == R.drawable.abc_spinner_mtrl_am_alpha) goto L50;
            if (r3 == R.drawable.abc_spinner_textfield_background_material) goto L50;
            if (f(this.b, r3) == false) goto L36;
            return c2.e(r2, R.attr.colorControlNormal);
        L36:
            if (f(this.e, r3) == false) goto L40;
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_default);
        L40:
            if (f(this.f, r3) == false) goto L44;
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_btn_checkable);
        L44:
            if (r3 == R.drawable.abc_seekbar_thumb_material) goto L46;
            return null;
        L46:
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_seek_thumb);
        L50:
            return androidx.appcompat.content.res.a.a(r2, R.color.abc_tint_spinner);
        }

        @Override // androidx.appcompat.widget.x1.f
        public PorterDuff.Mode c(int r2) {
            if (r2 == R.drawable.abc_switch_thumb_material) goto L7;
            return null;
        L7:
            return PorterDuff.Mode.MULTIPLY;
        }

        @Override // androidx.appcompat.widget.x1.f
        public boolean d(@NonNull Context r8, int r9, @NonNull Drawable r10) {
            if (r9 != R.drawable.abc_seekbar_track_material) goto L8;
            LayerDrawable r11 = (LayerDrawable) r10;
            m(r11.findDrawableByLayerId(android.R.id.background), c2.c(r8, R.attr.colorControlNormal), g.a());
            Drawable r12 = r11.findDrawableByLayerId(android.R.id.secondaryProgress);
            int r2 = c2.c(r8, R.attr.colorControlNormal);
        L5:
            m(r12, r2, g.a());
            m(r11.findDrawableByLayerId(android.R.id.progress), c2.c(r8, R.attr.colorControlActivated), g.a());
            return true;
        L8:
            if (r9 != R.drawable.abc_ratingbar_material) goto L10;
        L16:
            r11 = (LayerDrawable) r10;
            m(r11.findDrawableByLayerId(android.R.id.background), c2.b(r8, R.attr.colorControlNormal), g.a());
            r12 = r11.findDrawableByLayerId(android.R.id.secondaryProgress);
            r2 = c2.c(r8, R.attr.colorControlActivated);
            goto L5
        L10:
            if (r9 == R.drawable.abc_ratingbar_indicator_material) goto L16;
            if (r9 == R.drawable.abc_ratingbar_small_material) goto L16;
            return false;
        }

        @Override // androidx.appcompat.widget.x1.f
        public boolean e(@NonNull Context r7, int r8, @NonNull Drawable r9) {
            PorterDuff.Mode r0 = g.a();
            boolean r1 = f(this.a, r8);
            int r2 = android.R.attr.colorBackground;
            if (r1 == false) goto L8;
            r2 = R.attr.colorControlNormal;
        L5:
            int r10 = -1;
        L6:
            boolean r3 = true;
        L20:
            if (r3 == true) goto L22;
            return false;
        L22:
            if (k1.a(r9) == false) goto L24;
            r9 = r9.mutate();
        L24:
            r9.setColorFilter(g.e(c2.c(r7, r2), r0));
            if (r10 == (-1)) goto L27;
            r9.setAlpha(r10);
        L27:
            return true;
        L8:
            if (f(this.c, r8) == false) goto L11;
            r2 = R.attr.colorControlActivated;
            goto L5
        L11:
            if (f(this.d, r8) == false) goto L14;
            r0 = PorterDuff.Mode.MULTIPLY;
            goto L5
        L14:
            if (r8 != R.drawable.abc_list_divider_mtrl_alpha) goto L17;
            r2 = android.R.attr.colorForeground;
            r10 = Math.round(40.8f);
            goto L6
        L17:
            if (r8 == R.drawable.abc_dialog_material_background) goto L5;
            r10 = -1;
            r3 = false;
            r2 = 0;
            goto L20
        }
    }

    static {
        b = PorterDuff.Mode.SRC_IN;
    }

    public g() {
    }

    static /* synthetic */ PorterDuff.Mode a() {
        return b;
    }

    public static synchronized g b() {
        monitor-enter(g.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        h();     // Catch: Throwable -> L10
    L7:
        g r1 = c;     // Catch: Throwable -> L10
        monitor-exit(g.class);
        return r1;
    }

    public static synchronized PorterDuffColorFilter e(int r1, PorterDuff.Mode r2) {
        monitor-enter(g.class);
        PorterDuffColorFilter r3 = x1.l(r1, r2);     // Catch: Throwable -> L7
        monitor-exit(g.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void h() {
        monitor-enter(g.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        g r1 = new g();     // Catch: Throwable -> L9
        c = r1;     // Catch: Throwable -> L9
        r1.a = x1.h();     // Catch: Throwable -> L9
        c.a.u(new a());     // Catch: Throwable -> L9
    L7:
        monitor-exit(g.class);
    }

    static void i(Drawable r0, f2 r1, int[] r2) {
        x1.w(r0, r1, r2);
    }

    public synchronized Drawable c(@NonNull Context r2, @DrawableRes int r3) {
        monitor-enter(this);
        Drawable r4 = this.a.j(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized Drawable d(@NonNull Context r2, @DrawableRes int r3, boolean r4) {
        monitor-enter(this);
        Drawable r5 = this.a.k(r2, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized ColorStateList f(@NonNull Context r2, @DrawableRes int r3) {
        monitor-enter(this);
        ColorStateList r4 = this.a.m(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void g(@NonNull Context r2) {
        monitor-enter(this);
        this.a.s(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
