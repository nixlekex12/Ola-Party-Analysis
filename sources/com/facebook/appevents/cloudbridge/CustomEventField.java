package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum CustomEventField extends Enum<CustomEventField> {
    private static final /* synthetic */ CustomEventField[] $VALUES = null;
    public static final CustomEventField AD_TYPE = null;
    public static final CustomEventField CONTENTS = null;
    public static final CustomEventField CONTENT_IDS = null;
    public static final CustomEventField CONTENT_TYPE = null;
    public static final CustomEventField CURRENCY = null;

    @NotNull
    public static final a Companion = null;
    public static final CustomEventField DESCRIPTION = null;
    public static final CustomEventField EVENT_NAME = null;
    public static final CustomEventField EVENT_TIME = null;
    public static final CustomEventField LEVEL = null;
    public static final CustomEventField MAX_RATING_VALUE = null;
    public static final CustomEventField NUM_ITEMS = null;
    public static final CustomEventField ORDER_ID = null;
    public static final CustomEventField PAYMENT_INFO_AVAILABLE = null;
    public static final CustomEventField REGISTRATION_METHOD = null;
    public static final CustomEventField SEARCH_STRING = null;
    public static final CustomEventField SUCCESS = null;
    public static final CustomEventField VALUE_TO_SUM = null;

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
        public final CustomEventField a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "rawValue");
            CustomEventField[] r0 = CustomEventField.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            CustomEventField r3 = r0[r2];
            if (Intrinsics.c(r3.getRawValue(), r6) == true) goto L12;
            r2 = r2 + 1;
            goto L3
        L12:
            return r3;
        L8:
            return null;
        }
    }

    private static final /* synthetic */ CustomEventField[] $values() {
        return new CustomEventField[]{EVENT_TIME, EVENT_NAME, VALUE_TO_SUM, CONTENT_IDS, CONTENTS, CONTENT_TYPE, DESCRIPTION, LEVEL, MAX_RATING_VALUE, NUM_ITEMS, PAYMENT_INFO_AVAILABLE, REGISTRATION_METHOD, SEARCH_STRING, SUCCESS, ORDER_ID, AD_TYPE, CURRENCY};
    }

    static {
        EVENT_TIME = new CustomEventField("EVENT_TIME", 0, "_logTime");
        EVENT_NAME = new CustomEventField("EVENT_NAME", 1, "_eventName");
        VALUE_TO_SUM = new CustomEventField("VALUE_TO_SUM", 2, "_valueToSum");
        CONTENT_IDS = new CustomEventField("CONTENT_IDS", 3, "fb_content_id");
        CONTENTS = new CustomEventField("CONTENTS", 4, "fb_content");
        CONTENT_TYPE = new CustomEventField("CONTENT_TYPE", 5, "fb_content_type");
        DESCRIPTION = new CustomEventField("DESCRIPTION", 6, "fb_description");
        LEVEL = new CustomEventField("LEVEL", 7, "fb_level");
        MAX_RATING_VALUE = new CustomEventField("MAX_RATING_VALUE", 8, "fb_max_rating_value");
        NUM_ITEMS = new CustomEventField("NUM_ITEMS", 9, "fb_num_items");
        PAYMENT_INFO_AVAILABLE = new CustomEventField("PAYMENT_INFO_AVAILABLE", 10, "fb_payment_info_available");
        REGISTRATION_METHOD = new CustomEventField("REGISTRATION_METHOD", 11, "fb_registration_method");
        SEARCH_STRING = new CustomEventField("SEARCH_STRING", 12, "fb_search_string");
        SUCCESS = new CustomEventField("SUCCESS", 13, "fb_success");
        ORDER_ID = new CustomEventField("ORDER_ID", 14, "fb_order_id");
        AD_TYPE = new CustomEventField("AD_TYPE", 15, "ad_type");
        CURRENCY = new CustomEventField("CURRENCY", 16, "fb_currency");
        $VALUES = $values();
        Companion = new a(null);
    }

    private CustomEventField(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static CustomEventField valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (CustomEventField) Enum.valueOf(CustomEventField.class, r1);
    }

    public static CustomEventField[] values() {
        CustomEventField[] r0 = $VALUES;
        return (CustomEventField[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
