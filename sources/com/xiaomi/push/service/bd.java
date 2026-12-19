package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bd {
    public static String A = "ext_client_attr";
    public static String B = "ext_cloud_attr";
    public static String C = "ext_pkg_name";
    public static String D = "ext_notify_id";
    public static String E = "ext_clicked_button";
    public static String F = "ext_notify_type";
    public static String G = "ext_session";
    public static String H = "sig";
    public static String I = "ext_notify_title";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static String f862J = "ext_notify_description";
    public static String K = "ext_messenger";
    public static String L = "title";
    public static String M = "description";
    public static String N = "notifyId";
    public static String O = "dump";
    public static String a = "1";
    public static String b = "2";
    public static String c = "3";
    public static String d = "com.xiaomi.push.OPEN_CHANNEL";
    public static String e = "com.xiaomi.push.SEND_MESSAGE";
    public static String f = "com.xiaomi.push.SEND_IQ";
    public static String g = "com.xiaomi.push.BATCH_SEND_MESSAGE";
    public static String h = "com.xiaomi.push.SEND_PRES";
    public static String i = "com.xiaomi.push.CLOSE_CHANNEL";
    public static String j = "com.xiaomi.push.FORCE_RECONN";
    public static String k = "com.xiaomi.push.RESET_CONN";
    public static String l = "com.xiaomi.push.UPDATE_CHANNEL_INFO";
    public static String m = "com.xiaomi.push.SEND_STATS";
    public static String n = "com.xiaomi.push.HANDLE_FCM_MSG";
    public static String o = "com.xiaomi.push.CHANGE_HOST";
    public static String p = "miui.intent.action.PARENTS_GUARDIAN_CHANGED";
    public static String q = "com.xiaomi.push.PING_TIMER";
    public static String r = "ext_user_id";
    public static String s = "ext_user_server";
    public static String t = "ext_user_res";
    public static String u = "ext_chid";
    public static String v = "ext_sid";
    public static String w = "ext_token";
    public static String x = "ext_auth_method";
    public static String y = "ext_security";
    public static String z = "ext_kick";

    static {
    }

    public static String a(int r0) {
        switch(r0) {
            case 0: goto L49;
            case 1: goto L47;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            case 8: goto L33;
            case 9: goto L31;
            case 10: goto L29;
            case 11: goto L27;
            case 12: goto L25;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L13;
            case 19: goto L11;
            case 20: goto L9;
            case 21: goto L7;
            case 22: goto L5;
            default: goto L4;
        };
    L5:
        return "ERROR_PING_TIMEOUT";
    L7:
        return "ERROR_BIND_TIMEOUT";
    L9:
        return "ERROR_REDIRECT";
    L11:
        return "ERROR_USER_BLOCKED";
    L13:
        return "ERROR_CONNECTIING_TIMEOUT";
    L15:
        return "ERROR_READ_TIMEOUT";
    L17:
        return "ERROR_SESSION_CHANGED";
    L19:
        return "ERROR_SERVICE_DESTROY";
    L21:
        return "ERROR_THREAD_BLOCK";
    L23:
        return "ERROR_SERVER_STREAM";
    L25:
        return "ERROR_NO_CLIENT";
    L27:
        return "ERROR_RESET";
    L29:
        return "ERROR_SEND_ERROR";
    L31:
        return "ERROR_READ_ERROR";
    L33:
        return "ERROR_RECEIVE_TIMEOUT";
    L35:
        return "ERROR_SERVER_ERROR";
    L37:
        return "ERROR_MULTI_LOGIN";
    L39:
        return "ERROR_AUTH_FAILED";
    L41:
        return "ERROR_ACCESS_DENIED";
    L43:
        return "ERROR_NETWORK_FAILED";
    L45:
        return "ERROR_NETWORK_NOT_AVAILABLE";
    L47:
        return "ERROR_SERVICE_NOT_INSTALLED";
    L49:
        return "ERROR_OK";
    L4:
        return String.valueOf(r0);
    }
}
