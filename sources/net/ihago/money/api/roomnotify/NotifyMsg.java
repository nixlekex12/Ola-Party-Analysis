package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyMsg extends AndroidMessage<NotifyMsg, Builder> {
    public static final ProtoAdapter<NotifyMsg> ADAPTER = null;
    public static final Parcelable.Creator<NotifyMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roomnotify.FloatingMsg#ADAPTER", tag = 11)
    public final FloatingMsg floating_msg;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> plugin_types;

    @WireField(adapter = "net.ihago.money.api.roomnotify.PopMsg#ADAPTER", tag = 10)
    public final PopMsg pop_msg;

    @WireField(adapter = "net.ihago.money.api.roomnotify.RoomMsg#ADAPTER", tag = 12)
    public final RoomMsg room_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<NotifyMsg, Builder> {
        public FloatingMsg floating_msg;
        public Header header;
        public List<Integer> plugin_types;
        public PopMsg pop_msg;
        public RoomMsg room_msg;
        public int uri;

        public Builder() {
            this.plugin_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyMsg build() {
            return new NotifyMsg(this.header, Integer.valueOf(this.uri), this.plugin_types, this.pop_msg, this.floating_msg, this.room_msg, super.buildUnknownFields());
        }

        public Builder floating_msg(FloatingMsg r1) {
            this.floating_msg = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder plugin_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.plugin_types = r1;
            return this;
        }

        public Builder pop_msg(PopMsg r1) {
            this.pop_msg = r1;
            return this;
        }

        public Builder room_msg(RoomMsg r1) {
            this.room_msg = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyMsg> r0 = ProtoAdapter.newMessageAdapter(NotifyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public NotifyMsg(Header r9, Integer r10, List<Integer> r11, PopMsg r12, FloatingMsg r13, RoomMsg r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public NotifyMsg(Header r2, Integer r3, List<Integer> r4, PopMsg r5, FloatingMsg r6, RoomMsg r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.uri = r3;
        this.plugin_types = Internal.immutableCopyOf("plugin_types", r4);
        this.pop_msg = r5;
        this.floating_msg = r6;
        this.room_msg = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyMsg) == true) goto L8;
        return false;
    L8:
        NotifyMsg r6 = (NotifyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (this.plugin_types.equals(r6.plugin_types) == false) goto L23;
        if (Internal.equals(this.pop_msg, r6.pop_msg) == false) goto L23;
        if (Internal.equals(this.floating_msg, r6.floating_msg) == false) goto L23;
        if (Internal.equals(this.room_msg, r6.room_msg) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.plugin_types.hashCode()) * 37;
        PopMsg r9 = this.pop_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        FloatingMsg r12 = this.floating_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomMsg r15 = this.room_msg;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.plugin_types = Internal.copyOf(this.plugin_types);
        r0.pop_msg = this.pop_msg;
        r0.floating_msg = this.floating_msg;
        r0.room_msg = this.room_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
