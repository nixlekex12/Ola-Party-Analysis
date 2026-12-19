package net.ihago.money.api.micwave;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CpEffect extends AndroidMessage<CpEffect, Builder> {
    public static final ProtoAdapter<CpEffect> ADAPTER = null;
    public static final Parcelable.Creator<CpEffect> CREATOR = null;
    public static final Long DEFAULT_EFFECT_ID = null;
    public static final Long DEFAULT_EXPIRE_TS = null;
    public static final Long DEFAULT_REMAIN = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo cp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long effect_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long expire_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long remain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<CpEffect, Builder> {
        public UserInfo cp;
        public long effect_id;
        public long expire_ts;
        public long remain;
        public int seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpEffect build() {
            return new CpEffect(Integer.valueOf(this.seat), Long.valueOf(this.uid), Long.valueOf(this.remain), Long.valueOf(this.effect_id), this.cp, Long.valueOf(this.expire_ts), super.buildUnknownFields());
        }

        public Builder cp(UserInfo r1) {
            this.cp = r1;
            return this;
        }

        public Builder effect_id(Long r3) {
            this.effect_id = r3.longValue();
            return this;
        }

        public Builder expire_ts(Long r3) {
            this.expire_ts = r3.longValue();
            return this;
        }

        public Builder remain(Long r3) {
            this.remain = r3.longValue();
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CpEffect> r0 = ProtoAdapter.newMessageAdapter(CpEffect.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
        DEFAULT_UID = 0L;
        DEFAULT_REMAIN = 0L;
        DEFAULT_EFFECT_ID = 0L;
        DEFAULT_EXPIRE_TS = 0L;
    }

    public CpEffect(Integer r9, Long r10, Long r11, Long r12, UserInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CpEffect(Integer r2, Long r3, Long r4, Long r5, UserInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.seat = r2;
        this.uid = r3;
        this.remain = r4;
        this.effect_id = r5;
        this.cp = r6;
        this.expire_ts = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpEffect) == true) goto L8;
        return false;
    L8:
        CpEffect r6 = (CpEffect) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.remain, r6.remain) == false) goto L23;
        if (Internal.equals(this.effect_id, r6.effect_id) == false) goto L23;
        if (Internal.equals(this.cp, r6.cp) == false) goto L23;
        if (Internal.equals(this.expire_ts, r6.expire_ts) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.seat;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.remain;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.effect_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.cp;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.expire_ts;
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
        r0.seat = this.seat.intValue();
        r0.uid = this.uid.longValue();
        r0.remain = this.remain.longValue();
        r0.effect_id = this.effect_id.longValue();
        r0.cp = this.cp;
        r0.expire_ts = this.expire_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
