package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftPanelBubbleMsg extends AndroidMessage<GiftPanelBubbleMsg, Builder> {
    public static final ProtoAdapter<GiftPanelBubbleMsg> ADAPTER = null;
    public static final Parcelable.Creator<GiftPanelBubbleMsg> CREATOR = null;
    public static final Boolean DEFAULT_ALL_ROOM = null;
    public static final String DEFAULT_BUBBLE_CONTENT = "";
    public static final String DEFAULT_BUBBLE_ICON = "";
    public static final String DEFAULT_BUBBLE_MARK = "";
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean all_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String bubble_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String bubble_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String bubble_mark;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.GiftPanelIcon#ADAPTER", tag = 10)
    public final GiftPanelIcon icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<GiftPanelBubbleMsg, Builder> {
        public boolean all_room;
        public String bubble_content;
        public String bubble_icon;
        public String bubble_mark;
        public GiftPanelIcon icon;
        public String room_id;

        public Builder() {
        }

        public Builder all_room(Boolean r1) {
            this.all_room = r1.booleanValue();
            return this;
        }

        public Builder bubble_content(String r1) {
            this.bubble_content = r1;
            return this;
        }

        public Builder bubble_icon(String r1) {
            this.bubble_icon = r1;
            return this;
        }

        public Builder bubble_mark(String r1) {
            this.bubble_mark = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftPanelBubbleMsg build() {
            return new GiftPanelBubbleMsg(this.room_id, Boolean.valueOf(this.all_room), this.icon, this.bubble_icon, this.bubble_content, this.bubble_mark, super.buildUnknownFields());
        }

        public Builder icon(GiftPanelIcon r1) {
            this.icon = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftPanelBubbleMsg> r0 = ProtoAdapter.newMessageAdapter(GiftPanelBubbleMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_ROOM = Boolean.FALSE;
    }

    public GiftPanelBubbleMsg(String r9, Boolean r10, GiftPanelIcon r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GiftPanelBubbleMsg(String r2, Boolean r3, GiftPanelIcon r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.room_id = r2;
        this.all_room = r3;
        this.icon = r4;
        this.bubble_icon = r5;
        this.bubble_content = r6;
        this.bubble_mark = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelBubbleMsg) == true) goto L8;
        return false;
    L8:
        GiftPanelBubbleMsg r6 = (GiftPanelBubbleMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L23;
        if (Internal.equals(this.all_room, r6.all_room) == false) goto L23;
        if (Internal.equals(this.icon, r6.icon) == false) goto L23;
        if (Internal.equals(this.bubble_icon, r6.bubble_icon) == false) goto L23;
        if (Internal.equals(this.bubble_content, r6.bubble_content) == false) goto L23;
        if (Internal.equals(this.bubble_mark, r6.bubble_mark) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.all_room;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GiftPanelIcon r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bubble_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bubble_content;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bubble_mark;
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
        r0.room_id = this.room_id;
        r0.all_room = this.all_room.booleanValue();
        r0.icon = this.icon;
        r0.bubble_icon = this.bubble_icon;
        r0.bubble_content = this.bubble_content;
        r0.bubble_mark = this.bubble_mark;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
