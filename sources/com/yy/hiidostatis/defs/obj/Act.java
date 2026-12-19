package com.yy.hiidostatis.defs.obj;

/* JADX INFO: loaded from: classes5.dex */
public final enum Act extends Enum<Act> implements com.yy.hiidostatis.defs.interf.a {
    private static final /* synthetic */ Act[] $VALUES = null;
    public static final Act MBSDK_ACTION = null;
    public static final Act MBSDK_APPLIST = null;
    public static final Act MBSDK_APPSFLYER = null;
    public static final Act MBSDK_CRASH = null;
    public static final Act MBSDK_DO = null;
    public static final Act MBSDK_DO1 = null;

    @Deprecated
    public static final Act MBSDK_DO5 = null;
    public static final Act MBSDK_ERROR = null;
    public static final Act MBSDK_EVENT = null;
    public static final Act MBSDK_FAILURE = null;
    public static final Act MBSDK_FBACK = null;
    public static final Act MBSDK_GZIP_BATCH = null;
    public static final Act MBSDK_IM = null;
    public static final Act MBSDK_INSTALL = null;
    public static final Act MBSDK_LAUNCH = null;
    public static final Act MBSDK_LOCATION = null;
    public static final Act MBSDK_LOGIN = null;
    public static final Act MBSDK_PAGE = null;
    public static final Act MBSDK_PAGE_STATE = null;
    public static final Act MBSDK_PUSH = null;
    public static final Act MBSDK_RECENT_APPLIST = null;
    public static final Act MBSDK_REG = null;
    public static final Act MBSDK_REPORT = null;
    public static final Act MBSDK_RUN = null;
    public static final Act MBSDK_SDKDEVICE = null;
    public static final Act MBSDK_SDKLIST = null;
    public static final Act MBSDK_SHARE = null;
    public static final Act MBSDK_SUCCESS = null;
    public static final Act MBSDK_URL_SCHEME = null;
    public static final Act MBSDK_USER_ACTION = null;
    private String name;

    static {
        Act r0 = new Act("MBSDK_INSTALL", 0, "mbsdkinstall");
        MBSDK_INSTALL = r0;
        Act r1 = new Act("MBSDK_RUN", 1, "mbsdkrun");
        MBSDK_RUN = r1;
        Act r3 = new Act("MBSDK_ACTION", 2, "mbsdkaction");
        MBSDK_ACTION = r3;
        Act r5 = new Act("MBSDK_ERROR", 3, "mbsdkerror");
        MBSDK_ERROR = r5;
        Act r7 = new Act("MBSDK_DO", 4, "mbsdkdo");
        MBSDK_DO = r7;
        Act r9 = new Act("MBSDK_DO5", 5, "mbsdkdo5");
        MBSDK_DO5 = r9;
        Act r11 = new Act("MBSDK_DO1", 6, "mbsdkdo1");
        MBSDK_DO1 = r11;
        Act r13 = new Act("MBSDK_LOGIN", 7, "mbsdklogin");
        MBSDK_LOGIN = r13;
        Act r12 = new Act("MBSDK_REG", 8, "mbsdkreg");
        MBSDK_REG = r12;
        Act r10 = new Act("MBSDK_REPORT", 9, "mbsdkreport");
        MBSDK_REPORT = r10;
        Act r8 = new Act("MBSDK_CRASH", 10, "mbsdkcrash");
        MBSDK_CRASH = r8;
        Act r6 = new Act("MBSDK_SUCCESS", 11, "mbsdksuccess");
        MBSDK_SUCCESS = r6;
        Act r4 = new Act("MBSDK_FAILURE", 12, "mbsdkfailure");
        MBSDK_FAILURE = r4;
        Act r2 = new Act("MBSDK_APPLIST", 13, "mbsdkapplist");
        MBSDK_APPLIST = r2;
        Act r14 = new Act("MBSDK_SDKLIST", 14, "mbsdksdklist");
        MBSDK_SDKLIST = r14;
        Act r15 = new Act("MBSDK_SDKDEVICE", 15, "mbsdkdevice");
        MBSDK_SDKDEVICE = r15;
        Act r16 = new Act("MBSDK_LAUNCH", 16, "mbsdklaunch");
        MBSDK_LAUNCH = r16;
        Act r17 = new Act("MBSDK_PAGE", 17, "mbsdkpage");
        MBSDK_PAGE = r17;
        Act r18 = new Act("MBSDK_EVENT", 18, "mbsdkevent");
        MBSDK_EVENT = r18;
        Act r19 = new Act("MBSDK_PUSH", 19, "mbsdkpush");
        MBSDK_PUSH = r19;
        Act r20 = new Act("MBSDK_FBACK", 20, "mbsdkfback");
        MBSDK_FBACK = r20;
        Act r21 = new Act("MBSDK_LOCATION", 21, "mbsdklocation");
        MBSDK_LOCATION = r21;
        Act r22 = new Act("MBSDK_RECENT_APPLIST", 22, "mbsdkrecentapplist");
        MBSDK_RECENT_APPLIST = r22;
        Act r23 = new Act("MBSDK_PAGE_STATE", 23, "mbsdkpagestate");
        MBSDK_PAGE_STATE = r23;
        Act r24 = new Act("MBSDK_GZIP_BATCH", 24, "mbsdkgzipbatch");
        MBSDK_GZIP_BATCH = r24;
        Act r25 = new Act("MBSDK_USER_ACTION", 25, "mbsdkuseraction");
        MBSDK_USER_ACTION = r25;
        Act r26 = new Act("MBSDK_APPSFLYER", 26, "mbsdkappsflyer");
        MBSDK_APPSFLYER = r26;
        Act r27 = new Act("MBSDK_SHARE", 27, "mbsdkshare");
        MBSDK_SHARE = r27;
        Act r28 = new Act("MBSDK_URL_SCHEME", 28, "mbsdkurlscheme");
        MBSDK_URL_SCHEME = r28;
        Act r29 = new Act("MBSDK_IM", 29, "mbsdkim");
        MBSDK_IM = r29;
        $VALUES = new Act[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29};
    }

    private Act(String r1, int r2, String r3) {
        super(r1, r2);
        this.name = r3;
    }

    public static Act valueOf(String r1) {
        return (Act) Enum.valueOf(Act.class, r1);
    }

    public static Act[] values() {
        return (Act[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
