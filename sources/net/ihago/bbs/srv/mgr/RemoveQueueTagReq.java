package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RemoveQueueTagReq extends AndroidMessage<RemoveQueueTagReq, Builder> {
    public static final ProtoAdapter<RemoveQueueTagReq> ADAPTER = null;
    public static final Parcelable.Creator<RemoveQueueTagReq> CREATOR = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    public static final String DEFAULT_TID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tid;

    public static final class Builder extends Message.Builder<RemoveQueueTagReq, Builder> {
        public int tab_type;
        public String tid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RemoveQueueTagReq build() {
            return new RemoveQueueTagReq(Integer.valueOf(this.tab_type), this.tid, super.buildUnknownFields());
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RemoveQueueTagReq> r0 = ProtoAdapter.newMessageAdapter(RemoveQueueTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_TYPE = 0;
    }

    public RemoveQueueTagReq(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RemoveQueueTagReq(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_type = r2;
        this.tid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RemoveQueueTagReq) == true) goto L8;
        return false;
    L8:
        RemoveQueueTagReq r6 = (RemoveQueueTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L15;
        if (Internal.equals(this.tid, r6.tid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tid;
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
        r0.tab_type = this.tab_type.intValue();
        r0.tid = this.tid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
