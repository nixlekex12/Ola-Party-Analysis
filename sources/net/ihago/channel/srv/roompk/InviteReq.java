package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InviteReq extends AndroidMessage<InviteReq, Builder> {
    public static final ProtoAdapter<InviteReq> ADAPTER = null;
    public static final Parcelable.Creator<InviteReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CUSTOM_PUNISH_MSG = "";
    public static final Integer DEFAULT_MODE = null;
    public static final Long DEFAULT_PK_DURATION = null;
    public static final Boolean DEFAULT_PLAY_AGAIN = null;
    public static final String DEFAULT_PLAY_AGAIN_CID = "";
    public static final String DEFAULT_PUNISH_ID = "";
    public static final String DEFAULT_SOURCE = "";
    public static final String DEFAULT_TO_CID = "";
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String custom_punish_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long pk_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean play_again;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String play_again_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String punish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String to_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long to_uid;

    public static final class Builder extends Message.Builder<InviteReq, Builder> {
        public String cid;
        public String custom_punish_msg;
        public int mode;
        public long pk_duration;
        public boolean play_again;
        public String play_again_cid;
        public String punish_id;
        public String source;
        public String to_cid;
        public long to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InviteReq build() {
            return new InviteReq(this.cid, Long.valueOf(this.to_uid), Integer.valueOf(this.mode), this.source, this.punish_id, Boolean.valueOf(this.play_again), this.play_again_cid, Long.valueOf(this.pk_duration), this.to_cid, this.custom_punish_msg, super.buildUnknownFields());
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

        public Builder play_again(Boolean r1) {
            this.play_again = r1.booleanValue();
            return this;
        }

        public Builder play_again_cid(String r1) {
            this.play_again_cid = r1;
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

        public Builder to_cid(String r1) {
            this.to_cid = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InviteReq> r0 = ProtoAdapter.newMessageAdapter(InviteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TO_UID = 0L;
        DEFAULT_MODE = 0;
        DEFAULT_PLAY_AGAIN = Boolean.FALSE;
        DEFAULT_PK_DURATION = 0L;
    }

    public InviteReq(String r13, Long r14, Integer r15, String r16, String r17, Boolean r18, String r19, Long r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public InviteReq(String r2, Long r3, Integer r4, String r5, String r6, Boolean r7, String r8, Long r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.cid = r2;
        this.to_uid = r3;
        this.mode = r4;
        this.source = r5;
        this.punish_id = r6;
        this.play_again = r7;
        this.play_again_cid = r8;
        this.pk_duration = r9;
        this.to_cid = r10;
        this.custom_punish_msg = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InviteReq) == true) goto L8;
        return false;
    L8:
        InviteReq r6 = (InviteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L31;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L31;
        if (Internal.equals(this.mode, r6.mode) == false) goto L31;
        if (Internal.equals(this.source, r6.source) == false) goto L31;
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L31;
        if (Internal.equals(this.play_again, r6.play_again) == false) goto L31;
        if (Internal.equals(this.play_again_cid, r6.play_again_cid) == false) goto L31;
        if (Internal.equals(this.pk_duration, r6.pk_duration) == false) goto L31;
        if (Internal.equals(this.to_cid, r6.to_cid) == false) goto L31;
        if (Internal.equals(this.custom_punish_msg, r6.custom_punish_msg) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.to_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.mode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.punish_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.play_again;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.play_again_cid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.pk_duration;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.to_cid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.custom_punish_msg;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L45:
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
        r0.to_uid = this.to_uid.longValue();
        r0.mode = this.mode.intValue();
        r0.source = this.source;
        r0.punish_id = this.punish_id;
        r0.play_again = this.play_again.booleanValue();
        r0.play_again_cid = this.play_again_cid;
        r0.pk_duration = this.pk_duration.longValue();
        r0.to_cid = this.to_cid;
        r0.custom_punish_msg = this.custom_punish_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
