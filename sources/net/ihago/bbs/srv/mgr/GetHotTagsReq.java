package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetHotTagsReq extends AndroidMessage<GetHotTagsReq, Builder> {
    public static final ProtoAdapter<GetHotTagsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHotTagsReq> CREATOR = null;
    public static final Integer DEFAULT_POST_PG_AB = null;
    public static final Integer DEFAULT_TAGSIZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer post_pg_ab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tagSize;

    public static final class Builder extends Message.Builder<GetHotTagsReq, Builder> {
        public int post_pg_ab;
        public int tagSize;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHotTagsReq build() {
            return new GetHotTagsReq(Integer.valueOf(this.tagSize), Integer.valueOf(this.post_pg_ab), super.buildUnknownFields());
        }

        public Builder post_pg_ab(Integer r1) {
            this.post_pg_ab = r1.intValue();
            return this;
        }

        public Builder tagSize(Integer r1) {
            this.tagSize = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHotTagsReq> r0 = ProtoAdapter.newMessageAdapter(GetHotTagsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAGSIZE = 0;
        DEFAULT_POST_PG_AB = 0;
    }

    public GetHotTagsReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetHotTagsReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tagSize = r2;
        this.post_pg_ab = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHotTagsReq) == true) goto L8;
        return false;
    L8:
        GetHotTagsReq r6 = (GetHotTagsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tagSize, r6.tagSize) == false) goto L15;
        if (Internal.equals(this.post_pg_ab, r6.post_pg_ab) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tagSize;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.post_pg_ab;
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
        r0.tagSize = this.tagSize.intValue();
        r0.post_pg_ab = this.post_pg_ab.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
