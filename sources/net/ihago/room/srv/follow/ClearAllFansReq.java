package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ClearAllFansReq extends AndroidMessage<ClearAllFansReq, Builder> {
    public static final ProtoAdapter<ClearAllFansReq> ADAPTER = null;
    public static final Parcelable.Creator<ClearAllFansReq> CREATOR = null;
    public static final Boolean DEFAULT_ALL = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean all;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> fans_uids;

    public static final class Builder extends Message.Builder<ClearAllFansReq, Builder> {
        public boolean all;
        public long anchor_uid;
        public List<Long> fans_uids;

        public Builder() {
            this.fans_uids = Internal.newMutableList();
        }

        public Builder all(Boolean r1) {
            this.all = r1.booleanValue();
            return this;
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ClearAllFansReq build() {
            return new ClearAllFansReq(Long.valueOf(this.anchor_uid), Boolean.valueOf(this.all), this.fans_uids, super.buildUnknownFields());
        }

        public Builder fans_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fans_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ClearAllFansReq> r0 = ProtoAdapter.newMessageAdapter(ClearAllFansReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_ALL = Boolean.FALSE;
    }

    public ClearAllFansReq(Long r2, Boolean r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ClearAllFansReq(Long r2, Boolean r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.anchor_uid = r2;
        this.all = r3;
        this.fans_uids = Internal.immutableCopyOf("fans_uids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClearAllFansReq) == true) goto L8;
        return false;
    L8:
        ClearAllFansReq r6 = (ClearAllFansReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L17;
        if (Internal.equals(this.all, r6.all) == false) goto L17;
        if (this.fans_uids.equals(r6.fans_uids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.anchor_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.all;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.fans_uids.hashCode();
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
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.all = this.all.booleanValue();
        r0.fans_uids = Internal.copyOf(this.fans_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
