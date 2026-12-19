package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameUserMatchNotify extends AndroidMessage<PPkGameUserMatchNotify, Builder> {
    public static final ProtoAdapter<PPkGameUserMatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameUserMatchNotify> CREATOR = null;
    public static final Boolean DEFAULT_AI = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_MATCHTIPS = "";
    public static final Long DEFAULT_MATCH_RULE = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_PLATFORM_SEGMENT = null;
    public static final Integer DEFAULT_REASON_TYPE = null;
    public static final String DEFAULT_RECOM_REASON = "";
    public static final Long DEFAULT_SEX = null;
    public static final String DEFAULT_TIPS = "";
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean ai;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String matchTips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long match_rule;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer platform_segment;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer reason_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String recom_reason;

    @WireField(adapter = "ikxd.pkgame.PPkGameGameResource#ADAPTER", tag = 5)
    public final PPkGameGameResource resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PPkGameUserMatchNotify, Builder> {
        public boolean ai;
        public String avatar_url;
        public String game_id;
        public int gold_grade;
        public boolean is_gold;
        public String matchTips;
        public long match_rule;
        public String nick;
        public int platform_segment;
        public int reason_type;
        public String recom_reason;
        public PPkGameGameResource resource;
        public long sex;
        public String tips;
        public long type;
        public long uid;

        public Builder() {
        }

        public Builder ai(Boolean r1) {
            this.ai = r1.booleanValue();
            return this;
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameUserMatchNotify build() {
            return new PPkGameUserMatchNotify(this, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder gold_grade(Integer r1) {
            this.gold_grade = r1.intValue();
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }

        public Builder matchTips(String r1) {
            this.matchTips = r1;
            return this;
        }

        public Builder match_rule(Long r3) {
            this.match_rule = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder platform_segment(Integer r1) {
            this.platform_segment = r1.intValue();
            return this;
        }

        public Builder reason_type(Integer r1) {
            this.reason_type = r1.intValue();
            return this;
        }

        public Builder recom_reason(String r1) {
            this.recom_reason = r1;
            return this;
        }

        public Builder resource(PPkGameGameResource r1) {
            this.resource = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameUserMatchNotify> r0 = ProtoAdapter.newMessageAdapter(PPkGameUserMatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_TYPE = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_AI = r1;
        DEFAULT_MATCH_RULE = 0L;
        DEFAULT_IS_GOLD = r1;
        DEFAULT_REASON_TYPE = 0;
        DEFAULT_GOLD_GRADE = 0;
        DEFAULT_PLATFORM_SEGMENT = 0;
    }

    public PPkGameUserMatchNotify(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.sex = Long.valueOf(r3.sex);
        this.game_id = r3.game_id;
        this.tips = r3.tips;
        this.resource = r3.resource;
        this.type = Long.valueOf(r3.type);
        this.avatar_url = r3.avatar_url;
        this.nick = r3.nick;
        this.ai = Boolean.valueOf(r3.ai);
        this.matchTips = r3.matchTips;
        this.match_rule = Long.valueOf(r3.match_rule);
        this.recom_reason = r3.recom_reason;
        this.is_gold = Boolean.valueOf(r3.is_gold);
        this.reason_type = Integer.valueOf(r3.reason_type);
        this.gold_grade = Integer.valueOf(r3.gold_grade);
        this.platform_segment = Integer.valueOf(r3.platform_segment);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameUserMatchNotify) == true) goto L8;
        return false;
    L8:
        PPkGameUserMatchNotify r6 = (PPkGameUserMatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L43;
        if (Internal.equals(this.sex, r6.sex) == false) goto L43;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L43;
        if (Internal.equals(this.tips, r6.tips) == false) goto L43;
        if (Internal.equals(this.resource, r6.resource) == false) goto L43;
        if (Internal.equals(this.type, r6.type) == false) goto L43;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L43;
        if (Internal.equals(this.nick, r6.nick) == false) goto L43;
        if (Internal.equals(this.ai, r6.ai) == false) goto L43;
        if (Internal.equals(this.matchTips, r6.matchTips) == false) goto L43;
        if (Internal.equals(this.match_rule, r6.match_rule) == false) goto L43;
        if (Internal.equals(this.recom_reason, r6.recom_reason) == false) goto L43;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L43;
        if (Internal.equals(this.reason_type, r6.reason_type) == false) goto L43;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L43;
        if (Internal.equals(this.platform_segment, r6.platform_segment) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sex;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.tips;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PPkGameGameResource r15 = this.resource;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.avatar_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.nick;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.ai;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.matchTips;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.match_rule;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.recom_reason;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_gold;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.reason_type;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.gold_grade;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.platform_segment;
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
        r0.uid = this.uid.longValue();
        r0.sex = this.sex.longValue();
        r0.game_id = this.game_id;
        r0.tips = this.tips;
        r0.resource = this.resource;
        r0.type = this.type.longValue();
        r0.avatar_url = this.avatar_url;
        r0.nick = this.nick;
        r0.ai = this.ai.booleanValue();
        r0.matchTips = this.matchTips;
        r0.match_rule = this.match_rule.longValue();
        r0.recom_reason = this.recom_reason;
        r0.is_gold = this.is_gold.booleanValue();
        r0.reason_type = this.reason_type.intValue();
        r0.gold_grade = this.gold_grade.intValue();
        r0.platform_segment = this.platform_segment.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
