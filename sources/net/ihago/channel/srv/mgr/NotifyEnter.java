package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.SimpleCardInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.newuserlabel.Label;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyEnter extends AndroidMessage<NotifyEnter, Builder> {
    public static final ProtoAdapter<NotifyEnter> ADAPTER = null;
    public static final Parcelable.Creator<NotifyEnter> CREATOR = null;
    public static final Integer DEFAULT_COMER_FLAG = null;
    public static final Long DEFAULT_NCG_LABEL_ID = null;
    public static final Boolean DEFAULT_NCG_WHITE_USER = null;
    public static final Integer DEFAULT_NEW_USER_TYPE = null;
    public static final String DEFAULT_NOBLE_ICON = "";
    public static final Integer DEFAULT_NOBLE_LEVEL = null;
    public static final Integer DEFAULT_ROLE = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.SimpleCardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SimpleCardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer comer_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long ncg_label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean ncg_white_user;

    @WireField(adapter = "net.ihago.money.api.newuserlabel.Label#ADAPTER", tag = 13)
    public final Label new_user_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer new_user_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String noble_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer noble_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "net.ihago.channel.srv.mgr.EnterUserInfo#ADAPTER", tag = 3)
    public final EnterUserInfo user_info;

    public static final class Builder extends Message.Builder<NotifyEnter, Builder> {
        public List<SimpleCardInfo> cards;
        public int comer_flag;
        public long ncg_label_id;
        public boolean ncg_white_user;
        public Label new_user_label;
        public int new_user_type;
        public String noble_icon;
        public int noble_level;
        public int role;
        public int seat;
        public int source;
        public long uid;
        public EnterUserInfo user_info;

        public Builder() {
            this.cards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyEnter build() {
            return new NotifyEnter(Long.valueOf(this.uid), Integer.valueOf(this.seat), this.user_info, Integer.valueOf(this.source), Integer.valueOf(this.noble_level), this.noble_icon, Integer.valueOf(this.comer_flag), Integer.valueOf(this.role), Boolean.valueOf(this.ncg_white_user), Long.valueOf(this.ncg_label_id), this.cards, Integer.valueOf(this.new_user_type), this.new_user_label, super.buildUnknownFields());
        }

        public Builder cards(List<SimpleCardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cards = r1;
            return this;
        }

        public Builder comer_flag(Integer r1) {
            this.comer_flag = r1.intValue();
            return this;
        }

        public Builder ncg_label_id(Long r3) {
            this.ncg_label_id = r3.longValue();
            return this;
        }

        public Builder ncg_white_user(Boolean r1) {
            this.ncg_white_user = r1.booleanValue();
            return this;
        }

        public Builder new_user_label(Label r1) {
            this.new_user_label = r1;
            return this;
        }

        public Builder new_user_type(Integer r1) {
            this.new_user_type = r1.intValue();
            return this;
        }

        public Builder noble_icon(String r1) {
            this.noble_icon = r1;
            return this;
        }

        public Builder noble_level(Integer r1) {
            this.noble_level = r1.intValue();
            return this;
        }

        public Builder role(Integer r1) {
            this.role = r1.intValue();
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder user_info(EnterUserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyEnter> r0 = ProtoAdapter.newMessageAdapter(NotifyEnter.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0;
        DEFAULT_SOURCE = 0;
        DEFAULT_NOBLE_LEVEL = 0;
        DEFAULT_COMER_FLAG = 0;
        DEFAULT_ROLE = 0;
        DEFAULT_NCG_WHITE_USER = Boolean.FALSE;
        DEFAULT_NCG_LABEL_ID = 0L;
        DEFAULT_NEW_USER_TYPE = 0;
    }

    public NotifyEnter(Long r16, Integer r17, EnterUserInfo r18, Integer r19, Integer r20, String r21, Integer r22, Integer r23, Boolean r24, Long r25, List<SimpleCardInfo> r26, Integer r27, Label r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public NotifyEnter(Long r2, Integer r3, EnterUserInfo r4, Integer r5, Integer r6, String r7, Integer r8, Integer r9, Boolean r10, Long r11, List<SimpleCardInfo> r12, Integer r13, Label r14, ByteString r15) {
        super(ADAPTER, r15);
        this.uid = r2;
        this.seat = r3;
        this.user_info = r4;
        this.source = r5;
        this.noble_level = r6;
        this.noble_icon = r7;
        this.comer_flag = r8;
        this.role = r9;
        this.ncg_white_user = r10;
        this.ncg_label_id = r11;
        this.cards = Internal.immutableCopyOf("cards", r12);
        this.new_user_type = r13;
        this.new_user_label = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyEnter) == true) goto L8;
        return false;
    L8:
        NotifyEnter r6 = (NotifyEnter) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L37;
        if (Internal.equals(this.seat, r6.seat) == false) goto L37;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L37;
        if (Internal.equals(this.source, r6.source) == false) goto L37;
        if (Internal.equals(this.noble_level, r6.noble_level) == false) goto L37;
        if (Internal.equals(this.noble_icon, r6.noble_icon) == false) goto L37;
        if (Internal.equals(this.comer_flag, r6.comer_flag) == false) goto L37;
        if (Internal.equals(this.role, r6.role) == false) goto L37;
        if (Internal.equals(this.ncg_white_user, r6.ncg_white_user) == false) goto L37;
        if (Internal.equals(this.ncg_label_id, r6.ncg_label_id) == false) goto L37;
        if (this.cards.equals(r6.cards) == false) goto L37;
        if (Internal.equals(this.new_user_type, r6.new_user_type) == false) goto L37;
        if (Internal.equals(this.new_user_label, r6.new_user_label) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        EnterUserInfo r9 = this.user_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.source;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.noble_level;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.noble_icon;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.comer_flag;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.role;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.ncg_white_user;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.ncg_label_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this.cards.hashCode()) * 37;
        Integer r33 = this.new_user_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Label r36 = this.new_user_label;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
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
    L53:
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
        r0.seat = this.seat.intValue();
        r0.user_info = this.user_info;
        r0.source = this.source.intValue();
        r0.noble_level = this.noble_level.intValue();
        r0.noble_icon = this.noble_icon;
        r0.comer_flag = this.comer_flag.intValue();
        r0.role = this.role.intValue();
        r0.ncg_white_user = this.ncg_white_user.booleanValue();
        r0.ncg_label_id = this.ncg_label_id.longValue();
        r0.cards = Internal.copyOf(this.cards);
        r0.new_user_type = this.new_user_type.intValue();
        r0.new_user_label = this.new_user_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
