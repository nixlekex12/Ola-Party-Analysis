package net.ihago.base.api.gangup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPopupInfoRes extends AndroidMessage<GetPopupInfoRes, Builder> {
    public static final ProtoAdapter<GetPopupInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPopupInfoRes> CREATOR = null;
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.api.gangup.RoomInfo#ADAPTER", tag = 3)
    public final RoomInfo room_info;

    public static final class Builder extends Message.Builder<GetPopupInfoRes, Builder> {
        public String msg;
        public Result result;
        public RoomInfo room_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPopupInfoRes build() {
            return new GetPopupInfoRes(this.result, this.msg, this.room_info, super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_info(RoomInfo r1) {
            this.room_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPopupInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPopupInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPopupInfoRes(Result r2, String r3, RoomInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPopupInfoRes(Result r2, String r3, RoomInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.msg = r3;
        this.room_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPopupInfoRes) == true) goto L8;
        return false;
    L8:
        GetPopupInfoRes r6 = (GetPopupInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.msg, r6.msg) == false) goto L17;
        if (Internal.equals(this.room_info, r6.room_info) == false) goto L17;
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
        String r6 = this.msg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomInfo r9 = this.room_info;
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
        r0.msg = this.msg;
        r0.room_info = this.room_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
