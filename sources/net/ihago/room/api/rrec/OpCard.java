package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OpCard extends AndroidMessage<OpCard, Builder> {
    public static final ProtoAdapter<OpCard> ADAPTER = null;
    public static final Parcelable.Creator<OpCard> CREATOR = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_CARD_NAME = "";
    public static final String DEFAULT_COLOR = "";
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Long DEFAULT_POS = null;
    public static final Boolean DEFAULT_SUPPORT_CUSTOM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String card_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> rids;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<RoomTabItem> rooms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean support_custom;

    public static final class Builder extends Message.Builder<OpCard, Builder> {
        public long card_id;
        public String card_name;
        public String color;
        public boolean has_more;
        public String icon_url;
        public long pos;
        public List<String> rids;
        public List<RoomTabItem> rooms;
        public boolean support_custom;

        public Builder() {
            this.rooms = Internal.newMutableList();
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OpCard build() {
            return new OpCard(Long.valueOf(this.card_id), this.card_name, Long.valueOf(this.pos), this.color, this.rooms, this.rids, Boolean.valueOf(this.has_more), Boolean.valueOf(this.support_custom), this.icon_url, super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder card_name(String r1) {
            this.card_name = r1;
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder pos(Long r3) {
            this.pos = r3.longValue();
            return this;
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }

        public Builder support_custom(Boolean r1) {
            this.support_custom = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OpCard> r0 = ProtoAdapter.newMessageAdapter(OpCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
        DEFAULT_POS = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS_MORE = r1;
        DEFAULT_SUPPORT_CUSTOM = r1;
    }

    public OpCard(Long r12, String r13, Long r14, String r15, List<RoomTabItem> r16, List<String> r17, Boolean r18, Boolean r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public OpCard(Long r2, String r3, Long r4, String r5, List<RoomTabItem> r6, List<String> r7, Boolean r8, Boolean r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.card_id = r2;
        this.card_name = r3;
        this.pos = r4;
        this.color = r5;
        this.rooms = Internal.immutableCopyOf("rooms", r6);
        this.rids = Internal.immutableCopyOf("rids", r7);
        this.has_more = r8;
        this.support_custom = r9;
        this.icon_url = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpCard) == true) goto L8;
        return false;
    L8:
        OpCard r6 = (OpCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L29;
        if (Internal.equals(this.card_name, r6.card_name) == false) goto L29;
        if (Internal.equals(this.pos, r6.pos) == false) goto L29;
        if (Internal.equals(this.color, r6.color) == false) goto L29;
        if (this.rooms.equals(r6.rooms) == false) goto L29;
        if (this.rids.equals(r6.rids) == false) goto L29;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L29;
        if (Internal.equals(this.support_custom, r6.support_custom) == false) goto L29;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.card_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.card_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.pos;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((((r11 + r13) * 37) + this.rooms.hashCode()) * 37) + this.rids.hashCode()) * 37;
        Boolean r15 = this.has_more;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.support_custom;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon_url;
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
        r0.card_id = this.card_id.longValue();
        r0.card_name = this.card_name;
        r0.pos = this.pos.longValue();
        r0.color = this.color;
        r0.rooms = Internal.copyOf(this.rooms);
        r0.rids = Internal.copyOf(this.rids);
        r0.has_more = this.has_more.booleanValue();
        r0.support_custom = this.support_custom.booleanValue();
        r0.icon_url = this.icon_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
