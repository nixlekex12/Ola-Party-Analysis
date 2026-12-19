package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class p9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final c b = null;

    @Nullable
    private b a;

    public static final class a {

        @SerializedName("devices")
        @Nullable
        private List<d> a;

        @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE)
        private final int b;

        @Nullable
        public final List<d> a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    public static final class b {

        @SerializedName("liveBlackData")
        @Nullable
        private a a;

        @SerializedName("videoBlackData")
        @Nullable
        private a b;

        public b() {
        }

        @Nullable
        public final a a() {
            return this.a;
        }

        @Nullable
        public final a b() {
            return this.b;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class d {

        @SerializedName("version")
        private final int a;

        @SerializedName("brand")
        @NotNull
        private final String b;

        @SerializedName("model")
        @NotNull
        private final String c;

        @SerializedName("device")
        @NotNull
        private final String d;

        public d() {
            this.b = "";
            this.c = "";
            this.d = "";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        public final int d() {
            return this.a;
        }
    }

    static {
        b = new c(null);
    }

    public p9() {
    }

    private final boolean a(List<d> r7) {
        if (r7 == null) goto L19;
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L19;
        d r1 = (d) r8.next();
        if (r1.d() != Build.VERSION.SDK_INT) goto L6;
        if (com.yy.base.utils.p1.n(Build.BRAND, r1.a()) == false) goto L6;
        String r2 = Build.MODEL;
        if (r2 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r2, "MODEL");
        if (kotlin.text.h.U(r2, r1.c(), false, 2, null) != true) goto L16;
        boolean r3 = true;
    L17:
        if (r3 == false) goto L6;
        return true;
    L16:
        r3 = false;
    L19:
        return false;
    }

    public final boolean b(boolean r4) {
        b r1 = this.a;     // Catch: Exception -> L15
        if (r1 == null) goto L17;
        if (r4 == false) goto L7;
        a r5 = r1.b();     // Catch: Exception -> L15
    L8:
        if (r5 == null) goto L17;
        if (com.yy.base.g.a() < r5.b()) goto L13;
        if (a(r5.a()) == false) goto L17;
        return true;
    L13:
        return true;
    L7:
        r5 = r1.a();     // Catch: Exception -> L15
    L17:
        return false;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("RadioListGuideBlackDevicesConfig", "isBlackDevice error : " + e, new Object[0]);
        goto L17
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RADIO_GUIDE_BLACK_DEVICES_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("RadioListGuideBlackDevicesConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (b) com.yy.base.utils.json.a.j(r5, b.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("RadioListGuideBlackDevicesConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
