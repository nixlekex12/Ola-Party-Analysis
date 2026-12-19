package net.ihago.base.api.userprofile;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class QueryRowRes extends AndroidMessage<QueryRowRes, Builder> {
    public static final ProtoAdapter<QueryRowRes> ADAPTER = null;
    public static final Parcelable.Creator<QueryRowRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.base.api.userprofile.Row#ADAPTER", tag = 2)
    public final Row row;

    public static final class Builder extends Message.Builder<QueryRowRes, Builder> {
        public Result result;
        public Row row;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueryRowRes build() {
            return new QueryRowRes(this.result, this.row, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder row(Row r1) {
            this.row = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueryRowRes> r0 = ProtoAdapter.newMessageAdapter(QueryRowRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public QueryRowRes(Result r2, Row r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QueryRowRes(Result r2, Row r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.row = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueryRowRes) == true) goto L8;
        return false;
    L8:
        QueryRowRes r6 = (QueryRowRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.row, r6.row) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Row r6 = this.row;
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
        r0.result = this.result;
        r0.row = this.row;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
