package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActItem extends AndroidMessage<ActItem, Builder> {
    public static final ProtoAdapter<ActItem> ADAPTER = null;
    public static final Parcelable.Creator<ActItem> CREATOR = null;
    public static final Integer DEFAULT_CAN_ACQUIRE_CNT = null;
    public static final Boolean DEFAULT_DISABLE_ACK = null;
    public static final Integer DEFAULT_DISPLAY_CNT = null;
    public static final Integer DEFAULT_DISPLAY_SEC = null;
    public static final Platform DEFAULT_IGNORE_PLATFORM = null;
    public static final Long DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_POP_URL = "";
    public static final Integer DEFAULT_RAND = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ignore_platform_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer can_acquire_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean disable_ack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer display_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer display_sec;

    @WireField(adapter = "net.ihago.active.api.activity.Platform#ADAPTER", tag = 7)
    public final Platform ignore_platform;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pop_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer rand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    public static final class Builder extends Message.Builder<ActItem, Builder> {
        private int _ignore_platform_value;
        public int can_acquire_cnt;
        public boolean disable_ack;
        public int display_cnt;
        public int display_sec;
        public Platform ignore_platform;
        public long item_id;
        public String pic_url;
        public String pop_url;
        public int rand;
        public String token;
        public int type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._ignore_platform_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActItem build() {
            return new ActItem(Long.valueOf(this.item_id), Integer.valueOf(this.type), this.pop_url, this.pic_url, Integer.valueOf(this.rand), this.token, this.ignore_platform, this._ignore_platform_value, Boolean.valueOf(this.disable_ack), Integer.valueOf(this.display_cnt), Integer.valueOf(this.can_acquire_cnt), Integer.valueOf(this.display_sec), super.buildUnknownFields());
        }

        public Builder can_acquire_cnt(Integer r1) {
            this.can_acquire_cnt = r1.intValue();
            return this;
        }

        public Builder disable_ack(Boolean r1) {
            this.disable_ack = r1.booleanValue();
            return this;
        }

        public Builder display_cnt(Integer r1) {
            this.display_cnt = r1.intValue();
            return this;
        }

        public Builder display_sec(Integer r1) {
            this.display_sec = r1.intValue();
            return this;
        }

        public Builder ignore_platform(Platform r2) {
            this.ignore_platform = r2;
            if (r2 == Platform.UNRECOGNIZED) goto L5;
            this._ignore_platform_value = r2.getValue();
        L5:
            return this;
        }

        public Builder item_id(Long r3) {
            this.item_id = r3.longValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder pop_url(String r1) {
            this.pop_url = r1;
            return this;
        }

        public Builder rand(Integer r1) {
            this.rand = r1.intValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActItem> r0 = ProtoAdapter.newMessageAdapter(ActItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_RAND = 0;
        DEFAULT_IGNORE_PLATFORM = Platform.None;
        DEFAULT_DISABLE_ACK = Boolean.FALSE;
        DEFAULT_DISPLAY_CNT = 0;
        DEFAULT_CAN_ACQUIRE_CNT = 0;
        DEFAULT_DISPLAY_SEC = 0;
    }

    public ActItem(Long r15, Integer r16, String r17, String r18, Integer r19, String r20, Platform r21, int r22, Boolean r23, Integer r24, Integer r25, Integer r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public ActItem(Long r2, Integer r3, String r4, String r5, Integer r6, String r7, Platform r8, int r9, Boolean r10, Integer r11, Integer r12, Integer r13, ByteString r14) {
        super(ADAPTER, r14);
        DEFAULT_IGNORE_PLATFORM.getValue();
        this.item_id = r2;
        this.type = r3;
        this.pop_url = r4;
        this.pic_url = r5;
        this.rand = r6;
        this.token = r7;
        this.ignore_platform = r8;
        this._ignore_platform_value = r9;
        this.disable_ack = r10;
        this.display_cnt = r11;
        this.can_acquire_cnt = r12;
        this.display_sec = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActItem) == true) goto L8;
        return false;
    L8:
        ActItem r6 = (ActItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(this.pop_url, r6.pop_url) == false) goto L35;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L35;
        if (Internal.equals(this.rand, r6.rand) == false) goto L35;
        if (Internal.equals(this.token, r6.token) == false) goto L35;
        if (Internal.equals(this.ignore_platform, r6.ignore_platform) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._ignore_platform_value), Integer.valueOf(r6._ignore_platform_value)) == false) goto L35;
        if (Internal.equals(this.disable_ack, r6.disable_ack) == false) goto L35;
        if (Internal.equals(this.display_cnt, r6.display_cnt) == false) goto L35;
        if (Internal.equals(this.can_acquire_cnt, r6.can_acquire_cnt) == false) goto L35;
        if (Internal.equals(this.display_sec, r6.display_sec) == false) goto L35;
        return true;
    }

    public final int getIgnore_platformValue() {
        return this._ignore_platform_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pop_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pic_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.rand;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.token;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Platform r21 = this.ignore_platform;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this._ignore_platform_value) * 37;
        Boolean r24 = this.disable_ack;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.display_cnt;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.can_acquire_cnt;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.display_sec;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.item_id = this.item_id.longValue();
        r0.type = this.type.intValue();
        r0.pop_url = this.pop_url;
        r0.pic_url = this.pic_url;
        r0.rand = this.rand.intValue();
        r0.token = this.token;
        r0.ignore_platform = this.ignore_platform;
        Builder.access$002(r0, this._ignore_platform_value);
        r0.disable_ack = this.disable_ack.booleanValue();
        r0.display_cnt = this.display_cnt.intValue();
        r0.can_acquire_cnt = this.can_acquire_cnt.intValue();
        r0.display_sec = this.display_sec.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
