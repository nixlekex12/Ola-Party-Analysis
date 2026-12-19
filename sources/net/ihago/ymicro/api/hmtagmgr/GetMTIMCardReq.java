package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMTIMCardReq extends AndroidMessage<GetMTIMCardReq, Builder> {
    public static final ProtoAdapter<GetMTIMCardReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMTIMCardReq> CREATOR = null;
    public static final String DEFAULT_FROM_OPEN_ID = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_OPEN_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String from_open_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String open_id;

    public static final class Builder extends Message.Builder<GetMTIMCardReq, Builder> {
        public String from_open_id;
        public String lang;
        public String open_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMTIMCardReq build() {
            return new GetMTIMCardReq(this.open_id, this.lang, this.from_open_id, super.buildUnknownFields());
        }

        public Builder from_open_id(String r1) {
            this.from_open_id = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder open_id(String r1) {
            this.open_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMTIMCardReq> r0 = ProtoAdapter.newMessageAdapter(GetMTIMCardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMTIMCardReq(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMTIMCardReq(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.open_id = r2;
        this.lang = r3;
        this.from_open_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMTIMCardReq) == true) goto L8;
        return false;
    L8:
        GetMTIMCardReq r6 = (GetMTIMCardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.open_id, r6.open_id) == false) goto L17;
        if (Internal.equals(this.lang, r6.lang) == false) goto L17;
        if (Internal.equals(this.from_open_id, r6.from_open_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.open_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.lang;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.from_open_id;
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
        r0.open_id = this.open_id;
        r0.lang = this.lang;
        r0.from_open_id = this.from_open_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
