package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportUserLockStatusReq extends AndroidMessage<ReportUserLockStatusReq, Builder> {
    public static final ProtoAdapter<ReportUserLockStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportUserLockStatusReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_LOCK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_lock;

    public static final class Builder extends Message.Builder<ReportUserLockStatusReq, Builder> {
        public BaseReq base;
        public boolean is_lock;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportUserLockStatusReq build() {
            return new ReportUserLockStatusReq(this.base, Boolean.valueOf(this.is_lock), super.buildUnknownFields());
        }

        public Builder is_lock(Boolean r1) {
            this.is_lock = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportUserLockStatusReq> r0 = ProtoAdapter.newMessageAdapter(ReportUserLockStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_LOCK = Boolean.FALSE;
    }

    public ReportUserLockStatusReq(BaseReq r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReportUserLockStatusReq(BaseReq r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.is_lock = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportUserLockStatusReq) == true) goto L8;
        return false;
    L8:
        ReportUserLockStatusReq r6 = (ReportUserLockStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (Internal.equals(this.is_lock, r6.is_lock) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_lock;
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
        r0.base = this.base;
        r0.is_lock = this.is_lock.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
