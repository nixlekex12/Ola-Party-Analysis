package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KickOffReq extends AndroidMessage<KickOffReq, Builder> {
    public static final ProtoAdapter<KickOffReq> ADAPTER = null;
    public static final Parcelable.Creator<KickOffReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_ONLY_THIS = null;
    public static final String DEFAULT_REASON = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final Map<String, String> msgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean only_this;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<KickOffReq, Builder> {
        public String cid;
        public Map<String, String> msgs;
        public boolean only_this;
        public String reason;
        public int type;
        public long uid;

        public Builder() {
            this.msgs = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KickOffReq build() {
            return new KickOffReq(this.cid, Long.valueOf(this.uid), this.reason, Boolean.valueOf(this.only_this), Integer.valueOf(this.type), this.msgs, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder msgs(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.msgs = r1;
            return this;
        }

        public Builder only_this(Boolean r1) {
            this.only_this = r1.booleanValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KickOffReq> r0 = ProtoAdapter.newMessageAdapter(KickOffReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_ONLY_THIS = Boolean.FALSE;
        DEFAULT_TYPE = 0;
    }

    public KickOffReq(String r9, Long r10, String r11, Boolean r12, Integer r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public KickOffReq(String r2, Long r3, String r4, Boolean r5, Integer r6, Map<String, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.uid = r3;
        this.reason = r4;
        this.only_this = r5;
        this.type = r6;
        this.msgs = Internal.immutableCopyOf("msgs", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KickOffReq) == true) goto L8;
        return false;
    L8:
        KickOffReq r6 = (KickOffReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.reason, r6.reason) == false) goto L23;
        if (Internal.equals(this.only_this, r6.only_this) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (this.msgs.equals(r6.msgs) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.only_this;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.type;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.msgs.hashCode();
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.reason = this.reason;
        r0.only_this = this.only_this.booleanValue();
        r0.type = this.type.intValue();
        r0.msgs = Internal.copyOf(this.msgs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
