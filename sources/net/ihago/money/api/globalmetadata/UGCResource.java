package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UGCResource extends AndroidMessage<UGCResource, Builder> {
    public static final ProtoAdapter<UGCResource> ADAPTER = null;
    public static final Parcelable.Creator<UGCResource> CREATOR = null;
    public static final String DEFAULT_MATERIAL_NUMBER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String material_number;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 1)
    public final Resource resource;

    public static final class Builder extends Message.Builder<UGCResource, Builder> {
        public String material_number;
        public Resource resource;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UGCResource build() {
            return new UGCResource(this.resource, this.material_number, super.buildUnknownFields());
        }

        public Builder material_number(String r1) {
            this.material_number = r1;
            return this;
        }

        public Builder resource(Resource r1) {
            this.resource = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UGCResource> r0 = ProtoAdapter.newMessageAdapter(UGCResource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UGCResource(Resource r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UGCResource(Resource r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.resource = r2;
        this.material_number = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UGCResource) == true) goto L8;
        return false;
    L8:
        UGCResource r6 = (UGCResource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.resource, r6.resource) == false) goto L15;
        if (Internal.equals(this.material_number, r6.material_number) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.resource;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.material_number;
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
        r0.resource = this.resource;
        r0.material_number = this.material_number;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
