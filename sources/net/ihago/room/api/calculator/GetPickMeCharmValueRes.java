package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPickMeCharmValueRes extends AndroidMessage<GetPickMeCharmValueRes, Builder> {
    public static final ProtoAdapter<GetPickMeCharmValueRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPickMeCharmValueRes> CREATOR = null;
    public static final Long DEFAULT_PICKME_CHARM_BOY = null;
    public static final Long DEFAULT_PICKME_CHARM_GIRL = null;
    public static final Long DEFAULT_PICKME_CHARM_RANGE = null;
    public static final Long DEFAULT_PICKME_CHARM_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long pickme_charm_boy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long pickme_charm_girl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long pickme_charm_range;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long pickme_charm_total;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPickMeCharmValueRes, Builder> {
        public long pickme_charm_boy;
        public long pickme_charm_girl;
        public long pickme_charm_range;
        public long pickme_charm_total;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPickMeCharmValueRes build() {
            return new GetPickMeCharmValueRes(this.result, Long.valueOf(this.pickme_charm_total), Long.valueOf(this.pickme_charm_boy), Long.valueOf(this.pickme_charm_girl), Long.valueOf(this.pickme_charm_range), super.buildUnknownFields());
        }

        public Builder pickme_charm_boy(Long r3) {
            this.pickme_charm_boy = r3.longValue();
            return this;
        }

        public Builder pickme_charm_girl(Long r3) {
            this.pickme_charm_girl = r3.longValue();
            return this;
        }

        public Builder pickme_charm_range(Long r3) {
            this.pickme_charm_range = r3.longValue();
            return this;
        }

        public Builder pickme_charm_total(Long r3) {
            this.pickme_charm_total = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPickMeCharmValueRes> r0 = ProtoAdapter.newMessageAdapter(GetPickMeCharmValueRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PICKME_CHARM_TOTAL = 0L;
        DEFAULT_PICKME_CHARM_BOY = 0L;
        DEFAULT_PICKME_CHARM_GIRL = 0L;
        DEFAULT_PICKME_CHARM_RANGE = 0L;
    }

    public GetPickMeCharmValueRes(Result r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPickMeCharmValueRes(Result r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.pickme_charm_total = r3;
        this.pickme_charm_boy = r4;
        this.pickme_charm_girl = r5;
        this.pickme_charm_range = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPickMeCharmValueRes) == true) goto L8;
        return false;
    L8:
        GetPickMeCharmValueRes r6 = (GetPickMeCharmValueRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.pickme_charm_total, r6.pickme_charm_total) == false) goto L21;
        if (Internal.equals(this.pickme_charm_boy, r6.pickme_charm_boy) == false) goto L21;
        if (Internal.equals(this.pickme_charm_girl, r6.pickme_charm_girl) == false) goto L21;
        if (Internal.equals(this.pickme_charm_range, r6.pickme_charm_range) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.pickme_charm_total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.pickme_charm_boy;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.pickme_charm_girl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.pickme_charm_range;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.pickme_charm_total = this.pickme_charm_total.longValue();
        r0.pickme_charm_boy = this.pickme_charm_boy.longValue();
        r0.pickme_charm_girl = this.pickme_charm_girl.longValue();
        r0.pickme_charm_range = this.pickme_charm_range.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
