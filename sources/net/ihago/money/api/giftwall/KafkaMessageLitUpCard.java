package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageLitUpCard extends AndroidMessage<KafkaMessageLitUpCard, Builder> {
    public static final ProtoAdapter<KafkaMessageLitUpCard> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageLitUpCard> CREATOR = null;
    public static final Long DEFAULT_ADD_CARD_LITUP_NUM = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final Long DEFAULT_CARD_LITUP_NUM = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_VIDEO = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long add_card_litup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long card_litup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<KafkaMessageLitUpCard, Builder> {
        public long add_card_litup_num;
        public long card_id;
        public long card_litup_num;
        public String cid;
        public boolean is_video;
        public long timestamp;
        public long uid;

        public Builder() {
        }

        public Builder add_card_litup_num(Long r3) {
            this.add_card_litup_num = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessageLitUpCard build() {
            return new KafkaMessageLitUpCard(Long.valueOf(this.uid), Long.valueOf(this.card_id), Long.valueOf(this.card_litup_num), Long.valueOf(this.add_card_litup_num), Long.valueOf(this.timestamp), this.cid, Boolean.valueOf(this.is_video), super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder card_litup_num(Long r3) {
            this.card_litup_num = r3.longValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_video(Boolean r1) {
            this.is_video = r1.booleanValue();
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KafkaMessageLitUpCard> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageLitUpCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CARD_ID = 0L;
        DEFAULT_CARD_LITUP_NUM = 0L;
        DEFAULT_ADD_CARD_LITUP_NUM = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_IS_VIDEO = Boolean.FALSE;
    }

    public KafkaMessageLitUpCard(Long r10, Long r11, Long r12, Long r13, Long r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public KafkaMessageLitUpCard(Long r2, Long r3, Long r4, Long r5, Long r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.card_id = r3;
        this.card_litup_num = r4;
        this.add_card_litup_num = r5;
        this.timestamp = r6;
        this.cid = r7;
        this.is_video = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageLitUpCard) == true) goto L8;
        return false;
    L8:
        KafkaMessageLitUpCard r6 = (KafkaMessageLitUpCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L25;
        if (Internal.equals(this.card_litup_num, r6.card_litup_num) == false) goto L25;
        if (Internal.equals(this.add_card_litup_num, r6.add_card_litup_num) == false) goto L25;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.is_video, r6.is_video) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.card_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.card_litup_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.add_card_litup_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.timestamp;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_video;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.card_id = this.card_id.longValue();
        r0.card_litup_num = this.card_litup_num.longValue();
        r0.add_card_litup_num = this.add_card_litup_num.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.cid = this.cid;
        r0.is_video = this.is_video.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
