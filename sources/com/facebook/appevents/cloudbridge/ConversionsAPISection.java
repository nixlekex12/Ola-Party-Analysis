package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ConversionsAPISection extends Enum<ConversionsAPISection> {
    private static final /* synthetic */ ConversionsAPISection[] $VALUES = null;
    public static final ConversionsAPISection APP_DATA = null;
    public static final ConversionsAPISection CUSTOM_DATA = null;
    public static final ConversionsAPISection CUSTOM_EVENTS = null;
    public static final ConversionsAPISection USER_DATA = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ ConversionsAPISection[] $values() {
        return new ConversionsAPISection[]{USER_DATA, APP_DATA, CUSTOM_DATA, CUSTOM_EVENTS};
    }

    static {
        USER_DATA = new ConversionsAPISection("USER_DATA", 0, "user_data");
        APP_DATA = new ConversionsAPISection("APP_DATA", 1, "app_data");
        CUSTOM_DATA = new ConversionsAPISection("CUSTOM_DATA", 2, "custom_data");
        CUSTOM_EVENTS = new ConversionsAPISection("CUSTOM_EVENTS", 3, "custom_events");
        $VALUES = $values();
    }

    private ConversionsAPISection(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static ConversionsAPISection valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ConversionsAPISection) Enum.valueOf(ConversionsAPISection.class, r1);
    }

    public static ConversionsAPISection[] values() {
        ConversionsAPISection[] r0 = $VALUES;
        return (ConversionsAPISection[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
