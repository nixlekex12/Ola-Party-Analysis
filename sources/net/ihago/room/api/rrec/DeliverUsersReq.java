package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeliverUsersReq extends AndroidMessage<DeliverUsersReq, Builder> {
    public static final ProtoAdapter<DeliverUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<DeliverUsersReq> CREATOR = null;
    public static final Boolean DEFAULT_DELETE_USERS = null;
    public static final String DEFAULT_IMPORTED_AT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean delete_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String imported_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<DeliverUsersReq, Builder> {
        public boolean delete_users;
        public String imported_at;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeliverUsersReq build() {
            return new DeliverUsersReq(this.uids, this.imported_at, Boolean.valueOf(this.delete_users), super.buildUnknownFields());
        }

        public Builder delete_users(Boolean r1) {
            this.delete_users = r1.booleanValue();
            return this;
        }

        public Builder imported_at(String r1) {
            this.imported_at = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DeliverUsersReq> r0 = ProtoAdapter.newMessageAdapter(DeliverUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DELETE_USERS = Boolean.FALSE;
    }

    public DeliverUsersReq(List<Long> r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DeliverUsersReq(List<Long> r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.imported_at = r3;
        this.delete_users = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeliverUsersReq) == true) goto L8;
        return false;
    L8:
        DeliverUsersReq r6 = (DeliverUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L17;
        if (Internal.equals(this.imported_at, r6.imported_at) == false) goto L17;
        if (Internal.equals(this.delete_users, r6.delete_users) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        String r2 = this.imported_at;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.delete_users;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.imported_at = this.imported_at;
        r0.delete_users = this.delete_users.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
