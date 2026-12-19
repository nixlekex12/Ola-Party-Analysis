package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLiveInfoForCloseRes extends AndroidMessage<GetLiveInfoForCloseRes, Builder> {
    public static final ProtoAdapter<GetLiveInfoForCloseRes> ADAPTER = null;
    public static final Parcelable.Creator<GetLiveInfoForCloseRes> CREATOR = null;
    public static final Long DEFAULT_NEW_CHARM = null;
    public static final Long DEFAULT_NEW_FANS = null;
    public static final Long DEFAULT_NEW_JINDOU = null;
    public static final Long DEFAULT_NEW_SECONDS = null;
    public static final Long DEFAULT_NEW_SEND_GIFT_USERS = null;
    public static final Long DEFAULT_TOTAL_CHARM = null;
    public static final Long DEFAULT_TOTAL_FANS = null;
    public static final Long DEFAULT_TOTAL_JINDOU = null;
    public static final Long DEFAULT_TOTAL_SECONDS = null;
    public static final Boolean DEFAULT_UPGRADE_FLAG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.AnchorLevelInfo#ADAPTER", tag = 2)
    public final AnchorLevelInfo current_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long new_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long new_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long new_jindou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long new_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long new_send_gift_users;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.SubLevelConfig#ADAPTER", tag = 11)
    public final SubLevelConfig next_level_info;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.PunishInfo#ADAPTER", tag = 12)
    public final PunishInfo punish_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.LiveStatInfo#ADAPTER", tag = 21)
    public final LiveStatInfo stat_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long total_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long total_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long total_jindou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long total_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean upgrade_flag;

    public static final class Builder extends Message.Builder<GetLiveInfoForCloseRes, Builder> {
        public AnchorLevelInfo current_info;
        public long new_charm;
        public long new_fans;
        public long new_jindou;
        public long new_seconds;
        public long new_send_gift_users;
        public SubLevelConfig next_level_info;
        public PunishInfo punish_info;
        public Result result;
        public LiveStatInfo stat_info;
        public long total_charm;
        public long total_fans;
        public long total_jindou;
        public long total_seconds;
        public boolean upgrade_flag;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLiveInfoForCloseRes build() {
            return new GetLiveInfoForCloseRes(this.result, this.current_info, Long.valueOf(this.new_send_gift_users), Long.valueOf(this.new_seconds), Long.valueOf(this.new_fans), Long.valueOf(this.new_jindou), Long.valueOf(this.total_seconds), Long.valueOf(this.total_fans), Long.valueOf(this.total_jindou), Boolean.valueOf(this.upgrade_flag), this.next_level_info, this.punish_info, this.stat_info, Long.valueOf(this.total_charm), Long.valueOf(this.new_charm), super.buildUnknownFields());
        }

        public Builder current_info(AnchorLevelInfo r1) {
            this.current_info = r1;
            return this;
        }

        public Builder new_charm(Long r3) {
            this.new_charm = r3.longValue();
            return this;
        }

        public Builder new_fans(Long r3) {
            this.new_fans = r3.longValue();
            return this;
        }

        public Builder new_jindou(Long r3) {
            this.new_jindou = r3.longValue();
            return this;
        }

        public Builder new_seconds(Long r3) {
            this.new_seconds = r3.longValue();
            return this;
        }

        public Builder new_send_gift_users(Long r3) {
            this.new_send_gift_users = r3.longValue();
            return this;
        }

        public Builder next_level_info(SubLevelConfig r1) {
            this.next_level_info = r1;
            return this;
        }

        public Builder punish_info(PunishInfo r1) {
            this.punish_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder stat_info(LiveStatInfo r1) {
            this.stat_info = r1;
            return this;
        }

        public Builder total_charm(Long r3) {
            this.total_charm = r3.longValue();
            return this;
        }

        public Builder total_fans(Long r3) {
            this.total_fans = r3.longValue();
            return this;
        }

        public Builder total_jindou(Long r3) {
            this.total_jindou = r3.longValue();
            return this;
        }

        public Builder total_seconds(Long r3) {
            this.total_seconds = r3.longValue();
            return this;
        }

        public Builder upgrade_flag(Boolean r1) {
            this.upgrade_flag = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLiveInfoForCloseRes> r0 = ProtoAdapter.newMessageAdapter(GetLiveInfoForCloseRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_SEND_GIFT_USERS = 0L;
        DEFAULT_NEW_SECONDS = 0L;
        DEFAULT_NEW_FANS = 0L;
        DEFAULT_NEW_JINDOU = 0L;
        DEFAULT_TOTAL_SECONDS = 0L;
        DEFAULT_TOTAL_FANS = 0L;
        DEFAULT_TOTAL_JINDOU = 0L;
        DEFAULT_UPGRADE_FLAG = Boolean.FALSE;
        DEFAULT_TOTAL_CHARM = 0L;
        DEFAULT_NEW_CHARM = 0L;
    }

    public GetLiveInfoForCloseRes(Result r18, AnchorLevelInfo r19, Long r20, Long r21, Long r22, Long r23, Long r24, Long r25, Long r26, Boolean r27, SubLevelConfig r28, PunishInfo r29, LiveStatInfo r30, Long r31, Long r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public GetLiveInfoForCloseRes(Result r4, AnchorLevelInfo r5, Long r6, Long r7, Long r8, Long r9, Long r10, Long r11, Long r12, Boolean r13, SubLevelConfig r14, PunishInfo r15, LiveStatInfo r16, Long r17, Long r18, ByteString r19) {
        super(ADAPTER, r19);
        this.result = r4;
        this.current_info = r5;
        this.new_send_gift_users = r6;
        this.new_seconds = r7;
        this.new_fans = r8;
        this.new_jindou = r9;
        this.total_seconds = r10;
        this.total_fans = r11;
        this.total_jindou = r12;
        this.upgrade_flag = r13;
        this.next_level_info = r14;
        this.punish_info = r15;
        this.stat_info = r16;
        this.total_charm = r17;
        this.new_charm = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLiveInfoForCloseRes) == true) goto L8;
        return false;
    L8:
        GetLiveInfoForCloseRes r6 = (GetLiveInfoForCloseRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L41;
        if (Internal.equals(this.current_info, r6.current_info) == false) goto L41;
        if (Internal.equals(this.new_send_gift_users, r6.new_send_gift_users) == false) goto L41;
        if (Internal.equals(this.new_seconds, r6.new_seconds) == false) goto L41;
        if (Internal.equals(this.new_fans, r6.new_fans) == false) goto L41;
        if (Internal.equals(this.new_jindou, r6.new_jindou) == false) goto L41;
        if (Internal.equals(this.total_seconds, r6.total_seconds) == false) goto L41;
        if (Internal.equals(this.total_fans, r6.total_fans) == false) goto L41;
        if (Internal.equals(this.total_jindou, r6.total_jindou) == false) goto L41;
        if (Internal.equals(this.upgrade_flag, r6.upgrade_flag) == false) goto L41;
        if (Internal.equals(this.next_level_info, r6.next_level_info) == false) goto L41;
        if (Internal.equals(this.punish_info, r6.punish_info) == false) goto L41;
        if (Internal.equals(this.stat_info, r6.stat_info) == false) goto L41;
        if (Internal.equals(this.total_charm, r6.total_charm) == false) goto L41;
        if (Internal.equals(this.new_charm, r6.new_charm) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AnchorLevelInfo r6 = this.current_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.new_send_gift_users;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.new_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.new_fans;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.new_jindou;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.total_seconds;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.total_fans;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.total_jindou;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.upgrade_flag;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        SubLevelConfig r33 = this.next_level_info;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        PunishInfo r36 = this.punish_info;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        LiveStatInfo r39 = this.stat_info;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.total_charm;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.new_charm;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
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
    L65:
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
        r0.current_info = this.current_info;
        r0.new_send_gift_users = this.new_send_gift_users.longValue();
        r0.new_seconds = this.new_seconds.longValue();
        r0.new_fans = this.new_fans.longValue();
        r0.new_jindou = this.new_jindou.longValue();
        r0.total_seconds = this.total_seconds.longValue();
        r0.total_fans = this.total_fans.longValue();
        r0.total_jindou = this.total_jindou.longValue();
        r0.upgrade_flag = this.upgrade_flag.booleanValue();
        r0.next_level_info = this.next_level_info;
        r0.punish_info = this.punish_info;
        r0.stat_info = this.stat_info;
        r0.total_charm = this.total_charm.longValue();
        r0.new_charm = this.new_charm.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
