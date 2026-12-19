package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoupleNotify extends AndroidMessage<CoupleNotify, Builder> {
    public static final ProtoAdapter<CoupleNotify> ADAPTER = null;
    public static final Parcelable.Creator<CoupleNotify> CREATOR = null;
    public static final Long DEFAULT_CP_COUNT = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.AddCpNumMsg#ADAPTER", tag = 16)
    public final AddCpNumMsg add_cp_msg;

    @WireField(adapter = "net.ihago.money.api.couples.BeCouple#ADAPTER", tag = 10)
    public final BeCouple be_couple;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long cp_count;

    @WireField(adapter = "net.ihago.money.api.couples.CpInvite#ADAPTER", tag = 14)
    public final CpInvite cp_invite;

    @WireField(adapter = "net.ihago.money.api.couples.CpUIDs#ADAPTER", tag = 18)
    public final CpUIDs cp_uids;

    @WireField(adapter = "net.ihago.money.api.couples.EasyGiftApplyCountChange#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final EasyGiftApplyCountChange easy_gift_apply_count_change;

    @WireField(adapter = "net.ihago.money.api.couples.EasyGiftCpInvite#ADAPTER", tag = 21)
    public final EasyGiftCpInvite easy_gift_cp_invite;

    @WireField(adapter = "net.ihago.money.api.couples.GiftTrigger#ADAPTER", tag = 11)
    public final GiftTrigger gift_trigger;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.couples.CpLevelChange#ADAPTER", tag = 12)
    public final CpLevelChange level_change;

    @WireField(adapter = "net.ihago.money.api.couples.MicEffectMsg#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final MicEffectMsg mic_msg;

    @WireField(adapter = "net.ihago.money.api.couples.CpPrivilegeInfo#ADAPTER", tag = 15)
    public final CpPrivilegeInfo privilege_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<CoupleNotify, Builder> {
        public AddCpNumMsg add_cp_msg;
        public BeCouple be_couple;
        public long cp_count;
        public CpInvite cp_invite;
        public CpUIDs cp_uids;
        public EasyGiftApplyCountChange easy_gift_apply_count_change;
        public EasyGiftCpInvite easy_gift_cp_invite;
        public GiftTrigger gift_trigger;
        public Header header;
        public CpLevelChange level_change;
        public MicEffectMsg mic_msg;
        public CpPrivilegeInfo privilege_info;
        public int uri;

        public Builder() {
        }

        public Builder add_cp_msg(AddCpNumMsg r1) {
            this.add_cp_msg = r1;
            return this;
        }

        public Builder be_couple(BeCouple r1) {
            this.be_couple = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoupleNotify build() {
            return new CoupleNotify(this.header, Integer.valueOf(this.uri), this.be_couple, this.gift_trigger, this.level_change, this.cp_invite, this.privilege_info, this.add_cp_msg, Long.valueOf(this.cp_count), this.cp_uids, this.mic_msg, this.easy_gift_cp_invite, this.easy_gift_apply_count_change, super.buildUnknownFields());
        }

        public Builder cp_count(Long r3) {
            this.cp_count = r3.longValue();
            return this;
        }

        public Builder cp_invite(CpInvite r1) {
            this.cp_invite = r1;
            return this;
        }

        public Builder cp_uids(CpUIDs r1) {
            this.cp_uids = r1;
            return this;
        }

        public Builder easy_gift_apply_count_change(EasyGiftApplyCountChange r1) {
            this.easy_gift_apply_count_change = r1;
            return this;
        }

        public Builder easy_gift_cp_invite(EasyGiftCpInvite r1) {
            this.easy_gift_cp_invite = r1;
            return this;
        }

        public Builder gift_trigger(GiftTrigger r1) {
            this.gift_trigger = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder level_change(CpLevelChange r1) {
            this.level_change = r1;
            return this;
        }

        public Builder mic_msg(MicEffectMsg r1) {
            this.mic_msg = r1;
            return this;
        }

        public Builder privilege_info(CpPrivilegeInfo r1) {
            this.privilege_info = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoupleNotify> r0 = ProtoAdapter.newMessageAdapter(CoupleNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_CP_COUNT = 0L;
    }

    public CoupleNotify(Header r16, Integer r17, BeCouple r18, GiftTrigger r19, CpLevelChange r20, CpInvite r21, CpPrivilegeInfo r22, AddCpNumMsg r23, Long r24, CpUIDs r25, MicEffectMsg r26, EasyGiftCpInvite r27, EasyGiftApplyCountChange r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public CoupleNotify(Header r2, Integer r3, BeCouple r4, GiftTrigger r5, CpLevelChange r6, CpInvite r7, CpPrivilegeInfo r8, AddCpNumMsg r9, Long r10, CpUIDs r11, MicEffectMsg r12, EasyGiftCpInvite r13, EasyGiftApplyCountChange r14, ByteString r15) {
        super(ADAPTER, r15);
        this.header = r2;
        this.uri = r3;
        this.be_couple = r4;
        this.gift_trigger = r5;
        this.level_change = r6;
        this.cp_invite = r7;
        this.privilege_info = r8;
        this.add_cp_msg = r9;
        this.cp_count = r10;
        this.cp_uids = r11;
        this.mic_msg = r12;
        this.easy_gift_cp_invite = r13;
        this.easy_gift_apply_count_change = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoupleNotify) == true) goto L8;
        return false;
    L8:
        CoupleNotify r6 = (CoupleNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L37;
        if (Internal.equals(this.uri, r6.uri) == false) goto L37;
        if (Internal.equals(this.be_couple, r6.be_couple) == false) goto L37;
        if (Internal.equals(this.gift_trigger, r6.gift_trigger) == false) goto L37;
        if (Internal.equals(this.level_change, r6.level_change) == false) goto L37;
        if (Internal.equals(this.cp_invite, r6.cp_invite) == false) goto L37;
        if (Internal.equals(this.privilege_info, r6.privilege_info) == false) goto L37;
        if (Internal.equals(this.add_cp_msg, r6.add_cp_msg) == false) goto L37;
        if (Internal.equals(this.cp_count, r6.cp_count) == false) goto L37;
        if (Internal.equals(this.cp_uids, r6.cp_uids) == false) goto L37;
        if (Internal.equals(this.mic_msg, r6.mic_msg) == false) goto L37;
        if (Internal.equals(this.easy_gift_cp_invite, r6.easy_gift_cp_invite) == false) goto L37;
        if (Internal.equals(this.easy_gift_apply_count_change, r6.easy_gift_apply_count_change) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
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
        int r8 = (r5 + r7) * 37;
        BeCouple r9 = this.be_couple;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftTrigger r12 = this.gift_trigger;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CpLevelChange r15 = this.level_change;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CpInvite r18 = this.cp_invite;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        CpPrivilegeInfo r21 = this.privilege_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        AddCpNumMsg r24 = this.add_cp_msg;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.cp_count;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        CpUIDs r30 = this.cp_uids;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        MicEffectMsg r33 = this.mic_msg;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        EasyGiftCpInvite r36 = this.easy_gift_cp_invite;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        EasyGiftApplyCountChange r39 = this.easy_gift_apply_count_change;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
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
        r0.be_couple = this.be_couple;
        r0.gift_trigger = this.gift_trigger;
        r0.level_change = this.level_change;
        r0.cp_invite = this.cp_invite;
        r0.privilege_info = this.privilege_info;
        r0.add_cp_msg = this.add_cp_msg;
        r0.cp_count = this.cp_count.longValue();
        r0.cp_uids = this.cp_uids;
        r0.mic_msg = this.mic_msg;
        r0.easy_gift_cp_invite = this.easy_gift_cp_invite;
        r0.easy_gift_apply_count_change = this.easy_gift_apply_count_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
