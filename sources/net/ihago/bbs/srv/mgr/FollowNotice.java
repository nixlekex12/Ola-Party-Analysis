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
public final class FollowNotice extends AndroidMessage<FollowNotice, Builder> {
    public static final ProtoAdapter<FollowNotice> ADAPTER = null;
    public static final Parcelable.Creator<FollowNotice> CREATOR = null;
    public static final Integer DEFAULT_DATA_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", tag = 10)
    public final Channel channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer data_type;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameInfo#ADAPTER", tag = 20)
    public final GameInfo game;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<FollowNotice, Builder> {
        public Channel channel;
        public int data_type;
        public GameInfo game;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowNotice build() {
            return new FollowNotice(this.user, this.channel, this.game, Integer.valueOf(this.data_type), super.buildUnknownFields());
        }

        public Builder channel(Channel r1) {
            this.channel = r1;
            return this;
        }

        public Builder data_type(Integer r1) {
            this.data_type = r1.intValue();
            return this;
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FollowNotice> r0 = ProtoAdapter.newMessageAdapter(FollowNotice.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DATA_TYPE = 0;
    }

    public FollowNotice(UserInfo r7, Channel r8, GameInfo r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FollowNotice(UserInfo r2, Channel r3, GameInfo r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user = r2;
        this.channel = r3;
        this.game = r4;
        this.data_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowNotice) == true) goto L8;
        return false;
    L8:
        FollowNotice r6 = (FollowNotice) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.channel, r6.channel) == false) goto L19;
        if (Internal.equals(this.game, r6.game) == false) goto L19;
        if (Internal.equals(this.data_type, r6.data_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Channel r6 = this.channel;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GameInfo r9 = this.game;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.data_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.channel = this.channel;
        r0.game = this.game;
        r0.data_type = this.data_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
