package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEmojiTaskStatusReq extends AndroidMessage<GetEmojiTaskStatusReq, Builder> {
    public static final ProtoAdapter<GetEmojiTaskStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEmojiTaskStatusReq> CREATOR = null;
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<GetEmojiTaskStatusReq, Builder> {
        public long tab_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEmojiTaskStatusReq build() {
            return new GetEmojiTaskStatusReq(Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEmojiTaskStatusReq> r0 = ProtoAdapter.newMessageAdapter(GetEmojiTaskStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
    }

    public GetEmojiTaskStatusReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetEmojiTaskStatusReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tab_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEmojiTaskStatusReq) == true) goto L8;
        return false;
    L8:
        GetEmojiTaskStatusReq r6 = (GetEmojiTaskStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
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
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
