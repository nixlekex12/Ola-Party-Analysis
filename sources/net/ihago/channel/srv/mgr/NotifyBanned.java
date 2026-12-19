package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyBanned extends AndroidMessage<NotifyBanned, Builder> {
    public static final ProtoAdapter<NotifyBanned> ADAPTER = null;
    public static final Parcelable.Creator<NotifyBanned> CREATOR = null;
    public static final Boolean DEFAULT_BANNED = null;
    public static final Long DEFAULT_OPER = null;
    public static final Long DEFAULT_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean banned;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long oper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long time;

    public static final class Builder extends Message.Builder<NotifyBanned, Builder> {
        public boolean banned;
        public long oper;
        public long time;

        public Builder() {
        }

        public Builder banned(Boolean r1) {
            this.banned = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyBanned build() {
            return new NotifyBanned(Long.valueOf(this.oper), Boolean.valueOf(this.banned), Long.valueOf(this.time), super.buildUnknownFields());
        }

        public Builder oper(Long r3) {
            this.oper = r3.longValue();
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyBanned> r0 = ProtoAdapter.newMessageAdapter(NotifyBanned.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPER = 0L;
        DEFAULT_BANNED = Boolean.FALSE;
        DEFAULT_TIME = 0L;
    }

    public NotifyBanned(Long r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyBanned(Long r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.oper = r2;
        this.banned = r3;
        this.time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyBanned) == true) goto L8;
        return false;
    L8:
        NotifyBanned r6 = (NotifyBanned) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.oper, r6.oper) == false) goto L17;
        if (Internal.equals(this.banned, r6.banned) == false) goto L17;
        if (Internal.equals(this.time, r6.time) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.oper;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.banned;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.time;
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
        r0.oper = this.oper.longValue();
        r0.banned = this.banned.booleanValue();
        r0.time = this.time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
