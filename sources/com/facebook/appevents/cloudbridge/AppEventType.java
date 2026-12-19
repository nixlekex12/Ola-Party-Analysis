package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum AppEventType extends Enum<AppEventType> {
    private static final /* synthetic */ AppEventType[] $VALUES = null;
    public static final AppEventType CUSTOM = null;

    @NotNull
    public static final a Companion = null;
    public static final AppEventType MOBILE_APP_INSTALL = null;
    public static final AppEventType OTHER = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AppEventType a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "rawValue");
            if (Intrinsics.c(r2, "MOBILE_APP_INSTALL") == false) goto L6;
            return AppEventType.MOBILE_APP_INSTALL;
        L6:
            if (Intrinsics.c(r2, "CUSTOM_APP_EVENTS") == false) goto L9;
            return AppEventType.CUSTOM;
        L9:
            return AppEventType.OTHER;
        }
    }

    private static final /* synthetic */ AppEventType[] $values() {
        return new AppEventType[]{MOBILE_APP_INSTALL, CUSTOM, OTHER};
    }

    static {
        MOBILE_APP_INSTALL = new AppEventType("MOBILE_APP_INSTALL", 0);
        CUSTOM = new AppEventType("CUSTOM", 1);
        OTHER = new AppEventType("OTHER", 2);
        $VALUES = $values();
        Companion = new a(null);
    }

    private AppEventType(String r1, int r2) {
        super(r1, r2);
    }

    public static AppEventType valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (AppEventType) Enum.valueOf(AppEventType.class, r1);
    }

    public static AppEventType[] values() {
        AppEventType[] r0 = $VALUES;
        return (AppEventType[]) Arrays.copyOf(r0, r0.length);
    }
}
