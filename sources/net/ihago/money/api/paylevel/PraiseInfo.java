package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PraiseInfo extends AndroidMessage<PraiseInfo, Builder> {
    public static final ProtoAdapter<PraiseInfo> ADAPTER = null;
    public static final Parcelable.Creator<PraiseInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_PRIZE_ICON = "";
    public static final Integer DEFAULT_PRIZE_ID = null;
    public static final String DEFAULT_PRIZE_NAME = "";
    public static final Integer DEFAULT_PRIZE_NUM = null;
    public static final Integer DEFAULT_PRIZE_TYPE = null;
    public static final Long DEFAULT_TTL = null;
    public static final String DEFAULT_TTL_AMOUNT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String prize_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer prize_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String prize_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer prize_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer prize_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ttl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String ttl_amount;

    public static final class Builder extends Message.Builder<PraiseInfo, Builder> {
        public boolean is_open;
        public String jump_url;
        public String prize_icon;
        public int prize_id;
        public String prize_name;
        public int prize_num;
        public int prize_type;
        public long ttl;
        public String ttl_amount;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PraiseInfo build() {
            return new PraiseInfo(Integer.valueOf(this.prize_id), Integer.valueOf(this.prize_type), this.prize_name, Long.valueOf(this.ttl), this.ttl_amount, Integer.valueOf(this.prize_num), this.prize_icon, Boolean.valueOf(this.is_open), this.jump_url, super.buildUnknownFields());
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder prize_icon(String r1) {
            this.prize_icon = r1;
            return this;
        }

        public Builder prize_id(Integer r1) {
            this.prize_id = r1.intValue();
            return this;
        }

        public Builder prize_name(String r1) {
            this.prize_name = r1;
            return this;
        }

        public Builder prize_num(Integer r1) {
            this.prize_num = r1.intValue();
            return this;
        }

        public Builder prize_type(Integer r1) {
            this.prize_type = r1.intValue();
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }

        public Builder ttl_amount(String r1) {
            this.ttl_amount = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PraiseInfo> r0 = ProtoAdapter.newMessageAdapter(PraiseInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIZE_ID = 0;
        DEFAULT_PRIZE_TYPE = 0;
        DEFAULT_TTL = 0L;
        DEFAULT_PRIZE_NUM = 0;
        DEFAULT_IS_OPEN = Boolean.FALSE;
    }

    public PraiseInfo(Integer r12, Integer r13, String r14, Long r15, String r16, Integer r17, String r18, Boolean r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PraiseInfo(Integer r2, Integer r3, String r4, Long r5, String r6, Integer r7, String r8, Boolean r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.prize_id = r2;
        this.prize_type = r3;
        this.prize_name = r4;
        this.ttl = r5;
        this.ttl_amount = r6;
        this.prize_num = r7;
        this.prize_icon = r8;
        this.is_open = r9;
        this.jump_url = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PraiseInfo) == true) goto L8;
        return false;
    L8:
        PraiseInfo r6 = (PraiseInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L29;
        if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L29;
        if (Internal.equals(this.prize_name, r6.prize_name) == false) goto L29;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L29;
        if (Internal.equals(this.ttl_amount, r6.ttl_amount) == false) goto L29;
        if (Internal.equals(this.prize_num, r6.prize_num) == false) goto L29;
        if (Internal.equals(this.prize_icon, r6.prize_icon) == false) goto L29;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L29;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.prize_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.prize_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.prize_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ttl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ttl_amount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.prize_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.prize_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_open;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.jump_url;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.prize_id = this.prize_id.intValue();
        r0.prize_type = this.prize_type.intValue();
        r0.prize_name = this.prize_name;
        r0.ttl = this.ttl.longValue();
        r0.ttl_amount = this.ttl_amount;
        r0.prize_num = this.prize_num.intValue();
        r0.prize_icon = this.prize_icon;
        r0.is_open = this.is_open.booleanValue();
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
