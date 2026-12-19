package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final b a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.NEW_COMER_MSG_CONFIG);
            if ((r0 instanceof e8) == false) goto L5;
            e8 r1 = (e8) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return r1.a();
        L5:
            r1 = null;
            goto L6
        }

        @NotNull
        public final String b() {
            b r0 = a();
            if (r0 == null) goto L8;
            List<String> r1 = r0.a();
            if (r1 == null) goto L8;
            String r2 = (String) kotlin.collections.r.C0(r1, Random.Default);
            if (r2 == null) goto L8;
            return r2;
        L8:
            return "";
        }
    }

    public static final class b {

        @SerializedName("welcomeMsgList")
        @NotNull
        private List<String> a;

        public b() {
            this.a = new ArrayList();
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }
    }

    static {
        b = new a(null);
    }

    public e8() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.NEW_COMER_MSG_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (b) com.yy.base.utils.json.a.j(r4, b.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("NewComerConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
