package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SearchRequest extends AndroidMessage<SearchRequest, Builder> {
    public static final ProtoAdapter<SearchRequest> ADAPTER = null;
    public static final Parcelable.Creator<SearchRequest> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final String DEFAULT_QUERY = "";
    public static final SearchType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String query;

    @WireField(adapter = "net.ihago.ktv.api.search.SearchType#ADAPTER", tag = 3)
    public final SearchType type;

    public static final class Builder extends Message.Builder<SearchRequest, Builder> {
        private int _type_value;
        public String cursor;
        public String query;
        public SearchType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchRequest build() {
            return new SearchRequest(this.query, this.cursor, this.type, this._type_value, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder query(String r1) {
            this.query = r1;
            return this;
        }

        public Builder type(SearchType r2) {
            this.type = r2;
            if (r2 == SearchType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SearchRequest> r0 = ProtoAdapter.newMessageAdapter(SearchRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = SearchType.kSearchDefault;
    }

    public SearchRequest(String r7, String r8, SearchType r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SearchRequest(String r2, String r3, SearchType r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_TYPE.getValue();
        this.query = r2;
        this.cursor = r3;
        this.type = r4;
        this._type_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchRequest) == true) goto L8;
        return false;
    L8:
        SearchRequest r6 = (SearchRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.query, r6.query) == false) goto L19;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L19;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.query;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cursor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SearchType r9 = this.type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._type_value;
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
        r0.query = this.query;
        r0.cursor = this.cursor;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
