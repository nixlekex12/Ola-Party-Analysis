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
public final class GetHonorRes extends AndroidMessage<GetHonorRes, Builder> {
    public static final ProtoAdapter<GetHonorRes> ADAPTER = null;
    public static final Parcelable.Creator<GetHonorRes> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Long DEFAULT_FAMILY_LV = null;
    public static final Long DEFAULT_FAMILY_SUB_LV = null;
    public static final Long DEFAULT_HONOR = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long family_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long family_sub_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long honor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer member_role;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetHonorRes, Builder> {
        public long expire_time;
        public long family_lv;
        public long family_sub_lv;
        public long honor;
        public int member_role;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHonorRes build() {
            return new GetHonorRes(this.result, Long.valueOf(this.honor), Long.valueOf(this.family_lv), Long.valueOf(this.family_sub_lv), Integer.valueOf(this.member_role), Long.valueOf(this.expire_time), super.buildUnknownFields());
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder family_lv(Long r3) {
            this.family_lv = r3.longValue();
            return this;
        }

        public Builder family_sub_lv(Long r3) {
            this.family_sub_lv = r3.longValue();
            return this;
        }

        public Builder honor(Long r3) {
            this.honor = r3.longValue();
            return this;
        }

        public Builder member_role(Integer r1) {
            this.member_role = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetHonorRes> r0 = ProtoAdapter.newMessageAdapter(GetHonorRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HONOR = 0L;
        DEFAULT_FAMILY_LV = 0L;
        DEFAULT_FAMILY_SUB_LV = 0L;
        DEFAULT_MEMBER_ROLE = 0;
        DEFAULT_EXPIRE_TIME = 0L;
    }

    public GetHonorRes(Result r9, Long r10, Long r11, Long r12, Integer r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetHonorRes(Result r2, Long r3, Long r4, Long r5, Integer r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.honor = r3;
        this.family_lv = r4;
        this.family_sub_lv = r5;
        this.member_role = r6;
        this.expire_time = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHonorRes) == true) goto L8;
        return false;
    L8:
        GetHonorRes r6 = (GetHonorRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.honor, r6.honor) == false) goto L23;
        if (Internal.equals(this.family_lv, r6.family_lv) == false) goto L23;
        if (Internal.equals(this.family_sub_lv, r6.family_sub_lv) == false) goto L23;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L23;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.honor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.family_lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.family_sub_lv;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.member_role;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.expire_time;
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
        r0.result = this.result;
        r0.honor = this.honor.longValue();
        r0.family_lv = this.family_lv.longValue();
        r0.family_sub_lv = this.family_sub_lv.longValue();
        r0.member_role = this.member_role.intValue();
        r0.expire_time = this.expire_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
