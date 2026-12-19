package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SubLevelConfig extends AndroidMessage<SubLevelConfig, Builder> {
    public static final ProtoAdapter<SubLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<SubLevelConfig> CREATOR = null;
    public static final String DEFAULT_LEVEL_ICON_BIG_GRAY = "";
    public static final String DEFAULT_LEVEL_ICON_BIG_HL = "";
    public static final String DEFAULT_LEVEL_ICON_BIG_HL_LEVEL = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE_LEVEL = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE_LEVEL_SMALL = "";
    public static final String DEFAULT_LEVEL_ICON_SMALL = "";
    public static final Integer DEFAULT_LEVEL_ID = null;
    public static final String DEFAULT_LEVEL_NAME = "";
    public static final Long DEFAULT_MIN_FANS = null;
    public static final Long DEFAULT_MIN_JINDOU = null;
    public static final Long DEFAULT_MIN_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.PrizeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<PrizeInfo> fix_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String level_icon_big_gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String level_icon_big_hl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String level_icon_big_hl_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String level_icon_middle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String level_icon_middle_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String level_icon_middle_level_small;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String level_icon_small;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String level_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long min_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long min_jindou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long min_seconds;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.PrizeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<PrizeInfo> random_infos;

    public static final class Builder extends Message.Builder<SubLevelConfig, Builder> {
        public List<PrizeInfo> fix_infos;
        public String level_icon_big_gray;
        public String level_icon_big_hl;
        public String level_icon_big_hl_level;
        public String level_icon_middle;
        public String level_icon_middle_level;
        public String level_icon_middle_level_small;
        public String level_icon_small;
        public int level_id;
        public String level_name;
        public long min_fans;
        public long min_jindou;
        public long min_seconds;
        public List<PrizeInfo> random_infos;

        public Builder() {
            this.fix_infos = Internal.newMutableList();
            this.random_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubLevelConfig build() {
            return new SubLevelConfig(Integer.valueOf(this.level_id), this.level_name, this.level_icon_small, this.level_icon_middle, this.level_icon_big_hl_level, this.level_icon_big_hl, this.level_icon_big_gray, Long.valueOf(this.min_seconds), Long.valueOf(this.min_fans), Long.valueOf(this.min_jindou), this.fix_infos, this.random_infos, this.level_icon_middle_level, this.level_icon_middle_level_small, super.buildUnknownFields());
        }

        public Builder fix_infos(List<PrizeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.fix_infos = r1;
            return this;
        }

        public Builder level_icon_big_gray(String r1) {
            this.level_icon_big_gray = r1;
            return this;
        }

        public Builder level_icon_big_hl(String r1) {
            this.level_icon_big_hl = r1;
            return this;
        }

        public Builder level_icon_big_hl_level(String r1) {
            this.level_icon_big_hl_level = r1;
            return this;
        }

        public Builder level_icon_middle(String r1) {
            this.level_icon_middle = r1;
            return this;
        }

        public Builder level_icon_middle_level(String r1) {
            this.level_icon_middle_level = r1;
            return this;
        }

        public Builder level_icon_middle_level_small(String r1) {
            this.level_icon_middle_level_small = r1;
            return this;
        }

        public Builder level_icon_small(String r1) {
            this.level_icon_small = r1;
            return this;
        }

        public Builder level_id(Integer r1) {
            this.level_id = r1.intValue();
            return this;
        }

        public Builder level_name(String r1) {
            this.level_name = r1;
            return this;
        }

        public Builder min_fans(Long r3) {
            this.min_fans = r3.longValue();
            return this;
        }

        public Builder min_jindou(Long r3) {
            this.min_jindou = r3.longValue();
            return this;
        }

        public Builder min_seconds(Long r3) {
            this.min_seconds = r3.longValue();
            return this;
        }

        public Builder random_infos(List<PrizeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.random_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SubLevelConfig> r0 = ProtoAdapter.newMessageAdapter(SubLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL_ID = 0;
        DEFAULT_MIN_SECONDS = 0L;
        DEFAULT_MIN_FANS = 0L;
        DEFAULT_MIN_JINDOU = 0L;
    }

    public SubLevelConfig(Integer r17, String r18, String r19, String r20, String r21, String r22, String r23, Long r24, Long r25, Long r26, List<PrizeInfo> r27, List<PrizeInfo> r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public SubLevelConfig(Integer r4, String r5, String r6, String r7, String r8, String r9, String r10, Long r11, Long r12, Long r13, List<PrizeInfo> r14, List<PrizeInfo> r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.level_id = r4;
        this.level_name = r5;
        this.level_icon_small = r6;
        this.level_icon_middle = r7;
        this.level_icon_big_hl_level = r8;
        this.level_icon_big_hl = r9;
        this.level_icon_big_gray = r10;
        this.min_seconds = r11;
        this.min_fans = r12;
        this.min_jindou = r13;
        this.fix_infos = Internal.immutableCopyOf("fix_infos", r14);
        this.random_infos = Internal.immutableCopyOf("random_infos", r15);
        this.level_icon_middle_level = r16;
        this.level_icon_middle_level_small = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubLevelConfig) == true) goto L8;
        return false;
    L8:
        SubLevelConfig r6 = (SubLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.level_id, r6.level_id) == false) goto L39;
        if (Internal.equals(this.level_name, r6.level_name) == false) goto L39;
        if (Internal.equals(this.level_icon_small, r6.level_icon_small) == false) goto L39;
        if (Internal.equals(this.level_icon_middle, r6.level_icon_middle) == false) goto L39;
        if (Internal.equals(this.level_icon_big_hl_level, r6.level_icon_big_hl_level) == false) goto L39;
        if (Internal.equals(this.level_icon_big_hl, r6.level_icon_big_hl) == false) goto L39;
        if (Internal.equals(this.level_icon_big_gray, r6.level_icon_big_gray) == false) goto L39;
        if (Internal.equals(this.min_seconds, r6.min_seconds) == false) goto L39;
        if (Internal.equals(this.min_fans, r6.min_fans) == false) goto L39;
        if (Internal.equals(this.min_jindou, r6.min_jindou) == false) goto L39;
        if (this.fix_infos.equals(r6.fix_infos) == false) goto L39;
        if (this.random_infos.equals(r6.random_infos) == false) goto L39;
        if (Internal.equals(this.level_icon_middle_level, r6.level_icon_middle_level) == false) goto L39;
        if (Internal.equals(this.level_icon_middle_level_small, r6.level_icon_middle_level_small) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.level_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.level_icon_small;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.level_icon_middle;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.level_icon_big_hl_level;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.level_icon_big_hl;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.level_icon_big_gray;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.min_seconds;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.min_fans;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.min_jindou;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((((r29 + r31) * 37) + this.fix_infos.hashCode()) * 37) + this.random_infos.hashCode()) * 37;
        String r33 = this.level_icon_middle_level;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.level_icon_middle_level_small;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level_id = this.level_id.intValue();
        r0.level_name = this.level_name;
        r0.level_icon_small = this.level_icon_small;
        r0.level_icon_middle = this.level_icon_middle;
        r0.level_icon_big_hl_level = this.level_icon_big_hl_level;
        r0.level_icon_big_hl = this.level_icon_big_hl;
        r0.level_icon_big_gray = this.level_icon_big_gray;
        r0.min_seconds = this.min_seconds.longValue();
        r0.min_fans = this.min_fans.longValue();
        r0.min_jindou = this.min_jindou.longValue();
        r0.fix_infos = Internal.copyOf(this.fix_infos);
        r0.random_infos = Internal.copyOf(this.random_infos);
        r0.level_icon_middle_level = this.level_icon_middle_level;
        r0.level_icon_middle_level_small = this.level_icon_middle_level_small;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
