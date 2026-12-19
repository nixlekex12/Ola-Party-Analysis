package net.ihago.base.srv.ualbum;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UpdateReq extends AndroidMessage<UpdateReq, Builder> {
    public static final ProtoAdapter<UpdateReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> add_pictures;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> deleted_pictures;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> pictures;

    public static final class Builder extends Message.Builder<UpdateReq, Builder> {
        public List<String> add_pictures;
        public List<String> deleted_pictures;
        public List<String> pictures;

        public Builder() {
            this.pictures = Internal.newMutableList();
            this.add_pictures = Internal.newMutableList();
            this.deleted_pictures = Internal.newMutableList();
        }

        public Builder add_pictures(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.add_pictures = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateReq build() {
            return new UpdateReq(this.pictures, this.add_pictures, this.deleted_pictures, super.buildUnknownFields());
        }

        public Builder deleted_pictures(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.deleted_pictures = r1;
            return this;
        }

        public Builder pictures(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.pictures = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateReq> r0 = ProtoAdapter.newMessageAdapter(UpdateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateReq(List<String> r2, List<String> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UpdateReq(List<String> r2, List<String> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pictures = Internal.immutableCopyOf("pictures", r2);
        this.add_pictures = Internal.immutableCopyOf("add_pictures", r3);
        this.deleted_pictures = Internal.immutableCopyOf("deleted_pictures", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateReq) == true) goto L8;
        return false;
    L8:
        UpdateReq r6 = (UpdateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.pictures.equals(r6.pictures) == false) goto L17;
        if (this.add_pictures.equals(r6.add_pictures) == false) goto L17;
        if (this.deleted_pictures.equals(r6.deleted_pictures) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((unknownFields().hashCode() * 37) + this.pictures.hashCode()) * 37) + this.add_pictures.hashCode()) * 37) + this.deleted_pictures.hashCode();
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
        r0.pictures = Internal.copyOf(this.pictures);
        r0.add_pictures = Internal.copyOf(this.add_pictures);
        r0.deleted_pictures = Internal.copyOf(this.deleted_pictures);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
