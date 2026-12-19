package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.IMMsgItem;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyReceiveMsg extends AndroidMessage<NotifyReceiveMsg, Builder> {
    public static final ProtoAdapter<NotifyReceiveMsg> ADAPTER = null;
    public static final Parcelable.Creator<NotifyReceiveMsg> CREATOR = null;
    public static final Boolean DEFAULT_ALL = null;
    public static final String DEFAULT_MSGID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean all;

    @WireField(adapter = "biz.IMMsgItem#ADAPTER", tag = 3)
    public final IMMsgItem msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String msgid;

    public static final class Builder extends Message.Builder<NotifyReceiveMsg, Builder> {
        public boolean all;
        public IMMsgItem msg;
        public String msgid;

        public Builder() {
        }

        public Builder all(Boolean r1) {
            this.all = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyReceiveMsg build() {
            return new NotifyReceiveMsg(Boolean.valueOf(this.all), this.msgid, this.msg, super.buildUnknownFields());
        }

        public Builder msg(IMMsgItem r1) {
            this.msg = r1;
            return this;
        }

        public Builder msgid(String r1) {
            this.msgid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyReceiveMsg> r0 = ProtoAdapter.newMessageAdapter(NotifyReceiveMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL = Boolean.FALSE;
    }

    public NotifyReceiveMsg(Boolean r2, String r3, IMMsgItem r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyReceiveMsg(Boolean r2, String r3, IMMsgItem r4, ByteString r5) {
        super(ADAPTER, r5);
        this.all = r2;
        this.msgid = r3;
        this.msg = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyReceiveMsg) == true) goto L8;
        return false;
    L8:
        NotifyReceiveMsg r6 = (NotifyReceiveMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.all, r6.all) == false) goto L17;
        if (Internal.equals(this.msgid, r6.msgid) == false) goto L17;
        if (Internal.equals(this.msg, r6.msg) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.all;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.msgid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        IMMsgItem r9 = this.msg;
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
        r0.all = this.all.booleanValue();
        r0.msgid = this.msgid;
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
