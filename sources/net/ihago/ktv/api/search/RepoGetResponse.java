package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RepoGetResponse extends AndroidMessage<RepoGetResponse, Builder> {
    public static final ProtoAdapter<RepoGetResponse> ADAPTER = null;
    public static final Parcelable.Creator<RepoGetResponse> CREATOR = null;
    public static final Long DEFAULT_ERR_CODE = null;
    public static final String DEFAULT_STATUS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long err_code;

    @WireField(adapter = "net.ihago.ktv.api.search.ItemRecord#ADAPTER", tag = 3)
    public final ItemRecord item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status;

    public static final class Builder extends Message.Builder<RepoGetResponse, Builder> {
        public long err_code;
        public ItemRecord item;
        public String status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RepoGetResponse build() {
            return new RepoGetResponse(Long.valueOf(this.err_code), this.status, this.item, super.buildUnknownFields());
        }

        public Builder err_code(Long r3) {
            this.err_code = r3.longValue();
            return this;
        }

        public Builder item(ItemRecord r1) {
            this.item = r1;
            return this;
        }

        public Builder status(String r1) {
            this.status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RepoGetResponse> r0 = ProtoAdapter.newMessageAdapter(RepoGetResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERR_CODE = 0L;
    }

    public RepoGetResponse(Long r2, String r3, ItemRecord r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RepoGetResponse(Long r2, String r3, ItemRecord r4, ByteString r5) {
        super(ADAPTER, r5);
        this.err_code = r2;
        this.status = r3;
        this.item = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RepoGetResponse) == true) goto L8;
        return false;
    L8:
        RepoGetResponse r6 = (RepoGetResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.err_code, r6.err_code) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (Internal.equals(this.item, r6.item) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        ItemRecord r9 = this.item;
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
        r0.err_code = this.err_code.longValue();
        r0.status = this.status;
        r0.item = this.item;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
