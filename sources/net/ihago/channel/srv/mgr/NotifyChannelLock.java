package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyChannelLock extends AndroidMessage<NotifyChannelLock, Builder> {
    public static final ProtoAdapter<NotifyChannelLock> ADAPTER = null;
    public static final Parcelable.Creator<NotifyChannelLock> CREATOR = null;
    public static final Boolean DEFAULT_LOCK = null;
    public static final String DEFAULT_PWD_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean lock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pwd_token;

    public static final class Builder extends Message.Builder<NotifyChannelLock, Builder> {
        public boolean lock;
        public String pwd_token;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyChannelLock build() {
            return new NotifyChannelLock(Boolean.valueOf(this.lock), this.pwd_token, super.buildUnknownFields());
        }

        public Builder lock(Boolean r1) {
            this.lock = r1.booleanValue();
            return this;
        }

        public Builder pwd_token(String r1) {
            this.pwd_token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyChannelLock> r0 = ProtoAdapter.newMessageAdapter(NotifyChannelLock.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCK = Boolean.FALSE;
    }

    public NotifyChannelLock(Boolean r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifyChannelLock(Boolean r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.lock = r2;
        this.pwd_token = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyChannelLock) == true) goto L8;
        return false;
    L8:
        NotifyChannelLock r6 = (NotifyChannelLock) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.lock, r6.lock) == false) goto L15;
        if (Internal.equals(this.pwd_token, r6.pwd_token) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.lock;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pwd_token;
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
        r0.lock = this.lock.booleanValue();
        r0.pwd_token = this.pwd_token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
