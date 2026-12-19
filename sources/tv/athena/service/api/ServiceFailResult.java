package tv.athena.service.api;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ServiceFailResult {
    public static final Companion Companion = null;
    private final int archResult;

    @NotNull
    private final String description;
    private final int fix;
    private final int nagative;
    private final long requestId;
    private int resultCode;
    private final int sdkResult;
    private final int svrResult;

    @NotNull
    private final String traceId;

    @Metadata
    public static final class Code {
        private static final int ARCH_PARSE_ERROR = 800001;
        private static final int BIND_LOAD_FULL = 200406;
        private static final int BIND_NOTREADY_TORETRY = 200300;
        private static final int BIND_OTP_FAIL = 200403;
        private static final int BIND_OTP_TIMEOUT = 200408;
        private static final int BIND_RESOURCE_CONFLICT = 200409;
        private static final int BIND_SUCCESS = 200200;
        public static final Code INSTANCE = null;

        static {
            INSTANCE = new Code();
            BIND_SUCCESS = 200200;
            BIND_NOTREADY_TORETRY = 200300;
            BIND_OTP_FAIL = 200403;
            BIND_OTP_TIMEOUT = 200408;
            BIND_LOAD_FULL = 200406;
            BIND_RESOURCE_CONFLICT = 200409;
            ARCH_PARSE_ERROR = 800001;
        }

        private Code() {
        }

        public final int getARCH_PARSE_ERROR() {
            return ARCH_PARSE_ERROR;
        }

        public final int getBIND_LOAD_FULL() {
            return BIND_LOAD_FULL;
        }

        public final int getBIND_NOTREADY_TORETRY() {
            return BIND_NOTREADY_TORETRY;
        }

        public final int getBIND_OTP_FAIL() {
            return BIND_OTP_FAIL;
        }

        public final int getBIND_OTP_TIMEOUT() {
            return BIND_OTP_TIMEOUT;
        }

        public final int getBIND_RESOURCE_CONFLICT() {
            return BIND_RESOURCE_CONFLICT;
        }

        public final int getBIND_SUCCESS() {
            return BIND_SUCCESS;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final enum FailType extends Enum<FailType> {
        private static final /* synthetic */ FailType[] $VALUES = null;
        public static final FailType SERVICE_ARCH = null;
        public static final FailType SERVICE_SDK = null;
        public static final FailType SERVICE_SERVER = null;
        public static final FailType SUCCESS = null;
        public static final FailType UNKNOWN = null;
        private final int type;

        static {
            FailType r1 = new FailType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, -1);
            UNKNOWN = r1;
            FailType r2 = new FailType("SUCCESS", 1, 0);
            SUCCESS = r2;
            FailType r3 = new FailType("SERVICE_SDK", 2, 1);
            SERVICE_SDK = r3;
            FailType r4 = new FailType("SERVICE_SERVER", 3, 2);
            SERVICE_SERVER = r4;
            FailType r5 = new FailType("SERVICE_ARCH", 4, 8);
            SERVICE_ARCH = r5;
            $VALUES = new FailType[]{r1, r2, r3, r4, r5};
        }

        private FailType(String r1, int r2, int r3) {
            super(r1, r2);
            this.type = r3;
        }

        public static FailType valueOf(String r1) {
            return (FailType) Enum.valueOf(FailType.class, r1);
        }

        public static FailType[] values() {
            return (FailType[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public ServiceFailResult(int r2, int r3, int r4, @NotNull String r5, long r6, @NotNull String r8) {
        Intrinsics.g(r5, "description");
        Intrinsics.g(r8, "traceId");
        this.sdkResult = r2;
        this.svrResult = r3;
        this.archResult = r4;
        this.description = r5;
        this.requestId = r6;
        this.traceId = r8;
        this.fix = 100000;
        this.nagative = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    }

    public /* synthetic */ ServiceFailResult(int r10, int r11, int r12, String r13, long r14, String r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 32) == 0) goto L5;
        String r8 = "";
    L6:
        this(r10, r11, r12, r13, r14, r8);
        return;
    L5:
        r8 = r16;
        goto L6
    }

    private final int getArchCode() {
        int r0 = this.archResult;
        if (r0 >= 0) goto L6;
        return this.nagative - r0;
    L6:
        return r0 % this.fix;
    }

    private final int getArchPre() {
        if (this.archResult != 0) goto L6;
        return 0;
    L6:
        return this.fix * FailType.SERVICE_ARCH.getType();
    }

    private final int getSdkPre() {
        int r0 = this.sdkResult;
        if (r0 != 0) goto L5;
    L8:
        return 0;
    L5:
        if (r0 == 1) goto L8;
        return this.fix * FailType.SERVICE_SDK.getType();
    }

    private final int getSvrPre() {
        if (this.sdkResult != 0) goto L6;
        return 0;
    L6:
        if (this.svrResult < 0) goto L11;
        int r0 = this.fix;
        return FailType.SERVICE_SERVER.getType() * r0;
    L11:
        return 0;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final long getRequestId() {
        return this.requestId;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final int getSdkCode() {
        int r0 = this.sdkResult;
        if (r0 >= 0) goto L6;
        return this.nagative - r0;
    L6:
        if (r0 != 1) goto L11;
        return 0;
    L11:
        return r0 % this.fix;
    }

    public final int getSdkResult() {
        return this.sdkResult;
    }

    public final int getSvrCode() {
        if (this.sdkResult == 0) goto L10;
        int r0 = this.svrResult;
        if (r0 >= 0) goto L9;
        return 0;
    L9:
        return r0 % this.fix;
    L10:
        return 0;
    }

    public final int getSvrResult() {
        return this.svrResult;
    }

    @NotNull
    public final String getTraceId() {
        return this.traceId;
    }

    public final void setResultCode() {
        this.resultCode = ((((getSdkCode() + getSdkPre()) + getSvrCode()) + getSvrPre()) + getArchCode()) + getArchPre();
    }

    public final void setResultCode(int r1) {
        this.resultCode = r1;
    }

    @NotNull
    public String toString() {
        return "ServiceFailResult(sdkResult[sdkResCode]=" + this.sdkResult + ", svrResult[srvResCode]=" + this.svrResult + ", archResult=" + this.archResult + ", getResultCode='" + getResultCode() + "', description='" + this.description + "')";
    }
}
