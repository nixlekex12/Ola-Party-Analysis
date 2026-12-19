package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import androidx.annotation.Keep;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class GetPropsPartsResult {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final List<PropsPart> c;

    @Metadata
    public static final enum PartStatus extends Enum<PartStatus> {
        private static final /* synthetic */ PartStatus[] $VALUES = null;
        public static final PartStatus UNKNOWN = null;
        public static final PartStatus VISIBLE = null;
        private final int value;

        private static final /* synthetic */ PartStatus[] $values() {
            return new PartStatus[]{VISIBLE, UNKNOWN};
        }

        static {
            VISIBLE = new PartStatus("VISIBLE", 0, 1);
            UNKNOWN = new PartStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 1, -1);
            $VALUES = $values();
        }

        private PartStatus(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static PartStatus valueOf(String r1) {
            return (PartStatus) Enum.valueOf(PartStatus.class, r1);
        }

        public static PartStatus[] values() {
            return (PartStatus[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata
    public static final enum PartType extends Enum<PartType> {
        private static final /* synthetic */ PartType[] $VALUES = null;
        public static final PartType BACKGROUND = null;
        public static final PartType NEW_BACKGROUND = null;
        public static final PartType UNKNOWN = null;
        private final int value;

        private static final /* synthetic */ PartType[] $values() {
            return new PartType[]{BACKGROUND, NEW_BACKGROUND, UNKNOWN};
        }

        static {
            BACKGROUND = new PartType("BACKGROUND", 0, 1);
            NEW_BACKGROUND = new PartType("NEW_BACKGROUND", 1, 2);
            UNKNOWN = new PartType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2, -1);
            $VALUES = $values();
        }

        private PartType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static PartType valueOf(String r1) {
            return (PartType) Enum.valueOf(PartType.class, r1);
        }

        public static PartType[] values() {
            return (PartType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Keep
    @Metadata
    public static final class PropsPart {
        private final int currencyType;

        @NotNull
        private final String expand;

        @NotNull
        private final String icon;

        @NotNull
        private final String img;
        private final int num;
        private final long partId;

        @NotNull
        private final Map<String, String> partName;

        @NotNull
        private final PartType partType;
        private final int price;

        @NotNull
        private final PartStatus status;

        @NotNull
        private final String svga;

        public PropsPart(long r2, @NotNull PartType r4, @NotNull Map<String, String> r5, int r6, @NotNull String r7, @NotNull String r8, @NotNull PartStatus r9, int r10, int r11, @NotNull String r12, @NotNull String r13) {
            Intrinsics.checkNotNullParameter(r4, "partType");
            Intrinsics.checkNotNullParameter(r5, "partName");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.ICON);
            Intrinsics.checkNotNullParameter(r8, "svga");
            Intrinsics.checkNotNullParameter(r9, "status");
            Intrinsics.checkNotNullParameter(r12, "img");
            Intrinsics.checkNotNullParameter(r13, "expand");
            this.partId = r2;
            this.partType = r4;
            this.partName = r5;
            this.currencyType = r6;
            this.icon = r7;
            this.svga = r8;
            this.status = r9;
            this.num = r10;
            this.price = r11;
            this.img = r12;
            this.expand = r13;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropsPart copy$default(PropsPart r13, long r14, PartType r16, Map r17, int r18, String r19, String r20, PartStatus r21, int r22, int r23, String r24, String r25, int r26, Object r27) {
            if ((r26 & 1) == 0) goto L5;
            long r2 = r13.partId;
        L7:
            if ((r26 & 2) == 0) goto L9;
            PartType r4 = r13.partType;
        L11:
            if ((r26 & 4) == 0) goto L13;
            Map r5 = r13.partName;
        L15:
            if ((r26 & 8) == 0) goto L17;
            int r6 = r13.currencyType;
        L19:
            if ((r26 & 16) == 0) goto L21;
            String r7 = r13.icon;
        L23:
            if ((r26 & 32) == 0) goto L25;
            String r8 = r13.svga;
        L27:
            if ((r26 & 64) == 0) goto L29;
            PartStatus r9 = r13.status;
        L31:
            if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            int r10 = r13.num;
        L35:
            if ((r26 & 256) == 0) goto L37;
            int r11 = r13.price;
        L39:
            if ((r26 & 512) == 0) goto L41;
            String r12 = r13.img;
        L43:
            if ((r26 & Segment.SHARE_MINIMUM) == 0) goto L45;
            String r1 = r13.expand;
        L47:
            return r13.copy(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r1);
        L45:
            r1 = r25;
            goto L47
        L41:
            r12 = r24;
            goto L43
        L37:
            r11 = r23;
            goto L39
        L33:
            r10 = r22;
            goto L35
        L29:
            r9 = r21;
            goto L31
        L25:
            r8 = r20;
            goto L27
        L21:
            r7 = r19;
            goto L23
        L17:
            r6 = r18;
            goto L19
        L13:
            r5 = r17;
            goto L15
        L9:
            r4 = r16;
            goto L11
        L5:
            r2 = r14;
            goto L7
        }

        public final long component1() {
            return this.partId;
        }

        @NotNull
        public final String component10() {
            return this.img;
        }

        @NotNull
        public final String component11() {
            return this.expand;
        }

        @NotNull
        public final PartType component2() {
            return this.partType;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.partName;
        }

        public final int component4() {
            return this.currencyType;
        }

        @NotNull
        public final String component5() {
            return this.icon;
        }

        @NotNull
        public final String component6() {
            return this.svga;
        }

        @NotNull
        public final PartStatus component7() {
            return this.status;
        }

        public final int component8() {
            return this.num;
        }

        public final int component9() {
            return this.price;
        }

        @NotNull
        public final PropsPart copy(long r15, @NotNull PartType r17, @NotNull Map<String, String> r18, int r19, @NotNull String r20, @NotNull String r21, @NotNull PartStatus r22, int r23, int r24, @NotNull String r25, @NotNull String r26) {
            Intrinsics.checkNotNullParameter(r17, "partType");
            Intrinsics.checkNotNullParameter(r18, "partName");
            Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.Notification.ICON);
            Intrinsics.checkNotNullParameter(r21, "svga");
            Intrinsics.checkNotNullParameter(r22, "status");
            Intrinsics.checkNotNullParameter(r25, "img");
            Intrinsics.checkNotNullParameter(r26, "expand");
            return new PropsPart(r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof PropsPart) == true) goto L8;
            return false;
        L8:
            PropsPart r9 = (PropsPart) r8;
            if (this.partId == r9.partId) goto L12;
            return false;
        L12:
            if (this.partType == r9.partType) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.partName, r9.partName) == true) goto L18;
            return false;
        L18:
            if (this.currencyType == r9.currencyType) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.icon, r9.icon) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.svga, r9.svga) == true) goto L27;
            return false;
        L27:
            if (this.status == r9.status) goto L30;
            return false;
        L30:
            if (this.num == r9.num) goto L33;
            return false;
        L33:
            if (this.price == r9.price) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.img, r9.img) == true) goto L39;
            return false;
        L39:
            if (Intrinsics.c(this.expand, r9.expand) == true) goto L41;
            return false;
        L41:
            return true;
        }

        public final int getCurrencyType() {
            return this.currencyType;
        }

        @NotNull
        public final String getExpand() {
            return this.expand;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getImg() {
            return this.img;
        }

        public final int getNum() {
            return this.num;
        }

        public final long getPartId() {
            return this.partId;
        }

        @NotNull
        public final Map<String, String> getPartName() {
            return this.partName;
        }

        @NotNull
        public final PartType getPartType() {
            return this.partType;
        }

        public final int getPrice() {
            return this.price;
        }

        @NotNull
        public final PartStatus getStatus() {
            return this.status;
        }

        @NotNull
        public final String getSvga() {
            return this.svga;
        }

        public int hashCode() {
            return (((((((((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.partId) * 31) + this.partType.hashCode()) * 31) + this.partName.hashCode()) * 31) + this.currencyType) * 31) + this.icon.hashCode()) * 31) + this.svga.hashCode()) * 31) + this.status.hashCode()) * 31) + this.num) * 31) + this.price) * 31) + this.img.hashCode()) * 31) + this.expand.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropsPart(partId=" + this.partId + ", partType=" + this.partType + ", partName=" + this.partName + ", currencyType=" + this.currencyType + ", icon=" + this.icon + ", svga=" + this.svga + ", status=" + this.status + ", num=" + this.num + ", price=" + this.price + ", img=" + this.img + ", expand=" + this.expand + ')';
        }
    }

    public GetPropsPartsResult(int r2, @NotNull String r3, @NotNull List<PropsPart> r4) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "propsParts");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<PropsPart> a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPropsPartsResult) == true) goto L8;
        return false;
    L8:
        GetPropsPartsResult r6 = (GetPropsPartsResult) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPropsPartsResult(result=" + this.a + ", message=" + this.b + ", propsParts=" + this.c + ')';
    }
}
