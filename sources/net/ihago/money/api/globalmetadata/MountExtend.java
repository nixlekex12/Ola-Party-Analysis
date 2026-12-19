package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MountExtend extends AndroidMessage<MountExtend, Builder> {
    public static final ProtoAdapter<MountExtend> ADAPTER = null;
    public static final Parcelable.Creator<MountExtend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 2)
    public final Resource dynamic_preview_resource;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 1)
    public final Resource static_preview_resource;

    public static final class Builder extends Message.Builder<MountExtend, Builder> {
        public Resource dynamic_preview_resource;
        public Resource static_preview_resource;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MountExtend build() {
            return new MountExtend(this.static_preview_resource, this.dynamic_preview_resource, super.buildUnknownFields());
        }

        public Builder dynamic_preview_resource(Resource r1) {
            this.dynamic_preview_resource = r1;
            return this;
        }

        public Builder static_preview_resource(Resource r1) {
            this.static_preview_resource = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MountExtend> r0 = ProtoAdapter.newMessageAdapter(MountExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MountExtend(Resource r2, Resource r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MountExtend(Resource r2, Resource r3, ByteString r4) {
        super(ADAPTER, r4);
        this.static_preview_resource = r2;
        this.dynamic_preview_resource = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MountExtend) == true) goto L8;
        return false;
    L8:
        MountExtend r6 = (MountExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.static_preview_resource, r6.static_preview_resource) == false) goto L15;
        if (Internal.equals(this.dynamic_preview_resource, r6.dynamic_preview_resource) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.static_preview_resource;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Resource r6 = this.dynamic_preview_resource;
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
        r0.static_preview_resource = this.static_preview_resource;
        r0.dynamic_preview_resource = this.dynamic_preview_resource;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
