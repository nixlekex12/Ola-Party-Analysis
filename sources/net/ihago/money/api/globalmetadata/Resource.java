package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Resource extends AndroidMessage<Resource, Builder> {
    public static final ProtoAdapter<Resource> ADAPTER = null;
    public static final Parcelable.Creator<Resource> CREATOR = null;
    public static final String DEFAULT_RESOURCE_MD5 = "";
    public static final ResourceType DEFAULT_RESOURCE_TYPE = null;
    public static final String DEFAULT_RESOURCE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _resource_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String resource_md5;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ResourceType#ADAPTER", tag = 2)
    public final ResourceType resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String resource_url;

    public static final class Builder extends Message.Builder<Resource, Builder> {
        private int _resource_type_value;
        public String resource_md5;
        public ResourceType resource_type;
        public String resource_url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._resource_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Resource build() {
            return new Resource(this.resource_url, this.resource_type, this._resource_type_value, this.resource_md5, super.buildUnknownFields());
        }

        public Builder resource_md5(String r1) {
            this.resource_md5 = r1;
            return this;
        }

        public Builder resource_type(ResourceType r2) {
            this.resource_type = r2;
            if (r2 == ResourceType.UNRECOGNIZED) goto L5;
            this._resource_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder resource_url(String r1) {
            this.resource_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Resource> r0 = ProtoAdapter.newMessageAdapter(Resource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESOURCE_TYPE = ResourceType.ResourceTypeNone;
    }

    public Resource(String r7, ResourceType r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Resource(String r2, ResourceType r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_RESOURCE_TYPE.getValue();
        this.resource_url = r2;
        this.resource_type = r3;
        this._resource_type_value = r4;
        this.resource_md5 = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Resource) == true) goto L8;
        return false;
    L8:
        Resource r6 = (Resource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.resource_url, r6.resource_url) == false) goto L19;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._resource_type_value), Integer.valueOf(r6._resource_type_value)) == false) goto L19;
        if (Internal.equals(this.resource_md5, r6.resource_md5) == false) goto L19;
        return true;
    }

    public final int getResource_typeValue() {
        return this._resource_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.resource_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ResourceType r6 = this.resource_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._resource_type_value) * 37;
        String r9 = this.resource_md5;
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
        r0.resource_url = this.resource_url;
        r0.resource_type = this.resource_type;
        Builder.access$002(r0, this._resource_type_value);
        r0.resource_md5 = this.resource_md5;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
