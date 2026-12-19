package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRecentlyHistoryReq extends AndroidMessage<GetUserRecentlyHistoryReq, Builder> {
    public static final ProtoAdapter<GetUserRecentlyHistoryReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRecentlyHistoryReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    public static final class Builder extends Message.Builder<GetUserRecentlyHistoryReq, Builder> {
        public String gid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRecentlyHistoryReq build() {
            return new GetUserRecentlyHistoryReq(this.gid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRecentlyHistoryReq> r0 = ProtoAdapter.newMessageAdapter(GetUserRecentlyHistoryReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserRecentlyHistoryReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetUserRecentlyHistoryReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.gid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRecentlyHistoryReq) == true) goto L8;
        return false;
    L8:
        GetUserRecentlyHistoryReq r6 = (GetUserRecentlyHistoryReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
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
        r0.gid = this.gid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
