package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActBookMsg extends AndroidMessage<ActBookMsg, Builder> {
    public static final ProtoAdapter<ActBookMsg> ADAPTER = null;
    public static final Parcelable.Creator<ActBookMsg> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 1)
    public final ActInfo act_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo book_user;

    public static final class Builder extends Message.Builder<ActBookMsg, Builder> {
        public ActInfo act_info;
        public UserInfo book_user;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        public Builder book_user(UserInfo r1) {
            this.book_user = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActBookMsg build() {
            return new ActBookMsg(this.act_info, this.book_user, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ActBookMsg> r0 = ProtoAdapter.newMessageAdapter(ActBookMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ActBookMsg(ActInfo r2, UserInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ActBookMsg(ActInfo r2, UserInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.act_info = r2;
        this.book_user = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActBookMsg) == true) goto L8;
        return false;
    L8:
        ActBookMsg r6 = (ActBookMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L15;
        if (Internal.equals(this.book_user, r6.book_user) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ActInfo r2 = this.act_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.book_user;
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
        r0.act_info = this.act_info;
        r0.book_user = this.book_user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
