package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSongBySingerReq extends AndroidMessage<GetSongBySingerReq, Builder> {
    public static final ProtoAdapter<GetSongBySingerReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSongBySingerReq> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final Long DEFAULT_SINGER_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long singer_id;

    public static final class Builder extends Message.Builder<GetSongBySingerReq, Builder> {
        public String cursor;
        public long singer_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSongBySingerReq build() {
            return new GetSongBySingerReq(Long.valueOf(this.singer_id), this.cursor, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder singer_id(Long r3) {
            this.singer_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetSongBySingerReq> r0 = ProtoAdapter.newMessageAdapter(GetSongBySingerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SINGER_ID = 0L;
    }

    public GetSongBySingerReq(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetSongBySingerReq(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.singer_id = r2;
        this.cursor = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSongBySingerReq) == true) goto L8;
        return false;
    L8:
        GetSongBySingerReq r6 = (GetSongBySingerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.singer_id, r6.singer_id) == false) goto L15;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.singer_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cursor;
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
        r0.singer_id = this.singer_id.longValue();
        r0.cursor = this.cursor;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
