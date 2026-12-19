package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserTagsReq extends AndroidMessage<GetUserTagsReq, Builder> {
    public static final ProtoAdapter<GetUserTagsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserTagsReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.lowactive.TagReq#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<TagReq> tag_reqs;

    public static final class Builder extends Message.Builder<GetUserTagsReq, Builder> {
        public List<TagReq> tag_reqs;

        public Builder() {
            this.tag_reqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserTagsReq build() {
            return new GetUserTagsReq(this.tag_reqs, super.buildUnknownFields());
        }

        public Builder tag_reqs(List<TagReq> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_reqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserTagsReq> r0 = ProtoAdapter.newMessageAdapter(GetUserTagsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserTagsReq(List<TagReq> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetUserTagsReq(List<TagReq> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tag_reqs = Internal.immutableCopyOf("tag_reqs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserTagsReq) == true) goto L8;
        return false;
    L8:
        GetUserTagsReq r6 = (GetUserTagsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tag_reqs.equals(r6.tag_reqs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tag_reqs.hashCode();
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
        r0.tag_reqs = Internal.copyOf(this.tag_reqs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
