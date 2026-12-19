package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IsDividingRsp extends AndroidMessage<IsDividingRsp, Builder> {
    public static final ProtoAdapter<IsDividingRsp> ADAPTER = null;
    public static final Parcelable.Creator<IsDividingRsp> CREATOR = null;
    public static final String DEFAULT_BAGID = "";
    public static final String DEFAULT_FID = "";
    public static final Boolean DEFAULT_ISGAIN = null;
    public static final Long DEFAULT_NUM = null;
    public static final Long DEFAULT_REMAIN = null;
    public static final Long DEFAULT_TS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bagId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean isGain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 10)
    public final Long num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 11)
    public final Long remain;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    public static final class Builder extends Message.Builder<IsDividingRsp, Builder> {
        public String bagId;
        public String fid;
        public boolean isGain;
        public long num;
        public long remain;
        public Result result;
        public long ts;
        public long uid;

        public Builder() {
        }

        public Builder bagId(String r1) {
            this.bagId = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsDividingRsp build() {
            return new IsDividingRsp(this.result, this.bagId, this.fid, Long.valueOf(this.uid), Long.valueOf(this.num), Long.valueOf(this.remain), Long.valueOf(this.ts), Boolean.valueOf(this.isGain), super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder isGain(Boolean r1) {
            this.isGain = r1.booleanValue();
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }

        public Builder remain(Long r3) {
            this.remain = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IsDividingRsp> r0 = ProtoAdapter.newMessageAdapter(IsDividingRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NUM = 0L;
        DEFAULT_REMAIN = 0L;
        DEFAULT_TS = 0L;
        DEFAULT_ISGAIN = Boolean.FALSE;
    }

    public IsDividingRsp(Result r11, String r12, String r13, Long r14, Long r15, Long r16, Long r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public IsDividingRsp(Result r2, String r3, String r4, Long r5, Long r6, Long r7, Long r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.bagId = r3;
        this.fid = r4;
        this.uid = r5;
        this.num = r6;
        this.remain = r7;
        this.ts = r8;
        this.isGain = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsDividingRsp) == true) goto L8;
        return false;
    L8:
        IsDividingRsp r6 = (IsDividingRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.bagId, r6.bagId) == false) goto L27;
        if (Internal.equals(this.fid, r6.fid) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.num, r6.num) == false) goto L27;
        if (Internal.equals(this.remain, r6.remain) == false) goto L27;
        if (Internal.equals(this.ts, r6.ts) == false) goto L27;
        if (Internal.equals(this.isGain, r6.isGain) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bagId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.fid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.remain;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.isGain;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.bagId = this.bagId;
        r0.fid = this.fid;
        r0.uid = this.uid.longValue();
        r0.num = this.num.longValue();
        r0.remain = this.remain.longValue();
        r0.ts = this.ts.longValue();
        r0.isGain = this.isGain.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
