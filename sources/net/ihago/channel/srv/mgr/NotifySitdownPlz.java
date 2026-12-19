package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySitdownPlz extends AndroidMessage<NotifySitdownPlz, Builder> {
    public static final ProtoAdapter<NotifySitdownPlz> ADAPTER = null;
    public static final Parcelable.Creator<NotifySitdownPlz> CREATOR = null;
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_PLZ_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String plz_id;

    public static final class Builder extends Message.Builder<NotifySitdownPlz, Builder> {
        public long inviter;
        public String plz_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySitdownPlz build() {
            return new NotifySitdownPlz(this.plz_id, Long.valueOf(this.inviter), super.buildUnknownFields());
        }

        public Builder inviter(Long r3) {
            this.inviter = r3.longValue();
            return this;
        }

        public Builder plz_id(String r1) {
            this.plz_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySitdownPlz> r0 = ProtoAdapter.newMessageAdapter(NotifySitdownPlz.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
    }

    public NotifySitdownPlz(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifySitdownPlz(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.plz_id = r2;
        this.inviter = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySitdownPlz) == true) goto L8;
        return false;
    L8:
        NotifySitdownPlz r6 = (NotifySitdownPlz) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.plz_id, r6.plz_id) == false) goto L15;
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.plz_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.inviter;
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
        r0.plz_id = this.plz_id;
        r0.inviter = this.inviter.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
