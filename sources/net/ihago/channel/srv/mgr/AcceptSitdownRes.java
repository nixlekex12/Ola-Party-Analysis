package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptSitdownRes extends AndroidMessage<AcceptSitdownRes, Builder> {
    public static final ProtoAdapter<AcceptSitdownRes> ADAPTER = null;
    public static final Parcelable.Creator<AcceptSitdownRes> CREATOR = null;
    public static final Boolean DEFAULT_FORBID_AGE = null;
    public static final Integer DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean forbid_age;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer seat;

    public static final class Builder extends Message.Builder<AcceptSitdownRes, Builder> {
        public boolean forbid_age;
        public Result result;
        public int seat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptSitdownRes build() {
            return new AcceptSitdownRes(this.result, Integer.valueOf(this.seat), Boolean.valueOf(this.forbid_age), super.buildUnknownFields());
        }

        public Builder forbid_age(Boolean r1) {
            this.forbid_age = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptSitdownRes> r0 = ProtoAdapter.newMessageAdapter(AcceptSitdownRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
        DEFAULT_FORBID_AGE = Boolean.FALSE;
    }

    public AcceptSitdownRes(Result r2, Integer r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AcceptSitdownRes(Result r2, Integer r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.seat = r3;
        this.forbid_age = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptSitdownRes) == true) goto L8;
        return false;
    L8:
        AcceptSitdownRes r6 = (AcceptSitdownRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.seat, r6.seat) == false) goto L17;
        if (Internal.equals(this.forbid_age, r6.forbid_age) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.forbid_age;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.seat = this.seat.intValue();
        r0.forbid_age = this.forbid_age.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
