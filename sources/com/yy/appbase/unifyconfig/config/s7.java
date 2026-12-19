package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s7 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final List<String> c = null;

    @Nullable
    private t7 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<String> a() {
            return s7.a();
        }
    }

    static {
        b = new a(null);
        c = kotlin.collections.r.r(new String[]{"Redmi 6A", "Redmi 6", "vivo 1802", "vivo 1803", "vivo 1812", "vivo 1814", "vivo 1820", "vivo 1908", "vivo 1904", "OPPO CPH1923", "LAVA Z81"});
    }

    public s7() {
    }

    public static final /* synthetic */ List a() {
        return c;
    }

    @Nullable
    public final t7 b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.MULTIVIDEO_ENABLE_BUFFER_DEVICES_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (t7) com.yy.base.utils.json.a.j(r5, t7.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("MultiVideoEnableBufferDevicesConfig", "MultiVideoEnableBufferDevicesConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("MultiVideoEnableBufferDevicesConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
