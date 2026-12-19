package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeItem extends AndroidMessage<ThemeItem, Builder> {
    public static final ProtoAdapter<ThemeItem> ADAPTER = null;
    public static final Parcelable.Creator<ThemeItem> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_LEFT_TIME = null;
    public static final Long DEFAULT_ROOM_OWNER = null;
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_LV = null;
    public static final Long DEFAULT_THEME_OWNER = null;
    public static final Integer DEFAULT_THEME_TYPE = null;
    public static final Long DEFAULT_THEME_VAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long left_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long room_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer theme_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long theme_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long theme_val;

    public static final class Builder extends Message.Builder<ThemeItem, Builder> {
        public String cid;
        public long left_time;
        public long room_owner;
        public int theme_id;
        public int theme_lv;
        public long theme_owner;
        public int theme_type;
        public long theme_val;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeItem build() {
            return new ThemeItem(this.cid, Integer.valueOf(this.theme_id), Integer.valueOf(this.theme_lv), Long.valueOf(this.theme_owner), Long.valueOf(this.theme_val), Long.valueOf(this.left_time), Long.valueOf(this.room_owner), Integer.valueOf(this.theme_type), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder left_time(Long r3) {
            this.left_time = r3.longValue();
            return this;
        }

        public Builder room_owner(Long r3) {
            this.room_owner = r3.longValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_lv(Integer r1) {
            this.theme_lv = r1.intValue();
            return this;
        }

        public Builder theme_owner(Long r3) {
            this.theme_owner = r3.longValue();
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }

        public Builder theme_val(Long r3) {
            this.theme_val = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeItem> r0 = ProtoAdapter.newMessageAdapter(ThemeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_LV = 0;
        DEFAULT_THEME_OWNER = 0L;
        DEFAULT_THEME_VAL = 0L;
        DEFAULT_LEFT_TIME = 0L;
        DEFAULT_ROOM_OWNER = 0L;
        DEFAULT_THEME_TYPE = 0;
    }

    public ThemeItem(String r11, Integer r12, Integer r13, Long r14, Long r15, Long r16, Long r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ThemeItem(String r2, Integer r3, Integer r4, Long r5, Long r6, Long r7, Long r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.cid = r2;
        this.theme_id = r3;
        this.theme_lv = r4;
        this.theme_owner = r5;
        this.theme_val = r6;
        this.left_time = r7;
        this.room_owner = r8;
        this.theme_type = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeItem) == true) goto L8;
        return false;
    L8:
        ThemeItem r6 = (ThemeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L27;
        if (Internal.equals(this.theme_lv, r6.theme_lv) == false) goto L27;
        if (Internal.equals(this.theme_owner, r6.theme_owner) == false) goto L27;
        if (Internal.equals(this.theme_val, r6.theme_val) == false) goto L27;
        if (Internal.equals(this.left_time, r6.left_time) == false) goto L27;
        if (Internal.equals(this.room_owner, r6.room_owner) == false) goto L27;
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.theme_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.theme_lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.theme_owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.theme_val;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.left_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.room_owner;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.theme_type;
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
        r0.cid = this.cid;
        r0.theme_id = this.theme_id.intValue();
        r0.theme_lv = this.theme_lv.intValue();
        r0.theme_owner = this.theme_owner.longValue();
        r0.theme_val = this.theme_val.longValue();
        r0.left_time = this.left_time.longValue();
        r0.room_owner = this.room_owner.longValue();
        r0.theme_type = this.theme_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
