package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AIDetail extends AndroidMessage<AIDetail, Builder> {
    public static final ProtoAdapter<AIDetail> ADAPTER = null;
    public static final Parcelable.Creator<AIDetail> CREATOR = null;
    public static final Integer DEFAULT_AI_STATUS = null;
    public static final Long DEFAULT_BEGIN_TS = null;
    public static final Long DEFAULT_END_TS = null;
    public static final Integer DEFAULT_PACK_LV = null;
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer ai_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long begin_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer pack_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<AIDetail, Builder> {
        public int ai_status;
        public long begin_ts;
        public long end_ts;
        public int pack_lv;
        public long remain_seconds;
        public long uid;

        public Builder() {
        }

        public Builder ai_status(Integer r1) {
            this.ai_status = r1.intValue();
            return this;
        }

        public Builder begin_ts(Long r3) {
            this.begin_ts = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AIDetail build() {
            return new AIDetail(Long.valueOf(this.uid), Long.valueOf(this.begin_ts), Long.valueOf(this.end_ts), Long.valueOf(this.remain_seconds), Integer.valueOf(this.pack_lv), Integer.valueOf(this.ai_status), super.buildUnknownFields());
        }

        public Builder end_ts(Long r3) {
            this.end_ts = r3.longValue();
            return this;
        }

        public Builder pack_lv(Integer r1) {
            this.pack_lv = r1.intValue();
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AIDetail> r0 = ProtoAdapter.newMessageAdapter(AIDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_BEGIN_TS = 0L;
        DEFAULT_END_TS = 0L;
        DEFAULT_REMAIN_SECONDS = 0L;
        DEFAULT_PACK_LV = 0;
        DEFAULT_AI_STATUS = 0;
    }

    public AIDetail(Long r9, Long r10, Long r11, Long r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AIDetail(Long r2, Long r3, Long r4, Long r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.begin_ts = r3;
        this.end_ts = r4;
        this.remain_seconds = r5;
        this.pack_lv = r6;
        this.ai_status = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AIDetail) == true) goto L8;
        return false;
    L8:
        AIDetail r6 = (AIDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.begin_ts, r6.begin_ts) == false) goto L23;
        if (Internal.equals(this.end_ts, r6.end_ts) == false) goto L23;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L23;
        if (Internal.equals(this.pack_lv, r6.pack_lv) == false) goto L23;
        if (Internal.equals(this.ai_status, r6.ai_status) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.begin_ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.remain_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.pack_lv;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.ai_status;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.begin_ts = this.begin_ts.longValue();
        r0.end_ts = this.end_ts.longValue();
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.pack_lv = this.pack_lv.intValue();
        r0.ai_status = this.ai_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
