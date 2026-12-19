package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchReq extends AndroidMessage<MatchReq, Builder> {
    public static final ProtoAdapter<MatchReq> ADAPTER = null;
    public static final Parcelable.Creator<MatchReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CUSTOM_PUNISH_MSG = "";
    public static final Integer DEFAULT_MODE = null;
    public static final Long DEFAULT_PK_DURATION = null;
    public static final String DEFAULT_PUNISH_ID = "";
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String custom_punish_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long pk_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String punish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String source;

    public static final class Builder extends Message.Builder<MatchReq, Builder> {
        public String cid;
        public String custom_punish_msg;
        public int mode;
        public long pk_duration;
        public String punish_id;
        public String source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchReq build() {
            return new MatchReq(this.cid, Integer.valueOf(this.mode), this.source, this.punish_id, Long.valueOf(this.pk_duration), this.custom_punish_msg, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder custom_punish_msg(String r1) {
            this.custom_punish_msg = r1;
            return this;
        }

        public Builder mode(Integer r1) {
            this.mode = r1.intValue();
            return this;
        }

        public Builder pk_duration(Long r3) {
            this.pk_duration = r3.longValue();
            return this;
        }

        public Builder punish_id(String r1) {
            this.punish_id = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MatchReq> r0 = ProtoAdapter.newMessageAdapter(MatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = 0;
        DEFAULT_PK_DURATION = 0L;
    }

    public MatchReq(String r9, Integer r10, String r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public MatchReq(String r2, Integer r3, String r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.mode = r3;
        this.source = r4;
        this.punish_id = r5;
        this.pk_duration = r6;
        this.custom_punish_msg = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchReq) == true) goto L8;
        return false;
    L8:
        MatchReq r6 = (MatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.mode, r6.mode) == false) goto L23;
        if (Internal.equals(this.source, r6.source) == false) goto L23;
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L23;
        if (Internal.equals(this.pk_duration, r6.pk_duration) == false) goto L23;
        if (Internal.equals(this.custom_punish_msg, r6.custom_punish_msg) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.mode;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.punish_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.pk_duration;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.custom_punish_msg;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.mode = this.mode.intValue();
        r0.source = this.source;
        r0.punish_id = this.punish_id;
        r0.pk_duration = this.pk_duration.longValue();
        r0.custom_punish_msg = this.custom_punish_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
