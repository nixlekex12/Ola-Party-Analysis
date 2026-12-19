package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueNotify extends AndroidMessage<QueueNotify, Builder> {
    public static final ProtoAdapter<QueueNotify> ADAPTER = null;
    public static final Parcelable.Creator<QueueNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.srv.micqueue.AutomaticOnSeatSwitchNotify#ADAPTER", tag = 20)
    public final AutomaticOnSeatSwitchNotify automatic_on_seat_switch_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.micqueue.QueueClearNotify#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final QueueClearNotify queue_clear_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.QueueJoinNotify#ADAPTER", tag = 16)
    public final QueueJoinNotify queue_join_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.QueueMemberDelNotify#ADAPTER", tag = 17)
    public final QueueMemberDelNotify queue_member_del_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.QueueResortNotify#ADAPTER", tag = 18)
    public final QueueResortNotify queue_resort_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.QueueResortGiftQueueChangeNotify#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final QueueResortGiftQueueChangeNotify resort_gift_change_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.RoomMicQueueSwitchNotify#ADAPTER", tag = 21)
    public final RoomMicQueueSwitchNotify room_mic_queue_switch_notify;

    @WireField(adapter = "net.ihago.room.srv.micqueue.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.room.srv.micqueue.Uri#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Uri> uris;

    public static final class Builder extends Message.Builder<QueueNotify, Builder> {
        private int _uri_value;
        public AutomaticOnSeatSwitchNotify automatic_on_seat_switch_notify;
        public Header header;
        public QueueClearNotify queue_clear_notify;
        public QueueJoinNotify queue_join_notify;
        public QueueMemberDelNotify queue_member_del_notify;
        public QueueResortNotify queue_resort_notify;
        public QueueResortGiftQueueChangeNotify resort_gift_change_notify;
        public RoomMicQueueSwitchNotify room_mic_queue_switch_notify;
        public Uri uri;
        public List<Uri> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder automatic_on_seat_switch_notify(AutomaticOnSeatSwitchNotify r1) {
            this.automatic_on_seat_switch_notify = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueNotify build() {
            return new QueueNotify(this.header, this.uri, this._uri_value, this.uris, this.queue_join_notify, this.queue_member_del_notify, this.queue_resort_notify, this.resort_gift_change_notify, this.automatic_on_seat_switch_notify, this.room_mic_queue_switch_notify, this.queue_clear_notify, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder queue_clear_notify(QueueClearNotify r1) {
            this.queue_clear_notify = r1;
            return this;
        }

        public Builder queue_join_notify(QueueJoinNotify r1) {
            this.queue_join_notify = r1;
            return this;
        }

        public Builder queue_member_del_notify(QueueMemberDelNotify r1) {
            this.queue_member_del_notify = r1;
            return this;
        }

        public Builder queue_resort_notify(QueueResortNotify r1) {
            this.queue_resort_notify = r1;
            return this;
        }

        public Builder resort_gift_change_notify(QueueResortGiftQueueChangeNotify r1) {
            this.resort_gift_change_notify = r1;
            return this;
        }

        public Builder room_mic_queue_switch_notify(RoomMicQueueSwitchNotify r1) {
            this.room_mic_queue_switch_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uris(List<Uri> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueueNotify> r0 = ProtoAdapter.newMessageAdapter(QueueNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public QueueNotify(Header r14, Uri r15, int r16, List<Uri> r17, QueueJoinNotify r18, QueueMemberDelNotify r19, QueueResortNotify r20, QueueResortGiftQueueChangeNotify r21, AutomaticOnSeatSwitchNotify r22, RoomMicQueueSwitchNotify r23, QueueClearNotify r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public QueueNotify(Header r2, Uri r3, int r4, List<Uri> r5, QueueJoinNotify r6, QueueMemberDelNotify r7, QueueResortNotify r8, QueueResortGiftQueueChangeNotify r9, AutomaticOnSeatSwitchNotify r10, RoomMicQueueSwitchNotify r11, QueueClearNotify r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.uris = Internal.immutableCopyOf("uris", r5);
        this.queue_join_notify = r6;
        this.queue_member_del_notify = r7;
        this.queue_resort_notify = r8;
        this.resort_gift_change_notify = r9;
        this.automatic_on_seat_switch_notify = r10;
        this.room_mic_queue_switch_notify = r11;
        this.queue_clear_notify = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueNotify) == true) goto L8;
        return false;
    L8:
        QueueNotify r6 = (QueueNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (this.uris.equals(r6.uris) == false) goto L33;
        if (Internal.equals(this.queue_join_notify, r6.queue_join_notify) == false) goto L33;
        if (Internal.equals(this.queue_member_del_notify, r6.queue_member_del_notify) == false) goto L33;
        if (Internal.equals(this.queue_resort_notify, r6.queue_resort_notify) == false) goto L33;
        if (Internal.equals(this.resort_gift_change_notify, r6.resort_gift_change_notify) == false) goto L33;
        if (Internal.equals(this.automatic_on_seat_switch_notify, r6.automatic_on_seat_switch_notify) == false) goto L33;
        if (Internal.equals(this.room_mic_queue_switch_notify, r6.room_mic_queue_switch_notify) == false) goto L33;
        if (Internal.equals(this.queue_clear_notify, r6.queue_clear_notify) == false) goto L33;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this._uri_value) * 37) + this.uris.hashCode()) * 37;
        QueueJoinNotify r9 = this.queue_join_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        QueueMemberDelNotify r12 = this.queue_member_del_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        QueueResortNotify r15 = this.queue_resort_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        QueueResortGiftQueueChangeNotify r18 = this.resort_gift_change_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        AutomaticOnSeatSwitchNotify r21 = this.automatic_on_seat_switch_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        RoomMicQueueSwitchNotify r24 = this.room_mic_queue_switch_notify;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        QueueClearNotify r27 = this.queue_clear_notify;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.uris = Internal.copyOf(this.uris);
        r0.queue_join_notify = this.queue_join_notify;
        r0.queue_member_del_notify = this.queue_member_del_notify;
        r0.queue_resort_notify = this.queue_resort_notify;
        r0.resort_gift_change_notify = this.resort_gift_change_notify;
        r0.automatic_on_seat_switch_notify = this.automatic_on_seat_switch_notify;
        r0.room_mic_queue_switch_notify = this.room_mic_queue_switch_notify;
        r0.queue_clear_notify = this.queue_clear_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
