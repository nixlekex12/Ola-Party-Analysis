package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CancelInfo extends AndroidMessage<CancelInfo, Builder> {
    public static final ProtoAdapter<CancelInfo> ADAPTER = null;
    public static final Parcelable.Creator<CancelInfo> CREATOR = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final String DEFAULT_RID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 5)
    public final List<Long> members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<CancelInfo, Builder> {
        public List<Long> members;
        public long record_id;
        public String rid;
        public long uid;

        public Builder() {
            this.members = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CancelInfo build() {
            return new CancelInfo(this.rid, Long.valueOf(this.record_id), Long.valueOf(this.uid), this.members, super.buildUnknownFields());
        }

        public Builder members(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder record_id(Long r3) {
            this.record_id = r3.longValue();
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CancelInfo> r0 = ProtoAdapter.newMessageAdapter(CancelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
        DEFAULT_UID = 0L;
    }

    public CancelInfo(String r7, Long r8, Long r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CancelInfo(String r2, Long r3, Long r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.rid = r2;
        this.record_id = r3;
        this.uid = r4;
        this.members = Internal.immutableCopyOf("members", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CancelInfo) == true) goto L8;
        return false;
    L8:
        CancelInfo r6 = (CancelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L19;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (this.members.equals(r6.members) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.record_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.members.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rid = this.rid;
        r0.record_id = this.record_id.longValue();
        r0.uid = this.uid.longValue();
        r0.members = Internal.copyOf(this.members);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
