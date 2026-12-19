package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendNotify extends AndroidMessage<FriendNotify, Builder> {
    public static final ProtoAdapter<FriendNotify> ADAPTER = null;
    public static final Parcelable.Creator<FriendNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.srv.makefriend.AutomaticOnSeatSwitchNotify#ADAPTER", tag = 20)
    public final AutomaticOnSeatSwitchNotify automatic_on_seat_switch_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CpRoundOverNotify#ADAPTER", tag = 60)
    public final CpRoundOverNotify cp_game_over_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPGiftStageCPValueChangeNotify#ADAPTER", tag = 41)
    public final CPGiftStageCPValueChangeNotify cp_gift_stage_cp_value_change_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPGiftStageNotify#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final CPGiftStageNotify cp_gift_stage_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.CPShowNotify#ADAPTER", tag = 50)
    public final CPShowNotify cp_show_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.makefriend.PublishResultNotify#ADAPTER", tag = 15)
    public final PublishResultNotify publish_result_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.QueueJoinNotify#ADAPTER", tag = 16)
    public final QueueJoinNotify queue_join_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.QueueMemberDelNotify#ADAPTER", tag = 17)
    public final QueueMemberDelNotify queue_member_del_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.QueueResortNotify#ADAPTER", tag = 18)
    public final QueueResortNotify queue_resort_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.QueueResortGiftQueueChangeNotify#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final QueueResortGiftQueueChangeNotify resort_gift_change_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.SelectFriendNotify#ADAPTER", tag = 13)
    public final SelectFriendNotify select_friend_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.StartIntroduceNotify#ADAPTER", tag = 11)
    public final StartIntroduceNotify start_introduce_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.StartPublishResultNotify#ADAPTER", tag = 14)
    public final StartPublishResultNotify start_publish_result_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.StartSelectFriendNotify#ADAPTER", tag = 12)
    public final StartSelectFriendNotify start_select_notify;

    @WireField(adapter = "net.ihago.room.srv.makefriend.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<FriendNotify, Builder> {
        private int _uri_value;
        public AutomaticOnSeatSwitchNotify automatic_on_seat_switch_notify;
        public CpRoundOverNotify cp_game_over_notify;
        public CPGiftStageCPValueChangeNotify cp_gift_stage_cp_value_change_notify;
        public CPGiftStageNotify cp_gift_stage_notify;
        public CPShowNotify cp_show_notify;
        public Header header;
        public PublishResultNotify publish_result_notify;
        public QueueJoinNotify queue_join_notify;
        public QueueMemberDelNotify queue_member_del_notify;
        public QueueResortNotify queue_resort_notify;
        public QueueResortGiftQueueChangeNotify resort_gift_change_notify;
        public SelectFriendNotify select_friend_notify;
        public StartIntroduceNotify start_introduce_notify;
        public StartPublishResultNotify start_publish_result_notify;
        public StartSelectFriendNotify start_select_notify;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._uri_value;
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
        public FriendNotify build() {
            return new FriendNotify(this, super.buildUnknownFields());
        }

        public Builder cp_game_over_notify(CpRoundOverNotify r1) {
            this.cp_game_over_notify = r1;
            return this;
        }

        public Builder cp_gift_stage_cp_value_change_notify(CPGiftStageCPValueChangeNotify r1) {
            this.cp_gift_stage_cp_value_change_notify = r1;
            return this;
        }

        public Builder cp_gift_stage_notify(CPGiftStageNotify r1) {
            this.cp_gift_stage_notify = r1;
            return this;
        }

        public Builder cp_show_notify(CPShowNotify r1) {
            this.cp_show_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder publish_result_notify(PublishResultNotify r1) {
            this.publish_result_notify = r1;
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

        public Builder select_friend_notify(SelectFriendNotify r1) {
            this.select_friend_notify = r1;
            return this;
        }

        public Builder start_introduce_notify(StartIntroduceNotify r1) {
            this.start_introduce_notify = r1;
            return this;
        }

        public Builder start_publish_result_notify(StartPublishResultNotify r1) {
            this.start_publish_result_notify = r1;
            return this;
        }

        public Builder start_select_notify(StartSelectFriendNotify r1) {
            this.start_select_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<FriendNotify> r0 = ProtoAdapter.newMessageAdapter(FriendNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public FriendNotify(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this._uri_value = DEFAULT_URI.getValue();
        this.header = r2.header;
        this.uri = r2.uri;
        this._uri_value = Builder.access$000(r2);
        this.start_introduce_notify = r2.start_introduce_notify;
        this.start_select_notify = r2.start_select_notify;
        this.select_friend_notify = r2.select_friend_notify;
        this.start_publish_result_notify = r2.start_publish_result_notify;
        this.publish_result_notify = r2.publish_result_notify;
        this.queue_join_notify = r2.queue_join_notify;
        this.queue_member_del_notify = r2.queue_member_del_notify;
        this.queue_resort_notify = r2.queue_resort_notify;
        this.resort_gift_change_notify = r2.resort_gift_change_notify;
        this.automatic_on_seat_switch_notify = r2.automatic_on_seat_switch_notify;
        this.cp_gift_stage_notify = r2.cp_gift_stage_notify;
        this.cp_gift_stage_cp_value_change_notify = r2.cp_gift_stage_cp_value_change_notify;
        this.cp_show_notify = r2.cp_show_notify;
        this.cp_game_over_notify = r2.cp_game_over_notify;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendNotify) == true) goto L8;
        return false;
    L8:
        FriendNotify r6 = (FriendNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L45;
        if (Internal.equals(this.uri, r6.uri) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L45;
        if (Internal.equals(this.start_introduce_notify, r6.start_introduce_notify) == false) goto L45;
        if (Internal.equals(this.start_select_notify, r6.start_select_notify) == false) goto L45;
        if (Internal.equals(this.select_friend_notify, r6.select_friend_notify) == false) goto L45;
        if (Internal.equals(this.start_publish_result_notify, r6.start_publish_result_notify) == false) goto L45;
        if (Internal.equals(this.publish_result_notify, r6.publish_result_notify) == false) goto L45;
        if (Internal.equals(this.queue_join_notify, r6.queue_join_notify) == false) goto L45;
        if (Internal.equals(this.queue_member_del_notify, r6.queue_member_del_notify) == false) goto L45;
        if (Internal.equals(this.queue_resort_notify, r6.queue_resort_notify) == false) goto L45;
        if (Internal.equals(this.resort_gift_change_notify, r6.resort_gift_change_notify) == false) goto L45;
        if (Internal.equals(this.automatic_on_seat_switch_notify, r6.automatic_on_seat_switch_notify) == false) goto L45;
        if (Internal.equals(this.cp_gift_stage_notify, r6.cp_gift_stage_notify) == false) goto L45;
        if (Internal.equals(this.cp_gift_stage_cp_value_change_notify, r6.cp_gift_stage_cp_value_change_notify) == false) goto L45;
        if (Internal.equals(this.cp_show_notify, r6.cp_show_notify) == false) goto L45;
        if (Internal.equals(this.cp_game_over_notify, r6.cp_game_over_notify) == false) goto L45;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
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
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        StartIntroduceNotify r9 = this.start_introduce_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        StartSelectFriendNotify r12 = this.start_select_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SelectFriendNotify r15 = this.select_friend_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        StartPublishResultNotify r18 = this.start_publish_result_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PublishResultNotify r21 = this.publish_result_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        QueueJoinNotify r24 = this.queue_join_notify;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        QueueMemberDelNotify r27 = this.queue_member_del_notify;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        QueueResortNotify r30 = this.queue_resort_notify;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        QueueResortGiftQueueChangeNotify r33 = this.resort_gift_change_notify;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        AutomaticOnSeatSwitchNotify r36 = this.automatic_on_seat_switch_notify;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        CPGiftStageNotify r39 = this.cp_gift_stage_notify;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        CPGiftStageCPValueChangeNotify r42 = this.cp_gift_stage_cp_value_change_notify;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        CPShowNotify r45 = this.cp_show_notify;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        CpRoundOverNotify r48 = this.cp_game_over_notify;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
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
    L69:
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
        r0.start_introduce_notify = this.start_introduce_notify;
        r0.start_select_notify = this.start_select_notify;
        r0.select_friend_notify = this.select_friend_notify;
        r0.start_publish_result_notify = this.start_publish_result_notify;
        r0.publish_result_notify = this.publish_result_notify;
        r0.queue_join_notify = this.queue_join_notify;
        r0.queue_member_del_notify = this.queue_member_del_notify;
        r0.queue_resort_notify = this.queue_resort_notify;
        r0.resort_gift_change_notify = this.resort_gift_change_notify;
        r0.automatic_on_seat_switch_notify = this.automatic_on_seat_switch_notify;
        r0.cp_gift_stage_notify = this.cp_gift_stage_notify;
        r0.cp_gift_stage_cp_value_change_notify = this.cp_gift_stage_cp_value_change_notify;
        r0.cp_show_notify = this.cp_show_notify;
        r0.cp_game_over_notify = this.cp_game_over_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
