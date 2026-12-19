package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConnectNotify extends AndroidMessage<ConnectNotify, Builder> {
    public static final ProtoAdapter<ConnectNotify> ADAPTER = null;
    public static final Parcelable.Creator<ConnectNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_CONNECTED = null;
    public static final String DEFAULT_OTHERCID = "";
    public static final Long DEFAULT_OTHERUID = null;
    public static final String DEFAULT_PKID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final String DEFAULT_TRIGGER_CID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean connected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String otherCID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long otherUID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String pkID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String trigger_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ConnectNotify, Builder> {
        public String cid;
        public boolean connected;
        public String otherCID;
        public long otherUID;
        public String pkID;
        public long timestamp;
        public String trigger_cid;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConnectNotify build() {
            return new ConnectNotify(Long.valueOf(this.uid), this.cid, Long.valueOf(this.otherUID), this.otherCID, Boolean.valueOf(this.connected), Long.valueOf(this.timestamp), this.pkID, this.trigger_cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder connected(Boolean r1) {
            this.connected = r1.booleanValue();
            return this;
        }

        public Builder otherCID(String r1) {
            this.otherCID = r1;
            return this;
        }

        public Builder otherUID(Long r3) {
            this.otherUID = r3.longValue();
            return this;
        }

        public Builder pkID(String r1) {
            this.pkID = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder trigger_cid(String r1) {
            this.trigger_cid = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ConnectNotify> r0 = ProtoAdapter.newMessageAdapter(ConnectNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_OTHERUID = 0L;
        DEFAULT_CONNECTED = Boolean.FALSE;
        DEFAULT_TIMESTAMP = 0L;
    }

    public ConnectNotify(Long r11, String r12, Long r13, String r14, Boolean r15, Long r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ConnectNotify(Long r2, String r3, Long r4, String r5, Boolean r6, Long r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.uid = r2;
        this.cid = r3;
        this.otherUID = r4;
        this.otherCID = r5;
        this.connected = r6;
        this.timestamp = r7;
        this.pkID = r8;
        this.trigger_cid = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConnectNotify) == true) goto L8;
        return false;
    L8:
        ConnectNotify r6 = (ConnectNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.otherUID, r6.otherUID) == false) goto L27;
        if (Internal.equals(this.otherCID, r6.otherCID) == false) goto L27;
        if (Internal.equals(this.connected, r6.connected) == false) goto L27;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L27;
        if (Internal.equals(this.pkID, r6.pkID) == false) goto L27;
        if (Internal.equals(this.trigger_cid, r6.trigger_cid) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.otherUID;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.otherCID;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.connected;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.timestamp;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.pkID;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.trigger_cid;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.otherUID = this.otherUID.longValue();
        r0.otherCID = this.otherCID;
        r0.connected = this.connected.booleanValue();
        r0.timestamp = this.timestamp.longValue();
        r0.pkID = this.pkID;
        r0.trigger_cid = this.trigger_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
