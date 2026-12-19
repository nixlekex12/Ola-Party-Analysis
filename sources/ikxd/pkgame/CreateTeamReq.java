package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CreateTeamReq extends AndroidMessage<CreateTeamReq, Builder> {
    public static final ProtoAdapter<CreateTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateTeamReq> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_VER = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 7)
    public final List<Integer> supported_tpls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    public static final class Builder extends Message.Builder<CreateTeamReq, Builder> {
        public String avatar;
        public long from_type;
        public String game_id;
        public long game_ver;
        public boolean is_gold;
        public String nick;
        public int sex;
        public List<Integer> supported_tpls;
        public int team_template;

        public Builder() {
            this.supported_tpls = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateTeamReq build() {
            return new CreateTeamReq(this.game_id, Integer.valueOf(this.team_template), this.nick, this.avatar, Integer.valueOf(this.sex), Long.valueOf(this.game_ver), this.supported_tpls, Long.valueOf(this.from_type), Boolean.valueOf(this.is_gold), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_ver(Long r3) {
            this.game_ver = r3.longValue();
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder supported_tpls(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.supported_tpls = r1;
            return this;
        }

        public Builder team_template(Integer r1) {
            this.team_template = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreateTeamReq> r0 = ProtoAdapter.newMessageAdapter(CreateTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
        DEFAULT_SEX = 0;
        DEFAULT_GAME_VER = 0L;
        DEFAULT_FROM_TYPE = 0L;
        DEFAULT_IS_GOLD = Boolean.FALSE;
    }

    public CreateTeamReq(String r12, Integer r13, String r14, String r15, Integer r16, Long r17, List<Integer> r18, Long r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public CreateTeamReq(String r2, Integer r3, String r4, String r5, Integer r6, Long r7, List<Integer> r8, Long r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.game_id = r2;
        this.team_template = r3;
        this.nick = r4;
        this.avatar = r5;
        this.sex = r6;
        this.game_ver = r7;
        this.supported_tpls = Internal.immutableCopyOf("supported_tpls", r8);
        this.from_type = r9;
        this.is_gold = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateTeamReq) == true) goto L8;
        return false;
    L8:
        CreateTeamReq r6 = (CreateTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L29;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L29;
        if (Internal.equals(this.nick, r6.nick) == false) goto L29;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L29;
        if (Internal.equals(this.sex, r6.sex) == false) goto L29;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L29;
        if (this.supported_tpls.equals(r6.supported_tpls) == false) goto L29;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L29;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_template;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.game_ver;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.supported_tpls.hashCode()) * 37;
        Long r21 = this.from_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_gold;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_id = this.game_id;
        r0.team_template = this.team_template.intValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.sex = this.sex.intValue();
        r0.game_ver = this.game_ver.longValue();
        r0.supported_tpls = Internal.copyOf(this.supported_tpls);
        r0.from_type = this.from_type.longValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
