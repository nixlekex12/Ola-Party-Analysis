package net.ihago.base.api.redpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullFollowMostActiveRoomRsp extends AndroidMessage<PullFollowMostActiveRoomRsp, Builder> {
    public static final ProtoAdapter<PullFollowMostActiveRoomRsp> ADAPTER = null;
    public static final Parcelable.Creator<PullFollowMostActiveRoomRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.api.redpoint.RecommendRoomInfo#ADAPTER", tag = 2)
    public final RecommendRoomInfo room_info;

    public static final class Builder extends Message.Builder<PullFollowMostActiveRoomRsp, Builder> {
        public Result result;
        public RecommendRoomInfo room_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFollowMostActiveRoomRsp build() {
            return new PullFollowMostActiveRoomRsp(this.result, this.room_info, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_info(RecommendRoomInfo r1) {
            this.room_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullFollowMostActiveRoomRsp> r0 = ProtoAdapter.newMessageAdapter(PullFollowMostActiveRoomRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PullFollowMostActiveRoomRsp(Result r2, RecommendRoomInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PullFollowMostActiveRoomRsp(Result r2, RecommendRoomInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.room_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFollowMostActiveRoomRsp) == true) goto L8;
        return false;
    L8:
        PullFollowMostActiveRoomRsp r6 = (PullFollowMostActiveRoomRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.room_info, r6.room_info) == false) goto L15;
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
        RecommendRoomInfo r6 = this.room_info;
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
        r0.room_info = this.room_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
