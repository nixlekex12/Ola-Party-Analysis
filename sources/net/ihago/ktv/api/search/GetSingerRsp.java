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
public final class GetSingerRsp extends AndroidMessage<GetSingerRsp, Builder> {
    public static final ProtoAdapter<GetSingerRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetSingerRsp> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final Long DEFAULT_ERR_CODE = null;
    public static final String DEFAULT_ETAG = "";
    public static final Boolean DEFAULT_HAS_NEXT = null;
    public static final String DEFAULT_STATUS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long err_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String etag;

    @WireField(adapter = "net.ihago.ktv.api.search.Singer#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Singer> from_a_to_z;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_next;

    @WireField(adapter = "net.ihago.ktv.api.search.Singer#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<Singer> not_a_to_z;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status;

    @WireField(adapter = "net.ihago.ktv.api.search.Singer#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<Singer> top_n;

    public static final class Builder extends Message.Builder<GetSingerRsp, Builder> {
        public String cursor;
        public long err_code;
        public String etag;
        public List<Singer> from_a_to_z;
        public boolean has_next;
        public List<Singer> not_a_to_z;
        public String status;
        public List<Singer> top_n;

        public Builder() {
            this.from_a_to_z = Internal.newMutableList();
            this.top_n = Internal.newMutableList();
            this.not_a_to_z = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSingerRsp build() {
            return new GetSingerRsp(Long.valueOf(this.err_code), this.status, this.cursor, this.from_a_to_z, Boolean.valueOf(this.has_next), this.top_n, this.not_a_to_z, this.etag, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder err_code(Long r3) {
            this.err_code = r3.longValue();
            return this;
        }

        public Builder etag(String r1) {
            this.etag = r1;
            return this;
        }

        public Builder from_a_to_z(List<Singer> r1) {
            Internal.checkElementsNotNull(r1);
            this.from_a_to_z = r1;
            return this;
        }

        public Builder has_next(Boolean r1) {
            this.has_next = r1.booleanValue();
            return this;
        }

        public Builder not_a_to_z(List<Singer> r1) {
            Internal.checkElementsNotNull(r1);
            this.not_a_to_z = r1;
            return this;
        }

        public Builder status(String r1) {
            this.status = r1;
            return this;
        }

        public Builder top_n(List<Singer> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_n = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSingerRsp> r0 = ProtoAdapter.newMessageAdapter(GetSingerRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERR_CODE = 0L;
        DEFAULT_HAS_NEXT = Boolean.FALSE;
    }

    public GetSingerRsp(Long r11, String r12, String r13, List<Singer> r14, Boolean r15, List<Singer> r16, List<Singer> r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetSingerRsp(Long r2, String r3, String r4, List<Singer> r5, Boolean r6, List<Singer> r7, List<Singer> r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.err_code = r2;
        this.status = r3;
        this.cursor = r4;
        this.from_a_to_z = Internal.immutableCopyOf("from_a_to_z", r5);
        this.has_next = r6;
        this.top_n = Internal.immutableCopyOf("top_n", r7);
        this.not_a_to_z = Internal.immutableCopyOf("not_a_to_z", r8);
        this.etag = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSingerRsp) == true) goto L8;
        return false;
    L8:
        GetSingerRsp r6 = (GetSingerRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.err_code, r6.err_code) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L27;
        if (this.from_a_to_z.equals(r6.from_a_to_z) == false) goto L27;
        if (Internal.equals(this.has_next, r6.has_next) == false) goto L27;
        if (this.top_n.equals(r6.top_n) == false) goto L27;
        if (this.not_a_to_z.equals(r6.not_a_to_z) == false) goto L27;
        if (Internal.equals(this.etag, r6.etag) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        int r11 = (((r8 + r10) * 37) + this.from_a_to_z.hashCode()) * 37;
        Boolean r12 = this.has_next;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((((r11 + r13) * 37) + this.top_n.hashCode()) * 37) + this.not_a_to_z.hashCode()) * 37;
        String r15 = this.etag;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.from_a_to_z = Internal.copyOf(this.from_a_to_z);
        r0.has_next = this.has_next.booleanValue();
        r0.top_n = Internal.copyOf(this.top_n);
        r0.not_a_to_z = Internal.copyOf(this.not_a_to_z);
        r0.etag = this.etag;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
