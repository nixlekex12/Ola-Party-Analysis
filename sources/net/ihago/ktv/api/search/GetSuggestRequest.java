package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSuggestRequest extends AndroidMessage<GetSuggestRequest, Builder> {
    public static final ProtoAdapter<GetSuggestRequest> ADAPTER = null;
    public static final Parcelable.Creator<GetSuggestRequest> CREATOR = null;
    public static final String DEFAULT_QUERY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String query;

    public static final class Builder extends Message.Builder<GetSuggestRequest, Builder> {
        public String query;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSuggestRequest build() {
            return new GetSuggestRequest(this.query, super.buildUnknownFields());
        }

        public Builder query(String r1) {
            this.query = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSuggestRequest> r0 = ProtoAdapter.newMessageAdapter(GetSuggestRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSuggestRequest(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetSuggestRequest(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.query = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSuggestRequest) == true) goto L8;
        return false;
    L8:
        GetSuggestRequest r6 = (GetSuggestRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.query, r6.query) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.query;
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
        r0.query = this.query;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
