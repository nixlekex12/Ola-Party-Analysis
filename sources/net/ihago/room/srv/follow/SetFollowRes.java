package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetFollowRes extends AndroidMessage<SetFollowRes, Builder> {
    public static final ProtoAdapter<SetFollowRes> ADAPTER = null;
    public static final Parcelable.Creator<SetFollowRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "net.ihago.room.srv.follow.FollowUserInfo#ADAPTER", tag = 2)
    public final FollowUserInfo info;

    public static final class Builder extends Message.Builder<SetFollowRes, Builder> {
        public Error err;
        public FollowUserInfo info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetFollowRes build() {
            return new SetFollowRes(this.err, this.info, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder info(FollowUserInfo r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetFollowRes> r0 = ProtoAdapter.newMessageAdapter(SetFollowRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetFollowRes(Error r2, FollowUserInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetFollowRes(Error r2, FollowUserInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.err = r2;
        this.info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetFollowRes) == true) goto L8;
        return false;
    L8:
        SetFollowRes r6 = (SetFollowRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L15;
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        FollowUserInfo r6 = this.info;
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
        r0.err = this.err;
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
