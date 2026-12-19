package com.facebook.appevents.cloudbridge;

import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.e;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AppEventsConversionsAPITransformer {

    @NotNull
    public static final AppEventsConversionsAPITransformer a = null;

    @NotNull
    private static final Map<AppEventUserAndAppDataField, b> b = null;

    @JvmField
    @NotNull
    public static final Map<CustomEventField, a> c = null;

    @JvmField
    @NotNull
    public static final Map<String, ConversionsAPIEventName> d = null;

    @Metadata
    public static final enum DataProcessingParameterName extends Enum<DataProcessingParameterName> {
        private static final /* synthetic */ DataProcessingParameterName[] $VALUES = null;
        public static final DataProcessingParameterName COUNTRY = null;

        @NotNull
        public static final a Companion = null;
        public static final DataProcessingParameterName OPTIONS = null;
        public static final DataProcessingParameterName STATE = null;

        @NotNull
        private final String rawValue;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @Nullable
            public final DataProcessingParameterName a(@NotNull String r6) {
                Intrinsics.checkNotNullParameter(r6, "rawValue");
                DataProcessingParameterName[] r0 = DataProcessingParameterName.values();
                int r1 = r0.length;
                int r2 = 0;
            L3:
                if (r2 >= r1) goto L8;
                DataProcessingParameterName r3 = r0[r2];
                if (Intrinsics.c(r3.getRawValue(), r6) == true) goto L12;
                r2 = r2 + 1;
                goto L3
            L12:
                return r3;
            L8:
                return null;
            }
        }

        private static final /* synthetic */ DataProcessingParameterName[] $values() {
            return new DataProcessingParameterName[]{OPTIONS, COUNTRY, STATE};
        }

        static {
            OPTIONS = new DataProcessingParameterName("OPTIONS", 0, "data_processing_options");
            COUNTRY = new DataProcessingParameterName("COUNTRY", 1, "data_processing_options_country");
            STATE = new DataProcessingParameterName("STATE", 2, "data_processing_options_state");
            $VALUES = $values();
            Companion = new a(null);
        }

        private DataProcessingParameterName(String r1, int r2, String r3) {
            super(r1, r2);
            this.rawValue = r3;
        }

        public static DataProcessingParameterName valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (DataProcessingParameterName) Enum.valueOf(DataProcessingParameterName.class, r1);
        }

        public static DataProcessingParameterName[] values() {
            DataProcessingParameterName[] r0 = $VALUES;
            return (DataProcessingParameterName[]) Arrays.copyOf(r0, r0.length);
        }

        @NotNull
        public final String getRawValue() {
            return this.rawValue;
        }
    }

    @Metadata
    public static final enum ValueTransformationType extends Enum<ValueTransformationType> {
        private static final /* synthetic */ ValueTransformationType[] $VALUES = null;
        public static final ValueTransformationType ARRAY = null;
        public static final ValueTransformationType BOOL = null;

        @NotNull
        public static final a Companion = null;
        public static final ValueTransformationType INT = null;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @Nullable
            public final ValueTransformationType a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "rawValue");
                if (Intrinsics.c(r2, AppEventUserAndAppDataField.EXT_INFO.getRawValue()) == false) goto L6;
            L28:
                return ValueTransformationType.ARRAY;
            L6:
                if (Intrinsics.c(r2, AppEventUserAndAppDataField.URL_SCHEMES.getRawValue()) == true) goto L28;
                if (Intrinsics.c(r2, CustomEventField.CONTENT_IDS.getRawValue()) == true) goto L28;
                if (Intrinsics.c(r2, CustomEventField.CONTENTS.getRawValue()) == true) goto L28;
                if (Intrinsics.c(r2, DataProcessingParameterName.OPTIONS.getRawValue()) == true) goto L28;
                if (Intrinsics.c(r2, AppEventUserAndAppDataField.ADV_TE.getRawValue()) == false) goto L21;
            L29:
                return ValueTransformationType.BOOL;
            L21:
                if (Intrinsics.c(r2, AppEventUserAndAppDataField.APP_TE.getRawValue()) == true) goto L29;
                if (Intrinsics.c(r2, CustomEventField.EVENT_TIME.getRawValue()) == true) goto L30;
                return null;
            L30:
                return ValueTransformationType.INT;
            }
        }

        private static final /* synthetic */ ValueTransformationType[] $values() {
            return new ValueTransformationType[]{ARRAY, BOOL, INT};
        }

        static {
            ARRAY = new ValueTransformationType("ARRAY", 0);
            BOOL = new ValueTransformationType("BOOL", 1);
            INT = new ValueTransformationType("INT", 2);
            $VALUES = $values();
            Companion = new a(null);
        }

        private ValueTransformationType(String r1, int r2) {
            super(r1, r2);
        }

        public static ValueTransformationType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ValueTransformationType) Enum.valueOf(ValueTransformationType.class, r1);
        }

        public static ValueTransformationType[] values() {
            ValueTransformationType[] r0 = $VALUES;
            return (ValueTransformationType[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {

        @Nullable
        private ConversionsAPISection a;

        @NotNull
        private ConversionsAPICustomEventField b;

        public a(@Nullable ConversionsAPISection r2, @NotNull ConversionsAPICustomEventField r3) {
            Intrinsics.checkNotNullParameter(r3, "field");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final ConversionsAPICustomEventField a() {
            return this.b;
        }

        @Nullable
        public final ConversionsAPISection b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            ConversionsAPISection r0 = this.a;
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return (r1 * 31) + this.b.hashCode();
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.a + ", field=" + this.b + ')';
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private ConversionsAPISection a;

        @Nullable
        private ConversionsAPIUserAndAppDataField b;

        public b(@NotNull ConversionsAPISection r2, @Nullable ConversionsAPIUserAndAppDataField r3) {
            Intrinsics.checkNotNullParameter(r2, "section");
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final ConversionsAPIUserAndAppDataField a() {
            return this.b;
        }

        @NotNull
        public final ConversionsAPISection b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            ConversionsAPIUserAndAppDataField r1 = this.b;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "SectionFieldMapping(section=" + this.a + ", field=" + this.b + ')';
        }
    }

    @Metadata
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;
        public static final /* synthetic */ int[] c = null;

        static {
            int[] r0 = new int[ValueTransformationType.values().length];
            r0[ValueTransformationType.ARRAY.ordinal()] = 1;
            r0[ValueTransformationType.BOOL.ordinal()] = 2;
            r0[ValueTransformationType.INT.ordinal()] = 3;
            a = r0;
            int[] r1 = new int[ConversionsAPISection.values().length];
            r1[ConversionsAPISection.APP_DATA.ordinal()] = 1;
            r1[ConversionsAPISection.USER_DATA.ordinal()] = 2;
            b = r1;
            int[] r2 = new int[AppEventType.values().length];
            r2[AppEventType.MOBILE_APP_INSTALL.ordinal()] = 1;
            r2[AppEventType.CUSTOM.ordinal()] = 2;
            c = r2;
        }
    }

    static {
        a = new AppEventsConversionsAPITransformer();
        AppEventUserAndAppDataField r2 = AppEventUserAndAppDataField.ANON_ID;
        ConversionsAPISection r4 = ConversionsAPISection.USER_DATA;
        AppEventUserAndAppDataField r3 = AppEventUserAndAppDataField.ADV_TE;
        ConversionsAPISection r10 = ConversionsAPISection.APP_DATA;
        b = j0.k(new Pair[]{o.a(r2, new b(r4, ConversionsAPIUserAndAppDataField.ANON_ID)), o.a(AppEventUserAndAppDataField.APP_USER_ID, new b(r4, ConversionsAPIUserAndAppDataField.FB_LOGIN_ID)), o.a(AppEventUserAndAppDataField.ADVERTISER_ID, new b(r4, ConversionsAPIUserAndAppDataField.MAD_ID)), o.a(AppEventUserAndAppDataField.PAGE_ID, new b(r4, ConversionsAPIUserAndAppDataField.PAGE_ID)), o.a(AppEventUserAndAppDataField.PAGE_SCOPED_USER_ID, new b(r4, ConversionsAPIUserAndAppDataField.PAGE_SCOPED_USER_ID)), o.a(r3, new b(r10, ConversionsAPIUserAndAppDataField.ADV_TE)), o.a(AppEventUserAndAppDataField.APP_TE, new b(r10, ConversionsAPIUserAndAppDataField.APP_TE)), o.a(AppEventUserAndAppDataField.CONSIDER_VIEWS, new b(r10, ConversionsAPIUserAndAppDataField.CONSIDER_VIEWS)), o.a(AppEventUserAndAppDataField.DEVICE_TOKEN, new b(r10, ConversionsAPIUserAndAppDataField.DEVICE_TOKEN)), o.a(AppEventUserAndAppDataField.EXT_INFO, new b(r10, ConversionsAPIUserAndAppDataField.EXT_INFO)), o.a(AppEventUserAndAppDataField.INCLUDE_DWELL_DATA, new b(r10, ConversionsAPIUserAndAppDataField.INCLUDE_DWELL_DATA)), o.a(AppEventUserAndAppDataField.INCLUDE_VIDEO_DATA, new b(r10, ConversionsAPIUserAndAppDataField.INCLUDE_VIDEO_DATA)), o.a(AppEventUserAndAppDataField.INSTALL_REFERRER, new b(r10, ConversionsAPIUserAndAppDataField.INSTALL_REFERRER)), o.a(AppEventUserAndAppDataField.INSTALLER_PACKAGE, new b(r10, ConversionsAPIUserAndAppDataField.INSTALLER_PACKAGE)), o.a(AppEventUserAndAppDataField.RECEIPT_DATA, new b(r10, ConversionsAPIUserAndAppDataField.RECEIPT_DATA)), o.a(AppEventUserAndAppDataField.URL_SCHEMES, new b(r10, ConversionsAPIUserAndAppDataField.URL_SCHEMES)), o.a(AppEventUserAndAppDataField.USER_DATA, new b(r4, null))});
        CustomEventField r1 = CustomEventField.VALUE_TO_SUM;
        ConversionsAPISection r14 = ConversionsAPISection.CUSTOM_DATA;
        c = j0.k(new Pair[]{o.a(CustomEventField.EVENT_TIME, new a(null, ConversionsAPICustomEventField.EVENT_TIME)), o.a(CustomEventField.EVENT_NAME, new a(null, ConversionsAPICustomEventField.EVENT_NAME)), o.a(r1, new a(r14, ConversionsAPICustomEventField.VALUE_TO_SUM)), o.a(CustomEventField.CONTENT_IDS, new a(r14, ConversionsAPICustomEventField.CONTENT_IDS)), o.a(CustomEventField.CONTENTS, new a(r14, ConversionsAPICustomEventField.CONTENTS)), o.a(CustomEventField.CONTENT_TYPE, new a(r14, ConversionsAPICustomEventField.CONTENT_TYPE)), o.a(CustomEventField.CURRENCY, new a(r14, ConversionsAPICustomEventField.CURRENCY)), o.a(CustomEventField.DESCRIPTION, new a(r14, ConversionsAPICustomEventField.DESCRIPTION)), o.a(CustomEventField.LEVEL, new a(r14, ConversionsAPICustomEventField.LEVEL)), o.a(CustomEventField.MAX_RATING_VALUE, new a(r14, ConversionsAPICustomEventField.MAX_RATING_VALUE)), o.a(CustomEventField.NUM_ITEMS, new a(r14, ConversionsAPICustomEventField.NUM_ITEMS)), o.a(CustomEventField.PAYMENT_INFO_AVAILABLE, new a(r14, ConversionsAPICustomEventField.PAYMENT_INFO_AVAILABLE)), o.a(CustomEventField.REGISTRATION_METHOD, new a(r14, ConversionsAPICustomEventField.REGISTRATION_METHOD)), o.a(CustomEventField.SEARCH_STRING, new a(r14, ConversionsAPICustomEventField.SEARCH_STRING)), o.a(CustomEventField.SUCCESS, new a(r14, ConversionsAPICustomEventField.SUCCESS)), o.a(CustomEventField.ORDER_ID, new a(r14, ConversionsAPICustomEventField.ORDER_ID)), o.a(CustomEventField.AD_TYPE, new a(r14, ConversionsAPICustomEventField.AD_TYPE))});
        d = j0.k(new Pair[]{o.a("fb_mobile_achievement_unlocked", ConversionsAPIEventName.UNLOCKED_ACHIEVEMENT), o.a("fb_mobile_activate_app", ConversionsAPIEventName.ACTIVATED_APP), o.a("fb_mobile_add_payment_info", ConversionsAPIEventName.ADDED_PAYMENT_INFO), o.a("fb_mobile_add_to_cart", ConversionsAPIEventName.ADDED_TO_CART), o.a("fb_mobile_add_to_wishlist", ConversionsAPIEventName.ADDED_TO_WISHLIST), o.a("fb_mobile_complete_registration", ConversionsAPIEventName.COMPLETED_REGISTRATION), o.a("fb_mobile_content_view", ConversionsAPIEventName.VIEWED_CONTENT), o.a("fb_mobile_initiated_checkout", ConversionsAPIEventName.INITIATED_CHECKOUT), o.a("fb_mobile_level_achieved", ConversionsAPIEventName.ACHIEVED_LEVEL), o.a("fb_mobile_purchase", ConversionsAPIEventName.PURCHASED), o.a("fb_mobile_rate", ConversionsAPIEventName.RATED), o.a("fb_mobile_search", ConversionsAPIEventName.SEARCHED), o.a("fb_mobile_spent_credits", ConversionsAPIEventName.SPENT_CREDITS), o.a("fb_mobile_tutorial_completion", ConversionsAPIEventName.COMPLETED_TUTORIAL)});
    }

    private AppEventsConversionsAPITransformer() {
    }

    private final List<Map<String, Object>> b(Map<String, ? extends Object> r4, List<? extends Map<String, ? extends Object>> r5) {
        if (r5.isEmpty() == false) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map r1 = (Map) r6.next();
        LinkedHashMap r2 = new LinkedHashMap();
        r2.putAll(r4);
        r2.putAll(r1);
        r0.add(r2);
        goto L8
    L10:
        return r0;
    }

    private final List<Map<String, Object>> c(Map<String, ? extends Object> r3, Object r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        LinkedHashMap r0 = new LinkedHashMap();
        r0.putAll(r3);
        r0.put(ConversionsAPICustomEventField.EVENT_NAME.getRawValue(), OtherEventConstants.MOBILE_APP_INSTALL.getRawValue());
        r0.put(ConversionsAPICustomEventField.EVENT_TIME.getRawValue(), r4);
        return r.e(r0);
    }

    private final AppEventType f(Map<String, ? extends Object> r7, Map<String, Object> r8, Map<String, Object> r9, ArrayList<Map<String, Object>> r10, Map<String, Object> r11) {
        Object r0 = r7.get(OtherEventConstants.EVENT.getRawValue());
        AppEventType.a r1 = AppEventType.Companion;
        if (r0 == null) goto L25;
        AppEventType r2 = r1.a((String) r0);
        if (r2 != AppEventType.OTHER) goto L7;
        return r2;
    L7:
        Iterator<Map.Entry<String, ? extends Object>> r12 = r7.entrySet().iterator();
    L9:
        if (r12.hasNext() == false) goto L23;
        Map.Entry<String, ? extends Object> r3 = r12.next();
        String r4 = r3.getKey();
        Object r5 = r3.getValue();
        AppEventUserAndAppDataField r6 = AppEventUserAndAppDataField.Companion.a(r4);
        if (r6 != null) goto L12;
        boolean r13 = Intrinsics.c(r4, ConversionsAPISection.CUSTOM_EVENTS.getRawValue());
        boolean r14 = r5 instanceof String;
        if (r2 != AppEventType.CUSTOM) goto L21;
        if (r13 == false) goto L21;
        if (r14 == false) goto L21;
        ArrayList<Map<String, Object>> r15 = k((String) r5);
        if (r15 == null) goto L9;
        r10.addAll(r15);
    L21:
        if (DataProcessingParameterName.Companion.a(r4) == null) goto L9;
        r11.put(r4, r5);
        goto L9
    L12:
        a.g(r8, r9, r6, r5);
        goto L9
    L23:
        return r2;
    L25:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    private final void h(Map<String, Object> r2, AppEventUserAndAppDataField r3, Object r4) {
        b r5 = b.get(r3);
        if (r5 != null) goto L5;
        ConversionsAPIUserAndAppDataField r6 = null;
    L6:
        if (r6 != null) goto L8;
        return;
    L8:
        r2.put(r6.getRawValue(), r4);
        return;
    L5:
        r6 = r5.a();
        goto L6
    }

    private final void i(Map<String, Object> r4, AppEventUserAndAppDataField r5, Object r6) {
        if (r5 == AppEventUserAndAppDataField.USER_DATA) goto L16;
        b r7 = b.get(r5);
        if (r7 != null) goto L11;
        ConversionsAPIUserAndAppDataField r8 = null;
    L12:
        if (r8 != null) goto L14;
        return;
    L14:
        r4.put(r8.getRawValue(), r6);
        return;
    L11:
        r8 = r7.a();
        goto L12
    L16:
        z0 r9 = z0.a;     // Catch: JSONException -> L6
        r4.putAll(z0.o(new JSONObject((String) r6)));     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", new Object[]{r6, e});
    }

    private final String j(String r3) {
        Map<String, ConversionsAPIEventName> r0 = d;
        if (r0.containsKey(r3) == false) goto L9;
        ConversionsAPIEventName r4 = r0.get(r3);
        if (r4 != null) goto L8;
        return "";
    L8:
        return r4.getRawValue();
    L9:
        return r3;
    }

    @JvmStatic
    @Nullable
    public static final ArrayList<Map<String, Object>> k(@NotNull String r13) {
        Intrinsics.checkNotNullParameter(r13, "appEvents");
        ArrayList r1 = new ArrayList();
        z0 r5 = z0.a;     // Catch: JSONException -> L64
        Iterator<T> r6 = z0.n(new JSONArray(r13)).iterator();     // Catch: JSONException -> L64
    L5:
        if (r6.hasNext() == false) goto L9;
        String r7 = (String) r6.next();     // Catch: JSONException -> L64
        z0 r8 = z0.a;     // Catch: JSONException -> L64
        r1.add(z0.o(new JSONObject(r7)));     // Catch: JSONException -> L64
        goto L5
    L9:
        if (r1.isEmpty() == false) goto L11;
        return null;
    L11:
        ArrayList<Map<String, Object>> r14 = new ArrayList();
        Iterator r2 = r1.iterator();
    L13:
        if (r2.hasNext() == false) goto L63;
        Map r3 = (Map) r2.next();
        LinkedHashMap r9 = new LinkedHashMap();
        LinkedHashMap r10 = new LinkedHashMap();
        Iterator r11 = r3.keySet().iterator();
    L16:
        if (r11.hasNext() == false) goto L60;
        String r12 = (String) r11.next();
        CustomEventField r15 = CustomEventField.Companion.a(r12);
        a r16 = c.get(r15);
        if (r15 == null) goto L16;
        if (r16 == null) goto L16;
        ConversionsAPISection r17 = r16.b();
        if (r17 != null) goto L24;
        String r18 = r16.a().getRawValue();     // Catch: ClassCastException -> L57
        if (r15 != CustomEventField.EVENT_NAME) goto L45;
        if (((String) r3.get(r12)) == null) goto L45;
        AppEventsConversionsAPITransformer r19 = a;     // Catch: ClassCastException -> L57
        Object r20 = r3.get(r12);     // Catch: ClassCastException -> L57
        if (r20 == null) goto L43;
        Object r21 = r19.j((String) r20);     // Catch: ClassCastException -> L57
    L41:
        r10.put(r18, r21);     // Catch: ClassCastException -> L57
        goto L16
    L43:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: ClassCastException -> L57
    L45:
        if (r15 != CustomEventField.EVENT_TIME) goto L16;
        if (((Integer) r3.get(r12)) == null) goto L16;
        Object r22 = r3.get(r12);     // Catch: ClassCastException -> L57
        if (r22 == null) goto L56;
        r21 = l(r12, r22);     // Catch: ClassCastException -> L57
        if (r21 != null) goto L41;
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");     // Catch: ClassCastException -> L57
    L56:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");     // Catch: ClassCastException -> L57
    L57:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", new Object[]{e.b(e)});
        goto L16
    L24:
        if (r17 != ConversionsAPISection.CUSTOM_DATA) goto L16;
        String r23 = r16.a().getRawValue();
        Object r110 = r3.get(r12);
        if (r110 == null) goto L33;
        Object r24 = l(r12, r110);
        if (r24 == null) goto L31;
        r9.put(r23, r24);
        goto L16
    L31:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
    L33:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
    L60:
        if ((!r9.isEmpty()) == false) goto L62;
        r10.put(ConversionsAPISection.CUSTOM_DATA.getRawValue(), r9);
    L62:
        r14.add(r10);
        goto L13
    L63:
        return r14;
    L64:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", new Object[]{r13, e});
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    @JvmStatic
    @Nullable
    public static final Object l(@NotNull String r6, @NotNull Object r7) {
        Intrinsics.checkNotNullParameter(r6, "field");
        Intrinsics.checkNotNullParameter(r7, "value");
        ValueTransformationType r8 = ValueTransformationType.Companion.a(r6);
        if ((r7 instanceof String) == false) goto L5;
        String r0 = (String) r7;
    L6:
        if (r8 == null) goto L38;
        if (r0 == null) goto L38;
        int r9 = c.a[r8.ordinal()];
        boolean r2 = false;
        if (r9 == 1) goto L42;
        if (r9 != 2) goto L13;
        Integer r10 = h.n(r0);
        if (r10 != null) goto L21;
        return null;
    L21:
        if (r10.intValue() == 0) goto L24;
        r2 = true;
    L24:
        return Boolean.valueOf(r2);
    L13:
        if (r9 != 3) goto L17;
        return h.n(r7.toString());
    L17:
        throw new NoWhenBranchMatchedException();
    L42:
        z0 r11 = z0.a;     // Catch: JSONException -> L35
        List<String> r12 = z0.n(new JSONArray(r0));     // Catch: JSONException -> L35
        ArrayList r1 = new ArrayList();     // Catch: JSONException -> L35
        Iterator r13 = r12.iterator();     // Catch: JSONException -> L35
    L27:
        if (r13.hasNext() == false) goto L34;
        ?? r3 = (String) r13.next();     // Catch: JSONException -> L35
        z0 r5 = z0.a;     // Catch: JSONException -> L31
        r3 = z0.o(new JSONObject(r3));     // Catch: JSONException -> L31
    L31:
        z0 r14 = z0.a;     // Catch: JSONException -> L39
        r3 = z0.n(new JSONArray(r3));     // Catch: JSONException -> L39
    L32:
        r1.add(r3);     // Catch: JSONException -> L35
        goto L27
    L34:
        return r1;
    L35:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", new Object[]{r7, e});
        return Unit.a;
    L38:
        return r7;
    L5:
        r0 = null;
        goto L6
    }

    @Nullable
    public final List<Map<String, Object>> a(@NotNull AppEventType r2, @NotNull Map<String, Object> r3, @NotNull Map<String, Object> r4, @NotNull Map<String, Object> r5, @NotNull List<? extends Map<String, ? extends Object>> r6, @Nullable Object r7) {
        Intrinsics.checkNotNullParameter(r2, "eventType");
        Intrinsics.checkNotNullParameter(r3, "userData");
        Intrinsics.checkNotNullParameter(r4, "appData");
        Intrinsics.checkNotNullParameter(r5, "restOfData");
        Intrinsics.checkNotNullParameter(r6, "customEvents");
        Map<String, Object> r8 = d(r3, r4, r5);
        int r9 = c.c[r2.ordinal()];
        if (r9 == 1) goto L9;
        if (r9 == 2) goto L11;
        return null;
    L11:
        return b(r8, r6);
    L9:
        return c(r8, r7);
    }

    @NotNull
    public final Map<String, Object> d(@NotNull Map<String, ? extends Object> r4, @NotNull Map<String, ? extends Object> r5, @NotNull Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r4, "userData");
        Intrinsics.checkNotNullParameter(r5, "appData");
        Intrinsics.checkNotNullParameter(r6, "restOfData");
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put(OtherEventConstants.ACTION_SOURCE.getRawValue(), OtherEventConstants.APP.getRawValue());
        r0.put(ConversionsAPISection.USER_DATA.getRawValue(), r4);
        r0.put(ConversionsAPISection.APP_DATA.getRawValue(), r5);
        r0.putAll(r6);
        return r0;
    }

    @Nullable
    public final List<Map<String, Object>> e(@NotNull Map<String, ? extends Object> r11) {
        Intrinsics.checkNotNullParameter(r11, "parameters");
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r7 = new LinkedHashMap();
        ArrayList<Map<String, Object>> r8 = new ArrayList();
        LinkedHashMap r9 = new LinkedHashMap();
        AppEventType r2 = f(r11, r0, r7, r8, r9);
        if (r2 != AppEventType.OTHER) goto L7;
        return null;
    L7:
        return a(r2, r0, r7, r9, r8, r11.get(OtherEventConstants.INSTALL_EVENT_TIME.getRawValue()));
    }

    public final void g(@NotNull Map<String, Object> r3, @NotNull Map<String, Object> r4, @NotNull AppEventUserAndAppDataField r5, @NotNull Object r6) {
        Intrinsics.checkNotNullParameter(r3, "userData");
        Intrinsics.checkNotNullParameter(r4, "appData");
        Intrinsics.checkNotNullParameter(r5, "field");
        Intrinsics.checkNotNullParameter(r6, "value");
        b r0 = b.get(r5);
        if (r0 != null) goto L5;
        return;
    L5:
        ConversionsAPISection r1 = r0.b();
        int r2 = c.b[r1.ordinal()];
        if (r2 != 1) goto L8;
        h(r4, r5, r6);
        return;
    L8:
        if (r2 == 2) goto L10;
        return;
    L10:
        i(r3, r5, r6);
    }
}
