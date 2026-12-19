package net.ihago.money.api.toastmsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ToastMsgItem extends AndroidMessage<ToastMsgItem, Builder> {
    public static final ProtoAdapter<ToastMsgItem> ADAPTER = null;
    public static final Parcelable.Creator<ToastMsgItem> CREATOR = null;
    public static final Boolean DEFAULT_ALL_ROOM = null;
    public static final String DEFAULT_BODY_MSG = "";
    public static final Long DEFAULT_DISPLAY_SECONDS = null;
    public static final Long DEFAULT_PRIORITY = null;
    public static final String DEFAULT_ROOM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean all_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String body_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long display_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_id;

    public static final class Builder extends Message.Builder<ToastMsgItem, Builder> {
        public boolean all_room;
        public String body_msg;
        public long display_seconds;
        public long priority;
        public String room_id;

        public Builder() {
        }

        public Builder all_room(Boolean r1) {
            this.all_room = r1.booleanValue();
            return this;
        }

        public Builder body_msg(String r1) {
            this.body_msg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ToastMsgItem build() {
            return new ToastMsgItem(this.room_id, Boolean.valueOf(this.all_room), this.body_msg, Long.valueOf(this.priority), Long.valueOf(this.display_seconds), super.buildUnknownFields());
        }

        public Builder display_seconds(Long r3) {
            this.display_seconds = r3.longValue();
            return this;
        }

        public Builder priority(Long r3) {
            this.priority = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ToastMsgItem> r0 = ProtoAdapter.newMessageAdapter(ToastMsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_ROOM = Boolean.FALSE;
        DEFAULT_PRIORITY = 0L;
        DEFAULT_DISPLAY_SECONDS = 0L;
    }

    public ToastMsgItem(String r8, Boolean r9, String r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ToastMsgItem(String r2, Boolean r3, String r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.room_id = r2;
        this.all_room = r3;
        this.body_msg = r4;
        this.priority = r5;
        this.display_seconds = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToastMsgItem) == true) goto L8;
        return false;
    L8:
        ToastMsgItem r6 = (ToastMsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L21;
        if (Internal.equals(this.all_room, r6.all_room) == false) goto L21;
        if (Internal.equals(this.body_msg, r6.body_msg) == false) goto L21;
        if (Internal.equals(this.priority, r6.priority) == false) goto L21;
        if (Internal.equals(this.display_seconds, r6.display_seconds) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        String r9 = this.body_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.priority;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.display_seconds;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.body_msg = this.body_msg;
        r0.priority = this.priority.longValue();
        r0.display_seconds = this.display_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
