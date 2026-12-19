package com.yy.appbase.unifyconfig.config.data;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private b a;

    @NotNull
    private final List<String> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("refresh_interval_time")
        private int a;

        @SerializedName("game_list")
        @NotNull
        private String b;

        public b() {
            this.a = 60;
            this.b = "";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    static {
        c = new a(null);
    }

    public e() {
        this.a = new b();
        this.b = new ArrayList();
    }

    @NotNull
    public final b a() {
        return this.a;
    }

    @NotNull
    public final List<String> b() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PARTY_GAME_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r9) {
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L24;
        Object r3 = com.yy.base.utils.json.a.j(r9, b.class);     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r3, "parseJsonObject(configs,…artyGameData::class.java)");     // Catch: Exception -> L17
        this.a = (b) r3;     // Catch: Exception -> L17
        m.l("PartyGameConfig", "config = " + r9, new Object[0]);     // Catch: Exception -> L17
        if (r.e(this.a.a()) == true) goto L25;
        this.b.clear();     // Catch: Exception -> L17
        Iterator r10 = h.J0(this.a.a(), new String[]{","}, false, 0, 6, null).iterator();     // Catch: Exception -> L17
    L14:
        if (r10.hasNext() == false) goto L26;
        this.b.add((String) r10.next());     // Catch: Exception -> L17
        goto L14
    L26:
        return;
    L25:
        return;
    L17:
        e = move-exception;
        m.d("PartyGameConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L24:
        return;
    L5:
        if (h.C(r9) == true) goto L8;
        r2 = false;
        goto L9
    }
}
