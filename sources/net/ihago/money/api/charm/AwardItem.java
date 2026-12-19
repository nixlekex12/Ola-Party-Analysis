package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AwardItem extends AndroidMessage<AwardItem, Builder> {
    public static final ProtoAdapter<AwardItem> ADAPTER = null;
    public static final Parcelable.Creator<AwardItem> CREATOR = null;
    public static final Long DEFAULT_BROADCAST = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final Long DEFAULT_GOLD = null;
    public static final Long DEFAULT_HEAD_ICON = null;
    public static final Long DEFAULT_HEAD_ICON_DAY = null;
    public static final Long DEFAULT_INSHOW = null;
    public static final Long DEFAULT_INSHOW_DAY = null;
    public static final String DEFAULT_RANK_NO = "";
    public static final Long DEFAULT_ROOM_BACKGROUND_PIC = null;
    public static final Long DEFAULT_ROOM_BACKGROUND_PIC_DAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long broadcast;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long head_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long head_icon_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long inshow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long inshow_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rank_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long room_background_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long room_background_pic_day;

    public static final class Builder extends Message.Builder<AwardItem, Builder> {
        public long broadcast;
        public long diamond;
        public long gold;
        public long head_icon;
        public long head_icon_day;
        public long inshow;
        public long inshow_day;
        public String rank_no;
        public long room_background_pic;
        public long room_background_pic_day;

        public Builder() {
        }

        public Builder broadcast(Long r3) {
            this.broadcast = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardItem build() {
            return new AwardItem(this.rank_no, Long.valueOf(this.broadcast), Long.valueOf(this.diamond), Long.valueOf(this.gold), Long.valueOf(this.inshow), Long.valueOf(this.inshow_day), Long.valueOf(this.head_icon), Long.valueOf(this.head_icon_day), Long.valueOf(this.room_background_pic), Long.valueOf(this.room_background_pic_day), super.buildUnknownFields());
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder gold(Long r3) {
            this.gold = r3.longValue();
            return this;
        }

        public Builder head_icon(Long r3) {
            this.head_icon = r3.longValue();
            return this;
        }

        public Builder head_icon_day(Long r3) {
            this.head_icon_day = r3.longValue();
            return this;
        }

        public Builder inshow(Long r3) {
            this.inshow = r3.longValue();
            return this;
        }

        public Builder inshow_day(Long r3) {
            this.inshow_day = r3.longValue();
            return this;
        }

        public Builder rank_no(String r1) {
            this.rank_no = r1;
            return this;
        }

        public Builder room_background_pic(Long r3) {
            this.room_background_pic = r3.longValue();
            return this;
        }

        public Builder room_background_pic_day(Long r3) {
            this.room_background_pic_day = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AwardItem> r0 = ProtoAdapter.newMessageAdapter(AwardItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BROADCAST = 0L;
        DEFAULT_DIAMOND = 0L;
        DEFAULT_GOLD = 0L;
        DEFAULT_INSHOW = 0L;
        DEFAULT_INSHOW_DAY = 0L;
        DEFAULT_HEAD_ICON = 0L;
        DEFAULT_HEAD_ICON_DAY = 0L;
        DEFAULT_ROOM_BACKGROUND_PIC = 0L;
        DEFAULT_ROOM_BACKGROUND_PIC_DAY = 0L;
    }

    public AwardItem(String r13, Long r14, Long r15, Long r16, Long r17, Long r18, Long r19, Long r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public AwardItem(String r2, Long r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.rank_no = r2;
        this.broadcast = r3;
        this.diamond = r4;
        this.gold = r5;
        this.inshow = r6;
        this.inshow_day = r7;
        this.head_icon = r8;
        this.head_icon_day = r9;
        this.room_background_pic = r10;
        this.room_background_pic_day = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardItem) == true) goto L8;
        return false;
    L8:
        AwardItem r6 = (AwardItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.rank_no, r6.rank_no) == false) goto L31;
        if (Internal.equals(this.broadcast, r6.broadcast) == false) goto L31;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L31;
        if (Internal.equals(this.gold, r6.gold) == false) goto L31;
        if (Internal.equals(this.inshow, r6.inshow) == false) goto L31;
        if (Internal.equals(this.inshow_day, r6.inshow_day) == false) goto L31;
        if (Internal.equals(this.head_icon, r6.head_icon) == false) goto L31;
        if (Internal.equals(this.head_icon_day, r6.head_icon_day) == false) goto L31;
        if (Internal.equals(this.room_background_pic, r6.room_background_pic) == false) goto L31;
        if (Internal.equals(this.room_background_pic_day, r6.room_background_pic_day) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rank_no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.broadcast;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.diamond;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gold;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.inshow;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.inshow_day;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.head_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.head_icon_day;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.room_background_pic;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.room_background_pic_day;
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
        r0.rank_no = this.rank_no;
        r0.broadcast = this.broadcast.longValue();
        r0.diamond = this.diamond.longValue();
        r0.gold = this.gold.longValue();
        r0.inshow = this.inshow.longValue();
        r0.inshow_day = this.inshow_day.longValue();
        r0.head_icon = this.head_icon.longValue();
        r0.head_icon_day = this.head_icon_day.longValue();
        r0.room_background_pic = this.room_background_pic.longValue();
        r0.room_background_pic_day = this.room_background_pic_day.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
