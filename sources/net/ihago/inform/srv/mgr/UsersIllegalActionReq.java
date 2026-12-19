package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UsersIllegalActionReq extends AndroidMessage<UsersIllegalActionReq, Builder> {
    public static final ProtoAdapter<UsersIllegalActionReq> ADAPTER = null;
    public static final Parcelable.Creator<UsersIllegalActionReq> CREATOR = null;
    public static final Integer DEFAULT_ILL_OPR = null;
    public static final Integer DEFAULT_ILL_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer ill_opr;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ill_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<UsersIllegalActionReq, Builder> {
        public int ill_opr;
        public int ill_type;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UsersIllegalActionReq build() {
            return new UsersIllegalActionReq(this.uids, Integer.valueOf(this.ill_type), Integer.valueOf(this.ill_opr), super.buildUnknownFields());
        }

        public Builder ill_opr(Integer r1) {
            this.ill_opr = r1.intValue();
            return this;
        }

        public Builder ill_type(Integer r1) {
            this.ill_type = r1.intValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UsersIllegalActionReq> r0 = ProtoAdapter.newMessageAdapter(UsersIllegalActionReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ILL_TYPE = 0;
        DEFAULT_ILL_OPR = 0;
    }

    public UsersIllegalActionReq(List<Long> r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UsersIllegalActionReq(List<Long> r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.ill_type = r3;
        this.ill_opr = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UsersIllegalActionReq) == true) goto L8;
        return false;
    L8:
        UsersIllegalActionReq r6 = (UsersIllegalActionReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L17;
        if (Internal.equals(this.ill_type, r6.ill_type) == false) goto L17;
        if (Internal.equals(this.ill_opr, r6.ill_opr) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Integer r2 = this.ill_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.ill_opr;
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
        r0.ill_type = this.ill_type.intValue();
        r0.ill_opr = this.ill_opr.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
