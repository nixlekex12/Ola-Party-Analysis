package com.facebook.appevents.cloudbridge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum AppEventUserAndAppDataField extends Enum<AppEventUserAndAppDataField> {
    private static final /* synthetic */ AppEventUserAndAppDataField[] $VALUES = null;
    public static final AppEventUserAndAppDataField ADVERTISER_ID = null;
    public static final AppEventUserAndAppDataField ADV_TE = null;
    public static final AppEventUserAndAppDataField ANON_ID = null;
    public static final AppEventUserAndAppDataField APP_TE = null;
    public static final AppEventUserAndAppDataField APP_USER_ID = null;
    public static final AppEventUserAndAppDataField CONSIDER_VIEWS = null;

    @NotNull
    public static final a Companion = null;
    public static final AppEventUserAndAppDataField DEVICE_TOKEN = null;
    public static final AppEventUserAndAppDataField EXT_INFO = null;
    public static final AppEventUserAndAppDataField INCLUDE_DWELL_DATA = null;
    public static final AppEventUserAndAppDataField INCLUDE_VIDEO_DATA = null;
    public static final AppEventUserAndAppDataField INSTALLER_PACKAGE = null;
    public static final AppEventUserAndAppDataField INSTALL_REFERRER = null;
    public static final AppEventUserAndAppDataField PAGE_ID = null;
    public static final AppEventUserAndAppDataField PAGE_SCOPED_USER_ID = null;
    public static final AppEventUserAndAppDataField RECEIPT_DATA = null;
    public static final AppEventUserAndAppDataField URL_SCHEMES = null;
    public static final AppEventUserAndAppDataField USER_DATA = null;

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
        public final AppEventUserAndAppDataField a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "rawValue");
            AppEventUserAndAppDataField[] r0 = AppEventUserAndAppDataField.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            AppEventUserAndAppDataField r3 = r0[r2];
            if (Intrinsics.c(r3.getRawValue(), r6) == true) goto L12;
            r2 = r2 + 1;
            goto L3
        L12:
            return r3;
        L8:
            return null;
        }
    }

    private static final /* synthetic */ AppEventUserAndAppDataField[] $values() {
        return new AppEventUserAndAppDataField[]{ANON_ID, APP_USER_ID, ADVERTISER_ID, PAGE_ID, PAGE_SCOPED_USER_ID, USER_DATA, ADV_TE, APP_TE, CONSIDER_VIEWS, DEVICE_TOKEN, EXT_INFO, INCLUDE_DWELL_DATA, INCLUDE_VIDEO_DATA, INSTALL_REFERRER, INSTALLER_PACKAGE, RECEIPT_DATA, URL_SCHEMES};
    }

    static {
        ANON_ID = new AppEventUserAndAppDataField("ANON_ID", 0, "anon_id");
        APP_USER_ID = new AppEventUserAndAppDataField("APP_USER_ID", 1, "app_user_id");
        ADVERTISER_ID = new AppEventUserAndAppDataField("ADVERTISER_ID", 2, "advertiser_id");
        PAGE_ID = new AppEventUserAndAppDataField("PAGE_ID", 3, "page_id");
        PAGE_SCOPED_USER_ID = new AppEventUserAndAppDataField("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");
        USER_DATA = new AppEventUserAndAppDataField("USER_DATA", 5, "ud");
        ADV_TE = new AppEventUserAndAppDataField("ADV_TE", 6, "advertiser_tracking_enabled");
        APP_TE = new AppEventUserAndAppDataField("APP_TE", 7, "application_tracking_enabled");
        CONSIDER_VIEWS = new AppEventUserAndAppDataField("CONSIDER_VIEWS", 8, "consider_views");
        DEVICE_TOKEN = new AppEventUserAndAppDataField("DEVICE_TOKEN", 9, RemoteMessageConst.DEVICE_TOKEN);
        EXT_INFO = new AppEventUserAndAppDataField("EXT_INFO", 10, "extInfo");
        INCLUDE_DWELL_DATA = new AppEventUserAndAppDataField("INCLUDE_DWELL_DATA", 11, "include_dwell_data");
        INCLUDE_VIDEO_DATA = new AppEventUserAndAppDataField("INCLUDE_VIDEO_DATA", 12, "include_video_data");
        INSTALL_REFERRER = new AppEventUserAndAppDataField("INSTALL_REFERRER", 13, "install_referrer");
        INSTALLER_PACKAGE = new AppEventUserAndAppDataField("INSTALLER_PACKAGE", 14, "installer_package");
        RECEIPT_DATA = new AppEventUserAndAppDataField("RECEIPT_DATA", 15, "receipt_data");
        URL_SCHEMES = new AppEventUserAndAppDataField("URL_SCHEMES", 16, "url_schemes");
        $VALUES = $values();
        Companion = new a(null);
    }

    private AppEventUserAndAppDataField(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static AppEventUserAndAppDataField valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (AppEventUserAndAppDataField) Enum.valueOf(AppEventUserAndAppDataField.class, r1);
    }

    public static AppEventUserAndAppDataField[] values() {
        AppEventUserAndAppDataField[] r0 = $VALUES;
        return (AppEventUserAndAppDataField[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
