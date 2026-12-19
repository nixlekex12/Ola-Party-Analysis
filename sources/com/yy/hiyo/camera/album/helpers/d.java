package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d extends c {

    @NotNull
    public static final a e = null;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new d(r2);
        }
    }

    public static final class b extends com.google.gson.reflect.a<List<? extends com.yy.hiyo.camera.album.models.a>> {
        b() {
        }
    }

    static {
        e = new a(null);
    }

    public d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        if (o0() == false) goto L5;
    L8:
        boolean r3 = true;
    L9:
        this.d = r3;
        return;
    L5:
        if (B0() == true) goto L8;
        r3 = false;
        goto L9
    }

    private final HashSet<String> V() {
        return s0.e(new String[]{g(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/Screenshots"});
    }

    public final boolean A0() {
        return o().getBoolean("temp_skip_delete_confirmation", false);
    }

    public final boolean B0() {
        return o().getBoolean("temporarily_show_hidden", false);
    }

    public final boolean C0() {
        return o().getBoolean("use_recycle_bin", true);
    }

    public final int D0() {
        return o().getInt("visible_bottom_actions", 16384);
    }

    public final boolean E0() {
        return o().getBoolean("is_third_party_intent", false);
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.camera.album.models.a> F0() {
        Type r0 = new b().getType();
        ArrayList<com.yy.hiyo.camera.album.models.a> r1 = (ArrayList) new com.google.gson.e().m(K(), r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return new ArrayList(1);
    }

    public final void G0(@NotNull Set<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "includedFolders");
        o().edit().remove("included_folders").putStringSet("included_folders", r3).apply();
    }

    public final void H0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "lastFilepickerPath");
        o().edit().putString("last_filepicker_path", r3).apply();
    }

    public final void I0(boolean r3) {
        o().edit().putBoolean("loop_slideshow", r3).apply();
    }

    public final void J(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "path");
        HashSet r0 = new HashSet(g0());
        r0.add(r3);
        G0(r0);
    }

    public final void J0(int r3) {
        o().edit().putInt("slideshow_animation", r3).apply();
    }

    @NotNull
    public final String K() {
        String r0 = o().getString("album_covers", "");
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L13;
        String r2 = o().getString("album_covers", "");
        Intrinsics.e(r2);
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            prefs.getS…M_COVERS, \"\")!!\n        }");
        return r2;
    L13:
        return "";
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final void K0(boolean r3) {
        o().edit().putBoolean("slideshow_include_gifs", r3).apply();
    }

    public final boolean L() {
        return o().getBoolean("allow_down_gesture", true);
    }

    public final void L0(boolean r3) {
        o().edit().putBoolean("slideshow_include_videos", r3).apply();
    }

    public final boolean M() {
        return o().getBoolean("allow_instant_change", false);
    }

    public final void M0(int r3) {
        o().edit().putInt("slideshow_interval", r3).apply();
    }

    public final boolean N() {
        return o().getBoolean("allow_one_to_one_zoom", false);
    }

    public final void N0(boolean r3) {
        o().edit().putBoolean("slideshow_move_backwards", r3).apply();
    }

    public final boolean O() {
        return o().getBoolean("allow_photo_gestures", false);
    }

    public final void O0(boolean r3) {
        o().edit().putBoolean("slideshow_random_order", r3).apply();
    }

    public final boolean P() {
        return o().getBoolean("allow_rotating_with_gestures", true);
    }

    public final void P0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "tempFolderPath");
        o().edit().putString("temp_folder_path", r3).apply();
    }

    public final boolean Q() {
        return o().getBoolean("allow_zooming_images", true);
    }

    public final void Q0(boolean r3) {
        o().edit().putBoolean("temp_skip_delete_confirmation", r3).apply();
    }

    public final boolean R() {
        return o().getBoolean("dark_background", false);
    }

    public final void R0(boolean r3) {
        o().edit().putBoolean("temporarily_show_hidden", r3).apply();
    }

    public final boolean S() {
        return o().getBoolean("bottom_actions", true);
    }

    public final void S0(boolean r3) {
        o().edit().putBoolean("is_third_party_intent", r3).apply();
    }

    public final boolean T() {
        return o().getBoolean("delete_empty_folders", false);
    }

    public final int U() {
        return o().getInt("directory_sort_order", 1026);
    }

    @NotNull
    public final Set<String> W() {
        Set<String> r0 = o().getStringSet("ever_shown_folders", V());
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        return r0;
    }

    @NotNull
    public final Set<String> X() {
        Set<String> r0 = o().getStringSet("excluded_folders", new HashSet());
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        return e0.e(r0);
    }

    public final int Y() {
        return o().getInt("extended_details", 152);
    }

    public final int Z() {
        return o().getInt("file_loading_priority", 1);
    }

    public final int a0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "path");
        SharedPreferences r0 = o();
        StringBuilder r1 = new StringBuilder();
        r1.append("sort_folder_");
        String r5 = r4.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase()");
        r1.append(r5);
        return r0.getInt(r1.toString(), u());
    }

    public final int b0() {
        return o().getInt("filter_media", 31);
    }

    public final int c0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "path");
        SharedPreferences r0 = o();
        StringBuilder r1 = new StringBuilder();
        r1.append("group_folder_");
        String r2 = r5.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase()");
        r1.append(r2);
        int r3 = r0.getInt(r1.toString(), d0());
        if (Intrinsics.c(r5, "show_all") == false) goto L5;
        return r3;
    L5:
        if ((r3 & 32) != 0) goto L7;
        return r3;
    L7:
        return r3 - 33;
    }

    public final int d0() {
        return o().getInt("group_by", 1);
    }

    public final boolean e0() {
        return o().getBoolean("hide_extended_details", false);
    }

    public final boolean f0() {
        return o().getBoolean("hide_system_ui", false);
    }

    @NotNull
    public final Set<String> g0() {
        Set<String> r0 = o().getStringSet("included_folders", new HashSet());
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        return e0.e(r0);
    }

    public final boolean h0() {
        return o().getBoolean("loop_slideshow", false);
    }

    public final boolean i0() {
        return o().getBoolean("max_brightness", false);
    }

    public final boolean j0() {
        return o().getBoolean("open_videos_on_separate_screen", false);
    }

    public final int k0() {
        return o().getInt("screen_rotation", 0);
    }

    public final boolean l0() {
        return this.d;
    }

    public final boolean m0() {
        return o().getBoolean("show_all", false);
    }

    public final boolean n0() {
        return o().getBoolean("show_extended_details", false);
    }

    public final boolean o0() {
        return o().getBoolean("show_hidden_media", false);
    }

    public final boolean p0() {
        return o().getBoolean("show_highest_quality", false);
    }

    public final boolean q0() {
        return o().getBoolean("show_notch", true);
    }

    public final boolean r0() {
        return o().getBoolean("show_recycle_bin_at_folders", true);
    }

    public final boolean s0() {
        return o().getBoolean("show_thumbnail_video_duration", false);
    }

    public final int t0() {
        return o().getInt("slideshow_animation", 1);
    }

    public final boolean u0() {
        return o().getBoolean("slideshow_include_gifs", false);
    }

    public final boolean v0() {
        return o().getBoolean("slideshow_include_videos", false);
    }

    public final int w0() {
        return o().getInt("slideshow_interval", 5);
    }

    public final boolean x0() {
        return o().getBoolean("slideshow_move_backwards", false);
    }

    public final boolean y0() {
        return o().getBoolean("slideshow_random_order", false);
    }

    @NotNull
    public final String z0() {
        String r0 = o().getString("temp_folder_path", "");
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L13;
        String r2 = o().getString("temp_folder_path", "");
        Intrinsics.e(r2);
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            prefs.getS…DER_PATH, \"\")!!\n        }");
        return r2;
    L13:
        return "";
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }
}
