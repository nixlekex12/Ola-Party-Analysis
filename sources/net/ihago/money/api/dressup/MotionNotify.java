package net.ihago.money.api.dressup;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MotionNotify extends AndroidMessage<MotionNotify, Builder> {
    public static final ProtoAdapter<MotionNotify> ADAPTER = null;
    public static final Parcelable.Creator<MotionNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo from_uid;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo to_uid;

    public static final class Builder extends Message.Builder<MotionNotify, Builder> {
        public UserInfo from_uid;
        public DressItem item;
        public UserInfo to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MotionNotify build() {
            return new MotionNotify(this.item, this.from_uid, this.to_uid, super.buildUnknownFields());
        }

        public Builder from_uid(UserInfo r1) {
            this.from_uid = r1;
            return this;
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }

        public Builder to_uid(UserInfo r1) {
            this.to_uid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MotionNotify> r0 = ProtoAdapter.newMessageAdapter(MotionNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MotionNotify(DressItem r2, UserInfo r3, UserInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MotionNotify(DressItem r2, UserInfo r3, UserInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.item = r2;
        this.from_uid = r3;
        this.to_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MotionNotify) == true) goto L8;
        return false;
    L8:
        MotionNotify r6 = (MotionNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L17;
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L17;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.from_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.to_uid;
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
        r0.item = this.item;
        r0.from_uid = this.from_uid;
        r0.to_uid = this.to_uid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
