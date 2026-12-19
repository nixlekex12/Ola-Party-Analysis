package com.facebook.appevents.cloudbridge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ConversionsAPIUserAndAppDataField extends Enum<ConversionsAPIUserAndAppDataField> {
    private static final /* synthetic */ ConversionsAPIUserAndAppDataField[] $VALUES = null;
    public static final ConversionsAPIUserAndAppDataField ADV_TE = null;
    public static final ConversionsAPIUserAndAppDataField ANON_ID = null;
    public static final ConversionsAPIUserAndAppDataField APP_TE = null;
    public static final ConversionsAPIUserAndAppDataField CONSIDER_VIEWS = null;
    public static final ConversionsAPIUserAndAppDataField DEVICE_TOKEN = null;
    public static final ConversionsAPIUserAndAppDataField EXT_INFO = null;
    public static final ConversionsAPIUserAndAppDataField FB_LOGIN_ID = null;
    public static final ConversionsAPIUserAndAppDataField INCLUDE_DWELL_DATA = null;
    public static final ConversionsAPIUserAndAppDataField INCLUDE_VIDEO_DATA = null;
    public static final ConversionsAPIUserAndAppDataField INSTALLER_PACKAGE = null;
    public static final ConversionsAPIUserAndAppDataField INSTALL_REFERRER = null;
    public static final ConversionsAPIUserAndAppDataField MAD_ID = null;
    public static final ConversionsAPIUserAndAppDataField PAGE_ID = null;
    public static final ConversionsAPIUserAndAppDataField PAGE_SCOPED_USER_ID = null;
    public static final ConversionsAPIUserAndAppDataField RECEIPT_DATA = null;
    public static final ConversionsAPIUserAndAppDataField URL_SCHEMES = null;
    public static final ConversionsAPIUserAndAppDataField USER_DATA = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ ConversionsAPIUserAndAppDataField[] $values() {
        return new ConversionsAPIUserAndAppDataField[]{ANON_ID, FB_LOGIN_ID, MAD_ID, PAGE_ID, PAGE_SCOPED_USER_ID, USER_DATA, ADV_TE, APP_TE, CONSIDER_VIEWS, DEVICE_TOKEN, EXT_INFO, INCLUDE_DWELL_DATA, INCLUDE_VIDEO_DATA, INSTALL_REFERRER, INSTALLER_PACKAGE, RECEIPT_DATA, URL_SCHEMES};
    }

    static {
        ANON_ID = new ConversionsAPIUserAndAppDataField("ANON_ID", 0, "anon_id");
        FB_LOGIN_ID = new ConversionsAPIUserAndAppDataField("FB_LOGIN_ID", 1, "fb_login_id");
        MAD_ID = new ConversionsAPIUserAndAppDataField("MAD_ID", 2, "madid");
        PAGE_ID = new ConversionsAPIUserAndAppDataField("PAGE_ID", 3, "page_id");
        PAGE_SCOPED_USER_ID = new ConversionsAPIUserAndAppDataField("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");
        USER_DATA = new ConversionsAPIUserAndAppDataField("USER_DATA", 5, "ud");
        ADV_TE = new ConversionsAPIUserAndAppDataField("ADV_TE", 6, "advertiser_tracking_enabled");
        APP_TE = new ConversionsAPIUserAndAppDataField("APP_TE", 7, "application_tracking_enabled");
        CONSIDER_VIEWS = new ConversionsAPIUserAndAppDataField("CONSIDER_VIEWS", 8, "consider_views");
        DEVICE_TOKEN = new ConversionsAPIUserAndAppDataField("DEVICE_TOKEN", 9, RemoteMessageConst.DEVICE_TOKEN);
        EXT_INFO = new ConversionsAPIUserAndAppDataField("EXT_INFO", 10, "extInfo");
        INCLUDE_DWELL_DATA = new ConversionsAPIUserAndAppDataField("INCLUDE_DWELL_DATA", 11, "include_dwell_data");
        INCLUDE_VIDEO_DATA = new ConversionsAPIUserAndAppDataField("INCLUDE_VIDEO_DATA", 12, "include_video_data");
        INSTALL_REFERRER = new ConversionsAPIUserAndAppDataField("INSTALL_REFERRER", 13, "install_referrer");
        INSTALLER_PACKAGE = new ConversionsAPIUserAndAppDataField("INSTALLER_PACKAGE", 14, "installer_package");
        RECEIPT_DATA = new ConversionsAPIUserAndAppDataField("RECEIPT_DATA", 15, "receipt_data");
        URL_SCHEMES = new ConversionsAPIUserAndAppDataField("URL_SCHEMES", 16, "url_schemes");
        $VALUES = $values();
    }

    private ConversionsAPIUserAndAppDataField(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static ConversionsAPIUserAndAppDataField valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ConversionsAPIUserAndAppDataField) Enum.valueOf(ConversionsAPIUserAndAppDataField.class, r1);
    }

    public static ConversionsAPIUserAndAppDataField[] values() {
        ConversionsAPIUserAndAppDataField[] r0 = $VALUES;
        return (ConversionsAPIUserAndAppDataField[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
