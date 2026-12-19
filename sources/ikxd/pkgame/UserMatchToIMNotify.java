package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserMatchToIMNotify extends AndroidMessage<UserMatchToIMNotify, Builder> {
    public static final ProtoAdapter<UserMatchToIMNotify> ADAPTER = null;
    public static final Parcelable.Creator<UserMatchToIMNotify> CREATOR = null;
    public static final Boolean DEFAULT_AI = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final String DEFAULT_MATCHTIPS = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ai;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String matchTips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserMatchToIMNotify, Builder> {
        public boolean ai;
        public String avatar_url;
        public String matchTips;
        public String nick;
        public long sex;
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
        public UserMatchToIMNotify build() {
            return new UserMatchToIMNotify(Long.valueOf(this.uid), Long.valueOf(this.sex), Boolean.valueOf(this.ai), this.matchTips, Long.valueOf(this.type), this.avatar_url, this.nick, super.buildUnknownFields());
        }

        public Builder matchTips(String r1) {
            this.matchTips = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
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
        ProtoAdapter<UserMatchToIMNotify> r0 = ProtoAdapter.newMessageAdapter(UserMatchToIMNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_AI = Boolean.FALSE;
        DEFAULT_TYPE = 0L;
    }

    public UserMatchToIMNotify(Long r10, Long r11, Boolean r12, String r13, Long r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public UserMatchToIMNotify(Long r2, Long r3, Boolean r4, String r5, Long r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.sex = r3;
        this.ai = r4;
        this.matchTips = r5;
        this.type = r6;
        this.avatar_url = r7;
        this.nick = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMatchToIMNotify) == true) goto L8;
        return false;
    L8:
        UserMatchToIMNotify r6 = (UserMatchToIMNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.sex, r6.sex) == false) goto L25;
        if (Internal.equals(this.ai, r6.ai) == false) goto L25;
        if (Internal.equals(this.matchTips, r6.matchTips) == false) goto L25;
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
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
        Boolean r9 = this.ai;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.matchTips;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.avatar_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.nick;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.ai = this.ai.booleanValue();
        r0.matchTips = this.matchTips;
        r0.type = this.type.longValue();
        r0.avatar_url = this.avatar_url;
        r0.nick = this.nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
