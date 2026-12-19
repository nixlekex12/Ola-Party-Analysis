package com.yy.mobile.framework.revenuesdk.gift.bean;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    public static final a e = null;
    private final int a;
    private final int b;
    private final boolean c;
    private final boolean d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public e(@NotNull JSONObject r4) {
        Intrinsics.checkNotNullParameter(r4, "jsonObject");
        this.a = r4.optInt("propsId", 0);
        this.b = r4.optInt("version", 0);
        this.c = TextUtils.equals(r4.optString("visible", ""), "true");
        this.d = TextUtils.equals(r4.optString("usable", ""), "true");
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }
}
