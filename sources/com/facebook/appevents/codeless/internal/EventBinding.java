package com.facebook.appevents.codeless.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class EventBinding {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String a;

    @NotNull
    private final MappingMethod b;

    @NotNull
    private final ActionType c;

    @NotNull
    private final String d;

    @NotNull
    private final List<PathComponent> e;

    @NotNull
    private final List<com.facebook.appevents.codeless.internal.a> f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @Metadata
    public static final enum ActionType extends Enum<ActionType> {
        private static final /* synthetic */ ActionType[] $VALUES = null;
        public static final ActionType CLICK = null;
        public static final ActionType SELECTED = null;
        public static final ActionType TEXT_CHANGED = null;

        private static final /* synthetic */ ActionType[] $values() {
            return new ActionType[]{CLICK, SELECTED, TEXT_CHANGED};
        }

        static {
            CLICK = new ActionType("CLICK", 0);
            SELECTED = new ActionType("SELECTED", 1);
            TEXT_CHANGED = new ActionType("TEXT_CHANGED", 2);
            $VALUES = $values();
        }

        private ActionType(String r1, int r2) {
            super(r1, r2);
        }

        public static ActionType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ActionType) Enum.valueOf(ActionType.class, r1);
        }

        public static ActionType[] values() {
            ActionType[] r0 = $VALUES;
            return (ActionType[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final enum MappingMethod extends Enum<MappingMethod> {
        private static final /* synthetic */ MappingMethod[] $VALUES = null;
        public static final MappingMethod INFERENCE = null;
        public static final MappingMethod MANUAL = null;

        private static final /* synthetic */ MappingMethod[] $values() {
            return new MappingMethod[]{MANUAL, INFERENCE};
        }

        static {
            MANUAL = new MappingMethod("MANUAL", 0);
            INFERENCE = new MappingMethod("INFERENCE", 1);
            $VALUES = $values();
        }

        private MappingMethod(String r1, int r2) {
            super(r1, r2);
        }

        public static MappingMethod valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (MappingMethod) Enum.valueOf(MappingMethod.class, r1);
        }

        public static MappingMethod[] values() {
            MappingMethod[] r0 = $VALUES;
            return (MappingMethod[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EventBinding a(@NotNull JSONObject r14) throws JSONException, IllegalArgumentException {
            Intrinsics.checkNotNullParameter(r14, "mapping");
            String r2 = r14.getString("event_name");
            String r0 = r14.getString("method");
            Intrinsics.checkNotNullExpressionValue(r0, "mapping.getString(\"method\")");
            Locale r1 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
            String r3 = r0.toUpperCase(r1);
            Intrinsics.checkNotNullExpressionValue(r3, "(this as java.lang.String).toUpperCase(locale)");
            MappingMethod r4 = MappingMethod.valueOf(r3);
            String r5 = r14.getString("event_type");
            Intrinsics.checkNotNullExpressionValue(r5, "mapping.getString(\"event_type\")");
            Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
            String r6 = r5.toUpperCase(r1);
            Intrinsics.checkNotNullExpressionValue(r6, "(this as java.lang.String).toUpperCase(locale)");
            ActionType r7 = ActionType.valueOf(r6);
            String r8 = r14.getString("app_version");
            JSONArray r9 = r14.getJSONArray("path");
            ArrayList r10 = new ArrayList();
            int r11 = r9.length();
            int r12 = 0;
            if (r11 <= 0) goto L9;
            int r13 = 0;
        L5:
            int r15 = r13 + 1;
            JSONObject r16 = r9.getJSONObject(r13);
            Intrinsics.checkNotNullExpressionValue(r16, "jsonPath");
            r10.add(new PathComponent(r16));
            if (r15 >= r11) goto L9;
            r13 = r15;
        L9:
            String r17 = r14.optString("path_type", "absolute");
            JSONArray r18 = r14.optJSONArray("parameters");
            ArrayList r19 = new ArrayList();
            if (r18 == null) goto L17;
            int r20 = r18.length();
            if (r20 <= 0) goto L17;
        L13:
            int r110 = r12 + 1;
            JSONObject r21 = r18.getJSONObject(r12);
            Intrinsics.checkNotNullExpressionValue(r21, "jsonParameter");
            r19.add(new com.facebook.appevents.codeless.internal.a(r21));
            if (r110 >= r20) goto L17;
            r12 = r110;
        L17:
            String r111 = r14.optString("component_id");
            String r112 = r14.optString("activity_name");
            Intrinsics.checkNotNullExpressionValue(r2, "eventName");
            Intrinsics.checkNotNullExpressionValue(r8, "appVersion");
            Intrinsics.checkNotNullExpressionValue(r111, "componentId");
            Intrinsics.checkNotNullExpressionValue(r17, "pathType");
            Intrinsics.checkNotNullExpressionValue(r112, "activityName");
            return new EventBinding(r2, r4, r7, r8, r10, r19, r111, r17, r112);
        }

        @JvmStatic
        @NotNull
        public final List<EventBinding> b(@Nullable JSONArray r6) {
            ArrayList r0 = new ArrayList();
            if (r6 == null) goto L11;
            int r1 = 0;
            int r2 = r6.length();     // Catch: Throwable -> L12
            if (r2 <= 0) goto L11;
        L7:
            int r3 = r1 + 1;     // Catch: Throwable -> L12
            JSONObject r4 = r6.getJSONObject(r1);     // Catch: Throwable -> L12
            Intrinsics.checkNotNullExpressionValue(r4, "array.getJSONObject(i)");     // Catch: Throwable -> L12
            r0.add(a(r4));     // Catch: Throwable -> L12
            if (r3 >= r2) goto L11;
            r1 = r3;
        L11:
            return r0;
        }
    }

    static {
        j = new a(null);
    }

    public EventBinding(@NotNull String r2, @NotNull MappingMethod r3, @NotNull ActionType r4, @NotNull String r5, @NotNull List<PathComponent> r6, @NotNull List<com.facebook.appevents.codeless.internal.a> r7, @NotNull String r8, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "eventName");
        Intrinsics.checkNotNullParameter(r3, "method");
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "appVersion");
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r7, "parameters");
        Intrinsics.checkNotNullParameter(r8, "componentId");
        Intrinsics.checkNotNullParameter(r9, "pathType");
        Intrinsics.checkNotNullParameter(r10, "activityName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
    }

    @NotNull
    public final String a() {
        return this.i;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final List<com.facebook.appevents.codeless.internal.a> c() {
        List<com.facebook.appevents.codeless.internal.a> r0 = Collections.unmodifiableList(this.f);
        Intrinsics.checkNotNullExpressionValue(r0, "unmodifiableList(parameters)");
        return r0;
    }

    @NotNull
    public final List<PathComponent> d() {
        List<PathComponent> r0 = Collections.unmodifiableList(this.e);
        Intrinsics.checkNotNullExpressionValue(r0, "unmodifiableList(path)");
        return r0;
    }
}
