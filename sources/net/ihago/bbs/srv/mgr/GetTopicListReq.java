package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Topic;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopicListReq extends AndroidMessage<GetTopicListReq, Builder> {
    public static final ProtoAdapter<GetTopicListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicListReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    @WireField(adapter = "net.ihago.base.tag.Topic#ADAPTER", tag = 2)
    public final Topic selector;

    public static final class Builder extends Message.Builder<GetTopicListReq, Builder> {
        public List<String> ids;
        public Topic selector;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicListReq build() {
            return new GetTopicListReq(this.ids, this.selector, super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder selector(Topic r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicListReq> r0 = ProtoAdapter.newMessageAdapter(GetTopicListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTopicListReq(List<String> r2, Topic r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTopicListReq(List<String> r2, Topic r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.selector = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicListReq) == true) goto L8;
        return false;
    L8:
        GetTopicListReq r6 = (GetTopicListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L15;
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        Topic r2 = this.selector;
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
        r0.ids = Internal.copyOf(this.ids);
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
