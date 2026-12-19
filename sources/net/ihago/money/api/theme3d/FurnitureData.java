package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FurnitureData extends AndroidMessage<FurnitureData, Builder> {
    public static final ProtoAdapter<FurnitureData> ADAPTER = null;
    public static final Parcelable.Creator<FurnitureData> CREATOR = null;
    public static final Long DEFAULT_END_TS = null;
    public static final Long DEFAULT_FUR_ID = null;
    public static final Integer DEFAULT_FUR_TYPE = null;
    public static final Integer DEFAULT_LV_TARGET = null;
    public static final Long DEFAULT_NEXT_UPGRADE_ID = null;
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_START_TS = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureLvMeta#ADAPTER", tag = 1)
    public final FurnitureLvMeta curr;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long end_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long fur_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer fur_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer lv_target;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureLvMeta#ADAPTER", tag = 2)
    public final FurnitureLvMeta next;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long next_upgrade_id;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureLvMeta#ADAPTER", tag = 3)
    public final FurnitureLvMeta outer_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long start_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String theme_id;

    public static final class Builder extends Message.Builder<FurnitureData, Builder> {
        public FurnitureLvMeta curr;
        public long end_ts;
        public long fur_id;
        public int fur_type;
        public int lv_target;
        public FurnitureLvMeta next;
        public long next_upgrade_id;
        public FurnitureLvMeta outer_show;
        public long remain_seconds;
        public long start_ts;
        public int status;
        public String theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FurnitureData build() {
            return new FurnitureData(this.curr, this.next, this.outer_show, Long.valueOf(this.fur_id), Integer.valueOf(this.fur_type), Integer.valueOf(this.lv_target), Long.valueOf(this.start_ts), Long.valueOf(this.end_ts), Long.valueOf(this.remain_seconds), Integer.valueOf(this.status), this.theme_id, Long.valueOf(this.next_upgrade_id), super.buildUnknownFields());
        }

        public Builder curr(FurnitureLvMeta r1) {
            this.curr = r1;
            return this;
        }

        public Builder end_ts(Long r3) {
            this.end_ts = r3.longValue();
            return this;
        }

        public Builder fur_id(Long r3) {
            this.fur_id = r3.longValue();
            return this;
        }

        public Builder fur_type(Integer r1) {
            this.fur_type = r1.intValue();
            return this;
        }

        public Builder lv_target(Integer r1) {
            this.lv_target = r1.intValue();
            return this;
        }

        public Builder next(FurnitureLvMeta r1) {
            this.next = r1;
            return this;
        }

        public Builder next_upgrade_id(Long r3) {
            this.next_upgrade_id = r3.longValue();
            return this;
        }

        public Builder outer_show(FurnitureLvMeta r1) {
            this.outer_show = r1;
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }

        public Builder start_ts(Long r3) {
            this.start_ts = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FurnitureData> r0 = ProtoAdapter.newMessageAdapter(FurnitureData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FUR_ID = 0L;
        DEFAULT_FUR_TYPE = 0;
        DEFAULT_LV_TARGET = 0;
        DEFAULT_START_TS = 0L;
        DEFAULT_END_TS = 0L;
        DEFAULT_REMAIN_SECONDS = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_NEXT_UPGRADE_ID = 0L;
    }

    public FurnitureData(FurnitureLvMeta r15, FurnitureLvMeta r16, FurnitureLvMeta r17, Long r18, Integer r19, Integer r20, Long r21, Long r22, Long r23, Integer r24, String r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public FurnitureData(FurnitureLvMeta r2, FurnitureLvMeta r3, FurnitureLvMeta r4, Long r5, Integer r6, Integer r7, Long r8, Long r9, Long r10, Integer r11, String r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        this.curr = r2;
        this.next = r3;
        this.outer_show = r4;
        this.fur_id = r5;
        this.fur_type = r6;
        this.lv_target = r7;
        this.start_ts = r8;
        this.end_ts = r9;
        this.remain_seconds = r10;
        this.status = r11;
        this.theme_id = r12;
        this.next_upgrade_id = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FurnitureData) == true) goto L8;
        return false;
    L8:
        FurnitureData r6 = (FurnitureData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.curr, r6.curr) == false) goto L35;
        if (Internal.equals(this.next, r6.next) == false) goto L35;
        if (Internal.equals(this.outer_show, r6.outer_show) == false) goto L35;
        if (Internal.equals(this.fur_id, r6.fur_id) == false) goto L35;
        if (Internal.equals(this.fur_type, r6.fur_type) == false) goto L35;
        if (Internal.equals(this.lv_target, r6.lv_target) == false) goto L35;
        if (Internal.equals(this.start_ts, r6.start_ts) == false) goto L35;
        if (Internal.equals(this.end_ts, r6.end_ts) == false) goto L35;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L35;
        if (Internal.equals(this.status, r6.status) == false) goto L35;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L35;
        if (Internal.equals(this.next_upgrade_id, r6.next_upgrade_id) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        FurnitureLvMeta r2 = this.curr;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        FurnitureLvMeta r6 = this.next;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FurnitureLvMeta r9 = this.outer_show;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.fur_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.fur_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.lv_target;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.start_ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.end_ts;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.remain_seconds;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.theme_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.next_upgrade_id;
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
        r0.curr = this.curr;
        r0.next = this.next;
        r0.outer_show = this.outer_show;
        r0.fur_id = this.fur_id.longValue();
        r0.fur_type = this.fur_type.intValue();
        r0.lv_target = this.lv_target.intValue();
        r0.start_ts = this.start_ts.longValue();
        r0.end_ts = this.end_ts.longValue();
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.status = this.status.intValue();
        r0.theme_id = this.theme_id;
        r0.next_upgrade_id = this.next_upgrade_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
