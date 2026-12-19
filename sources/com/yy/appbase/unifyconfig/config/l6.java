package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final List<String> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("random_sub_text")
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

    public l6() {
        this.a = new ArrayList();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_RECOM_CHANNEL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        this.a.clear();
        com.yy.base.logger.m.l("ImRecomChannelConfig", "parseConfig config:" + r4, new Object[0]);
        if (com.yy.base.utils.p1.G(r4) == false) goto L10;
        b r5 = (b) com.yy.base.utils.json.a.j(r4, b.class);
        if (r5 != null) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.f(r5.a()) == true) goto L12;
        this.a.addAll(r5.a());
        return;
    L12:
        return;
    }
}
