package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private q1 a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            if (ad.b.a() == true) goto L5;
            return true;
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_OF_CRASH_DEVICES_CONFIG);
            if ((r0 instanceof p1) == false) goto L25;
            p1 r1 = (p1) r0;
            q1 r2 = r1.a();
            if (r2 != null) goto L10;
        L12:
            boolean r3 = false;
        L13:
            if (r3 == false) goto L15;
            return false;
        L15:
            q1 r4 = r1.a();
            if (r4 == null) goto L25;
            List<String> r5 = r4.a();
            if (r5 == null) goto L25;
            Iterator<T> r6 = r5.iterator();
        L21:
            if (r6.hasNext() == false) goto L25;
            String r7 = ((String) r6.next()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");
            String r8 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(r8, "MODEL");
            String r9 = r8.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase()");
            if (r7.equals(r9) == false) goto L21;
            return true;
        L10:
            if (r2.b() == true) goto L12;
            r3 = true;
        L25:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public p1() {
    }

    @Nullable
    public final q1 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_OF_CRASH_DEVICES_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (q1) com.yy.base.utils.json.a.j(r5, q1.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ChannelOfCrashDevicesConfig", "ChannelOfCrashDevicesConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelOfCrashDevicesConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
