package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DelCpMicwaveReq extends AndroidMessage<DelCpMicwaveReq, Builder> {
    public static final ProtoAdapter<DelCpMicwaveReq> ADAPTER = null;
    public static final Parcelable.Creator<DelCpMicwaveReq> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<DelCpMicwaveReq, Builder> {
        public long id;
        public String source;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelCpMicwaveReq build() {
            return new DelCpMicwaveReq(this.source, Long.valueOf(this.id), this.uids, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DelCpMicwaveReq> r0 = ProtoAdapter.newMessageAdapter(DelCpMicwaveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public DelCpMicwaveReq(String r2, Long r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DelCpMicwaveReq(String r2, Long r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.source = r2;
        this.id = r3;
        this.uids = Internal.immutableCopyOf("uids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelCpMicwaveReq) == true) goto L8;
        return false;
    L8:
        DelCpMicwaveReq r6 = (DelCpMicwaveReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L17;
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (this.uids.equals(r6.uids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.uids.hashCode();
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
        r0.source = this.source;
        r0.id = this.id.longValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
