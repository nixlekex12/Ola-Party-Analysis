package com.facebook.appevents.codeless.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0316a e = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final List<PathComponent> c;

    @NotNull
    private final String d;

    /* JADX INFO: renamed from: com.facebook.appevents.codeless.internal.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0316a {
        private C0316a() {
        }

        public /* synthetic */ C0316a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C0316a(null);
    }

    public a(@NotNull JSONObject r7) {
        Intrinsics.checkNotNullParameter(r7, "component");
        String r0 = r7.getString("name");
        Intrinsics.checkNotNullExpressionValue(r0, "component.getString(PARAMETER_NAME_KEY)");
        this.a = r0;
        String r1 = r7.optString("value");
        Intrinsics.checkNotNullExpressionValue(r1, "component.optString(PARAMETER_VALUE_KEY)");
        this.b = r1;
        String r2 = r7.optString("path_type", "absolute");
        Intrinsics.checkNotNullExpressionValue(r2, "component.optString(Constants.EVENT_MAPPING_PATH_TYPE_KEY, Constants.PATH_TYPE_ABSOLUTE)");
        this.d = r2;
        ArrayList r3 = new ArrayList();
        JSONArray r8 = r7.optJSONArray("path");
        if (r8 == null) goto L10;
        int r4 = 0;
        int r5 = r8.length();
        if (r5 <= 0) goto L10;
    L6:
        int r6 = r4 + 1;
        JSONObject r9 = r8.getJSONObject(r4);
        Intrinsics.checkNotNullExpressionValue(r9, "jsonPathArray.getJSONObject(i)");
        r3.add(new PathComponent(r9));
        if (r6 >= r5) goto L10;
        r4 = r6;
    L10:
        this.c = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final List<PathComponent> b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.b;
    }
}
