package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import com.live.party.R;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Context a;

    @NotNull
    private final SharedPreferences b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new c(r2);
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        SharedPreferences r3 = ContextKt.O(r2);
        Intrinsics.e(r3);
        this.b = r3;
    }

    private final String c() {
        if (this.b.contains("internal_storage_path") == false) goto L6;
        return "";
    L6:
        return Context_storageKt.g(this.a);
    }

    private final String d() {
        if (this.b.contains("sd_card_path_2") == false) goto L6;
        return "";
    L6:
        return Context_storageKt.j(this.a);
    }

    public final boolean A() {
        return this.b.getBoolean("password_protection", false);
    }

    public final boolean B() {
        return this.b.getBoolean("is_using_modified_app_icon", false);
    }

    public final void C(boolean r3) {
        this.b.edit().putBoolean("last_conflict_apply_to_all", r3).apply();
    }

    public final void D(int r3) {
        this.b.edit().putInt("last_conflict_resolution", r3).apply();
    }

    public final void E(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "OTGPartition");
        this.b.edit().putString("otg_partition_2", r3).apply();
    }

    public final void F(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "OTGPath");
        this.b.edit().putString("otg_real_path_2", r3).apply();
    }

    public final void G(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "OTGTreeUri");
        this.b.edit().putString("otg_tree_uri_2", r3).apply();
    }

    public final void H(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sdCardPath");
        this.b.edit().putString("sd_card_path_2", r3).apply();
    }

    public final void I(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "uri");
        this.b.edit().putString("tree_uri_2", r3).apply();
    }

    public final int a() {
        return this.b.getInt("app_icon_color", this.a.getResources().getColor(R.color.color_primary));
    }

    public final int b() {
        return this.b.getInt("background_color", this.a.getResources().getColor(R.color.default_background_color));
    }

    public final boolean e() {
        return this.b.getBoolean("enable_pull_to_refresh", true);
    }

    public final int f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "path");
        return this.b.getInt("protected_folder_type_" + r4, -1);
    }

    @NotNull
    public final String g() {
        String r0 = this.b.getString("internal_storage_path", c());
        Intrinsics.e(r0);
        return r0;
    }

    public final boolean h() {
        return this.b.getBoolean("keep_last_modified", true);
    }

    public final boolean i() {
        return this.b.getBoolean("last_conflict_apply_to_all", true);
    }

    public final int j() {
        return this.b.getInt("last_conflict_resolution", 1);
    }

    public final int k() {
        return this.b.getInt("navigation_bar_color", -1);
    }

    @NotNull
    public final String l() {
        String r0 = this.b.getString("otg_partition_2", "");
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public final String m() {
        String r0 = this.b.getString("otg_real_path_2", "");
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public final String n() {
        String r0 = this.b.getString("otg_tree_uri_2", "");
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    protected final SharedPreferences o() {
        return this.b;
    }

    public final int p() {
        return this.b.getInt("primary_color_2", this.a.getResources().getColor(R.color.color_primary));
    }

    public final boolean q() {
        return this.b.getBoolean("scroll_horizontally", false);
    }

    @NotNull
    public final String r() {
        String r0 = this.b.getString("sd_card_path_2", d());
        Intrinsics.e(r0);
        return r0;
    }

    public final boolean s() {
        return this.b.getBoolean("show_info_bubble", true);
    }

    public final boolean t() {
        return this.b.getBoolean("skip_delete_confirmation", false);
    }

    public final int u() {
        return this.b.getInt("sort_order", this.a.getResources().getInteger(R.integer.default_sorting));
    }

    public final int v() {
        return this.b.getInt("text_color", this.a.getResources().getColor(R.color.default_text_color));
    }

    @NotNull
    public final String w() {
        String r0 = this.b.getString("tree_uri_2", "");
        Intrinsics.e(r0);
        return r0;
    }

    public final boolean x() {
        return this.b.getBoolean("use_english", false);
    }

    public final boolean y() {
        return this.b.getBoolean("delete_password_protection", false);
    }

    public final boolean z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        if (f(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }
}
