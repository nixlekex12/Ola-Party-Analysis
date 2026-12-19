package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunHeadIconExtend extends AndroidMessage<InfunHeadIconExtend, Builder> {
    public static final ProtoAdapter<InfunHeadIconExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunHeadIconExtend> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<InfunHeadIconExtend, Builder> {
        public long activity_id;
        public String url;

        public Builder() {
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfunHeadIconExtend build() {
            return new InfunHeadIconExtend(Long.valueOf(this.activity_id), this.url, super.buildUnknownFields());
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InfunHeadIconExtend> r0 = ProtoAdapter.newMessageAdapter(InfunHeadIconExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
    }

    public InfunHeadIconExtend(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public InfunHeadIconExtend(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.activity_id = r2;
        this.url = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunHeadIconExtend) == true) goto L8;
        return false;
    L8:
        InfunHeadIconExtend r6 = (InfunHeadIconExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L15;
        if (Internal.equals(this.url, r6.url) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.activity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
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
        r0.activity_id = this.activity_id.longValue();
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
