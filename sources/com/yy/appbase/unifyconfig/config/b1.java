package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @Nullable
    private b a;

    @NotNull
    private final String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("disable")
        private boolean a;

        @SerializedName("black_devices")
        @Nullable
        private List<String> b;

        @SerializedName("auto_check_crash")
        private int c;

        @SerializedName("low_phone_use_video")
        private boolean d;

        @SerializedName("use_surface_view")
        private boolean e;

        @SerializedName("enable_sampler_filter")
        private boolean f;

        @SerializedName("gpu_sample_filter_config")
        @Nullable
        private final List<c> g;

        public b() {
            this.e = true;
        }

        public final int a() {
            return this.c;
        }

        @Nullable
        public final List<String> b() {
            return this.b;
        }

        public final boolean c() {
            return this.a;
        }

        @Nullable
        public final List<c> d() {
            return this.g;
        }

        public final boolean e() {
            return this.d;
        }

        public final boolean f() {
            return this.e;
        }
    }

    public static final class c {

        @SerializedName("brand")
        @Nullable
        private String a;

        @SerializedName("level_1")
        private int b;

        @SerializedName("level_2")
        private int c;

        @SerializedName("pass")
        private int d;

        public c() {
            this.b = -1;
            this.c = -1;
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }
    }

    static {
        c = new a(null);
    }

    public b1() {
        this.b = Build.MANUFACTURER + '_' + Build.MODEL;
    }

    @Nullable
    public final List<c> a() {
        b r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    public final boolean b() {
        b r0 = this.a;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.f();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_ALPHA_VIDEO_CONFIG;
    }

    public final boolean isEnable() {
        b r0 = this.a;
        if (r0 != null) goto L5;
        boolean r5 = true;
    L30:
        com.yy.base.logger.m.l("ChannelAlphaVideoConfig", "isEnable %b", new Object[]{Boolean.valueOf(r5)});
        return r5;
    L5:
        if (r0.c() == false) goto L8;
    L6:
        r5 = false;
    L23:
        if (r5 == false) goto L30;
        if (r0.a() <= 0) goto L30;
        if (com.yy.base.utils.d1.k("key_alpha_video_crash_count") < r0.a()) goto L30;
        com.yy.base.logger.m.l("ChannelAlphaVideoConfig", "crash count %d, autoCheckCrash: %d", new Object[]{Integer.valueOf(r0.a())});
        r5 = false;
        goto L30
    L8:
        if (r0.e() == true) goto L13;
        if (com.yy.base.g.a() != 1) goto L13;
        com.yy.base.logger.m.l("ChannelAlphaVideoConfig", "low phone : %d", new Object[]{Boolean.valueOf(r0.e())});
    L13:
        if (r0.b() == null) goto L22;
        List<String> r4 = r0.b();
        if (r4 == null) goto L22;
        Iterator<T> r6 = r4.iterator();
        r5 = true;
    L18:
        if (r6.hasNext() == false) goto L23;
        if (com.yy.base.utils.p1.n((String) r6.next(), this.b) == false) goto L18;
        r5 = false;
    L22:
        r5 = true;
        goto L23
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (b) com.yy.base.utils.json.a.j(r2, b.class);
    }
}
