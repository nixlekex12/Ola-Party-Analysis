package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoEnterCardInfoRsp extends AndroidMessage<GetLottoEnterCardInfoRsp, Builder> {
    public static final ProtoAdapter<GetLottoEnterCardInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoEnterCardInfoRsp> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_CURRENT_TIME = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Boolean DEFAULT_IS_INVOLVE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long activity_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long current_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_involve;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoAward#ADAPTER", tag = 6)
    public final LottoAward max_award;

    public static final class Builder extends Message.Builder<GetLottoEnterCardInfoRsp, Builder> {
        public long activity_id;
        public BaseRsp base;
        public long current_time;
        public long expire_time;
        public boolean is_involve;
        public LottoAward max_award;

        public Builder() {
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoEnterCardInfoRsp build() {
            return new GetLottoEnterCardInfoRsp(this.base, Long.valueOf(this.activity_id), Boolean.valueOf(this.is_involve), Long.valueOf(this.expire_time), Long.valueOf(this.current_time), this.max_award, super.buildUnknownFields());
        }

        public Builder current_time(Long r3) {
            this.current_time = r3.longValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder is_involve(Boolean r1) {
            this.is_involve = r1.booleanValue();
            return this;
        }

        public Builder max_award(LottoAward r1) {
            this.max_award = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoEnterCardInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetLottoEnterCardInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_IS_INVOLVE = Boolean.FALSE;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_CURRENT_TIME = 0L;
    }

    public GetLottoEnterCardInfoRsp(BaseRsp r9, Long r10, Boolean r11, Long r12, Long r13, LottoAward r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetLottoEnterCardInfoRsp(BaseRsp r2, Long r3, Boolean r4, Long r5, Long r6, LottoAward r7, ByteString r8) {
        super(ADAPTER, r8);
        this.base = r2;
        this.activity_id = r3;
        this.is_involve = r4;
        this.expire_time = r5;
        this.current_time = r6;
        this.max_award = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoEnterCardInfoRsp) == true) goto L8;
        return false;
    L8:
        GetLottoEnterCardInfoRsp r6 = (GetLottoEnterCardInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L23;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L23;
        if (Internal.equals(this.is_involve, r6.is_involve) == false) goto L23;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L23;
        if (Internal.equals(this.current_time, r6.current_time) == false) goto L23;
        if (Internal.equals(this.max_award, r6.max_award) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.activity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_involve;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.current_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LottoAward r18 = this.max_award;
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
        r0.base = this.base;
        r0.activity_id = this.activity_id.longValue();
        r0.is_involve = this.is_involve.booleanValue();
        r0.expire_time = this.expire_time.longValue();
        r0.current_time = this.current_time.longValue();
        r0.max_award = this.max_award;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
