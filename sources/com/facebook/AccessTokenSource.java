package com.facebook;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum AccessTokenSource extends Enum<AccessTokenSource> {
    private static final /* synthetic */ AccessTokenSource[] $VALUES = null;
    public static final AccessTokenSource CHROME_CUSTOM_TAB = null;
    public static final AccessTokenSource CLIENT_TOKEN = null;
    public static final AccessTokenSource DEVICE_AUTH = null;
    public static final AccessTokenSource FACEBOOK_APPLICATION_NATIVE = null;
    public static final AccessTokenSource FACEBOOK_APPLICATION_SERVICE = null;
    public static final AccessTokenSource FACEBOOK_APPLICATION_WEB = null;
    public static final AccessTokenSource INSTAGRAM_APPLICATION_WEB = null;
    public static final AccessTokenSource INSTAGRAM_CUSTOM_CHROME_TAB = null;
    public static final AccessTokenSource INSTAGRAM_WEB_VIEW = null;
    public static final AccessTokenSource NONE = null;
    public static final AccessTokenSource TEST_USER = null;
    public static final AccessTokenSource WEB_VIEW = null;
    private final boolean canExtendToken;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AccessTokenSource.values().length];
            r0[AccessTokenSource.INSTAGRAM_APPLICATION_WEB.ordinal()] = 1;
            r0[AccessTokenSource.INSTAGRAM_CUSTOM_CHROME_TAB.ordinal()] = 2;
            r0[AccessTokenSource.INSTAGRAM_WEB_VIEW.ordinal()] = 3;
            a = r0;
        }
    }

    private static final /* synthetic */ AccessTokenSource[] $values() {
        return new AccessTokenSource[]{NONE, FACEBOOK_APPLICATION_WEB, FACEBOOK_APPLICATION_NATIVE, FACEBOOK_APPLICATION_SERVICE, WEB_VIEW, CHROME_CUSTOM_TAB, TEST_USER, CLIENT_TOKEN, DEVICE_AUTH, INSTAGRAM_APPLICATION_WEB, INSTAGRAM_CUSTOM_CHROME_TAB, INSTAGRAM_WEB_VIEW};
    }

    static {
        NONE = new AccessTokenSource("NONE", 0, false);
        FACEBOOK_APPLICATION_WEB = new AccessTokenSource("FACEBOOK_APPLICATION_WEB", 1, true);
        FACEBOOK_APPLICATION_NATIVE = new AccessTokenSource("FACEBOOK_APPLICATION_NATIVE", 2, true);
        FACEBOOK_APPLICATION_SERVICE = new AccessTokenSource("FACEBOOK_APPLICATION_SERVICE", 3, true);
        WEB_VIEW = new AccessTokenSource("WEB_VIEW", 4, true);
        CHROME_CUSTOM_TAB = new AccessTokenSource("CHROME_CUSTOM_TAB", 5, true);
        TEST_USER = new AccessTokenSource("TEST_USER", 6, true);
        CLIENT_TOKEN = new AccessTokenSource("CLIENT_TOKEN", 7, true);
        DEVICE_AUTH = new AccessTokenSource("DEVICE_AUTH", 8, true);
        INSTAGRAM_APPLICATION_WEB = new AccessTokenSource("INSTAGRAM_APPLICATION_WEB", 9, true);
        INSTAGRAM_CUSTOM_CHROME_TAB = new AccessTokenSource("INSTAGRAM_CUSTOM_CHROME_TAB", 10, true);
        INSTAGRAM_WEB_VIEW = new AccessTokenSource("INSTAGRAM_WEB_VIEW", 11, true);
        $VALUES = $values();
    }

    private AccessTokenSource(String r1, int r2, boolean r3) {
        super(r1, r2);
        this.canExtendToken = r3;
    }

    public static AccessTokenSource valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (AccessTokenSource) Enum.valueOf(AccessTokenSource.class, r1);
    }

    public static AccessTokenSource[] values() {
        AccessTokenSource[] r0 = $VALUES;
        return (AccessTokenSource[]) Arrays.copyOf(r0, r0.length);
    }

    public final boolean canExtendToken() {
        return this.canExtendToken;
    }

    public final boolean fromInstagram() {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 != 2) goto L7;
        return true;
    L7:
        if (r0 == 3) goto L12;
        return false;
    L12:
        return true;
    }
}
