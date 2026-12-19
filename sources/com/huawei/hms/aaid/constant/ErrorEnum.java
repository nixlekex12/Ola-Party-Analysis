package com.huawei.hms.aaid.constant;

import android.util.SparseArray;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.push.SendException;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: classes4.dex */
public final enum ErrorEnum extends Enum<ErrorEnum> {
    public static final /* synthetic */ ErrorEnum[] $VALUES = null;
    public static final SparseArray<ErrorEnum> ENUM_MAPPER = null;
    public static final ErrorEnum ERROR_3RD_PARTY_INTERNAL_ERROR = null;
    public static final ErrorEnum ERROR_API_NOT_SPECIFIED = null;
    public static final ErrorEnum ERROR_APP_SERVER_NOT_ONLINE = null;
    public static final ErrorEnum ERROR_ARGUMENTS_INVALID = null;
    public static final ErrorEnum ERROR_AUTH_INFO_NOT_EXIST = null;
    public static final ErrorEnum ERROR_AUTO_INITIALIZING = null;
    public static final ErrorEnum ERROR_BIND_SERVICE_SELF_MAPPING = null;
    public static final ErrorEnum ERROR_BUILD_CONTENT_ERROR = null;
    public static final ErrorEnum ERROR_CACHE_SIZE_EXCEED = null;
    public static final ErrorEnum ERROR_CERT_FINGERPRINT_EMPTY = null;
    public static final ErrorEnum ERROR_CERT_FINGERPRINT_ERROR = null;
    public static final ErrorEnum ERROR_CLIENT_API_INVALID = null;
    public static final ErrorEnum ERROR_DELETE_3RD_PARTY_TOKEN_FAILED = null;
    public static final ErrorEnum ERROR_EXECUTE_TIMEOUT = null;
    public static final ErrorEnum ERROR_FETCH_DOMAIN_FAILED = null;
    public static final ErrorEnum ERROR_GET_3RD_PARTY_TOKEN_FAILED = null;
    public static final ErrorEnum ERROR_GET_SCOPE_ERROR = null;
    public static final ErrorEnum ERROR_HMS_CLIENT_API = null;
    public static final ErrorEnum ERROR_HMS_DEVICE_AUTH_FAILED_SELF_MAPPING = null;
    public static final ErrorEnum ERROR_HWID_NOT_LOGIN = null;
    public static final ErrorEnum ERROR_INTERNAL_ERROR = null;
    public static final ErrorEnum ERROR_INVALID_PARAMETERS = null;
    public static final ErrorEnum ERROR_LENGTH = null;
    public static final ErrorEnum ERROR_LENGTH_OLD = null;
    public static final ErrorEnum ERROR_MAIN_THREAD = null;
    public static final ErrorEnum ERROR_MISSING_PROJECT_ID = null;
    public static final ErrorEnum ERROR_MSG_CACHE = null;
    public static final ErrorEnum ERROR_MULTISENDER_NO_RIGHT = null;
    public static final ErrorEnum ERROR_NAMING_INVALID = null;
    public static final ErrorEnum ERROR_NOT_ALLOW_CROSS_APPLY = null;
    public static final ErrorEnum ERROR_NOT_IN_SERVICE = null;
    public static final ErrorEnum ERROR_NOT_SUPPORT_SUB_USER = null;
    public static final ErrorEnum ERROR_NO_CONNECTION_ID = null;
    public static final ErrorEnum ERROR_NO_CONNECTION_ID_OLD = null;
    public static final ErrorEnum ERROR_NO_DEVICE_ID_TYPE = null;
    public static final ErrorEnum ERROR_NO_DEVICE_ID_TYPE_OLD = null;
    public static final ErrorEnum ERROR_NO_NETWORK = null;
    public static final ErrorEnum ERROR_NO_NETWORK_OLD = null;
    public static final ErrorEnum ERROR_NO_RIGHT = null;
    public static final ErrorEnum ERROR_NO_RIGHT_SELF_MAPPING = null;
    public static final ErrorEnum ERROR_NO_TOKEN = null;
    public static final ErrorEnum ERROR_NO_TOKENSIGN = null;
    public static final ErrorEnum ERROR_NO_TOKEN_OLD = null;
    public static final ErrorEnum ERROR_OPERATION_NOT_SUPPORTED = null;
    public static final ErrorEnum ERROR_OPER_IN_CHILD_PROCESS = null;
    public static final ErrorEnum ERROR_OVER_FLOW_CONTROL_SIZE = null;
    public static final ErrorEnum ERROR_PARAM_INVALID = null;
    public static final ErrorEnum ERROR_PERMISSION_EXPIRED = null;
    public static final ErrorEnum ERROR_PERMISSION_LIST_EMPTY = null;
    public static final ErrorEnum ERROR_PERMISSION_NOT_AUTHORIZED = null;
    public static final ErrorEnum ERROR_PERMISSION_NOT_EXIST = null;
    public static final ErrorEnum ERROR_PROFILE_EXCEED = null;
    public static final ErrorEnum ERROR_PUSH_ARGUMENTS_INVALID = null;
    public static final ErrorEnum ERROR_PUSH_CLIENT_API_INVALID = null;
    public static final ErrorEnum ERROR_PUSH_EXECUTE_TIMEOUT = null;
    public static final ErrorEnum ERROR_PUSH_INTERNAL_ERROR = null;
    public static final ErrorEnum ERROR_PUSH_NAMING_INVALID = null;
    public static final ErrorEnum ERROR_PUSH_NOT_IN_SERVICE = null;
    public static final ErrorEnum ERROR_PUSH_SERVER = null;
    public static final ErrorEnum ERROR_PUSH_SERVER_OLD = null;
    public static final ErrorEnum ERROR_RESTRICT_GET_TOKEN = null;
    public static final ErrorEnum ERROR_RETRY_LATER_SELF_MAPPING = null;
    public static final ErrorEnum ERROR_SCOPE_LIST_EMPTY = null;
    public static final ErrorEnum ERROR_SEND_SELF_MAPPING = null;
    public static final ErrorEnum ERROR_SERVICE_NOT_AVAILABLE = null;
    public static final ErrorEnum ERROR_SESSION_INVALID = null;
    public static final ErrorEnum ERROR_SIZE = null;
    public static final ErrorEnum ERROR_SPUSH_ESSION_INVALID = null;
    public static final ErrorEnum ERROR_STORAGE_LOCATION_EMPTY = null;
    public static final ErrorEnum ERROR_TOKENSIGN_VALID = null;
    public static final ErrorEnum ERROR_TOKEN_DECRYPT = null;
    public static final ErrorEnum ERROR_TOKEN_URL_EMPTY = null;
    public static final ErrorEnum ERROR_TOO_MANY_MESSAGES = null;
    public static final ErrorEnum ERROR_TOPIC_EXCEED = null;
    public static final ErrorEnum ERROR_TOPIC_SEND = null;
    public static final ErrorEnum ERROR_TTL_EXCEEDED = null;
    public static final ErrorEnum ERROR_UNKNOWN = null;
    public static final ErrorEnum ERROR_UPSTREAM_DEVICE_NOT_IN_GROUP = null;
    public static final ErrorEnum ERROR_UPSTREAM_STORAGE_LOCATION_EMPTY = null;
    public static final ErrorEnum ERROR_UPSTREAM_TOKENSIGN_VALID = null;
    public static final ErrorEnum ERROR_UPSTREAM_TOKEN_DECRYPT = null;
    public static final ErrorEnum SUCCESS = null;
    public int externalCode;
    public int internalCode;
    public String message;

