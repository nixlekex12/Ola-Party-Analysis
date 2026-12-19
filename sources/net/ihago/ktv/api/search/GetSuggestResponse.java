package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSuggestResponse extends AndroidMessage<GetSuggestResponse, Builder> {
    public static final ProtoAdapter<GetSuggestResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetSuggestResponse> CREATOR = null;
    public static final Long DEFAULT_ERR_CODE = null;
    public static final String DEFAULT_STATUS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long err_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status;

    @WireField(adapter = "net.ihago.ktv.api.search.SuggestedRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<SuggestedRecord> suggested_queries;

    public static final class Builder extends Message.Builder<GetSuggestResponse, Builder> {
        public long err_code;
        public String status;
        public List<SuggestedRecord> suggested_queries;

        public Builder() {
            this.suggested_queries = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSuggestResponse build() {
            return new GetSuggestResponse(Long.valueOf(this.err_code), this.status, this.suggested_queries, super.buildUnknownFields());
        }

        public Builder err_code(Long r3) {
            this.err_code = r3.longValue();
            return this;
        }

        public Builder status(String r1) {
            this.status = r1;
            return this;
        }

        public Builder suggested_queries(List<SuggestedRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.suggested_queries = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSuggestResponse> r0 = ProtoAdapter.newMessageAdapter(GetSuggestResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERR_CODE = 0L;
    }

    public GetSuggestResponse(Long r2, String r3, List<SuggestedRecord> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSuggestResponse(Long r2, String r3, List<SuggestedRecord> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.err_code = r2;
        this.status = r3;
        this.suggested_queries = Internal.immutableCopyOf("suggested_queries", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSuggestResponse) == true) goto L8;
        return false;
    L8:
        GetSuggestResponse r6 = (GetSuggestResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.err_code, r6.err_code) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (this.suggested_queries.equals(r6.suggested_queries) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.err_code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.suggested_queries.hashCode();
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
        r0.err_code = this.err_code.longValue();
        r0.status = this.status;
        r0.suggested_queries = Internal.copyOf(this.suggested_queries);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
