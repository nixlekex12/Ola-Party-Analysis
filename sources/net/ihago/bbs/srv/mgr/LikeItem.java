package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LikeItem extends AndroidMessage<LikeItem, Builder> {
    public static final ProtoAdapter<LikeItem> ADAPTER = null;
    public static final Parcelable.Creator<LikeItem> CREATOR = null;
    public static final Boolean DEFAULT_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo liked_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean online;

    public static final class Builder extends Message.Builder<LikeItem, Builder> {
        public UserInfo liked_user;
        public boolean online;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LikeItem build() {
            return new LikeItem(this.liked_user, Boolean.valueOf(this.online), super.buildUnknownFields());
        }

        public Builder liked_user(UserInfo r1) {
            this.liked_user = r1;
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LikeItem> r0 = ProtoAdapter.newMessageAdapter(LikeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE = Boolean.FALSE;
    }

    public LikeItem(UserInfo r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LikeItem(UserInfo r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.liked_user = r2;
        this.online = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LikeItem) == true) goto L8;
        return false;
    L8:
        LikeItem r6 = (LikeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.liked_user, r6.liked_user) == false) goto L15;
        if (Internal.equals(this.online, r6.online) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.liked_user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.online;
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
        r0.liked_user = this.liked_user;
        r0.online = this.online.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
