package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSingerReq extends AndroidMessage<GetSingerReq, Builder> {
    public static final ProtoAdapter<GetSingerReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSingerReq> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final String DEFAULT_IF_NONE_MATCH = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String if_none_match;

    public static final class Builder extends Message.Builder<GetSingerReq, Builder> {
        public String cursor;
        public String if_none_match;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSingerReq build() {
            return new GetSingerReq(this.cursor, this.if_none_match, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder if_none_match(String r1) {
            this.if_none_match = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSingerReq> r0 = ProtoAdapter.newMessageAdapter(GetSingerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSingerReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetSingerReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cursor = r2;
        this.if_none_match = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSingerReq) == true) goto L8;
        return false;
    L8:
        GetSingerReq r6 = (GetSingerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L15;
        if (Internal.equals(this.if_none_match, r6.if_none_match) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cursor;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.if_none_match;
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
        r0.cursor = this.cursor;
        r0.if_none_match = this.if_none_match;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
