package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ConversionsAPICustomEventField extends Enum<ConversionsAPICustomEventField> {
    private static final /* synthetic */ ConversionsAPICustomEventField[] $VALUES = null;
    public static final ConversionsAPICustomEventField AD_TYPE = null;
    public static final ConversionsAPICustomEventField CONTENTS = null;
    public static final ConversionsAPICustomEventField CONTENT_IDS = null;
    public static final ConversionsAPICustomEventField CONTENT_TYPE = null;
    public static final ConversionsAPICustomEventField CURRENCY = null;
    public static final ConversionsAPICustomEventField DESCRIPTION = null;
    public static final ConversionsAPICustomEventField EVENT_NAME = null;
    public static final ConversionsAPICustomEventField EVENT_TIME = null;
    public static final ConversionsAPICustomEventField LEVEL = null;
    public static final ConversionsAPICustomEventField MAX_RATING_VALUE = null;
    public static final ConversionsAPICustomEventField NUM_ITEMS = null;
    public static final ConversionsAPICustomEventField ORDER_ID = null;
    public static final ConversionsAPICustomEventField PAYMENT_INFO_AVAILABLE = null;
    public static final ConversionsAPICustomEventField REGISTRATION_METHOD = null;
    public static final ConversionsAPICustomEventField SEARCH_STRING = null;
    public static final ConversionsAPICustomEventField SUCCESS = null;
    public static final ConversionsAPICustomEventField VALUE_TO_SUM = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ ConversionsAPICustomEventField[] $values() {
        return new ConversionsAPICustomEventField[]{VALUE_TO_SUM, EVENT_TIME, EVENT_NAME, CONTENT_IDS, CONTENTS, CONTENT_TYPE, DESCRIPTION, LEVEL, MAX_RATING_VALUE, NUM_ITEMS, PAYMENT_INFO_AVAILABLE, REGISTRATION_METHOD, SEARCH_STRING, SUCCESS, ORDER_ID, AD_TYPE, CURRENCY};
    }

    static {
        VALUE_TO_SUM = new ConversionsAPICustomEventField("VALUE_TO_SUM", 0, "value");
        EVENT_TIME = new ConversionsAPICustomEventField("EVENT_TIME", 1, "event_time");
        EVENT_NAME = new ConversionsAPICustomEventField("EVENT_NAME", 2, "event_name");
        CONTENT_IDS = new ConversionsAPICustomEventField("CONTENT_IDS", 3, "content_ids");
        CONTENTS = new ConversionsAPICustomEventField("CONTENTS", 4, "contents");
        CONTENT_TYPE = new ConversionsAPICustomEventField("CONTENT_TYPE", 5, "content_type");
        DESCRIPTION = new ConversionsAPICustomEventField("DESCRIPTION", 6, "description");
        LEVEL = new ConversionsAPICustomEventField("LEVEL", 7, "level");
        MAX_RATING_VALUE = new ConversionsAPICustomEventField("MAX_RATING_VALUE", 8, "max_rating_value");
        NUM_ITEMS = new ConversionsAPICustomEventField("NUM_ITEMS", 9, "num_items");
        PAYMENT_INFO_AVAILABLE = new ConversionsAPICustomEventField("PAYMENT_INFO_AVAILABLE", 10, "payment_info_available");
        REGISTRATION_METHOD = new ConversionsAPICustomEventField("REGISTRATION_METHOD", 11, "registration_method");
        SEARCH_STRING = new ConversionsAPICustomEventField("SEARCH_STRING", 12, "search_string");
        SUCCESS = new ConversionsAPICustomEventField("SUCCESS", 13, "success");
        ORDER_ID = new ConversionsAPICustomEventField("ORDER_ID", 14, "order_id");
        AD_TYPE = new ConversionsAPICustomEventField("AD_TYPE", 15, "ad_type");
        CURRENCY = new ConversionsAPICustomEventField("CURRENCY", 16, "currency");
        $VALUES = $values();
    }

    private ConversionsAPICustomEventField(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static ConversionsAPICustomEventField valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ConversionsAPICustomEventField) Enum.valueOf(ConversionsAPICustomEventField.class, r1);
    }

    public static ConversionsAPICustomEventField[] values() {
        ConversionsAPICustomEventField[] r0 = $VALUES;
        return (ConversionsAPICustomEventField[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
