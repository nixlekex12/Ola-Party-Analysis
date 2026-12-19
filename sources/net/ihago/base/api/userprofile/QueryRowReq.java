package net.ihago.base.api.userprofile;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class QueryRowReq extends AndroidMessage<QueryRowReq, Builder> {
    public static final ProtoAdapter<QueryRowReq> ADAPTER = null;
    public static final Parcelable.Creator<QueryRowReq> CREATOR = null;
    public static final String DEFAULT_DATE = "";
    public static final String DEFAULT_TABLE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String table;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<QueryRowReq, Builder> {
        public String date;
        public List<String> fields;
        public String table;
        public long uid;

        public Builder() {
            this.fields = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueryRowReq build() {
            return new QueryRowReq(Long.valueOf(this.uid), this.table, this.date, this.fields, super.buildUnknownFields());
        }

        public Builder date(String r1) {
            this.date = r1;
            return this;
        }

        public Builder fields(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fields = r1;
            return this;
        }

        public Builder table(String r1) {
            this.table = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueryRowReq> r0 = ProtoAdapter.newMessageAdapter(QueryRowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public QueryRowReq(Long r7, String r8, String r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public QueryRowReq(Long r2, String r3, String r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.table = r3;
        this.date = r4;
        this.fields = Internal.immutableCopyOf("fields", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueryRowReq) == true) goto L8;
        return false;
    L8:
        QueryRowReq r6 = (QueryRowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.table, r6.table) == false) goto L19;
        if (Internal.equals(this.date, r6.date) == false) goto L19;
        if (this.fields.equals(r6.fields) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.table;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.date;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.fields.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.table = this.table;
        r0.date = this.date;
        r0.fields = Internal.copyOf(this.fields);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
