package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetStatusRes extends AndroidMessage<GetStatusRes, Builder> {
    public static final ProtoAdapter<GetStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetStatusRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.Status#ADAPTER", tag = 10)
    public final Status status;

    public static final class Builder extends Message.Builder<GetStatusRes, Builder> {
        public Result result;
        public Status status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetStatusRes build() {
            return new GetStatusRes(this.result, this.status, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder status(Status r1) {
            this.status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetStatusRes(Result r2, Status r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetStatusRes(Result r2, Status r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.status = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetStatusRes) == true) goto L8;
        return false;
    L8:
        GetStatusRes r6 = (GetStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.status, r6.status) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Status r6 = this.status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.status = this.status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
