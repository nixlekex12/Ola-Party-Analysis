package net.ihago.base.api.userprofile;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Row extends AndroidMessage<Row, Builder> {
    public static final ProtoAdapter<Row> ADAPTER = null;
    public static final Parcelable.Creator<Row> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> columns;

    public static final class Builder extends Message.Builder<Row, Builder> {
        public Map<String, String> columns;

        public Builder() {
            this.columns = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Row build() {
            return new Row(this.columns, super.buildUnknownFields());
        }

        public Builder columns(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.columns = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Row> r0 = ProtoAdapter.newMessageAdapter(Row.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Row(Map<String, String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public Row(Map<String, String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.columns = Internal.immutableCopyOf("columns", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Row) == true) goto L8;
        return false;
    L8:
        Row r6 = (Row) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.columns.equals(r6.columns) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.columns.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.columns = Internal.copyOf(this.columns);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
