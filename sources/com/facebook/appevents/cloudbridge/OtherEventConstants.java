package com.facebook.appevents.cloudbridge;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum OtherEventConstants extends Enum<OtherEventConstants> {
    private static final /* synthetic */ OtherEventConstants[] $VALUES = null;
    public static final OtherEventConstants ACTION_SOURCE = null;
    public static final OtherEventConstants APP = null;
    public static final OtherEventConstants EVENT = null;
    public static final OtherEventConstants INSTALL_EVENT_TIME = null;
    public static final OtherEventConstants MOBILE_APP_INSTALL = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ OtherEventConstants[] $values() {
        return new OtherEventConstants[]{EVENT, ACTION_SOURCE, APP, MOBILE_APP_INSTALL, INSTALL_EVENT_TIME};
    }

    static {
        EVENT = new OtherEventConstants("EVENT", 0, "event");
        ACTION_SOURCE = new OtherEventConstants("ACTION_SOURCE", 1, "action_source");
        APP = new OtherEventConstants(GrsBaseInfo.CountryCodeSource.APP, 2, "app");
        MOBILE_APP_INSTALL = new OtherEventConstants("MOBILE_APP_INSTALL", 3, "MobileAppInstall");
        INSTALL_EVENT_TIME = new OtherEventConstants("INSTALL_EVENT_TIME", 4, "install_timestamp");
        $VALUES = $values();
    }

    private OtherEventConstants(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static OtherEventConstants valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (OtherEventConstants) Enum.valueOf(OtherEventConstants.class, r1);
    }

    public static OtherEventConstants[] values() {
        OtherEventConstants[] r0 = $VALUES;
        return (OtherEventConstants[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
