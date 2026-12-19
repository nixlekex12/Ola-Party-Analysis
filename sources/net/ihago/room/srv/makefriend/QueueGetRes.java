package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import biz.UserInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueGetRes extends AndroidMessage<QueueGetRes, Builder> {
    public static final ProtoAdapter<QueueGetRes> ADAPTER = null;
    public static final Parcelable.Creator<QueueGetRes> CREATOR = null;
    public static final Long DEFAULT_CURRENT_TOP_GIFT = null;
    public static final Boolean DEFAULT_FORBID_AUTOMATIC_SEAT = null;
    public static final Boolean DEFAULT_IS_UID_JOINED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long current_top_gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Boolean forbid_automatic_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Map<Long, Long> gift_for_resort;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_uid_joined;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<QueueGetRes, Builder> {
        public long current_top_gift;
        public boolean forbid_automatic_seat;
        public Map<Long, Long> gift_for_resort;
        public boolean is_uid_joined;
        public Page page;
        public Result result;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.gift_for_resort = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueGetRes build() {
            return new QueueGetRes(this.result, this.page, this.users, Boolean.valueOf(this.is_uid_joined), this.gift_for_resort, Long.valueOf(this.current_top_gift), Boolean.valueOf(this.forbid_automatic_seat), super.buildUnknownFields());
        }

        public Builder current_top_gift(Long r3) {
            this.current_top_gift = r3.longValue();
            return this;
        }

        public Builder forbid_automatic_seat(Boolean r1) {
            this.forbid_automatic_seat = r1.booleanValue();
            return this;
        }

        public Builder gift_for_resort(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_for_resort = r1;
            return this;
        }

        public Builder is_uid_joined(Boolean r1) {
            this.is_uid_joined = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueueGetRes> r0 = ProtoAdapter.newMessageAdapter(QueueGetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_UID_JOINED = r1;
        DEFAULT_CURRENT_TOP_GIFT = 0L;
        DEFAULT_FORBID_AUTOMATIC_SEAT = r1;
    }

    public QueueGetRes(Result r10, Page r11, List<UserInfo> r12, Boolean r13, Map<Long, Long> r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public QueueGetRes(Result r2, Page r3, List<UserInfo> r4, Boolean r5, Map<Long, Long> r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.page = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.is_uid_joined = r5;
        this.gift_for_resort = Internal.immutableCopyOf("gift_for_resort", r6);
        this.current_top_gift = r7;
        this.forbid_automatic_seat = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueGetRes) == true) goto L8;
        return false;
    L8:
        QueueGetRes r6 = (QueueGetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (this.users.equals(r6.users) == false) goto L25;
        if (Internal.equals(this.is_uid_joined, r6.is_uid_joined) == false) goto L25;
        if (this.gift_for_resort.equals(r6.gift_for_resort) == false) goto L25;
        if (Internal.equals(this.current_top_gift, r6.current_top_gift) == false) goto L25;
        if (Internal.equals(this.forbid_automatic_seat, r6.forbid_automatic_seat) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        Boolean r9 = this.is_uid_joined;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.gift_for_resort.hashCode()) * 37;
        Long r12 = this.current_top_gift;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.forbid_automatic_seat;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.users = Internal.copyOf(this.users);
        r0.is_uid_joined = this.is_uid_joined.booleanValue();
        r0.gift_for_resort = Internal.copyOf(this.gift_for_resort);
        r0.current_top_gift = this.current_top_gift.longValue();
        r0.forbid_automatic_seat = this.forbid_automatic_seat.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
