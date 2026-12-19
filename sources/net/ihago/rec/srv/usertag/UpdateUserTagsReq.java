package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateUserTagsReq extends AndroidMessage<UpdateUserTagsReq, Builder> {
    public static final ProtoAdapter<UpdateUserTagsReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateUserTagsReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> tag_ids;

    public static final class Builder extends Message.Builder<UpdateUserTagsReq, Builder> {
        public List<String> tag_ids;

        public Builder() {
            this.tag_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateUserTagsReq build() {
            return new UpdateUserTagsReq(this.tag_ids, super.buildUnknownFields());
        }

        public Builder tag_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateUserTagsReq> r0 = ProtoAdapter.newMessageAdapter(UpdateUserTagsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateUserTagsReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public UpdateUserTagsReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tag_ids = Internal.immutableCopyOf("tag_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateUserTagsReq) == true) goto L8;
        return false;
    L8:
        UpdateUserTagsReq r6 = (UpdateUserTagsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tag_ids.equals(r6.tag_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tag_ids.hashCode();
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
        r0.tag_ids = Internal.copyOf(this.tag_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
