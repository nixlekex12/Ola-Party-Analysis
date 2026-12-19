package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PrizeInfo extends AndroidMessage<PrizeInfo, Builder> {
    public static final ProtoAdapter<PrizeInfo> ADAPTER = null;
    public static final Parcelable.Creator<PrizeInfo> CREATOR = null;
    public static final Integer DEFAULT_BSS_TYPE = null;
    public static final String DEFAULT_PRIZE_ICON = "";
    public static final Long DEFAULT_PRIZE_ID = null;
    public static final String DEFAULT_PRIZE_NAME = "";
    public static final Integer DEFAULT_PRIZE_NUM = null;
    public static final String DEFAULT_PRIZE_OBJ_ID = "";
    public static final Long DEFAULT_PRIZE_TTL = null;
    public static final String DEFAULT_PRIZE_TTL_AMOUNT = "";
    public static final Integer DEFAULT_PRIZE_TYPE = null;
    public static final Integer DEFAULT_REWARD_RATIO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer bss_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String prize_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long prize_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String prize_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer prize_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String prize_obj_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long prize_ttl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String prize_ttl_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer prize_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer reward_ratio;

    public static final class Builder extends Message.Builder<PrizeInfo, Builder> {
        public int bss_type;
        public String prize_icon;
        public long prize_id;
        public String prize_name;
        public int prize_num;
        public String prize_obj_id;
        public long prize_ttl;
        public String prize_ttl_amount;
        public int prize_type;
        public int reward_ratio;

        public Builder() {
        }

        public Builder bss_type(Integer r1) {
            this.bss_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrizeInfo build() {
            return new PrizeInfo(Long.valueOf(this.prize_id), Integer.valueOf(this.prize_type), this.prize_name, Long.valueOf(this.prize_ttl), this.prize_ttl_amount, Integer.valueOf(this.prize_num), this.prize_icon, this.prize_obj_id, Integer.valueOf(this.bss_type), Integer.valueOf(this.reward_ratio), super.buildUnknownFields());
        }

        public Builder prize_icon(String r1) {
            this.prize_icon = r1;
            return this;
        }

        public Builder prize_id(Long r3) {
            this.prize_id = r3.longValue();
            return this;
        }

        public Builder prize_name(String r1) {
            this.prize_name = r1;
            return this;
        }

        public Builder prize_num(Integer r1) {
            this.prize_num = r1.intValue();
            return this;
        }

        public Builder prize_obj_id(String r1) {
            this.prize_obj_id = r1;
            return this;
        }

        public Builder prize_ttl(Long r3) {
            this.prize_ttl = r3.longValue();
            return this;
        }

        public Builder prize_ttl_amount(String r1) {
            this.prize_ttl_amount = r1;
            return this;
        }

        public Builder prize_type(Integer r1) {
            this.prize_type = r1.intValue();
            return this;
        }

        public Builder reward_ratio(Integer r1) {
            this.reward_ratio = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrizeInfo> r0 = ProtoAdapter.newMessageAdapter(PrizeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIZE_ID = 0L;
        DEFAULT_PRIZE_TYPE = 0;
        DEFAULT_PRIZE_TTL = 0L;
        DEFAULT_PRIZE_NUM = 0;
        DEFAULT_BSS_TYPE = 0;
        DEFAULT_REWARD_RATIO = 0;
    }

    public PrizeInfo(Long r13, Integer r14, String r15, Long r16, String r17, Integer r18, String r19, String r20, Integer r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public PrizeInfo(Long r2, Integer r3, String r4, Long r5, String r6, Integer r7, String r8, String r9, Integer r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.prize_id = r2;
        this.prize_type = r3;
        this.prize_name = r4;
        this.prize_ttl = r5;
        this.prize_ttl_amount = r6;
        this.prize_num = r7;
        this.prize_icon = r8;
        this.prize_obj_id = r9;
        this.bss_type = r10;
        this.reward_ratio = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrizeInfo) == true) goto L8;
        return false;
    L8:
        PrizeInfo r6 = (PrizeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L31;
        if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L31;
        if (Internal.equals(this.prize_name, r6.prize_name) == false) goto L31;
        if (Internal.equals(this.prize_ttl, r6.prize_ttl) == false) goto L31;
        if (Internal.equals(this.prize_ttl_amount, r6.prize_ttl_amount) == false) goto L31;
        if (Internal.equals(this.prize_num, r6.prize_num) == false) goto L31;
        if (Internal.equals(this.prize_icon, r6.prize_icon) == false) goto L31;
        if (Internal.equals(this.prize_obj_id, r6.prize_obj_id) == false) goto L31;
        if (Internal.equals(this.bss_type, r6.bss_type) == false) goto L31;
        if (Internal.equals(this.reward_ratio, r6.reward_ratio) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.prize_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.prize_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.prize_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.prize_ttl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.prize_ttl_amount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.prize_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.prize_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.prize_obj_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.bss_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.reward_ratio;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.prize_id = this.prize_id.longValue();
        r0.prize_type = this.prize_type.intValue();
        r0.prize_name = this.prize_name;
        r0.prize_ttl = this.prize_ttl.longValue();
        r0.prize_ttl_amount = this.prize_ttl_amount;
        r0.prize_num = this.prize_num.intValue();
        r0.prize_icon = this.prize_icon;
        r0.prize_obj_id = this.prize_obj_id;
        r0.bss_type = this.bss_type.intValue();
        r0.reward_ratio = this.reward_ratio.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
