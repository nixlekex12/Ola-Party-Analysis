package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private o1 a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_NO_CUSTOM_CAMERA_CPU_CONFIG);
            if ((r0 instanceof n1) == false) goto L15;
            o1 r1 = ((n1) r0).a();
            if (r1 == null) goto L20;
            List<String> r2 = r1.a();
            if (r2 == null) goto L21;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L22;
            String r4 = (String) r3.next();
            Locale r5 = Locale.ROOT;
            String r6 = r4.toLowerCase(r5);
            Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String r7 = com.yy.base.utils.u.g();
            Intrinsics.checkNotNullExpressionValue(r7, "getCpuRealName()");
            String r8 = r7.toLowerCase(r5);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.c(r6, r8) == false) goto L10;
            return true;
        L22:
            return false;
        L21:
            return false;
        L20:
            return false;
        L15:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public n1() {
    }

    @Nullable
    public final o1 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_NO_CUSTOM_CAMERA_CPU_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (o1) com.yy.base.utils.json.a.j(r5, o1.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ChannelNoCustomCameraCpuConfig", "ChannelNoCustomCameraCpuConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelNoCustomCameraCpuConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
