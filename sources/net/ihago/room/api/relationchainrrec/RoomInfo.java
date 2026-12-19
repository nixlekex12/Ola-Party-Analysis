package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.room.api.rrec.RoomTabItem;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomInfo extends AndroidMessage<RoomInfo, Builder> {
    public static final ProtoAdapter<RoomInfo> ADAPTER = null;
    public static final Parcelable.Creator<RoomInfo> CREATOR = null;
    public static final Long DEFAULT_FRIEND_NUM = null;
    public static final Integer DEFAULT_LABEL = null;
    public static final String DEFAULT_LABEL_CONTENT = "";
    public static final Long DEFAULT_ROOM_SCORE = null;
    public static final Integer DEFAULT_ROOM_SOURCE = null;
    public static final String DEFAULT_ROOM_TYPE_ICON = "";
    public static final String DEFAULT_ROOM_TYPE_TITLE = "";
    public static final String DEFAULT_SOURCE_CONTENT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long friend_num;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 1)
    public final RoomTabItem item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String label_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long room_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer room_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_type_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_type_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String source_content;

    public static final class Builder extends Message.Builder<RoomInfo, Builder> {
        public long friend_num;
        public RoomTabItem item;
        public int label;
        public String label_content;
        public List<String> nick;
        public long room_score;
        public int room_source;
        public String room_type_icon;
        public String room_type_title;
        public String source_content;

        public Builder() {
            this.nick = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomInfo build() {
            return new RoomInfo(this.item, this.nick, this.room_type_icon, this.room_type_title, Long.valueOf(this.friend_num), Long.valueOf(this.room_score), Integer.valueOf(this.room_source), this.source_content, Integer.valueOf(this.label), this.label_content, super.buildUnknownFields());
        }

        public Builder friend_num(Long r3) {
            this.friend_num = r3.longValue();
            return this;
        }

        public Builder item(RoomTabItem r1) {
            this.item = r1;
            return this;
        }

        public Builder label(Integer r1) {
            this.label = r1.intValue();
            return this;
        }

        public Builder label_content(String r1) {
            this.label_content = r1;
            return this;
        }

        public Builder nick(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.nick = r1;
            return this;
        }

        public Builder room_score(Long r3) {
            this.room_score = r3.longValue();
            return this;
        }

        public Builder room_source(Integer r1) {
            this.room_source = r1.intValue();
            return this;
        }

        public Builder room_type_icon(String r1) {
            this.room_type_icon = r1;
            return this;
        }

        public Builder room_type_title(String r1) {
            this.room_type_title = r1;
            return this;
        }

        public Builder source_content(String r1) {
            this.source_content = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomInfo> r0 = ProtoAdapter.newMessageAdapter(RoomInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRIEND_NUM = 0L;
        DEFAULT_ROOM_SCORE = 0L;
        DEFAULT_ROOM_SOURCE = 0;
        DEFAULT_LABEL = 0;
    }

    public RoomInfo(RoomTabItem r13, List<String> r14, String r15, String r16, Long r17, Long r18, Integer r19, String r20, Integer r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public RoomInfo(RoomTabItem r2, List<String> r3, String r4, String r5, Long r6, Long r7, Integer r8, String r9, Integer r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.item = r2;
        this.nick = Internal.immutableCopyOf("nick", r3);
        this.room_type_icon = r4;
        this.room_type_title = r5;
        this.friend_num = r6;
        this.room_score = r7;
        this.room_source = r8;
        this.source_content = r9;
        this.label = r10;
        this.label_content = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomInfo) == true) goto L8;
        return false;
    L8:
        RoomInfo r6 = (RoomInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L31;
        if (this.nick.equals(r6.nick) == false) goto L31;
        if (Internal.equals(this.room_type_icon, r6.room_type_icon) == false) goto L31;
        if (Internal.equals(this.room_type_title, r6.room_type_title) == false) goto L31;
        if (Internal.equals(this.friend_num, r6.friend_num) == false) goto L31;
        if (Internal.equals(this.room_score, r6.room_score) == false) goto L31;
        if (Internal.equals(this.room_source, r6.room_source) == false) goto L31;
        if (Internal.equals(this.source_content, r6.source_content) == false) goto L31;
        if (Internal.equals(this.label, r6.label) == false) goto L31;
        if (Internal.equals(this.label_content, r6.label_content) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        RoomTabItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.nick.hashCode()) * 37;
        String r6 = this.room_type_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_type_title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.friend_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.room_score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.room_source;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.source_content;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.label;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.label_content;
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
        r0.item = this.item;
        r0.nick = Internal.copyOf(this.nick);
        r0.room_type_icon = this.room_type_icon;
        r0.room_type_title = this.room_type_title;
        r0.friend_num = this.friend_num.longValue();
        r0.room_score = this.room_score.longValue();
        r0.room_source = this.room_source.intValue();
        r0.source_content = this.source_content;
        r0.label = this.label.intValue();
        r0.label_content = this.label_content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
