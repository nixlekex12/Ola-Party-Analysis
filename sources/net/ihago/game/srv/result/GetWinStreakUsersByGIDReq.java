package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetWinStreakUsersByGIDReq extends AndroidMessage<GetWinStreakUsersByGIDReq, Builder> {
    public static final ProtoAdapter<GetWinStreakUsersByGIDReq> ADAPTER = null;
    public static final Parcelable.Creator<GetWinStreakUsersByGIDReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    public static final class Builder extends Message.Builder<GetWinStreakUsersByGIDReq, Builder> {
        public String gid;
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWinStreakUsersByGIDReq build() {
            return new GetWinStreakUsersByGIDReq(this.gid, this.page, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWinStreakUsersByGIDReq> r0 = ProtoAdapter.newMessageAdapter(GetWinStreakUsersByGIDReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetWinStreakUsersByGIDReq(String r2, Page r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetWinStreakUsersByGIDReq(String r2, Page r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gid = r2;
        this.page = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWinStreakUsersByGIDReq) == true) goto L8;
        return false;
    L8:
        GetWinStreakUsersByGIDReq r6 = (GetWinStreakUsersByGIDReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L15;
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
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
        r0.gid = this.gid;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
