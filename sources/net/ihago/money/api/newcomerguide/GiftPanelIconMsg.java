package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftPanelIconMsg extends AndroidMessage<GiftPanelIconMsg, Builder> {
    public static final ProtoAdapter<GiftPanelIconMsg> ADAPTER = null;
    public static final Parcelable.Creator<GiftPanelIconMsg> CREATOR = null;
    public static final Boolean DEFAULT_ALL_ROOM = null;
    public static final Integer DEFAULT_GIFT_ID = null;
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean all_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer gift_id;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.GiftPanelIcon#ADAPTER", tag = 3)
    public final GiftPanelIcon icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<GiftPanelIconMsg, Builder> {
        public boolean all_room;
        public int gift_id;
        public GiftPanelIcon icon;
        public String room_id;

        public Builder() {
        }

        public Builder all_room(Boolean r1) {
            this.all_room = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftPanelIconMsg build() {
            return new GiftPanelIconMsg(this.room_id, Boolean.valueOf(this.all_room), this.icon, Integer.valueOf(this.gift_id), super.buildUnknownFields());
        }

        public Builder gift_id(Integer r1) {
            this.gift_id = r1.intValue();
            return this;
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
        ProtoAdapter<GiftPanelIconMsg> r0 = ProtoAdapter.newMessageAdapter(GiftPanelIconMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_ROOM = Boolean.FALSE;
        DEFAULT_GIFT_ID = 0;
    }

    public GiftPanelIconMsg(String r7, Boolean r8, GiftPanelIcon r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GiftPanelIconMsg(String r2, Boolean r3, GiftPanelIcon r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.room_id = r2;
        this.all_room = r3;
        this.icon = r4;
        this.gift_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelIconMsg) == true) goto L8;
        return false;
    L8:
        GiftPanelIconMsg r6 = (GiftPanelIconMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L19;
        if (Internal.equals(this.all_room, r6.all_room) == false) goto L19;
        if (Internal.equals(this.icon, r6.icon) == false) goto L19;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Integer r12 = this.gift_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.gift_id = this.gift_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
