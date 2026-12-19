package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFrontPageRoomSummaryV2Req extends AndroidMessage<GetFrontPageRoomSummaryV2Req, Builder> {
    public static final ProtoAdapter<GetFrontPageRoomSummaryV2Req> ADAPTER = null;
    public static final Parcelable.Creator<GetFrontPageRoomSummaryV2Req> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.AlgorithmRecomReq#ADAPTER", tag = 1)
    public final AlgorithmRecomReq algo;

    @WireField(adapter = "net.ihago.room.api.rrec.InitChannelsReq#ADAPTER", tag = 2)
    public final InitChannelsReq list;

    public static final class Builder extends Message.Builder<GetFrontPageRoomSummaryV2Req, Builder> {
        public AlgorithmRecomReq algo;
        public InitChannelsReq list;

        public Builder() {
        }

        public Builder algo(AlgorithmRecomReq r1) {
            this.algo = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFrontPageRoomSummaryV2Req build() {
            return new GetFrontPageRoomSummaryV2Req(this.algo, this.list, super.buildUnknownFields());
        }

        public Builder list(InitChannelsReq r1) {
            this.list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFrontPageRoomSummaryV2Req> r0 = ProtoAdapter.newMessageAdapter(GetFrontPageRoomSummaryV2Req.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFrontPageRoomSummaryV2Req(AlgorithmRecomReq r2, InitChannelsReq r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetFrontPageRoomSummaryV2Req(AlgorithmRecomReq r2, InitChannelsReq r3, ByteString r4) {
        super(ADAPTER, r4);
        this.algo = r2;
        this.list = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFrontPageRoomSummaryV2Req) == true) goto L8;
        return false;
    L8:
        GetFrontPageRoomSummaryV2Req r6 = (GetFrontPageRoomSummaryV2Req) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.algo, r6.algo) == false) goto L15;
        if (Internal.equals(this.list, r6.list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        AlgorithmRecomReq r2 = this.algo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        InitChannelsReq r6 = this.list;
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
        r0.algo = this.algo;
        r0.list = this.list;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
