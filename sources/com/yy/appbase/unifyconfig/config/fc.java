package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class fc {

    @SerializedName("logErrorBg")
    private boolean a;

    @SerializedName("team_up_bg_opt_gid")
    @NotNull
    private List<String> b;

    @SerializedName("team_up_bg_opt_in_seat")
    private boolean c;

    @SerializedName("team_up_bg_opt_delay")
    private long d;

    @SerializedName("team_up_bg_opt_local_msg_delay")
    private long e;

    @SerializedName("perf_upload")
    private boolean f;

    @SerializedName("msg_threshold")
    private int g;

    @SerializedName("bg_opt_apply_type")
    private int h;

    @SerializedName("report_perf_delay")
    private long i;

    @SerializedName("report_background_download")
    private boolean j;

    @SerializedName("enable_screen_cap_background_sound")
    private boolean k;

    public fc() {
        this.b = kotlin.collections.r.m();
        this.e = 15000;
        this.g = 500;
        this.k = true;
    }

    public final int a() {
        return this.h;
    }

    public final boolean b() {
        return this.k;
    }

    public final boolean c() {
        return this.a;
    }

    public final int d() {
        return this.g;
    }

    public final boolean e() {
        return this.f;
    }

    public final boolean f() {
        return this.j;
    }

    public final long g() {
        return this.i;
    }

    public final long h() {
        return this.d;
    }

    public final long i() {
        return this.e;
    }

    @NotNull
    public final List<String> j() {
        return this.b;
    }

    public final boolean k() {
        return this.c;
    }
}
