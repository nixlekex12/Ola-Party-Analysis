package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFrontPageRoomSummaryV2Resp extends AndroidMessage<GetFrontPageRoomSummaryV2Resp, Builder> {
    public static final ProtoAdapter<GetFrontPageRoomSummaryV2Resp> ADAPTER = null;
    public static final Parcelable.Creator<GetFrontPageRoomSummaryV2Resp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.AlgorithmRecomRsp#ADAPTER", tag = 2)
    public final AlgorithmRecomRsp algo;

    @WireField(adapter = "net.ihago.room.api.rrec.InitChannelsRes#ADAPTER", tag = 3)
    public final InitChannelsRes list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFrontPageRoomSummaryV2Resp, Builder> {
        public AlgorithmRecomRsp algo;
        public InitChannelsRes list;
        public Result result;

        public Builder() {
        }

        public Builder algo(AlgorithmRecomRsp r1) {
            this.algo = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFrontPageRoomSummaryV2Resp build() {
            return new GetFrontPageRoomSummaryV2Resp(this.result, this.algo, this.list, super.buildUnknownFields());
        }

        public Builder list(InitChannelsRes r1) {
            this.list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFrontPageRoomSummaryV2Resp> r0 = ProtoAdapter.newMessageAdapter(GetFrontPageRoomSummaryV2Resp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFrontPageRoomSummaryV2Resp(Result r2, AlgorithmRecomRsp r3, InitChannelsRes r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetFrontPageRoomSummaryV2Resp(Result r2, AlgorithmRecomRsp r3, InitChannelsRes r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.algo = r3;
        this.list = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFrontPageRoomSummaryV2Resp) == true) goto L8;
        return false;
    L8:
        GetFrontPageRoomSummaryV2Resp r6 = (GetFrontPageRoomSummaryV2Resp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.algo, r6.algo) == false) goto L17;
        if (Internal.equals(this.list, r6.list) == false) goto L17;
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
        AlgorithmRecomRsp r6 = this.algo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        InitChannelsRes r9 = this.list;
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
        r0.algo = this.algo;
        r0.list = this.list;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
