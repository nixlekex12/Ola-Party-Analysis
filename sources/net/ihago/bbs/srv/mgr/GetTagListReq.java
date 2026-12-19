package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagListReq extends AndroidMessage<GetTagListReq, Builder> {
    public static final ProtoAdapter<GetTagListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTagListReq> CREATOR = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 2)
    public final Tag selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer type;

    public static final class Builder extends Message.Builder<GetTagListReq, Builder> {
        public List<String> ids;
        public Tag selector;
        public int type;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTagListReq build() {
            return new GetTagListReq(this.ids, this.selector, Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder selector(Tag r1) {
            this.selector = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagListReq> r0 = ProtoAdapter.newMessageAdapter(GetTagListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
    }

    public GetTagListReq(List<String> r2, Tag r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTagListReq(List<String> r2, Tag r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.selector = r3;
        this.type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagListReq) == true) goto L8;
        return false;
    L8:
        GetTagListReq r6 = (GetTagListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L17;
        if (Internal.equals(this.selector, r6.selector) == false) goto L17;
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        Tag r2 = this.selector;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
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
        r0.ids = Internal.copyOf(this.ids);
        r0.selector = this.selector;
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
