package net.ihago.channel.srv.roompk;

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

    @WireField(adapter = "net.ihago.channel.srv.roompk.PlayAgainStatus#ADAPTER", tag = 13)
    public final PlayAgainStatus play_again_status;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.roompk.Status#ADAPTER", tag = 10)
    public final Status status;

    public static final class Builder extends Message.Builder<GetStatusRes, Builder> {
        public PlayAgainStatus play_again_status;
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
            return new GetStatusRes(this.result, this.status, this.play_again_status, super.buildUnknownFields());
        }

        public Builder play_again_status(PlayAgainStatus r1) {
            this.play_again_status = r1;
            return this;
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

    public GetStatusRes(Result r2, Status r3, PlayAgainStatus r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetStatusRes(Result r2, Status r3, PlayAgainStatus r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.status = r3;
        this.play_again_status = r4;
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
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (Internal.equals(this.play_again_status, r6.play_again_status) == false) goto L17;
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
        Status r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PlayAgainStatus r9 = this.play_again_status;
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
        r0.status = this.status;
        r0.play_again_status = this.play_again_status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
