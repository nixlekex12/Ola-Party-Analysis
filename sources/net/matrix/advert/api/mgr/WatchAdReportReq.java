package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WatchAdReportReq extends AndroidMessage<WatchAdReportReq, Builder> {
    public static final ProtoAdapter<WatchAdReportReq> ADAPTER = null;
    public static final Parcelable.Creator<WatchAdReportReq> CREATOR = null;
    public static final Long DEFAULT_ACT_ID = null;
    public static final String DEFAULT_AD_ID = "";
    public static final String DEFAULT_CUS_PARAM = "";
    public static final Long DEFAULT_GROUP_ID = null;
    public static final Long DEFAULT_LOCATION_ID = null;
    public static final String DEFAULT_PC_ID = "";
    public static final String DEFAULT_SEQ_ID = "";
    public static final Integer DEFAULT_SHOW_TYPE = null;
    public static final Long DEFAULT_STRATEGY_ID = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Long DEFAULT_WATCH_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cus_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long location_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String pc_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer show_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long strategy_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long watch_time;

    public static final class Builder extends Message.Builder<WatchAdReportReq, Builder> {
        public long act_id;
        public String ad_id;
        public String cus_param;
        public long group_id;
        public long location_id;
        public String pc_id;
        public String seq_id;
        public int show_type;
        public long strategy_id;
        public String token;
        public long watch_time;

        public Builder() {
        }

        public Builder act_id(Long r3) {
            this.act_id = r3.longValue();
            return this;
        }

        public Builder ad_id(String r1) {
            this.ad_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchAdReportReq build() {
            return new WatchAdReportReq(Long.valueOf(this.location_id), Long.valueOf(this.group_id), Long.valueOf(this.strategy_id), this.ad_id, this.token, this.seq_id, Long.valueOf(this.act_id), Long.valueOf(this.watch_time), this.pc_id, Integer.valueOf(this.show_type), this.cus_param, super.buildUnknownFields());
        }

        public Builder cus_param(String r1) {
            this.cus_param = r1;
            return this;
        }

        public Builder group_id(Long r3) {
            this.group_id = r3.longValue();
            return this;
        }

        public Builder location_id(Long r3) {
            this.location_id = r3.longValue();
            return this;
        }

        public Builder pc_id(String r1) {
            this.pc_id = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder show_type(Integer r1) {
            this.show_type = r1.intValue();
            return this;
        }

        public Builder strategy_id(Long r3) {
            this.strategy_id = r3.longValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder watch_time(Long r3) {
            this.watch_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WatchAdReportReq> r0 = ProtoAdapter.newMessageAdapter(WatchAdReportReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION_ID = 0L;
        DEFAULT_GROUP_ID = 0L;
        DEFAULT_STRATEGY_ID = 0L;
        DEFAULT_ACT_ID = 0L;
        DEFAULT_WATCH_TIME = 0L;
        DEFAULT_SHOW_TYPE = 0;
    }

    public WatchAdReportReq(Long r14, Long r15, Long r16, String r17, String r18, String r19, Long r20, Long r21, String r22, Integer r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public WatchAdReportReq(Long r2, Long r3, Long r4, String r5, String r6, String r7, Long r8, Long r9, String r10, Integer r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.location_id = r2;
        this.group_id = r3;
        this.strategy_id = r4;
        this.ad_id = r5;
        this.token = r6;
        this.seq_id = r7;
        this.act_id = r8;
        this.watch_time = r9;
        this.pc_id = r10;
        this.show_type = r11;
        this.cus_param = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WatchAdReportReq) == true) goto L8;
        return false;
    L8:
        WatchAdReportReq r6 = (WatchAdReportReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L33;
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L33;
        if (Internal.equals(this.strategy_id, r6.strategy_id) == false) goto L33;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L33;
        if (Internal.equals(this.token, r6.token) == false) goto L33;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L33;
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L33;
        if (Internal.equals(this.watch_time, r6.watch_time) == false) goto L33;
        if (Internal.equals(this.pc_id, r6.pc_id) == false) goto L33;
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L33;
        if (Internal.equals(this.cus_param, r6.cus_param) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.location_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.group_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.strategy_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.ad_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.token;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.seq_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.act_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.watch_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.pc_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.show_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.cus_param;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.location_id = this.location_id.longValue();
        r0.group_id = this.group_id.longValue();
        r0.strategy_id = this.strategy_id.longValue();
        r0.ad_id = this.ad_id;
        r0.token = this.token;
        r0.seq_id = this.seq_id;
        r0.act_id = this.act_id.longValue();
        r0.watch_time = this.watch_time.longValue();
        r0.pc_id = this.pc_id;
        r0.show_type = this.show_type.intValue();
        r0.cus_param = this.cus_param;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
