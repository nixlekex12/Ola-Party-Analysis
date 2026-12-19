package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import biz.PluginInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PartyMaster extends AndroidMessage<PartyMaster, Builder> {
    public static final ProtoAdapter<PartyMaster> ADAPTER = null;
    public static final Parcelable.Creator<PartyMaster> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_CURRENT_CID = "";
    public static final Long DEFAULT_INC_CHARM = null;
    public static final Integer DEFAULT_INC_FANS = null;
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final Long DEFAULT_MIC_TIME = null;
    public static final Integer DEFAULT_RANK = null;
    public static final Integer DEFAULT_TOP_RANK = null;
    public static final Integer DEFAULT_TOP_RANK_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String current_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long inc_charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer inc_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long mic_time;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 12)
    public final PluginInfo plugin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer top_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer top_rank_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<PartyMaster, Builder> {
        public String background_url;
        public String current_cid;
        public long inc_charm;
        public int inc_fans;
        public String medal_icon;
        public long mic_time;
        public PluginInfo plugin;
        public int rank;
        public int top_rank;
        public int top_rank_type;
        public long uid;
        public UserInfo user_info;

        public Builder() {
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PartyMaster build() {
            return new PartyMaster(Long.valueOf(this.uid), Integer.valueOf(this.rank), this.user_info, this.medal_icon, Long.valueOf(this.mic_time), Integer.valueOf(this.inc_fans), Long.valueOf(this.inc_charm), Integer.valueOf(this.top_rank), Integer.valueOf(this.top_rank_type), this.plugin, this.current_cid, this.background_url, super.buildUnknownFields());
        }

        public Builder current_cid(String r1) {
            this.current_cid = r1;
            return this;
        }

        public Builder inc_charm(Long r3) {
            this.inc_charm = r3.longValue();
            return this;
        }

        public Builder inc_fans(Integer r1) {
            this.inc_fans = r1.intValue();
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }

        public Builder mic_time(Long r3) {
            this.mic_time = r3.longValue();
            return this;
        }

        public Builder plugin(PluginInfo r1) {
            this.plugin = r1;
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder top_rank(Integer r1) {
            this.top_rank = r1.intValue();
            return this;
        }

        public Builder top_rank_type(Integer r1) {
            this.top_rank_type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PartyMaster> r0 = ProtoAdapter.newMessageAdapter(PartyMaster.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RANK = 0;
        DEFAULT_MIC_TIME = 0L;
        DEFAULT_INC_FANS = 0;
        DEFAULT_INC_CHARM = 0L;
        DEFAULT_TOP_RANK = 0;
        DEFAULT_TOP_RANK_TYPE = 0;
    }

    public PartyMaster(Long r15, Integer r16, UserInfo r17, String r18, Long r19, Integer r20, Long r21, Integer r22, Integer r23, PluginInfo r24, String r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PartyMaster(Long r2, Integer r3, UserInfo r4, String r5, Long r6, Integer r7, Long r8, Integer r9, Integer r10, PluginInfo r11, String r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        this.uid = r2;
        this.rank = r3;
        this.user_info = r4;
        this.medal_icon = r5;
        this.mic_time = r6;
        this.inc_fans = r7;
        this.inc_charm = r8;
        this.top_rank = r9;
        this.top_rank_type = r10;
        this.plugin = r11;
        this.current_cid = r12;
        this.background_url = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PartyMaster) == true) goto L8;
        return false;
    L8:
        PartyMaster r6 = (PartyMaster) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.rank, r6.rank) == false) goto L35;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L35;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L35;
        if (Internal.equals(this.mic_time, r6.mic_time) == false) goto L35;
        if (Internal.equals(this.inc_fans, r6.inc_fans) == false) goto L35;
        if (Internal.equals(this.inc_charm, r6.inc_charm) == false) goto L35;
        if (Internal.equals(this.top_rank, r6.top_rank) == false) goto L35;
        if (Internal.equals(this.top_rank_type, r6.top_rank_type) == false) goto L35;
        if (Internal.equals(this.plugin, r6.plugin) == false) goto L35;
        if (Internal.equals(this.current_cid, r6.current_cid) == false) goto L35;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.user_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.medal_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.mic_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.inc_fans;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.inc_charm;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.top_rank;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.top_rank_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        PluginInfo r30 = this.plugin;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.current_cid;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.background_url;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.rank = this.rank.intValue();
        r0.user_info = this.user_info;
        r0.medal_icon = this.medal_icon;
        r0.mic_time = this.mic_time.longValue();
        r0.inc_fans = this.inc_fans.intValue();
        r0.inc_charm = this.inc_charm.longValue();
        r0.top_rank = this.top_rank.intValue();
        r0.top_rank_type = this.top_rank_type.intValue();
        r0.plugin = this.plugin;
        r0.current_cid = this.current_cid;
        r0.background_url = this.background_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
