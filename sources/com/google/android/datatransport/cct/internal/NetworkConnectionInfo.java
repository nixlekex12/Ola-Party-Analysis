package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class NetworkConnectionInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract NetworkConnectionInfo build();

        @NonNull
        public abstract Builder setMobileSubtype(@Nullable MobileSubtype r1);

        @NonNull
        public abstract Builder setNetworkType(@Nullable NetworkType r1);
    }

    public static final enum MobileSubtype extends Enum<MobileSubtype> {
        private static final /* synthetic */ MobileSubtype[] $VALUES = null;
        public static final MobileSubtype CDMA = null;
        public static final MobileSubtype COMBINED = null;
        public static final MobileSubtype EDGE = null;
        public static final MobileSubtype EHRPD = null;
        public static final MobileSubtype EVDO_0 = null;
        public static final MobileSubtype EVDO_A = null;
        public static final MobileSubtype EVDO_B = null;
        public static final MobileSubtype GPRS = null;
        public static final MobileSubtype GSM = null;
        public static final MobileSubtype HSDPA = null;
        public static final MobileSubtype HSPA = null;
        public static final MobileSubtype HSPAP = null;
        public static final MobileSubtype HSUPA = null;
        public static final MobileSubtype IDEN = null;
        public static final MobileSubtype IWLAN = null;
        public static final MobileSubtype LTE = null;
        public static final MobileSubtype LTE_CA = null;
        public static final MobileSubtype RTT = null;
        public static final MobileSubtype TD_SCDMA = null;
        public static final MobileSubtype UMTS = null;
        public static final MobileSubtype UNKNOWN_MOBILE_SUBTYPE = null;
        private static final SparseArray<MobileSubtype> valueMap = null;
        private final int value;

        static {
            MobileSubtype r0 = new MobileSubtype("UNKNOWN_MOBILE_SUBTYPE", 0, 0);
            UNKNOWN_MOBILE_SUBTYPE = r0;
            MobileSubtype r1 = new MobileSubtype("GPRS", 1, 1);
            GPRS = r1;
            MobileSubtype r3 = new MobileSubtype("EDGE", 2, 2);
            EDGE = r3;
            MobileSubtype r5 = new MobileSubtype("UMTS", 3, 3);
            UMTS = r5;
            MobileSubtype r7 = new MobileSubtype("CDMA", 4, 4);
            CDMA = r7;
            MobileSubtype r9 = new MobileSubtype("EVDO_0", 5, 5);
            EVDO_0 = r9;
            MobileSubtype r11 = new MobileSubtype("EVDO_A", 6, 6);
            EVDO_A = r11;
            MobileSubtype r13 = new MobileSubtype("RTT", 7, 7);
            RTT = r13;
            MobileSubtype r15 = new MobileSubtype("HSDPA", 8, 8);
            HSDPA = r15;
            MobileSubtype r14 = new MobileSubtype("HSUPA", 9, 9);
            HSUPA = r14;
            MobileSubtype r12 = new MobileSubtype("HSPA", 10, 10);
            HSPA = r12;
            MobileSubtype r10 = new MobileSubtype("IDEN", 11, 11);
            IDEN = r10;
            MobileSubtype r8 = new MobileSubtype("EVDO_B", 12, 12);
            EVDO_B = r8;
            MobileSubtype r6 = new MobileSubtype("LTE", 13, 13);
            LTE = r6;
            MobileSubtype r4 = new MobileSubtype("EHRPD", 14, 14);
            EHRPD = r4;
            MobileSubtype r2 = new MobileSubtype("HSPAP", 15, 15);
            HSPAP = r2;
            MobileSubtype r16 = new MobileSubtype("GSM", 16, 16);
            GSM = r16;
            MobileSubtype r17 = new MobileSubtype("TD_SCDMA", 17, 17);
            TD_SCDMA = r17;
            MobileSubtype r18 = new MobileSubtype("IWLAN", 18, 18);
            IWLAN = r18;
            MobileSubtype r19 = new MobileSubtype("LTE_CA", 19, 19);
            LTE_CA = r19;
            MobileSubtype r20 = new MobileSubtype("COMBINED", 20, 100);
            COMBINED = r20;
            $VALUES = new MobileSubtype[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20};
            SparseArray<MobileSubtype> r21 = new SparseArray();
            valueMap = r21;
            r21.put(0, r0);
            r21.put(1, r1);
            r21.put(2, r3);
            r21.put(3, r5);
            r21.put(4, r7);
            r21.put(5, r9);
            r21.put(6, r11);
            r21.put(7, r13);
            r21.put(8, r15);
            r21.put(9, r14);
            r21.put(10, r12);
            r21.put(11, r10);
            r21.put(12, r8);
            r21.put(13, r6);
            r21.put(14, r4);
            r21.put(15, r2);
            r21.put(16, r16);
            r21.put(17, r17);
            r21.put(18, r18);
            r21.put(19, r19);
        }

        private MobileSubtype(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        @Nullable
        public static MobileSubtype forNumber(int r1) {
            return valueMap.get(r1);
        }

        public static MobileSubtype valueOf(String r1) {
            return (MobileSubtype) Enum.valueOf(MobileSubtype.class, r1);
        }

        public static MobileSubtype[] values() {
            return (MobileSubtype[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public static final enum NetworkType extends Enum<NetworkType> {
        private static final /* synthetic */ NetworkType[] $VALUES = null;
        public static final NetworkType BLUETOOTH = null;
        public static final NetworkType DUMMY = null;
        public static final NetworkType ETHERNET = null;
        public static final NetworkType MOBILE = null;
        public static final NetworkType MOBILE_CBS = null;
        public static final NetworkType MOBILE_DUN = null;
        public static final NetworkType MOBILE_EMERGENCY = null;
        public static final NetworkType MOBILE_FOTA = null;
        public static final NetworkType MOBILE_HIPRI = null;
        public static final NetworkType MOBILE_IA = null;
        public static final NetworkType MOBILE_IMS = null;
        public static final NetworkType MOBILE_MMS = null;
        public static final NetworkType MOBILE_SUPL = null;
        public static final NetworkType NONE = null;
        public static final NetworkType PROXY = null;
        public static final NetworkType VPN = null;
        public static final NetworkType WIFI = null;
        public static final NetworkType WIFI_P2P = null;
        public static final NetworkType WIMAX = null;
        private static final SparseArray<NetworkType> valueMap = null;
        private final int value;

        static {
            NetworkType r0 = new NetworkType("MOBILE", 0, 0);
            MOBILE = r0;
            NetworkType r1 = new NetworkType("WIFI", 1, 1);
            WIFI = r1;
            NetworkType r3 = new NetworkType("MOBILE_MMS", 2, 2);
            MOBILE_MMS = r3;
            NetworkType r5 = new NetworkType("MOBILE_SUPL", 3, 3);
            MOBILE_SUPL = r5;
            NetworkType r7 = new NetworkType("MOBILE_DUN", 4, 4);
            MOBILE_DUN = r7;
            NetworkType r9 = new NetworkType("MOBILE_HIPRI", 5, 5);
            MOBILE_HIPRI = r9;
            NetworkType r11 = new NetworkType("WIMAX", 6, 6);
            WIMAX = r11;
            NetworkType r13 = new NetworkType("BLUETOOTH", 7, 7);
            BLUETOOTH = r13;
            NetworkType r15 = new NetworkType("DUMMY", 8, 8);
            DUMMY = r15;
            NetworkType r14 = new NetworkType("ETHERNET", 9, 9);
            ETHERNET = r14;
            NetworkType r12 = new NetworkType("MOBILE_FOTA", 10, 10);
            MOBILE_FOTA = r12;
            NetworkType r10 = new NetworkType("MOBILE_IMS", 11, 11);
            MOBILE_IMS = r10;
            NetworkType r8 = new NetworkType("MOBILE_CBS", 12, 12);
            MOBILE_CBS = r8;
            NetworkType r6 = new NetworkType("WIFI_P2P", 13, 13);
            WIFI_P2P = r6;
            NetworkType r4 = new NetworkType("MOBILE_IA", 14, 14);
            MOBILE_IA = r4;
            NetworkType r2 = new NetworkType("MOBILE_EMERGENCY", 15, 15);
            MOBILE_EMERGENCY = r2;
            NetworkType r16 = new NetworkType("PROXY", 16, 16);
            PROXY = r16;
            NetworkType r17 = new NetworkType("VPN", 17, 17);
            VPN = r17;
            NetworkType r18 = new NetworkType("NONE", 18, -1);
            NONE = r18;
            $VALUES = new NetworkType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18};
            SparseArray<NetworkType> r19 = new SparseArray();
            valueMap = r19;
            r19.put(0, r0);
            r19.put(1, r1);
            r19.put(2, r3);
            r19.put(3, r5);
            r19.put(4, r7);
            r19.put(5, r9);
            r19.put(6, r11);
            r19.put(7, r13);
            r19.put(8, r15);
            r19.put(9, r14);
            r19.put(10, r12);
            r19.put(11, r10);
            r19.put(12, r8);
            r19.put(13, r6);
            r19.put(14, r4);
            r19.put(15, r2);
            r19.put(16, r16);
            r19.put(17, r17);
            r19.put(-1, r18);
        }

        private NetworkType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        @Nullable
        public static NetworkType forNumber(int r1) {
            return valueMap.get(r1);
        }

        public static NetworkType valueOf(String r1) {
            return (NetworkType) Enum.valueOf(NetworkType.class, r1);
        }

        public static NetworkType[] values() {
            return (NetworkType[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public NetworkConnectionInfo() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_NetworkConnectionInfo.Builder();
    }

    @Nullable
    public abstract MobileSubtype getMobileSubtype();

    @Nullable
    public abstract NetworkType getNetworkType();
}
