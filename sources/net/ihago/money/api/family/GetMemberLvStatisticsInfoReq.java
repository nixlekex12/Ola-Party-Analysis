package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberLvStatisticsInfoReq extends AndroidMessage<GetMemberLvStatisticsInfoReq, Builder> {
    public static final ProtoAdapter<GetMemberLvStatisticsInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberLvStatisticsInfoReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    public static final class Builder extends Message.Builder<GetMemberLvStatisticsInfoReq, Builder> {
        public String fid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberLvStatisticsInfoReq build() {
            return new GetMemberLvStatisticsInfoReq(this.fid, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberLvStatisticsInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetMemberLvStatisticsInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMemberLvStatisticsInfoReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetMemberLvStatisticsInfoReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.fid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberLvStatisticsInfoReq) == true) goto L8;
        return false;
    L8:
        GetMemberLvStatisticsInfoReq r6 = (GetMemberLvStatisticsInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fid = this.fid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
