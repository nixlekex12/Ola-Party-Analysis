package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReadActMsgReq extends AndroidMessage<ReadActMsgReq, Builder> {
    public static final ProtoAdapter<ReadActMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<ReadActMsgReq> CREATOR = null;
    public static final String DEFAULT_NAMESPACE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String namespace;

    public static final class Builder extends Message.Builder<ReadActMsgReq, Builder> {
        public List<Long> ids;
        public String namespace;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReadActMsgReq build() {
            return new ReadActMsgReq(this.ids, this.namespace, super.buildUnknownFields());
        }

        public Builder ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReadActMsgReq> r0 = ProtoAdapter.newMessageAdapter(ReadActMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ReadActMsgReq(List<Long> r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReadActMsgReq(List<Long> r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.namespace = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReadActMsgReq) == true) goto L8;
        return false;
    L8:
        ReadActMsgReq r6 = (ReadActMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L15;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        String r2 = this.namespace;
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
        r0.namespace = this.namespace;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
