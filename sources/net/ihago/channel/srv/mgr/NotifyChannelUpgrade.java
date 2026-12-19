package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyChannelUpgrade extends AndroidMessage<NotifyChannelUpgrade, Builder> {
    public static final ProtoAdapter<NotifyChannelUpgrade> ADAPTER = null;
    public static final Parcelable.Creator<NotifyChannelUpgrade> CREATOR = null;
    public static final String DEFAULT_TOP_CID = "";
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String top_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer version;

    public static final class Builder extends Message.Builder<NotifyChannelUpgrade, Builder> {
        public String top_cid;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyChannelUpgrade build() {
            return new NotifyChannelUpgrade(Integer.valueOf(this.version), this.top_cid, super.buildUnknownFields());
        }

        public Builder top_cid(String r1) {
            this.top_cid = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyChannelUpgrade> r0 = ProtoAdapter.newMessageAdapter(NotifyChannelUpgrade.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0;
    }

    public NotifyChannelUpgrade(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifyChannelUpgrade(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.version = r2;
        this.top_cid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyChannelUpgrade) == true) goto L8;
        return false;
    L8:
        NotifyChannelUpgrade r6 = (NotifyChannelUpgrade) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L15;
        if (Internal.equals(this.top_cid, r6.top_cid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.version;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.top_cid;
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
        r0.version = this.version.intValue();
        r0.top_cid = this.top_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
