package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SetTopPostReq extends AndroidMessage<SetTopPostReq, Builder> {
    public static final ProtoAdapter<SetTopPostReq> ADAPTER = null;
    public static final Parcelable.Creator<SetTopPostReq> CREATOR = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Integer DEFAULT_TOP_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer top_type;

    public static final class Builder extends Message.Builder<SetTopPostReq, Builder> {
        public String post_id;
        public int top_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetTopPostReq build() {
            return new SetTopPostReq(this.post_id, Integer.valueOf(this.top_type), super.buildUnknownFields());
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder top_type(Integer r1) {
            this.top_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetTopPostReq> r0 = ProtoAdapter.newMessageAdapter(SetTopPostReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOP_TYPE = 0;
    }

    public SetTopPostReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetTopPostReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.post_id = r2;
        this.top_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetTopPostReq) == true) goto L8;
        return false;
    L8:
        SetTopPostReq r6 = (SetTopPostReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L15;
        if (Internal.equals(this.top_type, r6.top_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.top_type;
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
        r0.post_id = this.post_id;
        r0.top_type = this.top_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
