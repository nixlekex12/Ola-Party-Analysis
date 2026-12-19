package com.facebook.appevents.codeless.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class PathComponent {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;
    private final int b;
    private final int c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final int h;

    @Metadata
    public static final enum MatchBitmaskType extends Enum<MatchBitmaskType> {
        private static final /* synthetic */ MatchBitmaskType[] $VALUES = null;
        public static final MatchBitmaskType DESCRIPTION = null;
        public static final MatchBitmaskType HINT = null;
        public static final MatchBitmaskType ID = null;
        public static final MatchBitmaskType TAG = null;
        public static final MatchBitmaskType TEXT = null;
        private final int value;

        private static final /* synthetic */ MatchBitmaskType[] $values() {
            return new MatchBitmaskType[]{ID, TEXT, TAG, DESCRIPTION, HINT};
        }

        static {
            ID = new MatchBitmaskType("ID", 0, 1);
            TEXT = new MatchBitmaskType("TEXT", 1, 2);
            TAG = new MatchBitmaskType("TAG", 2, 4);
            DESCRIPTION = new MatchBitmaskType("DESCRIPTION", 3, 8);
            HINT = new MatchBitmaskType("HINT", 4, 16);
            $VALUES = $values();
        }

        private MatchBitmaskType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static MatchBitmaskType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (MatchBitmaskType) Enum.valueOf(MatchBitmaskType.class, r1);
        }

        public static MatchBitmaskType[] values() {
            MatchBitmaskType[] r0 = $VALUES;
            return (MatchBitmaskType[]) Arrays.copyOf(r0, r0.length);
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public PathComponent(@NotNull JSONObject r3) {
        Intrinsics.checkNotNullParameter(r3, "component");
        String r0 = r3.getString("class_name");
        Intrinsics.checkNotNullExpressionValue(r0, "component.getString(PATH_CLASS_NAME_KEY)");
        this.a = r0;
        this.b = r3.optInt("index", -1);
        this.c = r3.optInt("id");
        String r1 = r3.optString("text");
        Intrinsics.checkNotNullExpressionValue(r1, "component.optString(PATH_TEXT_KEY)");
        this.d = r1;
        String r2 = r3.optString(RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullExpressionValue(r2, "component.optString(PATH_TAG_KEY)");
        this.e = r2;
        String r4 = r3.optString("description");
        Intrinsics.checkNotNullExpressionValue(r4, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f = r4;
        String r5 = r3.optString("hint");
        Intrinsics.checkNotNullExpressionValue(r5, "component.optString(PATH_HINT_KEY)");
        this.g = r5;
        this.h = r3.optInt("match_bitmask");
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.g;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final int f() {
        return this.h;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.d;
    }
}
