package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CustomFaceExtend extends AndroidMessage<CustomFaceExtend, Builder> {
    public static final ProtoAdapter<CustomFaceExtend> ADAPTER = null;
    public static final Parcelable.Creator<CustomFaceExtend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 1)
    public final Resource icon_select;

    public static final class Builder extends Message.Builder<CustomFaceExtend, Builder> {
        public Resource icon_select;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CustomFaceExtend build() {
            return new CustomFaceExtend(this.icon_select, super.buildUnknownFields());
        }

        public Builder icon_select(Resource r1) {
            this.icon_select = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CustomFaceExtend> r0 = ProtoAdapter.newMessageAdapter(CustomFaceExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CustomFaceExtend(Resource r2) {
        this(r2, ByteString.EMPTY);
    }

    public CustomFaceExtend(Resource r2, ByteString r3) {
        super(ADAPTER, r3);
        this.icon_select = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomFaceExtend) == true) goto L8;
        return false;
    L8:
        CustomFaceExtend r6 = (CustomFaceExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.icon_select, r6.icon_select) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.icon_select;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.icon_select = this.icon_select;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
