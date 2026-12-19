package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetFollowReq extends AndroidMessage<SetFollowReq, Builder> {
    public static final ProtoAdapter<SetFollowReq> ADAPTER = null;
    public static final Parcelable.Creator<SetFollowReq> CREATOR = null;
    public static final Boolean DEFAULT_H5 = null;
    public static final Integer DEFAULT_PATH = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean h5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<SetFollowReq, Builder> {
        public boolean h5;
        public int path;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetFollowReq build() {
            return new SetFollowReq(Long.valueOf(this.uid), Integer.valueOf(this.path), Boolean.valueOf(this.h5), super.buildUnknownFields());
        }

        public Builder h5(Boolean r1) {
            this.h5 = r1.booleanValue();
            return this;
        }

        public Builder path(Integer r1) {
            this.path = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetFollowReq> r0 = ProtoAdapter.newMessageAdapter(SetFollowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PATH = 0;
        DEFAULT_H5 = Boolean.FALSE;
    }

    public SetFollowReq(Long r2, Integer r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SetFollowReq(Long r2, Integer r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.path = r3;
        this.h5 = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetFollowReq) == true) goto L8;
        return false;
    L8:
        SetFollowReq r6 = (SetFollowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.path, r6.path) == false) goto L17;
        if (Internal.equals(this.h5, r6.h5) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.path;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.h5;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.uid = this.uid.longValue();
        r0.path = this.path.intValue();
        r0.h5 = this.h5.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
