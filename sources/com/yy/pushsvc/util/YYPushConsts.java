package com.yy.pushsvc.util;

import com.yy.pushsvc.simplify.AppPushInfo;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushConsts {
    public static String BIND_RELEASE_URL = "https://global-pushsdk.%s/push/RegPushApp";
    public static String BIND_TEST_URL = "https://test-pushsdk.%s/push/RegPushApp";
    public static String LOGIN_RELEASE_URL = "https://global-pushsdk.%s/push/PushLogin";
    public static String LOGIN_TEST_URL = "https://test-pushsdk.%s/push/PushLogin";
    public static String RELEASE_ADD_TAG_URL = "https://global-pushsdk.%s/push/SetTag";
    public static String RELEASE_DELETE_TAG_URL = "https://global-pushsdk.%s/push/DelTag";
    public static String RELEASE_MODEL_URL = "https://push-api.%s/push/api/getAppTemplatesInfoForCDN";
    public static String RELEASE_PULL_URL = "https://push-link.%s/push/pullMsg";
    public static String STATISTICS_RELEASE_URL = "https://global-pushsdk.%s/push/ReportStatistics";
    public static String STATISTICS_TEST_URL = "https://test-pushsdk.%s/push/ReportStatistics";
    public static String TEST_ADD_TAG_URL = "https://test-pushsdk.%s/push/SetTag";
    public static String TEST_DELETE_TAG_URL = "https://test-pushsdk.%s/push/DelTag";
    public static String TEST_MODEL_URL = "https://push-api-test.%s/push/api/getAppTemplatesInfoForCDN";
    public static String TEST_PULL_URL = "https://push-link-test.%s/push/pullMsg";
    public static String TOKEN_RELEASE_URL = "https://global-pushsdk.%s/push/ReportThirdToken";
    public static String TOKEN_TEST_URL = "https://test-pushsdk.%s/push/ReportThirdToken";
    public static String UNBIND_RELEASE_URL = "https://global-pushsdk.%s/push/UnRegPushApp";
    public static String UNBIND_TEST_URL = "https://test-pushsdk.%s/push/UnRegPushApp";

    static {
    }

    public YYPushConsts() {
    }

    public static String finalUrl(String r2, String r3) {
        return String.format(r2, new Object[]{r3});
    }

    public static String getBindUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = BIND_TEST_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = BIND_RELEASE_URL;
        goto L6
    }

    public static String getDeleteTagUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = TEST_DELETE_TAG_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = RELEASE_DELETE_TAG_URL;
        goto L6
    }

    public static String getLoginUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = LOGIN_TEST_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = LOGIN_RELEASE_URL;
        goto L6
    }

    public static String getPullMsgUrl(boolean r0, String r1) {
        if (r0 == false) goto L6;
        String r2 = TEST_PULL_URL;
    L5:
        return finalUrl(r2, r1);
    L6:
        r2 = RELEASE_PULL_URL;
        goto L5
    }

    public static String getPushIdentification() {
        return "PushSdkDefaultLog";
    }

    public static String getSetTagUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = TEST_ADD_TAG_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = RELEASE_ADD_TAG_URL;
        goto L6
    }

    public static String getStatisticUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = STATISTICS_TEST_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = STATISTICS_RELEASE_URL;
        goto L6
    }

    public static String getTemplateUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = TEST_MODEL_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = RELEASE_MODEL_URL;
        goto L6
    }

    public static String getTokenUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = TOKEN_TEST_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = TOKEN_RELEASE_URL;
        goto L6
    }

    public static String getUnbindUrl() {
        if (AppPushInfo.isTestEnv() == false) goto L7;
        String r0 = UNBIND_TEST_URL;
    L6:
        return finalUrl(r0, AppPushInfo.getPushDomain());
    L7:
        r0 = UNBIND_RELEASE_URL;
        goto L6
    }
}
