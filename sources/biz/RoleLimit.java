package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class RoleLimit extends AndroidMessage<RoleLimit, Builder> {
    public static final ProtoAdapter<RoleLimit> ADAPTER = null;
    public static final Parcelable.Creator<RoleLimit> CREATOR = null;
    public static final Long DEFAULT_MASTER = null;
    public static final Long DEFAULT_MEMBER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long master;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long member;

    public static final class Builder extends Message.Builder<RoleLimit, Builder> {
        public long master;
        public long member;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public RoleLimit build() {
            return new RoleLimit(Long.valueOf(this.master), Long.valueOf(this.member), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder master(Long r3) {
            this.master = r3.longValue();
            return this;
        }

        public Builder member(Long r3) {
            this.member = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoleLimit> r0 = ProtoAdapter.newMessageAdapter(RoleLimit.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MASTER = 0L;
        DEFAULT_MEMBER = 0L;
    }

    public RoleLimit(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoleLimit(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.master = r2;
        this.member = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoleLimit) == true) goto L8;
        return false;
    L8:
        RoleLimit r6 = (RoleLimit) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.master, r6.master) == false) goto L15;
        if (Internal.equals(this.member, r6.member) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.master;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.member;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.master = this.master.longValue();
        r0.member = this.member.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
