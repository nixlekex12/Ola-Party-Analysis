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
public final class DirectlySearchRsp extends AndroidMessage<DirectlySearchRsp, Builder> {
    public static final ProtoAdapter<DirectlySearchRsp> ADAPTER = null;
    public static final Parcelable.Creator<DirectlySearchRsp> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final Long DEFAULT_ERR_CODE = null;
    public static final Boolean DEFAULT_HAS_NEXT = null;
    public static final String DEFAULT_STATUS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long err_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_next;

    @WireField(adapter = "net.ihago.ktv.api.search.SearchRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<SearchRecord> search_records;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status;

    public static final class Builder extends Message.Builder<DirectlySearchRsp, Builder> {
        public String cursor;
        public long err_code;
        public boolean has_next;
        public List<SearchRecord> search_records;
        public String status;

        public Builder() {
            this.search_records = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DirectlySearchRsp build() {
            return new DirectlySearchRsp(Long.valueOf(this.err_code), this.status, this.cursor, this.search_records, Boolean.valueOf(this.has_next), super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder err_code(Long r3) {
            this.err_code = r3.longValue();
            return this;
        }

        public Builder has_next(Boolean r1) {
            this.has_next = r1.booleanValue();
            return this;
        }

        public Builder search_records(List<SearchRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.search_records = r1;
            return this;
        }

        public Builder status(String r1) {
            this.status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DirectlySearchRsp> r0 = ProtoAdapter.newMessageAdapter(DirectlySearchRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERR_CODE = 0L;
        DEFAULT_HAS_NEXT = Boolean.FALSE;
    }

    public DirectlySearchRsp(Long r8, String r9, String r10, List<SearchRecord> r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public DirectlySearchRsp(Long r2, String r3, String r4, List<SearchRecord> r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.err_code = r2;
        this.status = r3;
        this.cursor = r4;
        this.search_records = Internal.immutableCopyOf("search_records", r5);
        this.has_next = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DirectlySearchRsp) == true) goto L8;
        return false;
    L8:
        DirectlySearchRsp r6 = (DirectlySearchRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.err_code, r6.err_code) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (this.search_records.equals(r6.search_records) == false) goto L21;
        if (Internal.equals(this.has_next, r6.has_next) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.err_code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cursor;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.search_records.hashCode()) * 37;
        Boolean r12 = this.has_next;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.cursor = this.cursor;
        r0.search_records = Internal.copyOf(this.search_records);
        r0.has_next = this.has_next.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