    static {
        ErrorEnum r6 = new ErrorEnum("SUCCESS", 0, 0, 0, "success");
        SUCCESS = r6;
        ErrorEnum r0 = new ErrorEnum("ERROR_NO_TOKEN", 1, 800000000, SendException.ERROR_NO_TOKEN, "token missing");
        ERROR_NO_TOKEN = r0;
        ErrorEnum r1 = new ErrorEnum("ERROR_NO_TOKENSIGN", 2, 800000001, SendException.ERROR_TOKEN_INVALID, "token invalid");
        ERROR_NO_TOKENSIGN = r1;
        ErrorEnum r2 = new ErrorEnum("ERROR_NO_NETWORK", 3, 800000002, SendException.ERROR_NO_NETWORK, "no network");
        ERROR_NO_NETWORK = r2;
        ErrorEnum r3 = new ErrorEnum("ERROR_SERVICE_NOT_AVAILABLE", 4, 800000003, SendException.ERROR_SERVICE_NOT_AVAILABLE, "service not available");
        ERROR_SERVICE_NOT_AVAILABLE = r3;
        ErrorEnum r4 = new ErrorEnum("ERROR_PUSH_SERVER", 5, 800000004, SendException.ERROR_PUSH_SERVER, "push server error");
        ERROR_PUSH_SERVER = r4;
        ErrorEnum r5 = new ErrorEnum("ERROR_UNKNOWN", 6, 800000005, SendException.ERROR_UNKNOWN, "unknown error");
        ERROR_UNKNOWN = r5;
        ErrorEnum r13 = new ErrorEnum("ERROR_NO_RIGHT", 7, 800100000, 907122036, "no right");
        ERROR_NO_RIGHT = r13;
        ErrorEnum r7 = new ErrorEnum("ERROR_NO_CONNECTION_ID", 8, 800100001, 907122037, "get token error");
        ERROR_NO_CONNECTION_ID = r7;
        ErrorEnum r8 = new ErrorEnum("ERROR_LENGTH", 9, 800100002, 907122037, "get token error");
        ERROR_LENGTH = r8;
        ErrorEnum r9 = new ErrorEnum("ERROR_NO_DEVICE_ID_TYPE", 10, 800100003, 907122037, "get token error");
        ERROR_NO_DEVICE_ID_TYPE = r9;
        ErrorEnum r10 = new ErrorEnum("ERROR_PARAM_INVALID", 11, 800100004, 907122037, "get token error");
        ERROR_PARAM_INVALID = r10;
        ErrorEnum r11 = new ErrorEnum("ERROR_TOKEN_URL_EMPTY", 12, 800100005, 907122037, "get token error");
        ERROR_TOKEN_URL_EMPTY = r11;
        ErrorEnum r12 = new ErrorEnum("ERROR_NOT_ALLOW_CROSS_APPLY", 13, 800100006, 907122053, "Failed to apply for the token. Cross-region application is not allowed.");
        ERROR_NOT_ALLOW_CROSS_APPLY = r12;
        ErrorEnum r20 = new ErrorEnum("ERROR_MULTISENDER_NO_RIGHT", 14, 800100007, 907122039, "Failed to apply for the token. No multisender right.");
        ERROR_MULTISENDER_NO_RIGHT = r20;
        ErrorEnum r14 = new ErrorEnum("ERROR_TOKEN_DECRYPT", 15, 800200001, SendException.ERROR_TOKEN_INVALID, "token invalid");
        ERROR_TOKEN_DECRYPT = r14;
        ErrorEnum r15 = new ErrorEnum("ERROR_TOKENSIGN_VALID", 16, 800200002, SendException.ERROR_TOKEN_INVALID, "token invalid");
        ERROR_TOKENSIGN_VALID = r15;
        ErrorEnum r16 = new ErrorEnum("ERROR_TOPIC_EXCEED", 17, 800200003, 907122034, "topic exceed");
        ERROR_TOPIC_EXCEED = r16;
        ErrorEnum r17 = new ErrorEnum("ERROR_TOPIC_SEND", 18, 800200004, 907122035, "topic send error");
        ERROR_TOPIC_SEND = r17;
        ErrorEnum r18 = new ErrorEnum("ERROR_STORAGE_LOCATION_EMPTY", 19, 800200005, 907122038, "storage location is empty or invalid");
        ERROR_STORAGE_LOCATION_EMPTY = r18;
        ErrorEnum r19 = new ErrorEnum("ERROR_SIZE", 20, 800300000, SendException.ERROR_SIZE, "message size error");
        ERROR_SIZE = r19;
        ErrorEnum r27 = new ErrorEnum("ERROR_INVALID_PARAMETERS", 21, 800300001, SendException.ERROR_INVALID_PARAMETERS, "parameter invalid");
        ERROR_INVALID_PARAMETERS = r27;
        ErrorEnum r21 = new ErrorEnum("ERROR_TOO_MANY_MESSAGES", 22, 800300002, SendException.ERROR_TOO_MANY_MESSAGES, "too many messages");
        ERROR_TOO_MANY_MESSAGES = r21;
        ErrorEnum r22 = new ErrorEnum("ERROR_TTL_EXCEEDED", 23, 800300003, SendException.ERROR_TTL_EXCEEDED, "ttl exceed");
        ERROR_TTL_EXCEEDED = r22;
        ErrorEnum r23 = new ErrorEnum("ERROR_UPSTREAM_TOKEN_DECRYPT", 24, 800300004, SendException.ERROR_TOKEN_INVALID, "token invalid");
        ERROR_UPSTREAM_TOKEN_DECRYPT = r23;
        ErrorEnum r24 = new ErrorEnum("ERROR_UPSTREAM_TOKENSIGN_VALID", 25, 800300005, SendException.ERROR_TOKEN_INVALID, "token invalid");
        ERROR_UPSTREAM_TOKENSIGN_VALID = r24;
        ErrorEnum r25 = new ErrorEnum("ERROR_UPSTREAM_DEVICE_NOT_IN_GROUP", 26, 800300006, 907122057, "device not in device group");
        ERROR_UPSTREAM_DEVICE_NOT_IN_GROUP = r25;
        ErrorEnum r26 = new ErrorEnum("ERROR_UPSTREAM_STORAGE_LOCATION_EMPTY", 27, 800300007, 907122038, "storage location is empty or invalid");
        ERROR_UPSTREAM_STORAGE_LOCATION_EMPTY = r26;
        ErrorEnum r34 = new ErrorEnum("ERROR_CACHE_SIZE_EXCEED", 28, 800300008, 907122058, "cache size exceeds threshold");
        ERROR_CACHE_SIZE_EXCEED = r34;
        ErrorEnum r28 = new ErrorEnum("ERROR_MSG_CACHE", 29, 800300009, 907122059, "message is cached");
        ERROR_MSG_CACHE = r28;
        ErrorEnum r29 = new ErrorEnum("ERROR_APP_SERVER_NOT_ONLINE", 30, 800300010, 907122060, "app server is not online.");
        ERROR_APP_SERVER_NOT_ONLINE = r29;
        ErrorEnum r30 = new ErrorEnum("ERROR_OVER_FLOW_CONTROL_SIZE", 31, 800300011, 907122061, "frequency of message is over flow control size.");
        ERROR_OVER_FLOW_CONTROL_SIZE = r30;
        ErrorEnum r31 = new ErrorEnum("ERROR_PUSH_ARGUMENTS_INVALID", 32, 807135000, CommonCode.ErrorCode.ARGUMENTS_INVALID, "arguments invalid");
        ERROR_PUSH_ARGUMENTS_INVALID = r31;
        ErrorEnum r32 = new ErrorEnum("ERROR_PUSH_INTERNAL_ERROR", 33, 807135001, CommonCode.ErrorCode.INTERNAL_ERROR, "internal error");
        ERROR_PUSH_INTERNAL_ERROR = r32;
        ErrorEnum r33 = new ErrorEnum("ERROR_PUSH_NAMING_INVALID", 34, 807135002, CommonCode.ErrorCode.NAMING_INVALID, "naming invalid");
        ERROR_PUSH_NAMING_INVALID = r33;
        ErrorEnum r41 = new ErrorEnum("ERROR_PUSH_CLIENT_API_INVALID", 35, 807135003, CommonCode.ErrorCode.CLIENT_API_INVALID, "client api invalid");
        ERROR_PUSH_CLIENT_API_INVALID = r41;
        ErrorEnum r35 = new ErrorEnum("ERROR_PUSH_EXECUTE_TIMEOUT", 36, 807135004, CommonCode.ErrorCode.EXECUTE_TIMEOUT, "execute timeout");
        ERROR_PUSH_EXECUTE_TIMEOUT = r35;
        ErrorEnum r36 = new ErrorEnum("ERROR_PUSH_NOT_IN_SERVICE", 37, 807135005, CommonCode.ErrorCode.NOT_IN_SERVICE, "not int service");
        ERROR_PUSH_NOT_IN_SERVICE = r36;
        ErrorEnum r37 = new ErrorEnum("ERROR_SPUSH_ESSION_INVALID", 38, 807135006, CommonCode.ErrorCode.SESSION_INVALID, "session invalid");
        ERROR_SPUSH_ESSION_INVALID = r37;
        ErrorEnum r38 = new ErrorEnum("ERROR_ARGUMENTS_INVALID", 39, CommonCode.ErrorCode.ARGUMENTS_INVALID, CommonCode.ErrorCode.ARGUMENTS_INVALID, "arguments invalid");
        ERROR_ARGUMENTS_INVALID = r38;
        ErrorEnum r39 = new ErrorEnum("ERROR_INTERNAL_ERROR", 40, CommonCode.ErrorCode.INTERNAL_ERROR, CommonCode.ErrorCode.INTERNAL_ERROR, "internal error");
        ERROR_INTERNAL_ERROR = r39;
        ErrorEnum r40 = new ErrorEnum("ERROR_NAMING_INVALID", 41, CommonCode.ErrorCode.NAMING_INVALID, CommonCode.ErrorCode.NAMING_INVALID, "naming invalid");
        ERROR_NAMING_INVALID = r40;
        ErrorEnum r48 = new ErrorEnum("ERROR_CLIENT_API_INVALID", 42, CommonCode.ErrorCode.CLIENT_API_INVALID, CommonCode.ErrorCode.CLIENT_API_INVALID, "client api invalid");
        ERROR_CLIENT_API_INVALID = r48;
        ErrorEnum r42 = new ErrorEnum("ERROR_EXECUTE_TIMEOUT", 43, CommonCode.ErrorCode.EXECUTE_TIMEOUT, CommonCode.ErrorCode.EXECUTE_TIMEOUT, "execute timeout");
        ERROR_EXECUTE_TIMEOUT = r42;
        ErrorEnum r43 = new ErrorEnum("ERROR_NOT_IN_SERVICE", 44, CommonCode.ErrorCode.NOT_IN_SERVICE, CommonCode.ErrorCode.NOT_IN_SERVICE, "not int service");
        ERROR_NOT_IN_SERVICE = r43;
        ErrorEnum r44 = new ErrorEnum("ERROR_SESSION_INVALID", 45, CommonCode.ErrorCode.SESSION_INVALID, CommonCode.ErrorCode.SESSION_INVALID, "session invalid");
        ERROR_SESSION_INVALID = r44;
        ErrorEnum r45 = new ErrorEnum("ERROR_API_NOT_SPECIFIED", 46, 1002, 1002, "API not specified");
        ERROR_API_NOT_SPECIFIED = r45;
        ErrorEnum r46 = new ErrorEnum("ERROR_GET_SCOPE_ERROR", 47, AuthCode.ErrorCode.GET_SCOPE_ERROR, AuthCode.ErrorCode.GET_SCOPE_ERROR, "get scope error");
        ERROR_GET_SCOPE_ERROR = r46;
        ErrorEnum r47 = new ErrorEnum("ERROR_SCOPE_LIST_EMPTY", 48, AuthCode.ErrorCode.SCOPE_LIST_EMPTY, AuthCode.ErrorCode.SCOPE_LIST_EMPTY, "scope list empty");
        ERROR_SCOPE_LIST_EMPTY = r47;
        ErrorEnum r55 = new ErrorEnum("ERROR_CERT_FINGERPRINT_EMPTY", 49, AuthCode.ErrorCode.CERT_FINGERPRINT_EMPTY, AuthCode.ErrorCode.CERT_FINGERPRINT_EMPTY, "certificate fingerprint empty");
        ERROR_CERT_FINGERPRINT_EMPTY = r55;
        ErrorEnum r49 = new ErrorEnum("ERROR_PERMISSION_LIST_EMPTY", 50, AuthCode.ErrorCode.PERMISSION_LIST_EMPTY, AuthCode.ErrorCode.PERMISSION_LIST_EMPTY, "permission list empty");
        ERROR_PERMISSION_LIST_EMPTY = r49;
        ErrorEnum r50 = new ErrorEnum("ERROR_AUTH_INFO_NOT_EXIST", 51, 6002, 6002, "auth info not exist");
        ERROR_AUTH_INFO_NOT_EXIST = r50;
        ErrorEnum r51 = new ErrorEnum("ERROR_CERT_FINGERPRINT_ERROR", 52, 6003, 6003, "certificate fingerprint error");
        ERROR_CERT_FINGERPRINT_ERROR = r51;
        ErrorEnum r52 = new ErrorEnum("ERROR_PERMISSION_NOT_EXIST", 53, AuthCode.StatusCode.PERMISSION_NOT_EXIST, AuthCode.StatusCode.PERMISSION_NOT_EXIST, "permission not exist");
        ERROR_PERMISSION_NOT_EXIST = r52;
        ErrorEnum r53 = new ErrorEnum("ERROR_PERMISSION_NOT_AUTHORIZED", 54, AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED, AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED, "permission not authorized");
        ERROR_PERMISSION_NOT_AUTHORIZED = r53;
        ErrorEnum r54 = new ErrorEnum("ERROR_PERMISSION_EXPIRED", 55, AuthCode.StatusCode.PERMISSION_EXPIRED, AuthCode.StatusCode.PERMISSION_EXPIRED, "permission expired");
        ERROR_PERMISSION_EXPIRED = r54;
        ErrorEnum r62 = new ErrorEnum("ERROR_NO_NETWORK_OLD", 56, 907122005, SendException.ERROR_NO_NETWORK, "no network");
        ERROR_NO_NETWORK_OLD = r62;
        ErrorEnum r56 = new ErrorEnum("ERROR_NO_RIGHT_SELF_MAPPING", 57, 907122011, 907122036, "no right");
        ERROR_NO_RIGHT_SELF_MAPPING = r56;
        ErrorEnum r57 = new ErrorEnum("ERROR_NO_CONNECTION_ID_OLD", 58, 907122012, 907122037, "get token error");
        ERROR_NO_CONNECTION_ID_OLD = r57;
        ErrorEnum r58 = new ErrorEnum("ERROR_LENGTH_OLD", 59, 907122013, 907122037, "get token error");
        ERROR_LENGTH_OLD = r58;
        ErrorEnum r59 = new ErrorEnum("ERROR_NO_DEVICE_ID_TYPE_OLD", 60, 907122014, 907122037, "get token error");
        ERROR_NO_DEVICE_ID_TYPE_OLD = r59;
        ErrorEnum r60 = new ErrorEnum("ERROR_PUSH_SERVER_OLD", 61, 907122017, SendException.ERROR_PUSH_SERVER, "push server error");
        ERROR_PUSH_SERVER_OLD = r60;
        ErrorEnum r61 = new ErrorEnum("ERROR_NO_TOKEN_OLD", 62, 907122019, SendException.ERROR_NO_TOKEN, "token missing");
        ERROR_NO_TOKEN_OLD = r61;
        ErrorEnum r69 = new ErrorEnum("ERROR_HMS_CLIENT_API", 63, 907122048, 907122048, "HMS client api invalid");
        ERROR_HMS_CLIENT_API = r69;
        ErrorEnum r63 = new ErrorEnum("ERROR_OPERATION_NOT_SUPPORTED", 64, 907122049, 907122049, "operation not supported");
        ERROR_OPERATION_NOT_SUPPORTED = r63;
        ErrorEnum r64 = new ErrorEnum("ERROR_MAIN_THREAD", 65, 907122050, 907122050, "operation in MAIN thread prohibited");
        ERROR_MAIN_THREAD = r64;
        ErrorEnum r65 = new ErrorEnum("ERROR_HMS_DEVICE_AUTH_FAILED_SELF_MAPPING", 66, 907122051, 907122051, "device certificate auth fail");
        ERROR_HMS_DEVICE_AUTH_FAILED_SELF_MAPPING = r65;
        ErrorEnum r66 = new ErrorEnum("ERROR_BIND_SERVICE_SELF_MAPPING", 67, 907122052, 907122052, "bind service failed.");
        ERROR_BIND_SERVICE_SELF_MAPPING = r66;
        ErrorEnum r67 = new ErrorEnum("ERROR_AUTO_INITIALIZING", 68, 907122054, 907122054, "push kit initializing, try again later");
        ERROR_AUTO_INITIALIZING = r67;
        ErrorEnum r68 = new ErrorEnum("ERROR_RETRY_LATER_SELF_MAPPING", 69, 907122055, 907122055, "System busy, please retry later.");
        ERROR_RETRY_LATER_SELF_MAPPING = r68;
        ErrorEnum r76 = new ErrorEnum("ERROR_SEND_SELF_MAPPING", 70, 907122056, 907122056, "send error.");
        ERROR_SEND_SELF_MAPPING = r76;
        ErrorEnum r70 = new ErrorEnum("ERROR_MISSING_PROJECT_ID", 71, 907122064, 907122064, "agc connect services config missing project id");
        ERROR_MISSING_PROJECT_ID = r70;
        ErrorEnum r71 = new ErrorEnum("ERROR_RESTRICT_GET_TOKEN", 72, 800100014, 907122065, "restrict get token");
        ERROR_RESTRICT_GET_TOKEN = r71;
        ErrorEnum r72 = new ErrorEnum("ERROR_GET_3RD_PARTY_TOKEN_FAILED", 73, 907122101, 907122101, "get 3rd-party token failed.");
        ERROR_GET_3RD_PARTY_TOKEN_FAILED = r72;
        ErrorEnum r73 = new ErrorEnum("ERROR_DELETE_3RD_PARTY_TOKEN_FAILED", 74, 907122102, 907122102, "delete 3rd-party token failed.");
        ERROR_DELETE_3RD_PARTY_TOKEN_FAILED = r73;
        ErrorEnum r74 = new ErrorEnum("ERROR_3RD_PARTY_INTERNAL_ERROR", 75, 907122103, 907122103, "3rd-party internal error.");
        ERROR_3RD_PARTY_INTERNAL_ERROR = r74;
        ErrorEnum r75 = new ErrorEnum("ERROR_FETCH_DOMAIN_FAILED", 76, 907135104, 907135104, "fetch domain failed.");
        ERROR_FETCH_DOMAIN_FAILED = r75;
        ErrorEnum r83 = new ErrorEnum("ERROR_BUILD_CONTENT_ERROR", 77, 907122105, 907122105, "build content error.");
        ERROR_BUILD_CONTENT_ERROR = r83;
        ErrorEnum r77 = new ErrorEnum("ERROR_HWID_NOT_LOGIN", 78, 907122066, 907122066, "account logout");
        ERROR_HWID_NOT_LOGIN = r77;
        ErrorEnum r78 = new ErrorEnum("ERROR_PROFILE_EXCEED", 79, 800400000, 907122067, "profile num over limit");
        ERROR_PROFILE_EXCEED = r78;
        ErrorEnum r79 = new ErrorEnum("ERROR_OPER_IN_CHILD_PROCESS", 80, 907122068, 907122068, "Operations in child processes are not supported.");
        ERROR_OPER_IN_CHILD_PROCESS = r79;
        ErrorEnum r80 = new ErrorEnum("ERROR_NOT_SUPPORT_SUB_USER", 81, 907122069, 907122069, "Operations on sub-users are not supported.");
        ERROR_NOT_SUPPORT_SUB_USER = r80;
        $VALUES = new ErrorEnum[]{r6, r0, r1, r2, r3, r4, r5, r13, r7, r8, r9, r10, r11, r12, r20, r14, r15, r16, r17, r18, r19, r27, r21, r22, r23, r24, r25, r26, r34, r28, r29, r30, r31, r32, r33, r41, r35, r36, r37, r38, r39, r40, r48, r42, r43, r44, r45, r46, r47, r55, r49, r50, r51, r52, r53, r54, r62, r56, r57, r58, r59, r60, r61, r69, r63, r64, r65, r66, r67, r68, r76, r70, r71, r72, r73, r74, r75, r83, r77, r78, r79, r80};
        ENUM_MAPPER = new SparseArray();
        ErrorEnum[] r81 = values();
        int r82 = r81.length;
        int r84 = 0;
    L3:
        if (r84 >= r82) goto L5;
        ErrorEnum r85 = r81[r84];
        SparseArray<ErrorEnum> r86 = ENUM_MAPPER;
        r86.put(r85.internalCode, r85);
        r86.put(r85.externalCode, r85);
        r84 = r84 + 1;
        goto L3
    }

    public ErrorEnum(String r1, int r2, int r3, int r4, String r5) {
        super(r1, r2);
        this.internalCode = r3;
        this.externalCode = r4;
        this.message = r5;
    }

    public static ErrorEnum fromCode(int r2) {
        return ENUM_MAPPER.get(r2, ERROR_UNKNOWN);
    }

    public static ErrorEnum valueOf(String r1) {
        return (ErrorEnum) Enum.valueOf(ErrorEnum.class, r1);
    }

    public static ErrorEnum[] values() {
        return (ErrorEnum[]) $VALUES.clone();
    }

    public int getExternalCode() {
        return this.externalCode;
    }

    public int getInternalCode() {
        return this.internalCode;
    }

    public String getMessage() {
        return this.message;
    }

    public ApiException toApiException() {
        return new ApiException(new Status(getExternalCode(), getMessage()));
    }
}
