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
public final class IsPreparingRsp extends AndroidMessage<IsPreparingRsp, Builder> {
    public static final ProtoAdapter<IsPreparingRsp> ADAPTER = null;
    public static final Parcelable.Creator<IsPreparingRsp> CREATOR = null;
    public static final String DEFAULT_BAGID = "";
    public static final Long DEFAULT_EFFECTIVE_TS = null;
    public static final String DEFAULT_FID = "";
    public static final Long DEFAULT_NUM = null;
    public static final Long DEFAULT_TS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bagId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long effective_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 5)
    public final Long num;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    public static final class Builder extends Message.Builder<IsPreparingRsp, Builder> {
        public String bagId;
        public long effective_ts;
        public String fid;
        public long num;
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
        public IsPreparingRsp build() {
            return new IsPreparingRsp(this.result, this.bagId, this.fid, Long.valueOf(this.uid), Long.valueOf(this.num), Long.valueOf(this.ts), Long.valueOf(this.effective_ts), super.buildUnknownFields());
        }

        public Builder effective_ts(Long r3) {
            this.effective_ts = r3.longValue();
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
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
        ProtoAdapter<IsPreparingRsp> r0 = ProtoAdapter.newMessageAdapter(IsPreparingRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NUM = 0L;
        DEFAULT_TS = 0L;
        DEFAULT_EFFECTIVE_TS = 0L;
    }

    public IsPreparingRsp(Result r10, String r11, String r12, Long r13, Long r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IsPreparingRsp(Result r2, String r3, String r4, Long r5, Long r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.bagId = r3;
        this.fid = r4;
        this.uid = r5;
        this.num = r6;
        this.ts = r7;
        this.effective_ts = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsPreparingRsp) == true) goto L8;
        return false;
    L8:
        IsPreparingRsp r6 = (IsPreparingRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.bagId, r6.bagId) == false) goto L25;
        if (Internal.equals(this.fid, r6.fid) == false) goto L25;
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.num, r6.num) == false) goto L25;
        if (Internal.equals(this.ts, r6.ts) == false) goto L25;
        if (Internal.equals(this.effective_ts, r6.effective_ts) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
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
        Long r18 = this.ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.effective_ts;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.ts = this.ts.longValue();
        r0.effective_ts = this.effective_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
