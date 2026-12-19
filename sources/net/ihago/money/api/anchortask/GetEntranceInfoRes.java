package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceInfoRes extends AndroidMessage<GetEntranceInfoRes, Builder> {
    public static final ProtoAdapter<GetEntranceInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchortask.EntranceInfo#ADAPTER", tag = 2)
    public final EntranceInfo entrance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_open;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetEntranceInfoRes, Builder> {
        public EntranceInfo entrance;
        public boolean is_open;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceInfoRes build() {
            return new GetEntranceInfoRes(this.result, this.entrance, Boolean.valueOf(this.is_open), super.buildUnknownFields());
        }

        public Builder entrance(EntranceInfo r1) {
            this.entrance = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OPEN = Boolean.FALSE;
    }

    public GetEntranceInfoRes(Result r2, EntranceInfo r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetEntranceInfoRes(Result r2, EntranceInfo r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.entrance = r3;
        this.is_open = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceInfoRes) == true) goto L8;
        return false;
    L8:
        GetEntranceInfoRes r6 = (GetEntranceInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.entrance, r6.entrance) == false) goto L17;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L17;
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
        EntranceInfo r6 = this.entrance;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_open;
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
        r0.entrance = this.entrance;
        r0.is_open = this.is_open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
