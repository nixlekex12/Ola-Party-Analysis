package tv.athena.live.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d {
    private static String a;
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            String r0 = Build.VERSION.RELEASE;     // Catch: Exception -> L4
            Intrinsics.d(r0, "Build.VERSION.RELEASE");     // Catch: Exception -> L4
            return r0;
        L4:
            e = move-exception;
            tv.athena.live.utils.a.d(d.a(), "getScreenFbl", e);
            return "-1";
        }

        @NotNull
        public final String b() {
            return Build.MANUFACTURER + "_" + Build.MODEL;
        L4:
            e = move-exception;
            tv.athena.live.utils.a.d(d.a(), "getPhoneInfo", e);
            return "-1";
        }

        @NotNull
        public final String c(@Nullable Context r3) {
            if (r3 == null) goto L11;
            Resources r4 = r3.getResources();     // Catch: Exception -> L5
            Intrinsics.d(r4, "it.resources");     // Catch: Exception -> L5
            DisplayMetrics r5 = r4.getDisplayMetrics();     // Catch: Exception -> L5
            Intrinsics.d(r5, "it.resources.displayMetrics");     // Catch: Exception -> L5
            int r0 = r5.widthPixels;     // Catch: Exception -> L5
            int r6 = r5.heightPixels;     // Catch: Exception -> L5
            StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L5
            r1.append(r0);     // Catch: Exception -> L5
            r1.append('*');     // Catch: Exception -> L5
            r1.append(r6);     // Catch: Exception -> L5
            return r1.toString();
        L5:
            e = move-exception;
            tv.athena.live.utils.a.d(d.a(), "getScreenFbl", e);
            return "-1";
        L11:
            return "-1";
        }
    }

    static {
        b = new a(null);
        String r0 = d.class.getSimpleName();
        Intrinsics.d(r0, "DeviceUtil::class.java.simpleName");
        a = r0;
    }

    public d() {
    }

    public static final /* synthetic */ String a() {
        return a;
    }
}
