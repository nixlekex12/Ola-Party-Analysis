package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PrivilegeUpdate extends AndroidMessage<PrivilegeUpdate, Builder> {
    public static final ProtoAdapter<PrivilegeUpdate> ADAPTER = null;
    public static final Parcelable.Creator<PrivilegeUpdate> CREATOR = null;
    public static final Integer DEFAULT_PRIVILEGE_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer privilege_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PrivilegeUpdate, Builder> {
        public List<Long> ids;
        public int privilege_type;
        public long uid;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrivilegeUpdate build() {
            return new PrivilegeUpdate(Long.valueOf(this.uid), Integer.valueOf(this.privilege_type), this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder privilege_type(Integer r1) {
            this.privilege_type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrivilegeUpdate> r0 = ProtoAdapter.newMessageAdapter(PrivilegeUpdate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PRIVILEGE_TYPE = 0;
    }

    public PrivilegeUpdate(Long r2, Integer r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PrivilegeUpdate(Long r2, Integer r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.privilege_type = r3;
        this.ids = Internal.immutableCopyOf("ids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrivilegeUpdate) == true) goto L8;
        return false;
    L8:
        PrivilegeUpdate r6 = (PrivilegeUpdate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.privilege_type, r6.privilege_type) == false) goto L17;
        if (this.ids.equals(r6.ids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.privilege_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.ids.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.privilege_type = this.privilege_type.intValue();
        r0.ids = Internal.copyOf(this.ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
