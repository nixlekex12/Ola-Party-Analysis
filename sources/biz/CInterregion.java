package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CInterregion extends AndroidMessage<CInterregion, Builder> {
    public static final ProtoAdapter<CInterregion> ADAPTER = null;
    public static final Parcelable.Creator<CInterregion> CREATOR = null;
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String region;

    public static final class Builder extends Message.Builder<CInterregion, Builder> {
        public String country_code;
        public String region;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public CInterregion build() {
            return new CInterregion(this.region, this.country_code, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CInterregion> r0 = ProtoAdapter.newMessageAdapter(CInterregion.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CInterregion(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CInterregion(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.region = r2;
        this.country_code = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CInterregion) == true) goto L8;
        return false;
    L8:
        CInterregion r6 = (CInterregion) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.region, r6.region) == false) goto L15;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.region;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.country_code;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.region = this.region;
        r0.country_code = this.country_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
