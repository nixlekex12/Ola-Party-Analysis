package net.ihago.base.srv.pubsubgroup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsubGroupReq extends AndroidMessage<UnsubGroupReq, Builder> {
    public static final ProtoAdapter<UnsubGroupReq> ADAPTER = null;
    public static final Parcelable.Creator<UnsubGroupReq> CREATOR = null;
    public static final Long DEFAULT_SEQID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> groups;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<UnsubGroupReq, Builder> {
        public List<String> groups;
        public long seqid;
        public long uid;

        public Builder() {
            this.groups = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UnsubGroupReq build() {
            return new UnsubGroupReq(Long.valueOf(this.seqid), Long.valueOf(this.uid), this.groups, super.buildUnknownFields());
        }

        public Builder groups(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.groups = r1;
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UnsubGroupReq> r0 = ProtoAdapter.newMessageAdapter(UnsubGroupReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        DEFAULT_UID = 0L;
    }

    public UnsubGroupReq(Long r2, Long r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UnsubGroupReq(Long r2, Long r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.seqid = r2;
        this.uid = r3;
        this.groups = Internal.immutableCopyOf("groups", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UnsubGroupReq) == true) goto L8;
        return false;
    L8:
        UnsubGroupReq r6 = (UnsubGroupReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.groups.equals(r6.groups) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seqid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.groups.hashCode();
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
        r0.seqid = this.seqid.longValue();
        r0.uid = this.uid.longValue();
        r0.groups = Internal.copyOf(this.groups);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
