package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.ClientHardware;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EnterReq extends AndroidMessage<EnterReq, Builder> {
    public static final ProtoAdapter<EnterReq> ADAPTER = null;
    public static final Parcelable.Creator<EnterReq> CREATOR = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_ENTER_TOKEN = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_MIN_BASE = null;
    public static final String DEFAULT_PASSWORD = "";
    public static final Boolean DEFAULT_REJOIN = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final Integer DEFAULT_VIP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 35)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MobileDeviceSpec#ADAPTER", tag = 14)
    public final MobileDeviceSpec device_spec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String enter_token;

    @WireField(adapter = "net.ihago.channel.srv.mgr.EnterExt#ADAPTER", label = WireField.Label.REPEATED, tag = 39)
    public final List<EnterExt> exts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String game_id;

    @WireField(adapter = "biz.ClientHardware#ADAPTER", tag = 37)
    public final ClientHardware hardware;

    @WireField(adapter = "net.ihago.channel.srv.mgr.HiidoInfo#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final HiidoInfo hiido_info;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MatchInfo#ADAPTER", tag = 33)
    public final MatchInfo match_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 36)
    public final Boolean min_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String password;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 30)
    public final Boolean rejoin;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 3)
    public final CInfo selector;

    @WireField(adapter = "net.ihago.channel.srv.mgr.ShowInfo#ADAPTER", tag = 38)
    public final ShowInfo show_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer source;

    @WireField(adapter = "net.ihago.channel.srv.mgr.EnterUserInfo#ADAPTER", tag = 16)
    public final EnterUserInfo user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 34)
    public final Integer vip;

    public static final class Builder extends Message.Builder<EnterReq, Builder> {
        public long card_id;
        public String cid;
        public MobileDeviceSpec device_spec;
        public String enter_token;
        public List<EnterExt> exts;
        public String game_id;
        public ClientHardware hardware;
        public HiidoInfo hiido_info;
        public MatchInfo match_info;
        public boolean min_base;
        public String password;
        public boolean rejoin;
        public CInfo selector;
        public ShowInfo show_info;
        public int source;
        public EnterUserInfo user_info;
        public int vip;

        public Builder() {
            this.exts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EnterReq build() {
            return new EnterReq(this, super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder device_spec(MobileDeviceSpec r1) {
            this.device_spec = r1;
            return this;
        }

        public Builder enter_token(String r1) {
            this.enter_token = r1;
            return this;
        }

        public Builder exts(List<EnterExt> r1) {
            Internal.checkElementsNotNull(r1);
            this.exts = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder hardware(ClientHardware r1) {
            this.hardware = r1;
            return this;
        }

        public Builder hiido_info(HiidoInfo r1) {
            this.hiido_info = r1;
            return this;
        }

        public Builder match_info(MatchInfo r1) {
            this.match_info = r1;
            return this;
        }

        public Builder min_base(Boolean r1) {
            this.min_base = r1.booleanValue();
            return this;
        }

        public Builder password(String r1) {
            this.password = r1;
            return this;
        }

        public Builder rejoin(Boolean r1) {
            this.rejoin = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder show_info(ShowInfo r1) {
            this.show_info = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder user_info(EnterUserInfo r1) {
            this.user_info = r1;
            return this;
        }

        public Builder vip(Integer r1) {
            this.vip = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EnterReq> r0 = ProtoAdapter.newMessageAdapter(EnterReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_REJOIN = r1;
        DEFAULT_VIP = 0;
        DEFAULT_CARD_ID = 0L;
        DEFAULT_MIN_BASE = r1;
    }

    public EnterReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r3.cid;
        this.source = Integer.valueOf(r3.source);
        this.selector = r3.selector;
        this.password = r3.password;
        this.enter_token = r3.enter_token;
        this.device_spec = r3.device_spec;
        this.game_id = r3.game_id;
        this.user_info = r3.user_info;
        this.rejoin = Boolean.valueOf(r3.rejoin);
        this.hiido_info = r3.hiido_info;
        this.match_info = r3.match_info;
        this.vip = Integer.valueOf(r3.vip);
        this.card_id = Long.valueOf(r3.card_id);
        this.min_base = Boolean.valueOf(r3.min_base);
        this.hardware = r3.hardware;
        this.show_info = r3.show_info;
        this.exts = Internal.immutableCopyOf("exts", r3.exts);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EnterReq) == true) goto L8;
        return false;
    L8:
        EnterReq r6 = (EnterReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L45;
        if (Internal.equals(this.source, r6.source) == false) goto L45;
        if (Internal.equals(this.selector, r6.selector) == false) goto L45;
        if (Internal.equals(this.password, r6.password) == false) goto L45;
        if (Internal.equals(this.enter_token, r6.enter_token) == false) goto L45;
        if (Internal.equals(this.device_spec, r6.device_spec) == false) goto L45;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L45;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L45;
        if (Internal.equals(this.rejoin, r6.rejoin) == false) goto L45;
        if (Internal.equals(this.hiido_info, r6.hiido_info) == false) goto L45;
        if (Internal.equals(this.match_info, r6.match_info) == false) goto L45;
        if (Internal.equals(this.vip, r6.vip) == false) goto L45;
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L45;
        if (Internal.equals(this.min_base, r6.min_base) == false) goto L45;
        if (Internal.equals(this.hardware, r6.hardware) == false) goto L45;
        if (Internal.equals(this.show_info, r6.show_info) == false) goto L45;
        if (this.exts.equals(r6.exts) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.selector;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.password;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.enter_token;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        MobileDeviceSpec r18 = this.device_spec;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.game_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        EnterUserInfo r24 = this.user_info;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.rejoin;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        HiidoInfo r30 = this.hiido_info;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        MatchInfo r33 = this.match_info;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.vip;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.card_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.min_base;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        ClientHardware r45 = this.hardware;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        ShowInfo r48 = this.show_info;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = ((r47 + r3) * 37) + this.exts.hashCode();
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
        r0.cid = this.cid;
        r0.source = this.source.intValue();
        r0.selector = this.selector;
        r0.password = this.password;
        r0.enter_token = this.enter_token;
        r0.device_spec = this.device_spec;
        r0.game_id = this.game_id;
        r0.user_info = this.user_info;
        r0.rejoin = this.rejoin.booleanValue();
        r0.hiido_info = this.hiido_info;
        r0.match_info = this.match_info;
        r0.vip = this.vip.intValue();
        r0.card_id = this.card_id.longValue();
        r0.min_base = this.min_base.booleanValue();
        r0.hardware = this.hardware;
        r0.show_info = this.show_info;
        r0.exts = Internal.copyOf(this.exts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
